package yyds;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᲈᛴ extends Drawable implements Animatable {
    public boolean ᛲᛲᛸᲈ;
    public Rect ᛲᛴᲁᛷ;
    public final ᛵᲁᛳᛶ ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public Paint ᲁᛱᲇᛳ;
    public boolean ᲁᲈᲁᛶ;
    public boolean ᲀᛵᛵᲁ = true;
    public final int ᲁᲈᛳᛸ = -1;

    public ᛵᲁᲈᛴ(ᛵᲁᛳᛶ r2) {
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.ᛸᛳᛱᛷ) {
            return;
        }
        if (this.ᛶᛲᲁᲀ) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            Rect rect = this.ᛲᛴᲁᛷ;
            if (rect == null) {
                rect = new Rect();
                this.ᛲᛴᲁᛷ = rect;
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, rect);
            this.ᛶᛲᲁᲀ = false;
        }
        ᛸᛱᛸᛶ r0 = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        ᛳᛳᛶᲈ r1 = r0.ᛸᛳᛱᛷ;
        Bitmap bitmap = r1 != null ? r1.ᲁᲈᛳᛸ : r0.ᲁᲈᛳᛸ;
        Rect rect2 = this.ᛲᛴᲁᛷ;
        if (rect2 == null) {
            rect2 = new Rect();
            this.ᛲᛴᲁᛷ = rect2;
        }
        Paint paint = this.ᲁᛱᲇᛳ;
        if (paint == null) {
            paint = new Paint(2);
            this.ᲁᛱᲇᛳ = paint;
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect2, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲇᲈᛱᛵ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.ᛶᛲᲁᲀ = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.ᲁᛱᲇᛳ;
        if (paint == null) {
            paint = new Paint(2);
            this.ᲁᛱᲇᛳ = paint;
        }
        paint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.ᲁᛱᲇᛳ;
        if (paint == null) {
            paint = new Paint(2);
            this.ᲁᛱᲇᛳ = paint;
        }
        paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.ᛸᛳᛱᛷ);
        this.ᲀᛵᛵᲁ = z;
        if (!z) {
            this.ᛲᛲᛸᲈ = false;
            ᛸᛱᛸᛶ r1 = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
            ArrayList arrayList = r1.ᲇᛲᛲᛳ;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                r1.ᛴᛱᛲᛵ = false;
            }
        } else if (this.ᲁᲈᲁᛶ) {
            ᛶᛴᛵᲁ();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.ᲁᲈᲁᛶ = true;
        this.ᛷᲈᛸᲀ = 0;
        if (this.ᲀᛵᛵᲁ) {
            ᛶᛴᛵᲁ();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.ᲁᲈᲁᛶ = false;
        this.ᛲᛲᛸᲈ = false;
        ᛸᛱᛸᛶ r1 = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        ArrayList arrayList = r1.ᲇᛲᛲᛳ;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            r1.ᛴᛱᛲᛵ = false;
        }
    }

    public final void ᛶᛴᛵᲁ() {
        ᲀᛵᛴᛶ.ᲁᲈᲁᛶ("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.ᛸᛳᛱᛷ);
        ᛸᛱᛸᛶ r0 = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        if (r0.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ.ᲇᛲᛲᛳ == 1) {
            invalidateSelf();
            return;
        }
        if (this.ᛲᛲᛸᲈ) {
            return;
        }
        this.ᛲᛲᛸᲈ = true;
        ArrayList arrayList = r0.ᲇᛲᛲᛳ;
        if (r0.ᲀᛵᛵᲁ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !r0.ᛴᛱᛲᛵ) {
            r0.ᛴᛱᛲᛵ = true;
            r0.ᲀᛵᛵᲁ = false;
            r0.ᛶᛴᛵᲁ();
        }
        invalidateSelf();
    }
}
