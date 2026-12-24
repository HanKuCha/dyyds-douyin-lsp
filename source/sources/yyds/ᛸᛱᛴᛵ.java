package yyds;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛱᛴᛵ extends Drawable {
    public final Paint ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ;
    public final RectF ᲇᛲᛲᛳ;
    public final Paint ᲈᛵᲇᛶ;

    public ᛸᛱᛴᛵ(int i, float f) {
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(f);
        paint.setColor((16777215 & i) | 1191182336);
        this.ᛶᛴᛵᲁ = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(i);
        this.ᲈᛵᲇᛶ = paint2;
        this.ᲇᛲᛲᛳ = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1406868622151680L);
        Paint paint = this.ᛶᛴᛵᲁ;
        float strokeWidth = (paint.getStrokeWidth() / 2.0f) + 1.0f;
        float f = getBounds().left + strokeWidth;
        float f2 = getBounds().top + strokeWidth;
        float f3 = getBounds().right - strokeWidth;
        float f4 = getBounds().bottom - strokeWidth;
        RectF rectF = this.ᲇᛲᛲᛳ;
        rectF.set(f, f2, f3, f4);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint);
        canvas.drawArc(rectF, this.ᛸᛲᛵᲁ, 76.0f, false, this.ᲈᛵᲇᛶ);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.ᛶᛴᛵᲁ.setAlpha(i);
        this.ᲈᛵᲇᛶ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.ᛶᛴᛵᲁ.setColorFilter(colorFilter);
        this.ᲈᛵᲇᛶ.setColorFilter(colorFilter);
    }
}
