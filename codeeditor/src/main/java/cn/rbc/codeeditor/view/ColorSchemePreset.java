package cn.rbc.codeeditor.view;

import java.util.HashMap;

/** Named editor palettes. */
public final class ColorSchemePreset extends ColorScheme {
	// id, dark, then: background foreground keyword function class builtin variable self string number comment type operator decorator
	private static final String[][] DATA = {
		{"vs", "1", "1E1E1E DCDCDC 569CD6 DCDCAA 4EC9B0 4FC1FF 9CDCFE C586C0 D69D85 B5CEA8 57A64A 4EC9B0 B4B4B4 BD63C5"},
		{"vsc", "1", "1F1F1F D4D4D4 C586C0 DCDCAA 4EC9B0 4FC1FF 9CDCFE 569CD6 CE9178 B5CEA8 6A9955 4EC9B0 D4D4D4 D7BA7D"},
		{"cb", "0", "FFFFFF 000000 0000A0 8B4513 007F7F 7B00B5 1A1A6E B00060 0000FF F000F0 737373 0000A0 FF0000 008000"},
		{"atom", "1", "282C34 ABB2BF C678DD 61AFEF E5C07B 56B6C2 E06C75 BE5046 98C379 D19A66 7F848E E5C07B 56B6C2 61AFEF"},
		{"atoml", "0", "FAFAFA 383A42 A626A4 4078F2 C18401 0184BC E45649 CA1243 50A14F 986801 A0A1A7 C18401 0184BC 4078F2"},
		{"drac", "1", "282A36 F8F8F2 FF79C6 50FA7B 8BE9FD 8BE9FD F8F8F2 BD93F9 F1FA8C BD93F9 6272A4 8BE9FD FF79C6 FFB86C"},
		{"mono", "1", "272822 F8F8F2 F92672 A6E22E 66D9EF 66D9EF F8F8F2 FD971F E6DB74 AE81FF 75715E 66D9EF F92672 A6E22E"},
		{"nord", "1", "2E3440 D8DEE9 81A1C1 88C0D0 8FBCBB 5E81AC D8DEE9 B48EAD A3BE8C B48EAD 616E88 8FBCBB 81A1C1 D08770"},
		{"tokyo", "1", "1A1B26 C0CAF5 BB9AF7 7AA2F7 2AC3DE 7DCFFF C0CAF5 F7768E 9ECE6A FF9E64 565F89 2AC3DE 89DDFF E0AF68"},
		{"gruv", "1", "282828 EBDBB2 FB4934 B8BB26 FABD2F 8EC07C 83A598 D3869B B8BB26 D3869B 928374 FABD2F FE8019 8EC07C"},
		{"solar", "1", "002B36 93A1A1 859900 268BD2 B58900 2AA198 93A1A1 D33682 2AA198 D33682 586E75 B58900 859900 CB4B16"},
		{"github", "0", "FFFFFF 24292F CF222E 8250DF 953800 0550AE 24292F 0550AE 0A3069 0550AE 6E7781 953800 CF222E 8250DF"},
		{"matrix", "1", "030A03 33DD55 00FF41 7CFFB2 CCFF00 00E5A0 2FBF4F B6FF9E 9ACD32 D4FF7F 2E6B35 ADFF2F 00C853 69F0AE"},
		{"amber", "1", "0D0800 FFB000 FF8C00 FFD866 FFEA00 FFC14D E09A00 FF7043 F4C27A FFF0B3 7A5A10 FFD000 CC8400 FFAB40"},
		{"ocean", "1", "0F172A CBD5E1 38BDF8 A78BFA 34D399 22D3EE E2E8F0 F472B6 FCD34D FB923C 64748B 2DD4BF 94A3B8 F0ABFC"},
	};
	private static final HashMap<String, ColorScheme> CACHE = new HashMap<>();

	private final boolean dark;

	private ColorSchemePreset(boolean dark, String palette) {
		this.dark = dark;
		String[] h = palette.split(" ");
		int[] c = new int[h.length];
		for (int i = 0; i < h.length; i++)
			c[i] = 0xFF000000 | Integer.parseInt(h[i], 16);
		Colorable[] k = {Colorable.BACKGROUND, Colorable.FOREGROUND, Colorable.KEYWORD, Colorable.FUNCTION,
			Colorable.CLASSNAME, Colorable.BUILTIN, Colorable.VARIABLE, Colorable.SELF, Colorable.STRING,
			Colorable.NUMBER, Colorable.COMMENT, Colorable.TYPE, Colorable.OPERATOR, Colorable.DECORATOR};
		for (int i = 0; i < k.length; i++)
			setColor(k[i], c[i]);
		setColor(Colorable.NAME, c[6]);
		setColor(Colorable.NOTE, c[1]);
		setColor(Colorable.SECONDARY, c[13]);
		setColor(Colorable.BACKGROUND_PURE, dark ? 0xFF000000 : 0xFFFFFFFF);
		setColor(Colorable.CARET_BACKGROUND, c[1]);
		setColor(Colorable.CARET_FOREGROUND, c[0]);
		setColor(Colorable.CARET_DISABLED, c[10]);
		setColor(Colorable.NON_PRINTING_GLYPH, c[10]);
		setColor(Colorable.LINE_HIGHLIGHT, 0x22888888);
		setColor(Colorable.SELECTION_BACKGROUND, dark ? 0xFF404A60 : 0xFFB4D5FE);
		setColor(Colorable.SELECTION_FOREGROUND, c[1]);
		setColor(Colorable.HIGHLIGHT, 0x55888888);
	}

	/** Returns null for ids that are not presets (light, dark, system). */
	public static ColorScheme get(String id) {
		ColorScheme s = CACHE.get(id);
		if (s == null)
			for (String[] d : DATA)
				if (d[0].equals(id)) {
					s = new ColorSchemePreset("1".equals(d[1]), d[2]);
					CACHE.put(id, s);
				}
		return s;
	}

	@Override
	public boolean isDark() {
		return dark;
	}
}
