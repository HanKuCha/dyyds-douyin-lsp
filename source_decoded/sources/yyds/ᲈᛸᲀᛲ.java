package yyds;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᲀᛲ extends TextPaint {
    public ᛱᛸᲇᛱ ᛲᛲᛸᲈ;
    public ᛵᛶᲈᛱ ᛴᛱᛲᛵ;
    public ᛲᛸᛱᲇ ᛶᛴᛵᲁ;
    public ᲈᲁᛴᛱ ᛸᛲᛵᲁ;
    public ᛸᲁᛴᛵ ᛸᛳᛱᛷ;
    public ᛶᲁᛲᛵ ᲁᲈᲁᛶ;
    public byte ᲇᛲᛲᛳ;
    public ᲀᛷᛳᲇ ᲇᛸᛵᛶ;
    public ᛳᛲᛶᲈ ᲈᛵᲇᛶ;

    public final void ᛲᛲᛸᲈ(ᛳᛲᛶᲈ r4) {
        if (r4 == null || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r4)) {
            return;
        }
        this.ᲈᛵᲇᛶ = r4;
        int i = r4.ᛶᛴᛵᲁ;
        setUnderlineText((i | 1) == i);
        int i2 = this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ;
        setStrikeThruText((i2 | 2) == i2);
    }

    public final void ᛴᛱᛲᛵ(ᲈᲁᛴᛱ r6) {
        if (r6 == null || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r6)) {
            return;
        }
        this.ᛸᛲᛵᲁ = r6;
        if (r6.equals(ᲈᲁᛴᛱ.ᛸᛲᛵᲁ)) {
            clearShadowLayer();
            return;
        }
        ᲈᲁᛴᛱ r7 = this.ᛸᛲᛵᲁ;
        float f = r7.ᲇᛲᛲᛳ;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (r7.ᲈᛵᲇᛶ >> 32)), Float.intBitsToFloat((int) (this.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ & 4294967295L)), ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ));
    }

    public final ᛲᛸᛱᲇ ᛶᛴᛵᲁ() {
        ᛲᛸᛱᲇ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᛲᛸᛱᲇ r1 = new ᛲᛸᛱᲇ(this);
        this.ᛶᛴᛵᲁ = r1;
        return r1;
    }

    public final void ᛸᛲᛵᲁ(long j) {
        ᲀᛷᛳᲇ r0 = this.ᲇᛸᛵᛶ;
        if ((r0 == null ? false : ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(r0.ᛶᛴᛵᲁ, j)) || j == 16) {
            return;
        }
        this.ᲇᛸᛵᛶ = new ᲀᛷᛳᲇ(j);
        setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j));
        this.ᛲᛲᛸᲈ = null;
        this.ᛴᛱᛲᛵ = null;
        this.ᲁᲈᲁᛶ = null;
        setShader(null);
    }

    public final void ᲇᛲᛲᛳ(final ᛵᛶᲈᛱ r4, final long j, float f) {
        ᛶᲁᛲᛵ r1;
        if (r4 == null) {
            this.ᛲᛲᛸᲈ = null;
            this.ᛴᛱᛲᛵ = null;
            this.ᲁᲈᲁᛶ = null;
            setShader(null);
            return;
        }
        if (!(r4 instanceof ᛵᛶᲈᛱ)) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return;
        }
        if ((!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r4) || (r1 = this.ᲁᲈᲁᛶ) == null || r1.ᛶᛴᛵᲁ != j) && j != 9205357640488583168L) {
            this.ᛴᛱᛲᛵ = r4;
            this.ᲁᲈᲁᛶ = new ᛶᲁᛲᛵ(j);
            ᛷᛲᲁᛶ r2 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛷᲁᲁᛱ
                @Override // yyds.ᛷᛲᲁᛶ
                public final Object ᲈᛵᲇᛶ() {
                    return r4.ᛶᛴᛵᲁ(j);
                }
            };
            ᲁᛴᛱᛵ r5 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
            this.ᛲᛲᛸᲈ = new ᛱᛸᲇᛱ(r2);
        }
        ᛲᛸᛱᲇ r6 = ᛶᛴᛵᲁ();
        ᛱᛸᲇᛱ r7 = this.ᛲᛲᛸᲈ;
        Shader shader = r7 != null ? (Shader) r7.getValue() : null;
        r6.ᛸᛲᛵᲁ = shader;
        ((Paint) r6.ᲇᛲᛲᛳ).setShader(shader);
        this.ᲇᛸᛵᛶ = null;
        ᛱᲈᛳᛲ.ᲈᛴᛱᲇ(this, f);
    }

    public final void ᲇᛸᛵᛶ(ᛸᲁᛴᛵ r3) {
        if (r3 == null || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r3)) {
            return;
        }
        this.ᛸᛳᛱᛷ = r3;
        if (r3.equals(ᛷᲈᛵᛶ.ᲁᲈᛳᛸ)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(r3 instanceof ᲀᛶᲇᛳ)) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
            return;
        }
        ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(1);
        ᛲᛸᛱᲇ r0 = ᛶᛴᛵᲁ();
        ((Paint) r0.ᲇᛲᛲᛳ).setStrokeWidth(((ᲀᛶᲇᛳ) r3).ᲁᲈᛳᛸ);
        ((Paint) ᛶᛴᛵᲁ().ᲇᛲᛲᛳ).setStrokeMiter(4.0f);
        ((Paint) ᛶᛴᛵᲁ().ᲇᛲᛲᛳ).setStrokeJoin(Paint.Join.MITER);
        ((Paint) ᛶᛴᛵᲁ().ᲇᛲᛲᛳ).setStrokeCap(Paint.Cap.BUTT);
        ((Paint) ᛶᛴᛵᲁ().ᲇᛲᛲᛳ).setPathEffect(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲈᛵᲇᛶ(int i) {
        if (i == this.ᲇᛲᛲᛳ) {
            return;
        }
        ᛶᛴᛵᲁ().ᲇᛸᛵᛶ(i);
        this.ᲇᛲᛲᛳ = i;
    }
}
