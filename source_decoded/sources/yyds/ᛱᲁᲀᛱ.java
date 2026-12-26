package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᲀᛱ extends ᛴᲁᛳᛴ {
    public int ᛲᛴᲁᛷ;
    public Drawable ᛶᛲᲁᲀ;
    public PorterDuff.Mode ᛷᲈᛸᲀ;
    public final ᛷᛲᲁᛷ ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public ColorStateList ᲁᲈᛳᛸ;
    public int ᲇᲈᛱᛵ;

    public ᛱᲁᲀᛱ(Context context, AttributeSet attributeSet) {
        int resourceId;
        Drawable drawable;
        super(context, attributeSet, 1711538680);
        int[] iArr = ᲁᛴᲇᛸ.ᲇᛸᛵᛶ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 1711538680, 1712259557);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            ᛱᛵᲀᛸ.ᛷᲈᛸᲀ(context, ᛱᛵᲀᛸ.ᛸᛲᛵᲁ, "Theme.MaterialComponents");
        }
        ᛱᛵᲀᛸ.ᛷᲈᛸᲀ(context, ᛱᛵᲀᛸ.ᲇᛲᛲᛳ, "Theme.AppCompat");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, 1711538680, 1712259557);
        if (typedArrayObtainStyledAttributes2.getBoolean(2, false)) {
            boolean z2 = typedArrayObtainStyledAttributes2.getResourceId(0, -1) != -1;
            typedArrayObtainStyledAttributes2.recycle();
            if (!z2) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
                throw null;
            }
        } else {
            typedArrayObtainStyledAttributes2.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, ᲁᛴᲇᛸ.ᲇᛲᛲᛳ, 1711538680, 1712259557);
        this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(9, 0);
        int i = typedArrayObtainStyledAttributes3.getInt(12, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.ᛷᲈᛸᲀ = ᛶᛵᲈ.ᛵᲇᛴᲇ(i);
        this.ᲁᲈᛳᛸ = ᲀᛷᛷᛱ.ᛸᛴᲈᛳ(getContext(), typedArrayObtainStyledAttributes3, 11);
        this.ᛶᛲᲁᲀ = (!typedArrayObtainStyledAttributes3.hasValue(7) || (resourceId = typedArrayObtainStyledAttributes3.getResourceId(7, 0)) == 0 || (drawable = ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), resourceId)) == null) ? typedArrayObtainStyledAttributes3.getDrawable(7) : drawable;
        this.ᲇᲈᛱᛵ = typedArrayObtainStyledAttributes3.getInteger(8, 1);
        this.ᲁᛱᲇᛳ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(10, 0);
        ᛷᛲᲁᛷ r10 = new ᛷᛲᲁᛷ(this);
        this.ᛸᛳᛱᛷ = r10;
        r10.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(0, 0);
        r10.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(1, 0);
        r10.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(2, 0);
        r10.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(3, 0);
        r10.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(6, 0);
        r10.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes3.getDimensionPixelSize(15, 0);
        r10.ᲁᲈᲁᛶ = ᛶᛵᲈ.ᛵᲇᛴᲇ(typedArrayObtainStyledAttributes3.getInt(5, -1));
        ᛱᲁᲀᛱ r0 = r10.ᛶᛴᛵᲁ;
        r10.ᛸᛳᛱᛷ = ᲀᛷᛷᛱ.ᛸᛴᲈᛳ(r0.getContext(), typedArrayObtainStyledAttributes3, 4);
        r10.ᲀᛵᛵᲁ = ᲀᛷᛷᛱ.ᛸᛴᲈᛳ(r0.getContext(), typedArrayObtainStyledAttributes3, 14);
        r10.ᛷᲈᛸᲀ = ᲀᛷᛷᛱ.ᛸᛴᲈᛳ(r0.getContext(), typedArrayObtainStyledAttributes3, 13);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = r10.ᲁᲈᛳᛸ;
        paint.setStyle(style);
        paint.setStrokeWidth(r10.ᛲᛲᛸᲈ);
        ColorStateList colorStateList = r10.ᲀᛵᛵᲁ;
        paint.setColor(colorStateList != null ? colorStateList.getColorForState(r0.getDrawableState(), 0) : 0);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        int paddingStart = r0.getPaddingStart();
        int paddingTop = r0.getPaddingTop();
        int paddingEnd = r0.getPaddingEnd();
        int paddingBottom = r0.getPaddingBottom();
        r0.setInternalBackground(r10.ᛶᛴᛵᲁ());
        r0.setPaddingRelative(paddingStart + r10.ᲈᛵᲇᛶ, paddingTop + r10.ᛸᛲᛵᲁ, paddingEnd + r10.ᲇᛲᛲᛳ, paddingBottom + r10.ᲇᛸᛵᛶ);
        typedArrayObtainStyledAttributes3.recycle();
        setCompoundDrawablePadding(this.ᲀᛵᛵᲁ);
        ᲈᛵᲇᛶ();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (ᛶᛴᛵᲁ()) {
            return this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.ᛶᛲᲁᲀ;
    }

    public int getIconGravity() {
        return this.ᲇᲈᛱᛵ;
    }

    public int getIconPadding() {
        return this.ᲀᛵᛵᲁ;
    }

    public int getIconSize() {
        return this.ᲁᛱᲇᛳ;
    }

    public ColorStateList getIconTint() {
        return this.ᲁᲈᛳᛸ;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.ᛷᲈᛸᲀ;
    }

    public ColorStateList getRippleColor() {
        if (ᛶᛴᛵᲁ()) {
            return this.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ;
        }
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (ᛶᛴᛵᲁ()) {
            return this.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (ᛶᛴᛵᲁ()) {
            return this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ;
        }
        return 0;
    }

    @Override // yyds.ᛴᲁᛳᛴ
    public ColorStateList getSupportBackgroundTintList() {
        return ᛶᛴᛵᲁ() ? this.ᛸᛳᛱᛷ.ᛸᛳᛱᛷ : super.getSupportBackgroundTintList();
    }

    @Override // yyds.ᛴᲁᛳᛴ
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return ᛶᛴᛵᲁ() ? this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ᛶᛲᲁᲀ == null || this.ᲇᲈᛱᛵ != 2) {
            return;
        }
        int iMeasureText = (int) getPaint().measureText(getText().toString());
        int intrinsicWidth = this.ᲁᛱᲇᛳ;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.ᛶᛲᲁᲀ.getIntrinsicWidth();
        }
        int measuredWidth = getMeasuredWidth() - iMeasureText;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        int paddingEnd = ((((measuredWidth - getPaddingEnd()) - intrinsicWidth) - this.ᲀᛵᛵᲁ) - getPaddingStart()) / 2;
        if (getLayoutDirection() == 1) {
            paddingEnd = -paddingEnd;
        }
        if (this.ᛲᛴᲁᛷ != paddingEnd) {
            this.ᛲᛴᲁᛷ = paddingEnd;
            ᲈᛵᲇᛶ();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!ᛶᛴᛵᲁ()) {
            super.setBackgroundColor(i);
            return;
        }
        GradientDrawable gradientDrawable = this.ᛸᛳᛱᛷ.ᛶᛲᲁᲀ;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
    }

    @Override // yyds.ᛴᲁᛳᛴ, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!ᛶᛴᛵᲁ()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.i("MaterialButton", "Setting a custom background is not supported.");
        ᛷᛲᲁᛷ r1 = this.ᛸᛳᛱᛷ;
        r1.ᲇᲈᛱᛵ = true;
        ᛱᲁᲀᛱ r0 = r1.ᛶᛴᛵᲁ;
        r0.setSupportBackgroundTintList(r1.ᛸᛳᛱᛷ);
        r0.setSupportBackgroundTintMode(r1.ᲁᲈᲁᛶ);
        super.setBackgroundDrawable(drawable);
    }

    @Override // yyds.ᛴᲁᛳᛴ, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCornerRadius(int i) {
        if (ᛶᛴᛵᲁ()) {
            ᛷᛲᲁᛷ r2 = this.ᛸᛳᛱᛷ;
            if (r2.ᛴᛱᛲᛵ != i) {
                r2.ᛴᛱᛲᛵ = i;
                GradientDrawable gradientDrawable = r2.ᛶᛲᲁᲀ;
                if (gradientDrawable == null || r2.ᲁᛱᲇᛳ == null || r2.ᛲᛴᲁᛷ == null) {
                    return;
                }
                float f = i + 1.0E-5f;
                gradientDrawable.setCornerRadius(f);
                r2.ᲁᛱᲇᛳ.setCornerRadius(f);
                r2.ᛲᛴᲁᛷ.setCornerRadius(f);
            }
        }
    }

    public void setCornerRadiusResource(int i) {
        if (ᛶᛴᛵᲁ()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.ᛶᛲᲁᲀ != drawable) {
            this.ᛶᛲᲁᲀ = drawable;
            ᲈᛵᲇᛶ();
        }
    }

    public void setIconGravity(int i) {
        this.ᲇᲈᛱᛵ = i;
    }

    public void setIconPadding(int i) {
        if (this.ᲀᛵᛵᲁ != i) {
            this.ᲀᛵᛵᲁ = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("iconSize cannot be less than 0");
        } else if (this.ᲁᛱᲇᛳ != i) {
            this.ᲁᛱᲇᛳ = i;
            ᲈᛵᲇᛶ();
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.ᲁᲈᛳᛸ != colorStateList) {
            this.ᲁᲈᛳᛸ = colorStateList;
            ᲈᛵᲇᛶ();
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.ᛷᲈᛸᲀ != mode) {
            this.ᛷᲈᛸᲀ = mode;
            ᲈᛵᲇᛶ();
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(getContext(), i));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (ᛶᛴᛵᲁ()) {
            ᛷᛲᲁᛷ r2 = this.ᛸᛳᛱᛷ;
            ᛱᲁᲀᛱ r0 = r2.ᛶᛴᛵᲁ;
            if (r2.ᛷᲈᛸᲀ != colorStateList) {
                r2.ᛷᲈᛸᲀ = colorStateList;
                if (r0.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) r0.getBackground()).setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (ᛶᛴᛵᲁ()) {
            setRippleColor(ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(getContext(), i));
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (ᛶᛴᛵᲁ()) {
            ᛷᛲᲁᛷ r4 = this.ᛸᛳᛱᛷ;
            ColorStateList colorStateList2 = r4.ᲀᛵᛵᲁ;
            ᛱᲁᲀᛱ r1 = r4.ᛶᛴᛵᲁ;
            if (colorStateList2 != colorStateList) {
                r4.ᲀᛵᛵᲁ = colorStateList;
                r4.ᲁᲈᛳᛸ.setColor(colorStateList != null ? colorStateList.getColorForState(r1.getDrawableState(), 0) : 0);
                if (r4.ᲁᛱᲇᛳ != null) {
                    r1.setInternalBackground(r4.ᛶᛴᛵᲁ());
                }
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (ᛶᛴᛵᲁ()) {
            setStrokeColor(ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (ᛶᛴᛵᲁ()) {
            ᛷᛲᲁᛷ r1 = this.ᛸᛳᛱᛷ;
            if (r1.ᛲᛲᛸᲈ != i) {
                r1.ᛲᛲᛸᲈ = i;
                r1.ᲁᲈᛳᛸ.setStrokeWidth(i);
                if (r1.ᲁᛱᲇᛳ != null) {
                    r1.ᛶᛴᛵᲁ.setInternalBackground(r1.ᛶᛴᛵᲁ());
                }
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (ᛶᛴᛵᲁ()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // yyds.ᛴᲁᛳᛴ
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        boolean z = ᛶᛴᛵᲁ();
        ᛷᛲᲁᛷ r1 = this.ᛸᛳᛱᛷ;
        if (!z) {
            if (r1 != null) {
                super.setSupportBackgroundTintList(colorStateList);
            }
        } else if (r1.ᛸᛳᛱᛷ != colorStateList) {
            r1.ᛸᛳᛱᛷ = colorStateList;
            r1.ᲈᛵᲇᛶ();
        }
    }

    @Override // yyds.ᛴᲁᛳᛴ
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        boolean z = ᛶᛴᛵᲁ();
        ᛷᛲᲁᛷ r1 = this.ᛸᛳᛱᛷ;
        if (!z) {
            if (r1 != null) {
                super.setSupportBackgroundTintMode(mode);
            }
        } else if (r1.ᲁᲈᲁᛶ != mode) {
            r1.ᲁᲈᲁᛶ = mode;
            r1.ᲈᛵᲇᛶ();
        }
    }

    public final boolean ᛶᛴᛵᲁ() {
        ᛷᛲᲁᛷ r0 = this.ᛸᛳᛱᛷ;
        return (r0 == null || r0.ᲇᲈᛱᛵ) ? false : true;
    }

    public final void ᲈᛵᲇᛶ() {
        Drawable drawable = this.ᛶᛲᲁᲀ;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.ᛶᛲᲁᲀ = drawableMutate;
            drawableMutate.setTintList(this.ᲁᲈᛳᛸ);
            PorterDuff.Mode mode = this.ᛷᲈᛸᲀ;
            if (mode != null) {
                this.ᛶᛲᲁᲀ.setTintMode(mode);
            }
            int intrinsicWidth = this.ᲁᛱᲇᛳ;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.ᛶᛲᲁᲀ.getIntrinsicWidth();
            }
            int intrinsicHeight = this.ᲁᛱᲇᛳ;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.ᛶᛲᲁᲀ.getIntrinsicHeight();
            }
            Drawable drawable2 = this.ᛶᛲᲁᲀ;
            int i = this.ᛲᛴᲁᛷ;
            drawable2.setBounds(i, 0, intrinsicWidth + i, intrinsicHeight);
        }
        setCompoundDrawablesRelative(this.ᛶᛲᲁᲀ, null, null, null);
    }
}
