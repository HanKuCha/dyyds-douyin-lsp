package yyds;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲈᛶᛴ extends Drawable {
    public int ᛲᛲᛸᲈ;
    public final RectF ᛴᛱᛲᛵ;
    public final Bitmap ᛶᛴᛵᲁ;
    public final Paint ᛸᛲᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public final Paint ᲇᛲᛲᛳ;
    public final Path ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᛸᲈᛶᛴ(Bitmap bitmap, float f, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905306636292096L);
        this.ᛶᛴᛵᲁ = bitmap;
        this.ᲈᛵᲇᛶ = f;
        this.ᲇᛲᛲᛳ = new Paint(3);
        Paint paint = new Paint(1);
        paint.setColor(i);
        this.ᛸᛲᛵᲁ = paint;
        this.ᲇᛸᛵᛶ = new Path();
        this.ᛴᛱᛲᛵ = new RectF();
        this.ᛲᛲᛸᲈ = 255;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905366765834240L);
        Bitmap bitmap = this.ᛶᛴᛵᲁ;
        if (bitmap.isRecycled() || getBounds().isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.ᲇᛸᛵᛶ);
        Paint paint = this.ᲇᛲᛲᛳ;
        RectF rectF = this.ᛴᛱᛲᛵ;
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        canvas.drawRect(rectF, this.ᛸᛲᛵᲁ);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905336701063168L);
        RectF rectF = this.ᛴᛱᛲᛵ;
        rectF.set(rect);
        Path path = this.ᲇᛸᛵᛶ;
        path.reset();
        float f = this.ᲈᛵᲇᛶ;
        path.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.ᛲᛲᛸᲈ = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, 255);
        ᲈᛵᲇᛶ();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.ᲇᛲᛲᛳ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void ᛶᛴᛵᲁ(int i) {
        if (this.ᲁᲈᲁᛶ == i) {
            return;
        }
        this.ᲁᲈᲁᛶ = i;
        ᲈᛵᲇᛶ();
        invalidateSelf();
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᲇᛲᛲᛳ.setAlpha(this.ᛲᛲᛸᲈ);
        this.ᛸᛲᛵᲁ.setColor(Color.argb((Color.alpha(this.ᲁᲈᲁᛶ) * this.ᛲᛲᛸᲈ) / 255, Color.red(this.ᲁᲈᲁᛶ), Color.green(this.ᲁᲈᲁᛶ), Color.blue(this.ᲁᲈᲁᛶ)));
    }
}
