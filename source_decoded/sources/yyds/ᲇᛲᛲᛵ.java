package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛲᛵ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᲇᛲᛲᛵ ᲈᛵᲇᛶ = new ᲇᛲᛲᛵ(0);
    public static final ᲇᛲᛲᛵ ᲇᛲᛲᛳ = new ᲇᛲᛲᛵ(1);
    public static final ᲇᛲᛲᛵ ᛸᛲᛵᲁ = new ᲇᛲᛲᛵ(2);
    public static final ᲇᛲᛲᛵ ᲇᛸᛵᛶ = new ᲇᛲᛲᛵ(3);

    public /* synthetic */ ᲇᛲᛲᛵ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    public final boolean ᛶᛴᛵᲁ(int i) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return i == 2;
            case 1:
                return false;
            case 2:
                return (i == 3 || i == 5) ? false : true;
            default:
                return i == 2;
        }
    }
}
