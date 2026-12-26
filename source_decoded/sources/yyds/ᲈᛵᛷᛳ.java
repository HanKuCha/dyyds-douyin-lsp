package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛷᛳ {
    public static final ᲈᛵᛷᛳ ᛸᛲᛵᲁ = new ᲈᛵᛷᛳ("", "", false);
    public static final ᲈᛵᛷᛳ ᲇᛸᛵᛶ = new ᲈᛵᛷᛳ("\n", "  ", true);
    public final String ᛶᛴᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᲈᛵᛷᛳ(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = z;
    }
}
