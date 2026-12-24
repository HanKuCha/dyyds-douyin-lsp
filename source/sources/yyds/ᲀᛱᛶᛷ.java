package yyds;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛱᛶᛷ extends Drawable implements Animatable {
    public final Paint ᛲᛲᛸᲈ;
    public final ᛶᲀᲇᲁ ᛴᛱᛲᛵ;
    public float ᛷᲈᛸᲀ;
    public final Path ᛸᛳᛱᛷ;
    public final RectF ᲀᛵᛵᲁ;
    public final ValueAnimator ᲁᲈᛳᛸ;
    public final Paint ᲁᲈᲁᛶ;

    public ᲀᛱᛶᛷ(int i, int i2, ᛶᲀᲇᲁ r4) {
        this.ᛴᛱᛲᛵ = r4;
        Paint paint = new Paint(1);
        paint.setColor(i);
        this.ᛲᛲᛸᲈ = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(i2);
        this.ᲁᲈᲁᛶ = paint2;
        this.ᛸᛳᛱᛷ = new Path();
        this.ᲀᛵᛵᲁ = new RectF();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1150L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᛲ((Object) this, (byte) 3));
        this.ᲁᲈᛳᛸ = valueAnimatorOfFloat;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109857218236416L);
        Rect bounds = getBounds();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109887283007488L);
        if (bounds.isEmpty()) {
            return;
        }
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        float f = fHeight / 2.0f;
        canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, f, f, this.ᛲᛲᛸᲈ);
        float f2 = 0.35f * fWidth;
        float f3 = (this.ᛷᲈᛸᲀ * (fWidth + f2)) + (bounds.left - f2);
        float f4 = f3 + f2;
        int iSave = canvas.save();
        canvas.clipPath(this.ᛸᛳᛱᛷ);
        canvas.drawRoundRect(f3, bounds.top, f4, bounds.bottom, f, f, this.ᲁᲈᲁᛶ);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.ᲁᲈᛳᛸ.isStarted();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109827153465344L);
        super.onBoundsChange(rect);
        float fHeight = rect.height() / 2.0f;
        Path path = this.ᛸᛳᛱᛷ;
        path.reset();
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        RectF rectF = this.ᲀᛵᛵᲁ;
        rectF.set(f, f2, f3, f4);
        path.addRoundRect(rectF, fHeight, fHeight, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.ᛲᛲᛸᲈ.setAlpha(i);
        this.ᲁᲈᲁᛶ.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.ᛲᛲᛸᲈ.setColorFilter(colorFilter);
        this.ᲁᲈᲁᛶ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.ᲁᲈᛳᛸ;
        if (valueAnimator.isStarted()) {
            return;
        }
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.ᲁᲈᛳᛸ.cancel();
        ᛶᲀᲇᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛴᛱᛲᛵ(Float.valueOf(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(this.ᛷᲈᛸᲀ, 0.0f, 1.0f)), Boolean.FALSE);
        }
    }
}
