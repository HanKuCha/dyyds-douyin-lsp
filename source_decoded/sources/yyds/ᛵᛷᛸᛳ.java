package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛷᛸᛳ extends FrameLayout {
    public static final int[] ᛷᲈᛸᲀ = {R.attr.colorBackground};
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public final Rect ᛸᛳᛱᛷ;
    public final ᛸᛴᲇ ᲀᛵᛵᲁ;
    public final Rect ᲁᲈᲁᛶ;

    public ᛵᛷᛸᛳ(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, 1711538296);
        Rect rect = new Rect();
        this.ᲁᲈᲁᛶ = rect;
        this.ᛸᛳᛱᛷ = new Rect();
        ᛸᛴᲇ r2 = new ᛸᛴᲇ(this);
        this.ᲀᛵᛵᲁ = r2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛳᲇᛸᛸ.ᛶᛴᛵᲁ, 1711538296, 1712259267);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(ᛷᲈᛸᲀ);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(1711669327) : getResources().getColor(1711669326));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ᛲᛶᲁᛶ r10 = new ᛲᛶᲁᛶ(colorStateListValueOf, dimension);
        r2.ᛲᛲᛸᲈ = r10;
        setBackgroundDrawable(r10);
        setClipToOutline(true);
        setElevation(dimension2);
        ᛳᛴᛱᛸ.ᲇᛵᲀᛷ(r2, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ;
    }

    public float getCardElevation() {
        return ((ᛵᛷᛸᛳ) this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.ᲁᲈᲁᛶ.bottom;
    }

    public int getContentPaddingLeft() {
        return this.ᲁᲈᲁᛶ.left;
    }

    public int getContentPaddingRight() {
        return this.ᲁᲈᲁᛶ.right;
    }

    public int getContentPaddingTop() {
        return this.ᲁᲈᲁᛶ.top;
    }

    public float getMaxCardElevation() {
        return ((ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ;
    }

    public boolean getPreventCornerOverlap() {
        return this.ᛲᛲᛸᲈ;
    }

    public float getRadius() {
        return ((ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ;
    }

    public boolean getUseCompatPadding() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        ᛲᛶᲁᛶ r3 = (ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ;
        if (colorStateListValueOf == null) {
            r3.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        r3.ᲁᲈᲁᛶ = colorStateListValueOf;
        r3.ᲈᛵᲇᛶ.setColor(colorStateListValueOf.getColorForState(r3.getState(), r3.ᲁᲈᲁᛶ.getDefaultColor()));
        r3.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((ᛵᛷᛸᛳ) this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        ᛳᛴᛱᛸ.ᲇᛵᲀᛷ(this.ᲀᛵᛵᲁ, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.ᛲᛲᛸᲈ) {
            this.ᛲᛲᛸᲈ = z;
            ᛸᛴᲇ r1 = this.ᲀᛵᛵᲁ;
            ᛳᛴᛱᛸ.ᲇᛵᲀᛷ(r1, ((ᛲᛶᲁᛶ) r1.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ);
        }
    }

    public void setRadius(float f) {
        ᛲᛶᲁᛶ r1 = (ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ;
        if (f == r1.ᛶᛴᛵᲁ) {
            return;
        }
        r1.ᛶᛴᛵᲁ = f;
        r1.ᲈᛵᲇᛶ(null);
        r1.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.ᛴᛱᛲᛵ != z) {
            this.ᛴᛱᛲᛵ = z;
            ᛸᛴᲇ r1 = this.ᲀᛵᛵᲁ;
            ᛳᛴᛱᛸ.ᲇᛵᲀᛷ(r1, ((ᛲᛶᲁᛶ) r1.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        ᛲᛶᲁᛶ r3 = (ᛲᛶᲁᛶ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ;
        if (colorStateList == null) {
            r3.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        r3.ᲁᲈᲁᛶ = colorStateList;
        r3.ᲈᛵᲇᛶ.setColor(colorStateList.getColorForState(r3.getState(), r3.ᲁᲈᲁᛶ.getDefaultColor()));
        r3.invalidateSelf();
    }
}
