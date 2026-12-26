package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲁᛸᛲ {
    public static final ᛲᲈᛵᲇ ᛶᛴᛵᲁ;
    public static final ᛲᲈᛵᲇ ᲈᛵᲇᛶ;

    static {
        int i = 3;
        ᛲᛲᛷ r3 = null;
        ᛶᛴᛵᲁ = new ᛲᲈᛵᲇ(i, r3, (byte) 0);
        ᲈᛵᲇᛶ = new ᛲᲈᛵᲇ(i, r3, (byte) 1);
    }

    public static final long ᛶᛴᛵᲁ(long j) {
        return ᛷᛴᛱᲀ.ᛴᛱᛲᛵ(Float.isNaN(ᛸᲁᛴᛵ.ᲁᛵᲀᛵ(j)) ? 0.0f : ᛸᲁᛴᛵ.ᲁᛵᲀᛵ(j), Float.isNaN(ᛸᲁᛴᛵ.ᲈᛶᛱᛳ(j)) ? 0.0f : ᛸᲁᛴᛵ.ᲈᛶᛱᛳ(j));
    }
}
