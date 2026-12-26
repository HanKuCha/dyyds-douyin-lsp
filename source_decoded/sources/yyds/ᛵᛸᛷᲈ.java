package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛷᲈ implements ᛱᲀᛱᲈ {
    public Canvas ᛶᛴᛵᲁ;

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛲᛲᛸᲈ() {
        this.ᛶᛴᛵᲁ.restore();
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛴᛱᛲᛵ(float f, float f2) {
        this.ᛶᛴᛵᲁ.translate(f, f2);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛶᛴᛵᲁ(ᲀᛱᛳᛷ r2) {
        Canvas canvas = this.ᛶᛴᛵᲁ;
        if (r2 == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(r2.ᛶᛴᛵᲁ, Region.Op.INTERSECT);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛷᲈᛸᲀ() {
        this.ᛶᛴᛵᲁ.enableZ();
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛸᛲᛵᲁ(float f, float f2, float f3, float f4, float f5, float f6, ᛲᛸᛱᲇ r7) {
        this.ᛶᛴᛵᲁ.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) r7.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᛸᛳᛱᛷ() {
        this.ᛶᛴᛵᲁ.save();
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᲀᛵᛵᲁ() {
        this.ᛶᛴᛵᲁ.disableZ();
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᲁᲈᲁᛶ(long j, float f, ᛲᛸᛱᲇ r7) {
        this.ᛶᛴᛵᲁ.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) r7.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᲇᛲᛲᛳ(ᲀᛱᛳᛷ r2, ᛲᛸᛱᲇ r3) {
        Canvas canvas = this.ᛶᛴᛵᲁ;
        if (!(r2 instanceof ᲀᛱᛳᛷ)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(r2.ᛶᛴᛵᲁ, (Paint) r3.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᲇᛸᛵᛶ(float f, float f2, float f3, float f4, int i) {
        this.ᛶᛴᛵᲁ.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // yyds.ᛱᲀᛱᲈ
    public final void ᲈᛵᲇᛶ(float f, float f2, float f3, float f4, ᛲᛸᛱᲇ r5) {
        this.ᛶᛴᛵᲁ.drawRect(f, f2, f3, f4, ᛸᛴᛷᛷ.ᲁᲈᛳᛸ(r5));
    }
}
