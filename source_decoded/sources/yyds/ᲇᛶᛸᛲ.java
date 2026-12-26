package yyds;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛶᛸᛲ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲇᛶᛸᛲ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 1:
                return ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(((ᛷᲈᲀᛳ) obj).ᲈᛵᲇᛶ, ((ᛷᲈᲀᛳ) obj2).ᲈᛵᲇᛶ);
            case 2:
                ᲁᛴᛲᲇ r4 = (ᲁᛴᛲᲇ) obj;
                ᲁᛴᛲᲇ r5 = (ᲁᛴᛲᲇ) obj2;
                return (r4.ᛲᛲᛸᲈ - r4.ᛴᛱᛲᛵ) - (r5.ᛲᛲᛸᲈ - r5.ᛴᛱᛲᛵ);
            default:
                ᲀᛷᲈᲁ r6 = (ᲀᛷᲈᲁ) obj;
                ᲀᛷᲈᲁ r7 = (ᲀᛷᲈᲁ) obj2;
                float f = r6.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛵᛸᛵᛴ;
                float f2 = r7.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛵᛸᛵᛴ;
                return f == f2 ? ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(r6.ᲁᛵᲀᛵ(), r7.ᲁᛵᲀᛵ()) : Float.compare(f, f2);
        }
    }
}
