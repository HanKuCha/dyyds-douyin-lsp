package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳ extends RadioButton {
    public final ᛲᲁᛴᲁ ᛲᛲᛸᲈ;
    public final ᛱᛶᛷᛳ ᛴᛱᛲᛵ;
    public ᛷᲇᛱᛲ ᛸᛳᛱᛷ;
    public final ᛴᛴᛵᛳ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛳ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538777);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛱᛶᛷᛳ r2 = new ᛱᛶᛷᛳ(this);
        this.ᛴᛱᛲᛵ = r2;
        r2.ᛸᛲᛵᲁ(attributeSet, 1711538777);
        ᛲᲁᛴᲁ r3 = new ᛲᲁᛴᲁ(this);
        this.ᛲᛲᛸᲈ = r3;
        r3.ᛷᲈᛸᲀ(attributeSet, 1711538777);
        ᛴᛴᛵᛳ r4 = new ᛴᛴᛵᛳ(this);
        this.ᲁᲈᲁᛶ = r4;
        r4.ᛴᛱᛲᛵ(attributeSet, 1711538777);
        getEmojiTextViewHelper().ᛶᛴᛵᲁ(attributeSet, 1711538777);
    }

    private ᛷᲇᛱᛲ getEmojiTextViewHelper() {
        ᛷᲇᛱᛲ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0;
        }
        ᛷᲇᛱᛲ r1 = new ᛷᲇᛱᛲ(this);
        this.ᛸᛳᛱᛷ = r1;
        return r1;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        ᛴᛴᛵᛳ r1 = this.ᲁᲈᲁᛶ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        ᛱᛶᛷᛳ r1 = this.ᛴᛱᛲᛵ;
        if (r1 != null) {
            r1.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0.ᲁᲈᲁᛶ();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0.ᛸᛳᛱᛷ();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return (ColorStateList) r0.ᛶᛴᛵᲁ;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return (PorterDuff.Mode) r0.ᲈᛵᲇᛶ;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().ᲈᛵᲇᛶ(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛲᲁᲀ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲁᛱᲇᛳ(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            if (r0.ᲇᛸᛵᛶ) {
                r0.ᲇᛸᛵᛶ = false;
            } else {
                r0.ᲇᛸᛵᛶ = true;
                r0.ᛶᛴᛵᲁ();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().ᲇᛲᛲᛳ(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((ᲈᛳᛷᛷ) getEmojiTextViewHelper().ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).ᛵᲇᛴᲇ(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ᛲᲁᛴᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛵᲇᛴᲇ(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ = colorStateList;
            r0.ᲇᛲᛲᛳ = true;
            r0.ᛶᛴᛵᲁ();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ = mode;
            r0.ᛸᛲᛵᲁ = true;
            r0.ᛶᛴᛵᲁ();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        r0.ᲁᲈᲁᛶ(colorStateList);
        r0.ᲈᛵᲇᛶ();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        r0.ᛸᛳᛱᛷ(mode);
        r0.ᲈᛵᲇᛶ();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }
}
