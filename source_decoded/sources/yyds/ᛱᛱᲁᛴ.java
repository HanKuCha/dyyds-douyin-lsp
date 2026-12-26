package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᲁᛴ extends ᲈᲀᛳᛴ {
    public final float[] ᛲᛲᛸᲈ;
    public final ᲁᛴᲇᲈ ᛴᛱᛲᛵ;
    public final ᲁᛴᲇᲈ ᲇᛸᛵᛶ;

    public ᛱᛱᲁᛴ(ᲁᛴᲇᲈ r9, ᲁᛴᲇᲈ r10) {
        float[] fArr;
        super(r10, r9, r10, null);
        this.ᲇᛸᛵᛶ = r9;
        this.ᛴᛱᛲᛵ = r10;
        float[] fArr2 = (float[]) ᛶᲀᛸᛱ.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ;
        ᛴᲀᲁᛸ r1 = r9.ᛸᛲᛵᲁ;
        float[] fArr3 = r9.ᛸᛳᛱᛷ;
        ᛴᲀᲁᛸ r2 = r10.ᛸᛲᛵᲁ;
        float[] fArr4 = r10.ᲀᛵᛵᲁ;
        if (ᲀᛷᛷᛱ.ᛶᛲᲁᲀ(r1, r2)) {
            fArr = ᲀᛷᛷᛱ.ᲁᛵᛵᛶ(fArr4, fArr3);
        } else {
            float[] fArr5 = r1.ᛶᛴᛵᲁ();
            float[] fArr6 = r2.ᛶᛴᛵᲁ();
            ᛴᲀᲁᛸ r6 = ᲈᲀᛳᛷ.ᲁᲈᲁᛶ;
            fArr = ᲀᛷᛷᛱ.ᲁᛵᛵᛶ(ᲀᛷᛷᛱ.ᛶᛲᲁᲀ(r2, r6) ? fArr4 : ᲀᛷᛷᛱ.ᛳᲈᲁᛲ(ᲀᛷᛷᛱ.ᲁᛵᛵᛶ(ᲀᛷᛷᛱ.ᲁᲈᛳᛸ(fArr2, fArr6, new float[]{0.964212f, 1.0f, 0.825188f}), r10.ᛸᛳᛱᛷ)), ᲀᛷᛷᛱ.ᛶᛲᲁᲀ(r1, r6) ? fArr3 : ᲀᛷᛷᛱ.ᲁᛵᛵᛶ(ᲀᛷᛷᛱ.ᲁᲈᛳᛸ(fArr2, fArr5, new float[]{0.964212f, 1.0f, 0.825188f}), fArr3));
        }
        this.ᛲᛲᛸᲈ = fArr;
    }

    @Override // yyds.ᲈᲀᛳᛴ
    public final long ᛶᛴᛵᲁ(long j) {
        float f = ᲀᛷᛳᲇ.ᛴᛱᛲᛵ(j);
        float f2 = ᲀᛷᛳᲇ.ᲇᛸᛵᛶ(j);
        float f3 = ᲀᛷᛳᲇ.ᛸᛲᛵᲁ(j);
        float f4 = ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j);
        ᲁᲁᛵᛸ r8 = this.ᲇᛸᛵᛶ.ᲁᛱᲇᛳ;
        float f5 = (float) r8.ᛶᛴᛵᲁ(f);
        float f6 = (float) r8.ᛶᛴᛵᲁ(f2);
        float f7 = (float) r8.ᛶᛴᛵᲁ(f3);
        float[] fArr = this.ᛲᛲᛸᲈ;
        float f8 = (fArr[6] * f7) + (fArr[3] * f6) + (fArr[0] * f5);
        float f9 = (fArr[7] * f7) + (fArr[4] * f6) + (fArr[1] * f5);
        float f10 = (fArr[8] * f7) + (fArr[5] * f6) + (fArr[2] * f5);
        ᲁᛴᲇᲈ r6 = this.ᛴᛱᛲᛵ;
        ᲁᲁᛵᛸ r9 = r6.ᲁᲈᛳᛸ;
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ((float) r9.ᛶᛴᛵᲁ(f8), (float) r9.ᛶᛴᛵᲁ(f9), (float) r9.ᛶᛴᛵᲁ(f10), f4, r6);
    }
}
