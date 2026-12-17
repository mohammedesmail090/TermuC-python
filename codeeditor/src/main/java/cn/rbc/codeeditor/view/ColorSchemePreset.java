package cn.rbc.codeeditor.view;

/** Editor palettes modelled on Visual Studio, VS Code and Code::Blocks. */
public final class ColorSchemePreset extends ColorScheme {
	public static final ColorScheme VS = new ColorSchemePreset(true, new int[]{
		0xFFDCDCDC, 0xFF1E1E1E, 0xFF000000, 0xFF4EC9B0, 0xFF569CD6, 0xFFDCDCDC, 0xFF9B9B9B, 0xFFB4B4B4, 0xFFBD63C5, 0xFF57A64A, 0xFFD69D85, 0xFFB5CEA8, 0xFFDCDCDC, 0xFF808080, 0xFF2B91AF, 0x66333337, 0xFF264F78, 0xFFFFFFFF, 0x66779977});
	public static final ColorScheme VSCODE = new ColorSchemePreset(true, new int[]{
		0xFFD4D4D4, 0xFF1F1F1F, 0xFF000000, 0xFF4EC9B0, 0xFFC586C0, 0xFFDCDCAA, 0xFFDCDCAA, 0xFFD4D4D4, 0xFF569CD6, 0xFF6A9955, 0xFFCE9178, 0xFFB5CEA8, 0xFFAEAFAD, 0xFF808080, 0xFF6E7681, 0x66303030, 0xFF264F78, 0xFFFFFFFF, 0x66575757});
	public static final ColorScheme CODEBLOCKS = new ColorSchemePreset(false, new int[]{
		0xFF000000, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF0000A0, 0xFF0000A0, 0xFF000000, 0xFF007F7F, 0xFFFF0000, 0xFF008000, 0xFF737373, 0xFF0000FF, 0xFFF000F0, 0xFF000000, 0xFF808080, 0xFF909090, 0x20808080, 0xFFC0C0C0, 0xFF000000, 0x6600C000});

	private final boolean dark;

	private ColorSchemePreset(boolean dark, int[] c) {
		this.dark = dark;
		Colorable[] k = {Colorable.FOREGROUND, Colorable.BACKGROUND, Colorable.BACKGROUND_PURE, Colorable.TYPE, Colorable.KEYWORD, Colorable.NAME, Colorable.NOTE, Colorable.OPERATOR, Colorable.SECONDARY, Colorable.COMMENT, Colorable.STRING, Colorable.NUMBER, Colorable.CARET_BACKGROUND, Colorable.CARET_DISABLED, Colorable.NON_PRINTING_GLYPH, Colorable.LINE_HIGHLIGHT, Colorable.SELECTION_BACKGROUND, Colorable.SELECTION_FOREGROUND, Colorable.HIGHLIGHT};
		for (int i = 0; i < k.length; i++)
			setColor(k[i], c[i]);
		setColor(Colorable.CARET_FOREGROUND, dark ? 0xFF000000 : 0xFFFFFFFF);
	}

	@Override
	public boolean isDark() {
		return dark;
	}
}
