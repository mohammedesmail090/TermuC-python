package cn.rbc.codeeditor.lang.python;

import cn.rbc.codeeditor.util.Lexer;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Small hand-written lexer for Python 3. */
public class PythonLexer implements Lexer {
	static final String[] KEYWORDS = {
		"False", "None", "True", "and", "as", "assert", "async", "await", "break",
		"class", "continue", "def", "del", "elif", "else", "except", "finally",
		"for", "from", "global", "if", "import", "in", "is", "lambda", "nonlocal",
		"not", "or", "pass", "raise", "return", "try", "while", "with", "yield"
	};
	static final String[] TYPES = {
		"bool", "bytearray", "bytes", "complex", "dict", "float", "frozenset",
		"int", "list", "object", "set", "str", "tuple"
	};
	private static final Set<String> KEYS = new HashSet<>(Arrays.asList(KEYWORDS));
	private static final Set<String> TYPESET = new HashSet<>(Arrays.asList(TYPES));

	private static final Set<String> BUILTINS = new HashSet<>(Arrays.asList(("abs all any ascii bin breakpoint callable chr"
		+ " classmethod compile delattr dir divmod enumerate eval exec filter format getattr globals hasattr hash help hex id"
		+ " input isinstance issubclass iter len locals map max min next oct open ord pow print property range repr reversed"
		+ " round setattr slice sorted staticmethod sum super type vars zip __name__").split(" ")));

	private String text = "";
	private int start, pos;

	public PythonLexer(Reader rd) {
		yyreset(rd);
	}

	@Override
	public void yyreset(Reader rd) {
		StringBuilder sb = new StringBuilder();
		char[] buf = new char[4096];
		try {
			int n;
			while ((n = rd.read(buf)) != -1)
				sb.append(buf, 0, n);
		} catch (IOException e) {
			e.printStackTrace();
		}
		text = sb.toString();
		start = pos = 0;
	}

	@Override
	public int yylength() {
		return pos - start;
	}

	@Override
	public String yytext() {
		return text.substring(start, pos);
	}

	private char at(int i) {
		return i < text.length() ? text.charAt(i) : '\uFFFF';
	}

	@Override
	public int yylex() {
		start = pos;
		char c = at(pos);
		if (c == '\uFFFF')
			return EOF;
		pos++;
		if (c == '\n')
			return NEW_LINE;
		if (Character.isWhitespace(c)) {
			while (at(pos) != '\n' && Character.isWhitespace(at(pos)))
				pos++;
			return WHITE_SPACE;
		}
		if (c == '#') {
			while (at(pos) != '\n' && at(pos) != '\uFFFF')
				pos++;
			return COMMENT;
		}
		if (c == '"' || c == '\'')
			return string(c);
		if (Character.isDigit(c) || c == '.' && Character.isDigit(at(pos)))
			return number(c);
		if (Character.isUnicodeIdentifierStart(c) || c == '_') {
			while (at(pos) != '\uFFFF' && Character.isUnicodeIdentifierPart(at(pos)))
				pos++;
			String word = yytext();
			// string prefixes: r"", b'', f"", rb"" ...
			if ((at(pos) == '"' || at(pos) == '\'') && word.matches("(?i)[rubf]|br|rb|fr|rf"))
				return string(text.charAt(pos++));
			if (KEYS.contains(word))
				return KEYWORD;
			return classify(word);
		}
		switch (c) {
			case '(': return LPAREN;
			case ')': return RPAREN;
			case '[': return LBRACK;
			case ']': return RBRACK;
			case '{': return LBRACE;
			case '}': return RBRACE;
			case '@':
				if (!Character.isUnicodeIdentifierStart(at(pos)))
					return OPERATOR;
				while (at(pos) != '\uFFFF' && (at(pos) == '.' || Character.isUnicodeIdentifierPart(at(pos))))
					pos++;
				return DECORATOR;
			case '.': return DOT;
			case ',': return COMMA;
			case ';': return SEMICOLON;
			default: return OPERATOR;
		}
	}

	private int classify(String word) {
		if (word.equals("self") || word.equals("cls"))
			return SELF;
		int b = start - 1;
		while (b >= 0 && (text.charAt(b) == ' ' || text.charAt(b) == '\t'))
			b--;
		if (b >= 4 && text.startsWith("class", b - 4))
			return CLASSNAME;
		if (b >= 2 && text.startsWith("def", b - 2))
			return FUNCTION;
		if (TYPESET.contains(word))
			return TYPE;
		boolean member = b >= 0 && text.charAt(b) == '.';
		if (!member && BUILTINS.contains(word))
			return BUILTIN;
		// "Name" or "NameError" is a class, "MAX_SIZE" is not
		if (Character.isUpperCase(word.charAt(0)) && !word.equals(word.toUpperCase()))
			return CLASSNAME;
		int p = pos;
		while (at(p) == ' ')
			p++;
		return at(p) == '(' ? FUNCTION : VARIABLE;
	}

	/** Called with pos just after the opening quote. */
	private int string(char quote) {
		boolean triple = at(pos) == quote && at(pos + 1) == quote;
		if (triple)
			pos += 2;
		while (true) {
			char c = at(pos);
			if (c == '\uFFFF' || !triple && c == '\n')
				break;
			pos++;
			if (c == '\\') {
				if (at(pos) != '\uFFFF')
					pos++;
			} else if (c == quote) {
				if (!triple)
					break;
				if (at(pos) == quote && at(pos + 1) == quote) {
					pos += 2;
					break;
				}
			}
		}
		return STRING_LITERAL;
	}

	private int number(char first) {
		boolean real = first == '.';
		boolean hex = first == '0' && (at(pos) == 'x' || at(pos) == 'X');
		while (true) {
			char c = at(pos);
			if (c != '\uFFFF' && (Character.isLetterOrDigit(c) || c == '_'))
				pos++;
			else if (c == '.' && !real) {
				real = true;
				pos++;
			} else if (!hex && (c == '+' || c == '-') && (text.charAt(pos - 1) == 'e' || text.charAt(pos - 1) == 'E'))
				pos++;
			else
				break;
		}
		return real ? FLOATING_POINT_LITERAL : INTEGER_LITERAL;
	}
}
