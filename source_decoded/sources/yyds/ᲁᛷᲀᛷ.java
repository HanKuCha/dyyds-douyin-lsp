package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᲀᛷ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ {
    public float ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public float ᛸᛴᲈᛳ;
    public float ᲈᛴᛱᲇ;
    public float ᲈᛶᛱᛳ;

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r7, ᛲᲈᲀᲇ r8, long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        int i8 = 0;
        if (Float.isNaN(this.ᛸᛴᲈᛳ)) {
            i = Integer.MAX_VALUE;
        } else {
            i = r7.ᛲᲀᛳᛶ(this.ᛸᛴᲈᛳ);
            if (i < 0) {
                i = 0;
            }
        }
        if (Float.isNaN(this.ᲈᛴᛱᲇ)) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = r7.ᛲᲀᛳᛶ(this.ᲈᛴᛱᲇ);
            if (i2 < 0) {
                i2 = 0;
            }
        }
        if (Float.isNaN(this.ᲈᛶᛱᛳ)) {
            i3 = 0;
        } else {
            i3 = r7.ᛲᲀᛳᛶ(this.ᲈᛶᛱᛳ);
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 > i) {
                i3 = i;
            }
            if (i3 == Integer.MAX_VALUE) {
                i3 = 0;
            }
        }
        if (!Float.isNaN(this.ᛵᲇᛴᲇ)) {
            int i9 = r7.ᛲᲀᛳᛶ(this.ᛵᲇᛴᲇ);
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i2) {
                i9 = i2;
            }
            if (i9 != Integer.MAX_VALUE) {
                i8 = i9;
            }
        }
        long j3 = ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i3, i, i8, i2);
        if (this.ᛶᛱᛳᛸ) {
            int i10 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
            int i11 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
            int i12 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
            int i13 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
            int i14 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j3);
            if (i14 < i10) {
                i14 = i10;
            }
            if (i14 > i11) {
                i14 = i11;
            }
            int i15 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j3);
            if (i15 >= i10) {
                i10 = i15;
            }
            if (i10 <= i11) {
                i11 = i10;
            }
            int i16 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j3);
            if (i16 < i12) {
                i16 = i12;
            }
            if (i16 > i13) {
                i16 = i13;
            }
            int i17 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j3);
            if (i17 >= i12) {
                i12 = i17;
            }
            if (i12 <= i13) {
                i13 = i12;
            }
            j2 = ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i14, i11, i16, i13);
        } else {
            if (Float.isNaN(this.ᲈᛶᛱᛳ)) {
                i4 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
                int i18 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j3);
                if (i4 > i18) {
                    i4 = i18;
                }
            } else {
                i4 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j3);
            }
            if (Float.isNaN(this.ᛸᛴᲈᛳ)) {
                i5 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
                int i19 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j3);
                if (i5 < i19) {
                    i5 = i19;
                }
            } else {
                i5 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j3);
            }
            if (Float.isNaN(this.ᛵᲇᛴᲇ)) {
                i6 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
                int i20 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j3);
                if (i6 > i20) {
                    i6 = i20;
                }
            } else {
                i6 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j3);
            }
            if (Float.isNaN(this.ᲈᛴᛱᲇ)) {
                i7 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                int i21 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j3);
                if (i7 < i21) {
                    i7 = i21;
                }
            } else {
                i7 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j3);
            }
            j2 = ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(i4, i5, i6, i7);
        }
        ᛳᛱ r6 = r8.ᲇᛸᛵᛶ(j2);
        return r7.ᲀᛱᛶ(r6.ᛴᛱᛲᛵ, r6.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛱᛷ(r6, (byte) 1));
    }
}
