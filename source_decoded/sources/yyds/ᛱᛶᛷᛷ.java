package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛷᛷ implements ᛲᲇᛶᛲ {
    public static final ᛱᛶᛷᛷ ᲈᛵᲇᛶ = new ᛱᛶᛷᛷ(0);
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛱᛶᛷᛷ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(obj), new ᲇᛵᲈᛳ(obj, (byte) 1));
            case 1:
                File file = (File) obj;
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(file), new ᲇᛵᲈᛳ(file, (byte) 0));
            default:
                return null;
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }
}
