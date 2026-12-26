package yyds;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᲁᛶ extends Drawable {
    public float ᛶᛴᛵᲁ;
    public final Rect ᛸᛲᛵᲁ;
    public PorterDuffColorFilter ᛸᛳᛱᛷ;
    public ColorStateList ᲀᛵᛵᲁ;
    public ColorStateList ᲁᲈᲁᛶ;
    public final RectF ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public final Paint ᲈᛵᲇᛶ;
    public boolean ᛴᛱᛲᛵ = false;
    public boolean ᛲᛲᛸᲈ = true;
    public PorterDuff.Mode ᛷᲈᛸᲀ = PorterDuff.Mode.SRC_IN;

    public ᛲᛶᲁᛶ(ColorStateList colorStateList, float f) {
        this.ᛶᛴᛵᲁ = f;
        Paint paint = new Paint(5);
        this.ᲈᛵᲇᛶ = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.ᲁᲈᲁᛶ = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.ᲁᲈᲁᛶ.getDefaultColor()));
        this.ᲇᛲᛲᛳ = new RectF();
        this.ᛸᛲᛵᲁ = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.ᛸᛳᛱᛷ;
        Paint paint = this.ᲈᛵᲇᛶ;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.ᛸᛳᛱᛷ);
            z = true;
        }
        RectF rectF = this.ᲇᛲᛲᛳ;
        float f = this.ᛶᛴᛵᲁ;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.ᛸᛲᛵᲁ, this.ᛶᛴᛵᲁ);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.ᲀᛵᛵᲁ;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.ᲁᲈᲁᛶ;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ᲈᛵᲇᛶ(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.ᲁᲈᲁᛶ;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.ᲈᛵᲇᛶ;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.ᲀᛵᛵᲁ;
        if (colorStateList2 == null || (mode = this.ᛷᲈᛸᲀ) == null) {
            return z;
        }
        this.ᛸᛳᛱᛷ = ᛶᛴᛵᲁ(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.ᲈᛵᲇᛶ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.ᲈᛵᲇᛶ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.ᲀᛵᛵᲁ = colorStateList;
        this.ᛸᛳᛱᛷ = ᛶᛴᛵᲁ(colorStateList, this.ᛷᲈᛸᲀ);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.ᛷᲈᛸᲀ = mode;
        this.ᛸᛳᛱᛷ = ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, mode);
        invalidateSelf();
    }

    public final PorterDuffColorFilter ᛶᛴᛵᲁ(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void ᲈᛵᲇᛶ(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        RectF rectF = this.ᲇᛲᛲᛳ;
        rectF.set(f, f2, f3, f4);
        Rect rect2 = this.ᛸᛲᛵᲁ;
        rect2.set(rect);
        if (this.ᛴᛱᛲᛵ) {
            float f5 = this.ᲇᛸᛵᛶ;
            float f6 = this.ᛶᛴᛵᲁ;
            boolean z = this.ᛲᛲᛸᲈ;
            float f7 = 1.5f * f5;
            if (z) {
                f7 = (float) ((((double) f6) * 0.2928932188134524d) + ((double) f7));
            }
            if (z) {
                f5 = (float) ((0.2928932188134524d * ((double) f6)) + ((double) f5));
            }
            rect2.inset((int) Math.ceil(f5), (int) Math.ceil(f7));
            rectF.set(rect2);
        }
    }
}
