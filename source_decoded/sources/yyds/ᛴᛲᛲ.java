package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛲ extends ᲈᛳᛲᛸ {
    public static final ᲈᛲᛶᛱ ᛲᛲᛸᲈ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᛴᛲᛲ.class);
    public final ᛲᛸᛱᲇ ᛴᛱᛲᛵ;

    public ᛴᛲᛲ(ᛲᛸᛱᲇ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r8, Object obj, ᛱᛵᛵᛵ r10) {
        int i;
        int iIntValue;
        int iMin;
        ᛷᛷᛴᲈ r9 = r10.ᛶᛴᛵᲁ;
        ᛲᛸᛱᲇ r0 = this.ᛴᛱᛲᛵ;
        Integer num = (Integer) r0.ᛸᛲᛵᲁ;
        Integer num2 = (Integer) r0.ᲇᛲᛲᛳ;
        if (ᲀᛵᛵᲁ(str, obj, r10)) {
            int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᲈᛵᲇᛶ);
            ᲈᛲᛶᛱ r4 = ᛲᛲᛸᲈ;
            if (i2 == 0) {
                int i3 = r9.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj);
                int iIntValue2 = num2.intValue();
                if (iIntValue2 < 0) {
                    iIntValue2 += i3;
                }
                int iMax = Math.max(0, iIntValue2);
                r4.ᲈᛵᲇᛶ("Slice from index on array with length: {}. From index: {} to: {}. Input: {}", Integer.valueOf(i3), Integer.valueOf(iMax), Integer.valueOf(i3 - 1), toString());
                if (i3 == 0 || iMax >= i3) {
                    return;
                }
                while (iMax < i3) {
                    ᲇᛲᛲᛳ(iMax, str, obj, r10);
                    iMax++;
                }
                return;
            }
            if (i2 != 1) {
                if (i2 != 2 || (iIntValue = num2.intValue()) >= (iMin = Math.min((i = r9.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj)), num.intValue())) || i == 0) {
                    return;
                }
                r4.ᲈᛵᲇᛶ("Slice between indexes on array with length: {}. From index: {} to: {}. Input: {}", Integer.valueOf(i), num2, Integer.valueOf(iMin), toString());
                for (iIntValue = num2.intValue(); iIntValue < iMin; iIntValue++) {
                    ᲇᛲᛲᛳ(iIntValue, str, obj, r10);
                }
                return;
            }
            int i4 = r9.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj);
            if (i4 != 0) {
                int iIntValue3 = num.intValue();
                if (iIntValue3 < 0) {
                    iIntValue3 += i4;
                }
                int iMin2 = Math.min(i4, iIntValue3);
                r4.ᲈᛵᲇᛶ("Slice to index on array with length: {}. From index: 0 to: {}. Input: {}", Integer.valueOf(i4), Integer.valueOf(iMin2), toString());
                for (int i5 = 0; i5 < iMin2; i5++) {
                    ᲇᛲᛲᛳ(i5, str, obj, r10);
                }
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.toString();
    }
}
