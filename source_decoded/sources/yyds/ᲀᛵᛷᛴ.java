package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛷᛴ implements ᛲᲇᛶᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲀᛵᛷᛴ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r5) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte[] bArr = (byte[]) obj;
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(bArr), new ᛱᲇᛳᛱ(bArr, (ᛳᛱᛲᲇ) obj2, (byte) 1));
            case 1:
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(obj), new ᛱᲇᛳᛱ(obj.toString(), (ᛱᲇᛵ) obj2));
            default:
                File file = (File) obj;
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(file), new ᲁᛸᛲᛸ(file, (ᛵᛳᛷᛷ) obj2, (byte) 0));
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }
}
