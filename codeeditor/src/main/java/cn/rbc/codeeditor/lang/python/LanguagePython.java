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

	private static final String[] TOP = ("abs() aiter() all() anext() any() ascii() bin() bool() breakpoint() bytearray() bytes() callable() chr() classmethod() compile() complex() delattr() dict() dir() divmod() enumerate() eval() exec() filter() float() format() frozenset() getattr() globals() hasattr() hash() help() hex() id() input() int() isinstance() issubclass() iter() len() list() locals() map() max() memoryview() min() next() object() oct() open() ord() pow() print() property() range() repr() reversed() round() set() setattr() slice() sorted() staticmethod() str() sum() super() tuple() type() vars() zip() self cls __init__ __name__ __main__ __str__ __repr__ __len__ __doc__ __file__ Exception BaseException ArithmeticError AssertionError AttributeError EOFError FileExistsError FileNotFoundError ImportError IndexError KeyError KeyboardInterrupt MemoryError ModuleNotFoundError NameError NotImplementedError OSError OverflowError PermissionError RecursionError RuntimeError StopIteration SyntaxError TimeoutError TypeError UnicodeDecodeError ValueError ZeroDivisionError"
		+ " " + "os sys math random time datetime re json collections itertools functools subprocess requests argparse asyncio csv copy dataclasses enum hashlib heapq bisect logging pathlib shutil socket sqlite3 string threading typing unittest urllib numpy pandas flask").split(" ");
	private static final String[] METHODS = "append() extend() insert() remove() pop() clear() index() count() sort() reverse() copy() split() rsplit() join() strip() lstrip() rstrip() replace() find() rfind() startswith() endswith() lower() upper() title() capitalize() format() isdigit() isalpha() isalnum() isspace() splitlines() zfill() center() ljust() rjust() encode() decode() keys() values() items() get() update() setdefault() popitem() add() discard() union() intersection() difference() read() readline() readlines() write() writelines() close() seek() flush()".split(" ");
	private static final java.util.Map<String, String[]> MEMBERS = new java.util.HashMap<>();
	static {
		MEMBERS.put("os", "getcwd() chdir() listdir() mkdir() makedirs() remove() rename() rmdir() system() getenv() walk() scandir() path environ sep".split(" "));
		MEMBERS.put("os.path", "join() exists() isfile() isdir() basename() dirname() splitext() abspath() getsize() split() expanduser()".split(" "));
		MEMBERS.put("sys", "exit() getsizeof() setrecursionlimit() argv path stdin stdout stderr version platform modules".split(" "));
		MEMBERS.put("math", "sqrt() ceil() floor() pow() log() log2() log10() exp() sin() cos() tan() atan2() radians() degrees() factorial() gcd() lcm() fabs() isclose() isqrt() prod() comb() perm() hypot() pi e inf nan tau".split(" "));
		MEMBERS.put("random", "random() randint() randrange() choice() choices() shuffle() sample() uniform() seed() gauss()".split(" "));
		MEMBERS.put("time", "time() sleep() perf_counter() monotonic() strftime() localtime() ctime()".split(" "));
		MEMBERS.put("datetime", "datetime date time timedelta timezone".split(" "));
		MEMBERS.put("re", "match() search() findall() finditer() sub() split() compile() fullmatch() escape() IGNORECASE MULTILINE DOTALL".split(" "));
		MEMBERS.put("json", "dumps() loads() dump() load() JSONDecodeError".split(" "));
		MEMBERS.put("collections", "Counter defaultdict deque OrderedDict namedtuple ChainMap".split(" "));
		MEMBERS.put("itertools", "chain() product() permutations() combinations() groupby() cycle() count() accumulate() zip_longest() islice() repeat()".split(" "));
		MEMBERS.put("functools", "reduce() lru_cache() partial() wraps() cache() cached_property() total_ordering()".split(" "));
		MEMBERS.put("subprocess", "run() Popen() check_output() call() PIPE STDOUT".split(" "));
		MEMBERS.put("requests", "get() post() put() delete() head() Session()".split(" "));
	}

	/** input is the text before the caret, e.g. "pri" or "os.pa". */
	@Override
	public java.util.List<String> complete(String input) {
		int dot = input.lastIndexOf('.');
		String prefix = input.substring(dot + 1).toLowerCase();
		java.util.LinkedHashSet<String> out = new java.util.LinkedHashSet<>();
		if (dot < 0) {
			add(out, getUserWord(), prefix);
			add(out, PythonLexer.KEYWORDS, prefix);
			add(out, TOP, prefix);
		} else {
			String[] members = MEMBERS.get(input.substring(0, dot));
			if (members != null)
				add(out, members, prefix);
			else {
				// unknown object: common methods and names used in this file
				add(out, METHODS, prefix);
				add(out, getUserWord(), prefix);
			}
		}
		out.remove(input.substring(dot + 1));
		return new java.util.ArrayList<>(out);
	}

	private static void add(java.util.Set<String> out, String[] words, String prefix) {
		for (String w : words)
			if (w.toLowerCase().startsWith(prefix))
				out.add(w);
	}
}
