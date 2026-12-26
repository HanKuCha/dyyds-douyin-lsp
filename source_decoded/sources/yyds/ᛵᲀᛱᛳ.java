package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᛱᛳ extends ᲈᲈᛵᛴ {
    public static final ᛵᲀᛱᛳ ᲇᛲᛲᛳ = new ᛵᲀᛱᛳ(1, 0, 2);

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r18, ᛸᛴᛶᲀ r19, ᛱᛵᲇᛱ r20, ᲈᲁᛴᛳ r21, ᛱᛷᛵᛱ r22) {
        int[] iArr;
        ᛷᛳᲁᛵ r11;
        int i;
        int i2 = r18.ᲇᛲᛲᛳ(0);
        if (r20.ᲁᛱᲇᛳ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot move a group while inserting");
        }
        if (i2 < 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Parameter offset is out of bounds");
        }
        if (i2 != 0) {
            int i3 = r20.ᲈᛶᛱᛳ;
            int i4 = r20.ᛸᛴᲈᛳ;
            int i5 = r20.ᛵᲇᛴᲇ;
            int i6 = i3;
            while (true) {
                iArr = r20.ᲈᛵᲇᛶ;
                if (i2 <= 0) {
                    break;
                }
                i6 += iArr[(r20.ᛵᛷᛶ(i6) * 5) + 3];
                if (i6 > i5) {
                    ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Parameter offset is out of bounds");
                }
                i2--;
            }
            int i7 = iArr[(r20.ᛵᛷᛶ(i6) * 5) + 3];
            int i8 = r20.ᛴᛱᛲᛵ(r20.ᲈᛵᲇᛶ, r20.ᛵᛷᛶ(r20.ᲈᛶᛱᛳ));
            int i9 = r20.ᛴᛱᛲᛵ(r20.ᲈᛵᲇᛶ, r20.ᛵᛷᛶ(i6));
            int i10 = i6 + i7;
            int i11 = r20.ᛴᛱᛲᛵ(r20.ᲈᛵᲇᛶ, r20.ᛵᛷᛶ(i10));
            int i12 = i11 - i9;
            r20.ᲈᛴᛱᲇ(i12, Math.max(r20.ᲈᛶᛱᛳ - 1, 0));
            r20.ᛸᛴᲈᛳ(i7);
            int[] iArr2 = r20.ᲈᛵᲇᛶ;
            int i13 = r20.ᛵᛷᛶ(i10) * 5;
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(r20.ᛵᛷᛶ(i3) * 5, i13, (i7 * 5) + i13, iArr2, iArr2);
            if (i12 > 0) {
                Object[] objArr = r20.ᲇᛲᛲᛳ;
                int i14 = r20.ᛲᛲᛸᲈ(i9 + i12);
                System.arraycopy(objArr, i14, objArr, i8, r20.ᛲᛲᛸᲈ(i11 + i12) - i14);
            }
            int i15 = i9 + i12;
            int i16 = i15 - i8;
            int i17 = r20.ᛷᲈᛸᲀ;
            int i18 = r20.ᲁᲈᛳᛸ;
            int length = r20.ᲇᛲᛲᛳ.length;
            int i19 = r20.ᛶᛲᲁᲀ;
            int i20 = i3 + i7;
            int i21 = i3;
            while (i21 < i20) {
                int i22 = r20.ᛵᛷᛶ(i21);
                int i23 = i16;
                int[] iArr3 = iArr2;
                iArr3[(i22 * 5) + 4] = ᛱᛵᲇᛱ.ᲁᲈᲁᛶ(ᛱᛵᲇᛱ.ᲁᲈᲁᛶ(r20.ᛴᛱᛲᛵ(iArr2, i22) - i23, i19 < i22 ? 0 : i17, i18, length), r20.ᛷᲈᛸᲀ, r20.ᲁᲈᛳᛸ, r20.ᲇᛲᛲᛳ.length);
                i21++;
                i16 = i23;
                iArr2 = iArr3;
                i17 = i17;
            }
            int i24 = i10 + i7;
            int i25 = r20.ᛲᛴᲁᛷ();
            int i26 = ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(r20.ᛸᛲᛵᲁ, i10, i25);
            ArrayList arrayList = new ArrayList();
            if (i26 >= 0) {
                while (i26 < r20.ᛸᛲᛵᲁ.size() && (i = r20.ᲇᛲᛲᛳ((r11 = (ᛷᛳᲁᛵ) r20.ᛸᛲᛵᲁ.get(i26)))) >= i10 && i < i24) {
                    arrayList.add(r11);
                }
            }
            int i27 = i3 - i10;
            int size = arrayList.size();
            for (int i28 = 0; i28 < size; i28++) {
                ᛷᛳᲁᛵ r12 = (ᛷᛳᲁᛵ) arrayList.get(i28);
                int i29 = r20.ᲇᛲᛲᛳ(r12) + i27;
                if (i29 >= r20.ᛲᛲᛸᲈ) {
                    r12.ᛶᛴᛵᲁ = -(i25 - i29);
                } else {
                    r12.ᛶᛴᛵᲁ = i29;
                }
                r20.ᛸᛲᛵᲁ.add(ᛵᲈᛲᲈ.ᲈᛵᲇᛶ(r20.ᛸᛲᛵᲁ, i29, i25), r12);
            }
            if (r20.ᛵᛸᛵᛴ(i10, i7)) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Unexpectedly removed anchors");
            }
            r20.ᲁᲈᛳᛸ(i4, r20.ᛵᲇᛴᲇ, i3);
            if (i12 > 0) {
                r20.ᲁᛱᲀᲈ(i15, i12, i10 - 1);
            }
        }
    }
}
