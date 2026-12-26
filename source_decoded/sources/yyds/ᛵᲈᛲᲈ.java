package yyds;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲈᛲᲈ {
    public static final void ᛴᛱᛲᛵ(int i, int i2, int[] iArr) {
        int i3 = (i * 5) + 1;
        iArr[i3] = (iArr[i3] & (-67108864)) | i2;
    }

    public static final ᛲᛶᲀ ᛶᛴᛵᲁ(ᛲᛶᲀ r1) {
        if (!(r1 instanceof ᛲᛶᲀ)) {
            r1 = null;
        }
        if (r1 != null) {
            return r1;
        }
        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Inconsistent composition");
        throw new ᲀᛸᛳᲀ();
    }

    public static final int ᛸᛲᛵᲁ(int[] iArr, int i) {
        int i2 = i * 5;
        return Integer.bitCount(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final int ᲇᛲᛲᛳ(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((ᛷᛳᲁᛵ) arrayList.get(i4)).ᛶᛴᛵᲁ;
            if (i5 < 0) {
                i5 += i2;
            }
            int i6 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(i5, i);
            if (i6 < 0) {
                i3 = i4 + 1;
            } else {
                if (i6 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final void ᲇᛸᛵᛶ() {
        throw new ConcurrentModificationException();
    }

    public static final int ᲈᛵᲇᛶ(ArrayList arrayList, int i, int i2) {
        int i3 = ᲇᛲᛲᛳ(arrayList, i, i2);
        return i3 >= 0 ? i3 : -(i3 + 1);
    }
}
