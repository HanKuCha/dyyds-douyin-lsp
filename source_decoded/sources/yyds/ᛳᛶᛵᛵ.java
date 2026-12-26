package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛵᛵ extends ᛸᛴᲇ {
    public boolean ᛲᲀᛳᛶ;
    public boolean ᛳᲈᲁᛲ;
    public ColorStateList ᛶᛱᛳᛸ;
    public final ᲁᛴᲈᛶ ᛸᛴᲈᛳ;
    public PorterDuff.Mode ᲇᲈᛷᲈ;
    public Drawable ᲈᛴᛱᲇ;

    public ᛳᛶᛵᛵ(ᲁᛴᲈᛶ r2) {
        super(r2);
        this.ᛶᛱᛳᛸ = null;
        this.ᲇᲈᛷᲈ = null;
        this.ᛳᲈᲁᛲ = false;
        this.ᛲᲀᛳᛶ = false;
        this.ᛸᛴᲈᛳ = r2;
    }

    public final void ᛶᛷᛷᛶ() {
        Drawable drawable = this.ᲈᛴᛱᲇ;
        if (drawable != null) {
            if (this.ᛳᲈᲁᛲ || this.ᛲᲀᛳᛶ) {
                Drawable drawableMutate = drawable.mutate();
                this.ᲈᛴᛱᲇ = drawableMutate;
                if (this.ᛳᲈᲁᛲ) {
                    drawableMutate.setTintList(this.ᛶᛱᛳᛸ);
                }
                if (this.ᛲᲀᛳᛶ) {
                    this.ᲈᛴᛱᲇ.setTintMode(this.ᲇᲈᛷᲈ);
                }
                if (this.ᲈᛴᛱᲇ.isStateful()) {
                    this.ᲈᛴᛱᲇ.setState(this.ᛸᛴᲈᛳ.getDrawableState());
                }
            }
        }
    }

    public final void ᲀᛱᛶ(Canvas canvas) {
        if (this.ᲈᛴᛱᲇ != null) {
            ᲁᛴᲈᛶ r0 = this.ᛸᛴᲈᛳ;
            int max = r0.getMax();
            if (max > 1) {
                int intrinsicWidth = this.ᲈᛴᛱᲇ.getIntrinsicWidth();
                int intrinsicHeight = this.ᲈᛴᛱᲇ.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.ᲈᛴᛱᲇ.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.ᲈᛴᛱᲇ.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // yyds.ᛸᛴᲇ
    public final void ᲇᲀᛴᛸ(AttributeSet attributeSet, int i) {
        super.ᲇᲀᛴᛸ(attributeSet, 1711538809);
        ᲁᛴᲈᛶ r0 = this.ᛸᛴᲈᛳ;
        Context context = r0.getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᛲᛲᛸᲈ;
        ᲁᛴᛱᛵ r10 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, 1711538809);
        TypedArray typedArray = (TypedArray) r10.ᛲᛲᛸᲈ;
        Context context2 = r0.getContext();
        TypedArray typedArray2 = (TypedArray) r10.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(r0, context2, iArr, attributeSet, typedArray2, 1711538809, 0);
        Drawable drawable = r10.ᛸᛳᛶᲁ(0);
        if (drawable != null) {
            r0.setThumb(drawable);
        }
        Drawable drawable2 = r10.ᛵᛷᛶ(1);
        Drawable drawable3 = this.ᲈᛴᛱᲇ;
        if (drawable3 != null) {
            drawable3.setCallback(null);
        }
        this.ᲈᛴᛱᲇ = drawable2;
        if (drawable2 != null) {
            drawable2.setCallback(r0);
            drawable2.setLayoutDirection(r0.getLayoutDirection());
            if (drawable2.isStateful()) {
                drawable2.setState(r0.getDrawableState());
            }
            ᛶᛷᛷᛶ();
        }
        r0.invalidate();
        if (typedArray.hasValue(3)) {
            this.ᲇᲈᛷᲈ = ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArray.getInt(3, -1), this.ᲇᲈᛷᲈ);
            this.ᛲᲀᛳᛶ = true;
        }
        if (typedArray.hasValue(2)) {
            this.ᛶᛱᛳᛸ = r10.ᲇᲈᛱᛵ(2);
            this.ᛳᲈᲁᛲ = true;
        }
        r10.ᲈᛴᛱᲇ();
        ᛶᛷᛷᛶ();
    }
}
