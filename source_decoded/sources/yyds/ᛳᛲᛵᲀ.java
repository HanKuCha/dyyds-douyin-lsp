package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛵᲀ extends Drawable {
    public final Paint ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;
    public final Path ᛸᛲᛵᲁ = new Path();
    public final Matrix ᲇᛸᛵᛶ = new Matrix();

    public ᛳᛲᛵᲀ(Context context) {
        Paint paint = new Paint();
        this.ᛶᛴᛵᲁ = paint;
        paint.setAntiAlias(true);
        paint.setColor(ᛶᛸᛵᛶ.ᛵᛷᛶ(context, 1711538360));
        paint.setStyle(Paint.Style.FILL);
        Resources resources = context.getResources();
        this.ᲈᛵᲇᛶ = resources.getDimensionPixelOffset(1711734870);
        this.ᲇᛲᛲᛳ = resources.getDimensionPixelOffset(1711734869);
    }

    public static void ᛶᛴᛵᲁ(Path path, float f, float f2, float f3, float f4, float f5) {
        path.arcTo(f - f3, f2 - f3, f + f3, f2 + f3, f4, f5, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.ᛸᛲᛵᲁ, this.ᛶᛴᛵᲁ);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setConvexPath(this.ᛸᛲᛵᲁ);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int layoutDirection = getLayoutDirection();
        int i = this.ᲈᛵᲇᛶ;
        int i2 = this.ᲇᛲᛲᛳ;
        if (layoutDirection == 1) {
            rect.set(i2, 0, i, 0);
        } else {
            rect.set(i, 0, i2, 0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        ᲈᛵᲇᛶ();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        ᲈᛵᲇᛶ();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public final void ᲈᛵᲇᛶ() {
        Path path = this.ᛸᛲᛵᲁ;
        path.reset();
        Rect bounds = getBounds();
        float fWidth = bounds.width();
        float fHeight = bounds.height() / 2.0f;
        float f = 1.4142135f * fHeight;
        float fMax = Math.max(fHeight + f, fWidth);
        ᛶᛴᛵᲁ(path, fHeight, fHeight, fHeight, 90.0f, 180.0f);
        float f2 = fMax - f;
        ᛶᛴᛵᲁ(path, f2, fHeight, fHeight, -90.0f, 45.0f);
        float f3 = fHeight / 5.0f;
        ᛶᛴᛵᲁ(path, fMax - (1.4142135f * f3), fHeight, f3, -45.0f, 90.0f);
        ᛶᛴᛵᲁ(path, f2, fHeight, fHeight, 45.0f, 45.0f);
        path.close();
        boolean z = getLayoutDirection() == 1;
        Matrix matrix = this.ᲇᛸᛵᛶ;
        if (z) {
            matrix.setScale(-1.0f, 1.0f, fMax / 2.0f, 0.0f);
        } else {
            matrix.reset();
        }
        matrix.postTranslate(bounds.left, bounds.top);
        path.transform(matrix);
    }
}
