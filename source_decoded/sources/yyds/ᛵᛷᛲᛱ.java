package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛲᛱ extends ᲁᛱᛵᲁ implements ᛷᛵᲇᲈ, ᲇᛳᛵᛲ, ᲇᛲᛳᛷ {
    public ᛱᲈᛳᛲ ᛳᲈᲁᛲ;
    public ᛴᲈᲇᛴ ᛵᲇᛴᲇ;
    public ᛱᲈᛳᛲ ᛶᛱᛳᛸ;
    public long ᛸᛴᲈᛳ;
    public ᛴᲈᲇᛴ ᲇᲈᛷᲈ;
    public ᲀᲈᲈᲁ ᲈᛴᛱᲇ;
    public long ᲈᛶᛱᛳ;

    @Override // yyds.ᲇᛲᛳᛷ
    public final boolean ᛴᛱᛲᛵ() {
        return false;
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r1) {
        ᛸᛷᲀᲈ.ᲈᛵᲇᛶ(r1, this.ᛵᲇᛴᲇ);
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r27) {
        ᛱᲈᛳᛲ r4;
        ᛸᛸᛲᛳ r6;
        ᛸᛸᛲᛳ r1 = r27;
        ᲀᛷᛶᛲ r2 = r1.ᛴᛱᛲᛵ;
        if (this.ᛵᲇᛴᲇ != ᲁᛲᲇᛳ.ᛲᛲᛸᲈ) {
            ᛷᲈᛵᛶ r3 = ᛷᲈᛵᛶ.ᲁᲈᛳᛸ;
            if (r2.ᛸᛲᛵᲁ() == this.ᛸᛴᲈᛳ && r2.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ == this.ᲈᛴᛱᲇ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᲈᛷᲈ, this.ᛵᲇᛴᲇ)) {
                r4 = this.ᛶᛱᛳᛸ;
            } else {
                ᛲᲈᛴᛵ.ᛶᛲᲁᲀ(this, new ᲀᛶᛱᲀ((Object) this, (Object) r1, (byte) 0));
                r4 = this.ᛳᲈᲁᛲ;
                this.ᛳᲈᲁᛲ = null;
            }
            this.ᛶᛱᛳᛸ = r4;
            this.ᛸᛴᲈᛳ = r2.ᛸᛲᛵᲁ();
            this.ᲈᛴᛱᲇ = r2.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ;
            this.ᲇᲈᛷᲈ = this.ᛵᲇᛴᲇ;
            if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, ᲀᛷᛳᲇ.ᲁᲈᲁᛶ)) {
                long j = this.ᲈᛶᛱᛳ;
                if (r4 instanceof ᛱᛷᲀᛴ) {
                    ᲀᛸᛱᲇ r0 = ((ᛱᛷᲀᛴ) r4).ᛶᛲᲁᲀ;
                    float f = r0.ᛶᛴᛵᲁ;
                    float f2 = r0.ᲈᛵᲇᛶ;
                    r27.ᛲᛴᲁᛷ(j, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), ᛴᛵᲈᛷ.ᛵᲇᛴᲇ(r0), 1.0f, r3, 3);
                    r6 = r27;
                } else {
                    r6 = r1;
                    if (r4 instanceof ᛷᲀᛴᛳ) {
                        ᛷᲀᛴᛳ r5 = (ᛷᲀᛴᛳ) r4;
                        ᲀᛱᛳᛷ r7 = r5.ᲁᛱᲇᛳ;
                        if (r7 != null) {
                            r6.ᲁᲈᲁᛶ(r7, j);
                        } else {
                            ᛸᛷᛶᲈ r8 = r5.ᛶᛲᲁᲀ;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (r8.ᲁᲈᲁᛶ >> 32));
                            float f3 = r8.ᛶᛴᛵᲁ;
                            float f4 = r8.ᲈᛵᲇᛶ;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                            float f5 = r8.ᲈᛵᲇᛶ();
                            float f6 = r8.ᛶᛴᛵᲁ();
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                            int i = (int) (jFloatToRawIntBits >> 32);
                            int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                            r2.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)), ᲀᛷᛶᛲ.ᛶᛴᛵᲁ(r2, j, r3, 1.0f, 3));
                        }
                    } else {
                        if (!(r4 instanceof ᲈᛶᛵᛲ)) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return;
                        }
                        r6.ᲁᲈᲁᛶ(((ᲈᛶᛵᛲ) r4).ᛶᛲᲁᲀ, j);
                    }
                }
            }
            r6.ᛶᛴᛵᲁ();
        }
        if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, ᲀᛷᛳᲇ.ᲁᲈᲁᛶ)) {
            ᛲᲁᛷᛷ.ᛵᛷᛶ(r27, this.ᲈᛶᛱᛳ, 0L, 0L, 0.0f, null, 126);
            r1 = r27;
        }
        r6 = r1;
        r6.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲇᛳᛵᛲ
    public final void ᲇᲈᛷᲈ() {
        this.ᛸᛴᲈᛳ = 9205357640488583168L;
        this.ᲈᛴᛱᲇ = null;
        this.ᛶᛱᛳᛸ = null;
        this.ᲇᲈᛷᲈ = null;
        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(this);
    }
}
