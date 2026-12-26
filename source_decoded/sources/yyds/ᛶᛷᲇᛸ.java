package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᲇᛸ extends ᛶᛸᛵᛶ {
    public static volatile ᛶᛷᲇᛸ ᛲᛲᛸᲈ;
    public static final ᛴᛱᛴᲇ ᲁᲈᲁᛶ = new ᛴᛱᛴᲇ((byte) 0);
    public final ᲀᲇᛸᛱ ᛴᛱᛲᛵ = new ᲀᲇᛸᛱ();

    public static ᛶᛷᲇᛸ ᲇᛱᲈᛵ() {
        if (ᛲᛲᛸᲈ != null) {
            return ᛲᛲᛸᲈ;
        }
        synchronized (ᛶᛷᲇᛸ.class) {
            if (ᛲᛲᛸᲈ == null) {
                ᛲᛲᛸᲈ = new ᛶᛷᲇᛸ();
            }
        }
        return ᛲᛲᛸᲈ;
    }
}
