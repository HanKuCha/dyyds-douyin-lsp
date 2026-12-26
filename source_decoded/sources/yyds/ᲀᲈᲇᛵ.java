package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲇᛵ extends ᛵᲈᛸᛶ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᲈᲇᛵ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᛵᲈᛸᛶ
    public final float ᛶᛴᛵᲁ(ᛴᛲᛱᛷ r9) {
        float fIntBitsToFloat;
        int i;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲀᲇᲁ r0 = r9.ᛶᛴᛵᲁ;
                if (r0 != null) {
                    return ((Number) r0.ᛴᛱᛲᛵ(this, Float.valueOf(Float.NaN))).floatValue();
                }
                ᛶᛷᛶᲁ r8 = (ᛶᛷᛶᲁ) this.ᛲᛲᛸᲈ;
                if (r8.ᛲᛴᲁᛷ) {
                    return Float.NaN;
                }
                ᛶᛷᛶᲁ r1 = r8;
                while (true) {
                    ᛲᲁᛴᲁ r2 = r1.ᛵᛷᛶ;
                    float f = (r2 == null || (i = ᲁᲇᲁᲈ.ᛷᲇᛲᛷ(r9, (ᛴᛲᛱᛷ[]) r2.ᲈᛵᲇᛶ)) < 0) ? Float.NaN : ((float[]) r2.ᲇᛲᛲᛳ)[i];
                    if (!Float.isNaN(f)) {
                        r1.ᲇᛳᛸᛱ(r8.ᛱᲀᛲᲀ(), r9);
                        ᲇᲁᛴᛷ r3 = r1.ᛶᛵᛵᛷ();
                        ᲇᲁᛴᛷ r10 = r8.ᛶᛵᛵᛷ();
                        switch (r9.ᲈᛵᲇᛶ) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (r10.ᛵᛱᛲᛴ(r3, (((long) Float.floatToRawIntBits(((int) (r3.ᲀᲈᛳᲁ() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)) & 4294967295L));
                                break;
                            default:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (r10.ᛵᛱᛲᛴ(r3, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(((int) (r3.ᲀᲈᛳᲁ() & 4294967295L)) / 2.0f)) & 4294967295L)) >> 32));
                                break;
                        }
                        return fIntBitsToFloat;
                    }
                    ᛶᛷᛶᲁ r4 = r1.ᲈᛵᛷᛶ();
                    if (r4 == null) {
                        r1.ᲇᛳᛸᛱ(r8.ᛱᲀᛲᲀ(), r9);
                        return Float.NaN;
                    }
                    r1 = r4;
                }
                break;
            default:
                return super.ᛶᛴᛵᲁ(r9);
        }
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛷᛶᲁ) obj).ᲀᛵᛵᲁ();
            default:
                return ((ᲈᛲᛵᛷ) obj).getDensity().ᲀᛵᛵᲁ();
        }
    }

    @Override // yyds.ᛵᲈᛸᛶ
    public final ᲀᲈᲈᲁ ᲇᛲᛲᛳ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛷᛶᲁ) obj).getLayoutDirection();
            default:
                return ((ᲈᛲᛵᛷ) obj).getLayoutDirection();
        }
    }

    @Override // yyds.ᛵᲈᛸᛶ
    public final int ᲇᛸᛵᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛷᛶᲁ) obj).ᛶᛵ();
            default:
                return ((ᲈᛲᛵᛷ) obj).getRoot().ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛴᛱᛲᛵ;
        }
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛷᛶᲁ) obj).ᲈᛵᲇᛶ();
            default:
                return ((ᲈᛲᛵᛷ) obj).getDensity().ᲈᛵᲇᛶ();
        }
    }
}
