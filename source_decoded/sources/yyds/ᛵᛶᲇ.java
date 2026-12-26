package yyds;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᲇ extends ᛴᛶᛴᲀ {
    public static final ᛲᛸᛱᲇ ᛷᲀᛸᛶ;
    public ᲈᛸᛸᛲ ᛳᛱᲈᛳ;
    public ᛶᲀᛲᛶ ᲀᛱᛶ;

    static {
        ᛲᛸᛱᲇ r0 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ();
        long j = ᲀᛷᛳᲇ.ᛴᛱᛲᛵ;
        Paint paint = (Paint) r0.ᲇᛲᛲᛳ;
        paint.setColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j));
        paint.setStrokeWidth(1.0f);
        r0.ᛴᛱᛲᛵ(1);
        ᛷᲀᛸᛶ = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᛵᛶᲇ(ᲀᛷᲈᲁ r2, ᛶᲀᛲᛶ r3) {
        super(r2);
        this.ᲀᛱᛶ = r3;
        this.ᛳᛱᲈᛳ = r2.ᛶᛲᲁᲀ != null ? new ᲈᛸᛸᛲ(this) : null;
        if ((((ᲁᛱᛵᲁ) r3).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ & 512) == 0) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        throw null;
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final ᲁᛱᛵᲁ ᛲᲈᛳᲀ() {
        return ((ᲁᛱᛵᲁ) this.ᲀᛱᛶ).ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛳᛱ
    public final void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r4) {
        ᛳᛴᛴᛴ(j, f, r4);
        if (this.ᲁᛱᲇᛳ) {
            return;
        }
        ᲇᲇᛸᲁ();
        ᛴᛶᛴᲀ r1 = this.ᲈᛶᛱᛳ;
        r1.ᛲᛴᲁᛷ = this.ᛲᛴᲁᛷ;
        ᛵᛵᛴ().ᲈᛵᲇᛶ();
        r1.ᛲᛴᲁᛷ = false;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final int ᛷᲇᛲᛷ(ᛳᛵᛳᛷ r2) {
        ᲈᛸᛸᛲ r0 = this.ᛳᛱᲈᛳ;
        if (r0 == null) {
            return ᛳᛴᛱᛸ.ᛸᛲᛵᲁ(this, r2);
        }
        ᲇᛷᛵᛴ r1 = r0.ᛶᛱᛳᛸ;
        int i = r1.ᲇᛲᛲᛳ(r2);
        if (i >= 0) {
            return r1.ᲇᛲᛲᛳ[i];
        }
        return Integer.MIN_VALUE;
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final void ᛸᛱᛲ(ᛱᲀᛱᲈ r9, ᛸᛷᲀᲁ r10) {
        ᛴᛶᛴᲀ r11;
        this.ᲈᛶᛱᛳ.ᲈᛸᲇᛴ(r9, r10);
        if (!ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(this.ᲁᛵᲀᛵ).getShowLayoutBounds() || (r11 = this.ᲈᛶᛱᛳ) == null) {
            return;
        }
        if (ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r11.ᲁᲈᲁᛶ) && ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(r11.ᛱᛸᛷᛸ, 0L)) {
            return;
        }
        long j = this.ᲁᲈᲁᛶ;
        r9.ᲈᛵᲇᛶ(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, ᛷᲀᛸᛶ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲀᲇᛲᛱ(ᛶᲀᛲᛶ r2) {
        if (r2.equals(this.ᲀᛱᛶ) || (((ᲁᛱᛵᲁ) r2).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ & 512) == 0) {
            this.ᲀᛱᛶ = r2;
        } else {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    @Override // yyds.ᛲᲈᲀᲇ
    public final ᛳᛱ ᲇᛸᛵᛶ(long j) {
        ᛳᛱᲈᛳ(j);
        ᛲᛸᛱᲀ(this.ᲀᛱᛶ.ᲇᛸᛵᛶ(this, this.ᲈᛶᛱᛳ, j));
        ᛱᛴᛸ();
        return this;
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final void ᲈᛲᛵᛶ() {
        if (this.ᛳᛱᲈᛳ == null) {
            this.ᛳᛱᲈᛳ = new ᲈᛸᛸᛲ(this);
        }
    }

    @Override // yyds.ᛴᛶᛴᲀ
    public final ᲁᛶᛵᲀ ᲈᛷᛵᛱ() {
        return this.ᛳᛱᲈᛳ;
    }
}
