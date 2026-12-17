package cn.rbc.codeeditor.view.autocomplete;

import java.util.*;

public class ListItem {
    public String label;
    /** Optional plain text to insert (LSP insertText), used when no textEdit is given. */
    public String insert;
	public int kind;
	public Deque<Edit> edits = new ArrayDeque<>();
}
