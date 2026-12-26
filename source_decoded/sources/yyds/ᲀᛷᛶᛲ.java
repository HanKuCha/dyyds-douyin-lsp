package yyds;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛶᛲ implements ᛲᲁᛷᛷ {
    public final ᛸᲀᲈᛷ ᛲᛲᛸᲈ;
    public final ᛳᛳᛴ ᛴᛱᛲᛵ;
    public ᛲᛸᛱᲇ ᛸᛳᛱᛷ;
    public ᛲᛸᛱᲇ ᲁᲈᲁᛶ;

    public ᲀᛷᛶᛲ() {
        ᛷᛲᛴᲇ r1 = ᛲᲈᛴᛵ.ᲇᛲᛲᛳ;
        ᛳᛳᛴ r0 = new ᛳᛳᛴ();
        r0.ᛶᛴᛵᲁ = r1;
        r0.ᲈᛵᲇᛶ = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        r0.ᲇᛲᛲᛳ = ᛷᛱᛱᲇ.ᛶᛴᛵᲁ;
        r0.ᛸᛲᛵᲁ = 0L;
        this.ᛴᛱᛲᛵ = r0;
        this.ᛲᛲᛸᲈ = new ᛸᲀᲈᛷ(this);
    }

    public static ᛲᛸᛱᲇ ᛶᛴᛵᲁ(ᲀᛷᛶᛲ r2, long j, ᛸᲁᛴᛵ r5, float f, int i) {
        ᛲᛸᛱᲇ r3 = r2.ᲇᛸᛵᛶ(r5);
        Paint paint = (Paint) r3.ᲇᛲᛲᛳ;
        if (f != 1.0f) {
            j = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ(j, ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(j) * f);
        }
        long j2 = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(paint.getColor());
        int i2 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j2, j)) {
            paint.setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j));
        }
        if (((Shader) r3.ᛸᛲᛵᲁ) != null) {
            r3.ᛸᛲᛵᲁ = null;
            paint.setShader(null);
        }
        if (r3.ᲈᛵᲇᛶ != i) {
            r3.ᲇᛸᛵᛶ(i);
        }
        if (paint.isFilterBitmap()) {
            return r3;
        }
        paint.setFilterBitmap(true);
        return r3;
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛲᛴᲁᛷ(long j, long j2, long j3, float f, ᛸᲁᛴᛵ r18, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), ᛶᛴᛵᲁ(this, j, r18, f, i));
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛶᛲᲈᲈ(ᲀᛴᲁ r5, float f, long j) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(j, f, ᲇᛲᛲᛳ(r5, ᛷᲈᛵᛶ.ᲁᲈᛳᛸ, 1.0f, 3));
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛶᛷᛷᛶ(long j, float f, long j2, ᛸᲁᛴᛵ r13) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(j2, f, ᛶᛴᛵᲁ(this, j, r13, 1.0f, 3));
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final ᛸᲀᲈᛷ ᛸᛴᲈᛳ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᲁᲈᛳᛸ(ᛸᛲᛲᛲ r9, long j, long j2, float f, ᛸᲁᛴᛵ r15) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), ᲇᛲᛲᛳ(r9, r15, f, 3));
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᲁᲈᲁᛶ(ᲀᛱᛳᛷ r8, long j) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ(r8, ᛶᛴᛵᲁ(this, j, ᛷᲈᛵᛶ.ᲁᲈᛳᛸ, 1.0f, 3));
    }

    public final ᛲᛸᛱᲇ ᲇᛲᛲᛳ(ᛵᛶᲈᛱ r8, ᛸᲁᛴᛵ r9, float f, int i) {
        ᛲᛸᛱᲇ r10 = ᲇᛸᛵᛶ(r9);
        Paint paint = (Paint) r10.ᲇᛲᛲᛳ;
        if (r8 != null) {
            long j = ᛸᛲᛵᲁ();
            ᛸᛴᲀᲈ r7 = r8.ᛶᛴᛵᲁ;
            if (r7 == null || r8.ᲈᛵᲇᛶ != j) {
                if (ᛶᲁᛲᛵ.ᲈᛵᲇᛶ(j)) {
                    r8.ᛶᛴᛵᲁ = null;
                    r8.ᲈᛵᲇᛶ = 9205357640488583168L;
                    r7 = null;
                } else {
                    r7 = r8.ᛶᛴᛵᲁ;
                    if (r7 == null) {
                        r7 = new ᛸᛴᲀᲈ((byte) 14, false);
                        r8.ᛶᛴᛵᲁ = r7;
                    }
                    r7.ᛲᛲᛸᲈ = r8.ᛶᛴᛵᲁ(j);
                    r8.ᛶᛴᛵᲁ = r7;
                    r8.ᲈᛵᲇᛶ = j;
                }
            }
            long j2 = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(paint.getColor());
            long j3 = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ;
            if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j2, j3)) {
                paint.setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j3));
            }
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((Shader) r10.ᛸᛲᛵᲁ, r7 != null ? (Shader) r7.ᛲᛲᛸᲈ : null)) {
                Shader shader = r7 != null ? (Shader) r7.ᛲᛲᛸᲈ : null;
                r10.ᛸᛲᛵᲁ = shader;
                paint.setShader(shader);
            }
            if (paint.getAlpha() / 255.0f != f) {
                paint.setAlpha((int) Math.rint(f * 255.0f));
            }
        } else {
            if (((Shader) r10.ᛸᛲᛵᲁ) != null) {
                r10.ᛸᛲᛵᲁ = null;
                paint.setShader(null);
            }
            long j4 = ᛴᛸᛳᛶ.ᲈᛵᲇᛶ(paint.getColor());
            long j5 = ᲀᛷᛳᲇ.ᲈᛵᲇᛶ;
            if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j4, j5)) {
                paint.setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j5));
            }
            if (paint.getAlpha() / 255.0f != f) {
                paint.setAlpha((int) Math.rint(f * 255.0f));
            }
        }
        if (r10.ᲈᛵᲇᛶ != i) {
            r10.ᲇᛸᛵᛶ(i);
        }
        if (paint.isFilterBitmap()) {
            return r10;
        }
        paint.setFilterBitmap(true);
        return r10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    public final ᛲᛸᛱᲇ ᲇᛸᛵᛶ(ᛸᲁᛴᛵ r8) {
        char c;
        char c2 = 0;
        if (r8.equals(ᛷᲈᛵᛶ.ᲁᲈᛳᛸ)) {
            ᛲᛸᛱᲇ r9 = this.ᲁᲈᲁᛶ;
            if (r9 != null) {
                return r9;
            }
            ᛲᛸᛱᲇ r10 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ();
            r10.ᛴᛱᛲᛵ(0);
            this.ᲁᲈᲁᛶ = r10;
            return r10;
        }
        if (!(r8 instanceof ᲀᛶᲇᛳ)) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return null;
        }
        ᛲᛸᛱᲇ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ();
            r0.ᛴᛱᛲᛵ(1);
            this.ᛸᛳᛱᛷ = r0;
        }
        Paint paint = (Paint) r0.ᲇᛲᛲᛳ;
        float strokeWidth = paint.getStrokeWidth();
        float f = ((ᲀᛶᲇᛳ) r8).ᲁᲈᛳᛸ;
        if (strokeWidth != f) {
            paint.setStrokeWidth(f);
        }
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i = strokeCap == null ? -1 : ᛲᲀᲁᲇ.ᛶᛴᛵᲁ[strokeCap.ordinal()];
        if (i == 1) {
            c = 0;
        } else if (i == 2) {
            c = 1;
        } else if (i == 3) {
            c = 2;
        } else {
            c = 0;
        }
        if (c != 0) {
            paint.setStrokeCap(Paint.Cap.BUTT);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i2 = strokeJoin != null ? ᛲᲀᲁᲇ.ᲈᛵᲇᛶ[strokeJoin.ordinal()] : -1;
        if (i2 != 1) {
            if (i2 == 2) {
                c2 = 2;
            } else if (i2 == 3) {
                c2 = 1;
            }
        }
        if (c2 == 0) {
            return r0;
        }
        paint.setStrokeJoin(Paint.Join.MITER);
        return r0;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
    }
}
