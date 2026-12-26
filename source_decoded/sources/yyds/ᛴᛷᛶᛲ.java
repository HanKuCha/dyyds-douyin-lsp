package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᛶᛲ extends ToggleButton {
    public final ᛴᛴᛵᛳ ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public ᛷᲇᛱᛲ ᲁᲈᲁᛶ;

    public ᛴᛷᛶᛲ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛲᲁᛴᲁ r2 = new ᛲᲁᛴᲁ(this);
        this.ᛴᛱᛲᛵ = r2;
        r2.ᛷᲈᛸᲀ(attributeSet, R.attr.buttonStyleToggle);
        ᛴᛴᛵᛳ r3 = new ᛴᛴᛵᛳ(this);
        this.ᛲᛲᛸᲈ = r3;
        r3.ᛴᛱᛲᛵ(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().ᛶᛴᛵᲁ(attributeSet, R.attr.buttonStyleToggle);
    }

    private ᛷᲇᛱᛲ getEmojiTextViewHelper() {
        ᛷᲇᛱᛲ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛷᲇᛱᛲ r1 = new ᛷᲇᛱᛲ(this);
        this.ᲁᲈᲁᛶ = r1;
        return r1;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        ᛴᛴᛵᛳ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᲁᲈᲁᛶ();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.ᛸᛳᛱᛷ();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.ᛲᛲᛸᲈ.ᲇᛸᛵᛶ();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().ᲈᛵᲇᛶ(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛲᲁᲀ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲁᛱᲇᛳ(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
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
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲈᛶᛱᛳ(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛵᲇᛴᲇ(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        r0.ᲁᲈᲁᛶ(colorStateList);
        r0.ᲈᛵᲇᛶ();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        r0.ᛸᛳᛱᛷ(mode);
        r0.ᲈᛵᲇᛶ();
    }
}
