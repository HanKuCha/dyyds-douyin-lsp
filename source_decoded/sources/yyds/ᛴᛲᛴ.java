package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛴ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public final int ᛶᛴᛵᲁ(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    public final String ᲇᛲᛲᛳ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }

    public final int ᲈᛵᲇᛶ() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return 1;
            default:
                return 4;
        }
    }
}
