package yyds;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛲᛱ implements ᛸᛸᛵᲁ {
    public final ᛴᛴᛱᛵ ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public ᛸᛷᲀᲁ ᛴᛱᛲᛵ;
    public ᛱᲈᛳᛲ ᛵᲇᛴᲇ;
    public ᛶᲀᲇᲁ ᛸᛳᛱᛷ;
    public boolean ᛸᛴᲈᛳ;
    public ᛱᲀᲀ ᲀᛵᛵᲁ;
    public float[] ᲁᛱᲇᛳ;
    public int ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public final ᲈᛲᛵᛷ ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public long ᛷᲈᛸᲀ = 9223372034707292159L;
    public final float[] ᛶᛲᲁᲀ = ᛱᛵᲀᛸ.ᲁᛱᲇᛳ();
    public ᛵᲇᛳᲀ ᲇᲈᛱᛵ = new ᛷᛲᛴᲇ(1.0f, 1.0f);
    public ᲀᲈᲈᲁ ᛵᛷᛶ = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
    public final ᲀᛷᛶᛲ ᛸᛳᛶᲁ = new ᲀᛷᛶᛲ();
    public long ᲈᛶᛱᛳ = ᛲᛵᛳᛸ.ᲈᛵᲇᛶ;
    public boolean ᛶᛱᛳᛸ = true;
    public final ᲁᛷᛸᲇ ᛳᲈᲁᛲ = new ᲁᛷᛸᲇ(this, 12);

    public ᛱᲀᛲᛱ(ᛸᛷᲀᲁ r1, ᛴᛴᛱᛵ r2, ᲈᛲᛵᛷ r3, ᛶᲀᲇᲁ r4, ᛱᲀᲀ r5) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
    }

    public final void ᛲᛲᛸᲈ() {
        ᲈᛲᛵᛷ.ᲁᛱᲇᛳ();
        if (this.ᛲᛴᲁᛷ) {
            if (!ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, ᛲᛵᛳᛸ.ᲈᛵᲇᛶ) && !ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ, this.ᛷᲈᛸᲀ)) {
                this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.ᲈᛶᛱᛳ >> 32)) * ((int) (this.ᛷᲈᛸᲀ >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.ᲈᛶᛱᛳ & 4294967295L)) * ((int) (this.ᛷᲈᛸᲀ & 4294967295L)))) & 4294967295L));
            }
            ᛸᛷᲀᲁ r0 = this.ᛴᛱᛲᛵ;
            ᛵᲇᛳᲀ r1 = this.ᲇᲈᛱᛵ;
            ᲀᲈᲈᲁ r2 = this.ᛵᛷᛶ;
            long j = this.ᛷᲈᛸᲀ;
            if (!ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(r0.ᛵᲇᛴᲇ, j)) {
                r0.ᛵᲇᛴᲇ = j;
                r0.ᛲᛲᛸᲈ(r0.ᲈᛶᛱᛳ, j);
                if (r0.ᛸᛳᛱᛷ == 9205357640488583168L) {
                    r0.ᛲᛲᛸᲈ = true;
                    r0.ᛶᛴᛵᲁ();
                }
            }
            r0.ᲈᛵᲇᛶ = r1;
            r0.ᲇᛲᛲᛳ = r2;
            r0.ᛸᛲᛵᲁ = this.ᛳᲈᲁᛲ;
            r0.ᲇᛸᛵᛶ();
            ᛴᛱᛲᛵ(false);
        }
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        if (z != this.ᛲᛴᲁᛷ) {
            this.ᛲᛴᲁᛷ = z;
            ᲈᛲᛵᛷ r0 = this.ᲁᲈᲁᛶ;
            ᛸᛱᛴᛸ r1 = r0.ᛷᲀᛴᛱ;
            boolean z2 = r0.ᛶᛲᲈᲈ;
            if (!z) {
                if (z2) {
                    return;
                }
                r1.ᲀᛵᛵᲁ(this);
                ᛸᛱᛴᛸ r4 = r0.ᛵᛱᛲᛴ;
                if (r4 != null) {
                    r4.ᲀᛵᛵᲁ(this);
                    return;
                }
                return;
            }
            if (!z2) {
                r1.ᛶᛴᛵᲁ(this);
                return;
            }
            ᛸᛱᛴᛸ r5 = r0.ᛵᛱᛲᛴ;
            if (r5 == null) {
                r5 = new ᛸᛱᛴᛸ();
                r0.ᛵᛱᛲᛴ = r5;
            }
            r5.ᛶᛴᛵᲁ(this);
        }
    }

    public final float[] ᛶᛴᛵᲁ() {
        float[] fArr = this.ᲁᛱᲇᛳ;
        if (fArr == null) {
            fArr = ᛱᛵᲀᛸ.ᲁᛱᲇᛳ();
            this.ᲁᛱᲇᛳ = fArr;
        }
        if (this.ᲈᛴᛱᲇ) {
            this.ᲈᛴᛱᲇ = false;
            float[] fArr2 = ᲈᛵᲇᛶ();
            if (this.ᛶᛱᛳᛸ) {
                return fArr2;
            }
            if (!ᛴᛸᛳᛶ.ᛲᛴᲁᛷ(fArr2, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArr[0])) {
            return null;
        }
        return fArr;
    }

    public final void ᛸᛲᛵᲁ(long j) {
        boolean z = ᲈᛲᛵᛷ.ᲁᛱᲇᛳ();
        ᲈᛲᛵᛷ r1 = this.ᲁᲈᲁᛶ;
        if (z) {
            r1.ᛵᛸᛵᛴ(-4.0f);
        }
        ᛸᛷᲀᲁ r4 = this.ᛴᛱᛲᛵ;
        if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(r4.ᲈᛶᛱᛳ, j)) {
            r4.ᲈᛶᛱᛳ = j;
            r4.ᛲᛲᛸᲈ(j, r4.ᛵᲇᛴᲇ);
        }
        ViewParent parent = r1.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(r1, r1);
        }
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᛲᛴᲁᛷ || this.ᲁᲈᛳᛸ) {
            return;
        }
        this.ᲁᲈᲁᛶ.invalidate();
        ᛴᛱᛲᛵ(true);
    }

    public final void ᲇᛸᛵᛶ(long j) {
        if (ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(j, this.ᛷᲈᛸᲀ)) {
            return;
        }
        if (ᲈᛲᛵᛷ.ᲁᛱᲇᛳ()) {
            this.ᲁᲈᲁᛶ.ᛵᛸᛵᛴ(-4.0f);
        }
        this.ᛷᲈᛸᲀ = j;
        ᲇᛲᛲᛳ();
    }

    public final float[] ᲈᛵᲇᛶ() {
        boolean z = this.ᛸᛴᲈᛳ;
        float[] fArr = this.ᛶᛲᲁᲀ;
        if (z) {
            ᛸᛷᲀᲁ r1 = this.ᛴᛱᛲᛵ;
            long j = r1.ᛸᛴᲈᛳ;
            if ((9223372034707292159L & j) == 9205357640488583168L) {
                j = ᲀᛵᛴᛶ.ᛸᛳᛶᲁ(ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(this.ᛷᲈᛸᲀ));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            ᛲᛱᛶᛶ r2 = r1.ᛶᛴᛵᲁ;
            float f = r2.ᲁᲈᛳᛸ;
            float f2 = r2.ᲀᛵᛵᲁ;
            float f3 = r2.ᛷᲈᛸᲀ;
            float fSin = (float) Math.sin(0.0d);
            float fCos = (float) Math.cos(0.0d);
            float f4 = -fSin;
            float f5 = (f * fCos) - (0.0f * fSin);
            float f6 = (0.0f * fCos) + (f * fSin);
            float fSin2 = (float) Math.sin(0.0d);
            float fCos2 = (float) Math.cos(0.0d);
            float f7 = -fSin2;
            float f8 = fSin * fSin2;
            float f9 = fSin * fCos2;
            float f10 = fCos * fSin2;
            float f11 = fCos * fCos2;
            float f12 = (f6 * fSin2) + (0.0f * fCos2);
            float f13 = (f6 * fCos2) + ((-0.0f) * fSin2);
            float fSin3 = (float) Math.sin(0.0d);
            float fCos3 = (float) Math.cos(0.0d);
            float f14 = -fSin3;
            float f15 = (fCos3 * f8) + (f14 * fCos2);
            float f16 = (f8 * fSin3) + (fCos2 * fCos3);
            float f17 = fSin3 * fCos;
            float f18 = f16 * f2;
            float f19 = f17 * f2;
            float f20 = ((fSin3 * f9) + (fCos3 * f7)) * f2;
            float f21 = f15 * f3;
            float f22 = fCos * fCos3 * f3;
            float f23 = ((fCos3 * f9) + (f14 * f7)) * f3;
            float f24 = f10 * 1.0f;
            float f25 = f4 * 1.0f;
            float f26 = f11 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f18;
                fArr[1] = f19;
                fArr[2] = f20;
                fArr[3] = 0.0f;
                fArr[4] = f21;
                fArr[5] = f22;
                fArr[6] = f23;
                fArr[7] = 0.0f;
                fArr[8] = f24;
                fArr[9] = f25;
                fArr[10] = f26;
                fArr[11] = 0.0f;
                float f27 = -fIntBitsToFloat;
                fArr[12] = ((f18 * f27) - (f21 * fIntBitsToFloat2)) + f12 + fIntBitsToFloat;
                fArr[13] = ((f19 * f27) - (f22 * fIntBitsToFloat2)) + f5 + fIntBitsToFloat2;
                fArr[14] = ((f27 * f20) - (fIntBitsToFloat2 * f23)) + f13;
                fArr[15] = 1.0f;
            }
            this.ᛸᛴᲈᛳ = false;
            this.ᛶᛱᛳᛸ = ᛲᛸᛸᛲ.ᲁᛱᲇᛳ(fArr);
        }
        return fArr;
    }
}
