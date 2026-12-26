package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public enum ᛵᛲᲇᲁ {
    ᛲᛲᛸᲈ(">="),
    ᲁᲈᲁᛶ("<="),
    ᛸᛳᛱᛷ("=="),
    ᲀᛵᛵᲁ("==="),
    ᛷᲈᛸᲀ("!="),
    ᲁᲈᛳᛸ("!=="),
    ᛶᛲᲁᲀ("<"),
    ᲁᛱᲇᛳ(">"),
    ᛲᛴᲁᛷ("=~"),
    ᲇᲈᛱᛵ("NIN"),
    ᛵᛷᛶ("IN"),
    ᛸᛳᛶᲁ("CONTAINS"),
    ᲁᛵᲀᛵ("ALL"),
    ᲈᛶᛱᛳ("SIZE"),
    ᛵᲇᛴᲇ("EXISTS"),
    ᛸᛴᲈᛳ("TYPE"),
    ᲈᛴᛱᲇ("MATCHES"),
    ᛶᛱᛳᛸ("EMPTY"),
    ᲇᲈᛷᲈ("SUBSETOF"),
    ᛳᲈᲁᛲ("ANYOF"),
    ᛲᲀᛳᛶ("NONEOF");

    public final String ᛴᛱᛲᛵ;

    ᛵᛲᲇᲁ(String str) {
        this.ᛴᛱᛲᛵ = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ᛴᛱᛲᛵ;
    }
}
