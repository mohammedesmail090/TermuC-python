package cn.rbc.codeeditor.lang.python;

import cn.rbc.codeeditor.lang.Language;
import cn.rbc.codeeditor.util.CharSeqReader;
import cn.rbc.codeeditor.util.Lexer;

public class LanguagePython extends Language {
	private static Language _theOne = null;

	public static Language getInstance() {
		if (_theOne == null)
			_theOne = new LanguagePython();
		return _theOne;
	}

	private LanguagePython() {
		setKeywords(PythonLexer.KEYWORDS);
		addNames(new String[]{"print", "input", "len", "range", "open", "enumerate",
			"isinstance", "sorted", "sum", "min", "max", "zip", "map", "super", "self"});
	}

	@Override
	public boolean isProgLang() {
		return true;
	}

	@Override
	public Lexer newLexer(CharSeqReader reader) {
		return new PythonLexer(reader);
	}
}
