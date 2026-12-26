package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᲀᛳᛴ {
    public final ᛶᛵᛴᲀ ᛶᛴᛵᲁ;
    public final float[] ᛸᛲᛵᲁ;
    public final ᛶᛵᛴᲀ ᲇᛲᛲᛳ;
    public final ᛶᛵᛴᲀ ᲈᛵᲇᛶ;

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Illegal instructions before constructor call */
    public ᲈᲀᛳᛴ(ᛶᛵᛴᲀ r10, ᛶᛵᛴᲀ r11, int i) {
        ᛴᲀᲁᛸ r12;
        float[] fArr;
        ᛶᛵᛴᲀ r0 = ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r10.ᲈᛵᲇᛶ, 12884901888L) ? ᲀᛷᛷᛱ.ᛴᛱᛲᛵ(r10) : r10;
        ᛶᛵᛴᲀ r1 = ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r11.ᲈᛵᲇᛶ, 12884901888L) ? ᲀᛷᛷᛱ.ᛴᛱᛲᛵ(r11) : r11;
        float[] fArr2 = ᲈᲀᛳᛷ.ᛷᲈᛸᲀ;
        float[] fArr3 = null;
        if (i == 3) {
            boolean z = ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r10.ᲈᛵᲇᛶ, 12884901888L);
            boolean z2 = ᛳᛲᛵᲁ.ᛲᛲᛸᲈ(r11.ᲈᛵᲇᛶ, 12884901888L);
            if (z) {
                if (!z2) {
                    r12 = ((ᲁᛴᲇᲈ) r10).ᛸᛲᛵᲁ;
                    if (z) {
                        fArr = r12.ᛶᛴᛵᲁ();
                    } else {
                        fArr = fArr2;
                    }
                    fArr2 = z2 ? r12.ᛶᛴᛵᲁ() : fArr2;
                    fArr3 = new float[]{fArr[0] / fArr2[0], fArr[1] / fArr2[1], fArr[2] / fArr2[2]};
                }
            } else if (z2) {
                r10 = r11;
                r12 = ((ᲁᛴᲇᲈ) r10).ᛸᛲᛵᲁ;
                if (z) {
                    fArr = r12.ᛶᛴᛵᲁ();
                } else {
                    fArr = fArr2;
                }
                if (z2) {
                }
                fArr3 = new float[]{fArr[0] / fArr2[0], fArr[1] / fArr2[1], fArr[2] / fArr2[2]};
            }
        }
        this(r11, r0, r1, fArr3);
    }

    public long ᛶᛴᛵᲁ(long j) {
        float f = ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j);
        float f2 = ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j);
        float f3 = ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j);
        float f4 = ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j);
        ᛶᛵᛴᲀ r10 = this.ᲈᛵᲇᛶ;
        long j2 = r10.ᛸᛲᛵᲁ(f, f2, f3);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float f5 = r10.ᲇᛸᛵᛶ(f, f2, f3);
        float[] fArr = this.ᛸᛲᛵᲁ;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            f5 *= fArr[2];
        }
        float f6 = fIntBitsToFloat;
        float f7 = fIntBitsToFloat2;
        return this.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(f6, f7, f5, f4, this.ᛶᛴᛵᲁ);
    }

    public ᲈᲀᛳᛴ(ᛶᛵᛴᲀ r1, ᛶᛵᛴᲀ r2, ᛶᛵᛴᲀ r3, float[] fArr) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = fArr;
    }
}
