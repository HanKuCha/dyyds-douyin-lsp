package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᲈᛶ extends ᛱᲁᛴᲁ {
    public final ᛱᛲᛱᲀ ᲈᛵᲇᛶ;

    public ᛷᛶᲈᛶ() {
        ᛱᛲᛱᲀ r0 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = new ᛱᛲᛱᲀ();
    }

    @Override // yyds.ᛱᲁᛴᲁ
    public final void ᲈᛵᲇᛶ() {
        ᛱᛲᛱᲀ r15 = this.ᲈᛵᲇᛶ;
        int[] iArr = r15.ᲈᛵᲇᛶ;
        Object[] objArr = r15.ᲇᛲᛲᛳ;
        long[] jArr = r15.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        ᛸᛱᛴᛸ r10 = (ᛸᛱᛴᛸ) objArr[i4];
                        Object[] objArr2 = r10.ᛶᛴᛵᲁ;
                        int i6 = r10.ᲈᛵᲇᛶ;
                        for (int i7 = 0; i7 < i6; i7++) {
                            ᛴᛵᲇᛸ r13 = (ᛴᛵᲇᛸ) objArr2[i7];
                            ᛴᛴᲀᛳ r14 = r13.ᛸᛲᛵᲁ;
                            if (r14 != null) {
                                r14.cancel();
                            }
                            r13.ᛸᛲᛵᲁ = null;
                            ᲇᛶᛳᲇ r16 = (ᲇᛶᛳᲇ) r13.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
                            r16.ᛲᛲᛸᲈ = true;
                            r16.ᛴᛱᛲᛵ = false;
                            r16.ᛶᛴᛵᲁ();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
