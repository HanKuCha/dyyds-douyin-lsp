package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲇᲈ {
    public final ᛷᲀᛲᛶ ᛴᛱᛲᛵ;
    public final ArrayList ᛶᛴᛵᲁ;
    public final ArrayList ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public final ᛱᛲᛱᲀ ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛲᲁᲇᲈ(int i, ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = i;
        if (i < 0) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Invalid start index");
        }
        this.ᛸᛲᛵᲁ = new ArrayList();
        ᛱᛲᛱᲀ r7 = new ᛱᛲᛱᲀ();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ᛴᲀᲈᛲ r3 = (ᛴᲀᲈᛲ) this.ᛶᛴᛵᲁ.get(i3);
            int i4 = r3.ᲇᛲᛲᛳ;
            int i5 = r3.ᛸᛲᛵᲁ;
            r7.ᛲᛲᛸᲈ(i4, new ᲁᲁᛸᛴ(i3, i2, i5));
            i2 += i5;
        }
        this.ᲇᛸᛵᛶ = r7;
        this.ᛴᛱᛲᛵ = new ᛷᲀᛲᛶ(new ᛴᛲᛴᛳ(this, (byte) 0));
    }

    public final boolean ᛶᛴᛵᲁ(int i, int i2) {
        ᲁᲁᛸᛴ r13;
        int i3;
        int i4;
        ᛱᛲᛱᲀ r0 = this.ᲇᛸᛵᛶ;
        ᲁᲁᛸᛴ r2 = (ᲁᲁᛸᛴ) r0.ᲈᛵᲇᛶ(i);
        if (r2 == null) {
            return false;
        }
        int i5 = r2.ᲈᛵᲇᛶ;
        int i6 = i2 - r2.ᲇᛲᛲᛳ;
        r2.ᲇᛲᛲᛳ = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = r0.ᲇᛲᛲᛳ;
        long[] jArr = r0.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (r13 = (ᲁᲁᛸᛴ) objArr[(i7 << 3) + i9]).ᲈᛵᲇᛶ) >= i5 && r13 != r2 && (i4 = i3 + i6) >= 0) {
                        r13.ᲈᛵᲇᛶ = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
