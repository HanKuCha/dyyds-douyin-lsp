package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛴᲁᛳᛴ extends Button {
    public final ᛴᛴᛵᛳ ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public ᛷᲇᛱᛲ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᲁᛳᛴ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛲᲁᛴᲁ r1 = new ᛲᲁᛴᲁ(this);
        this.ᛴᛱᛲᛵ = r1;
        r1.ᛷᲈᛸᲀ(attributeSet, i);
        ᛴᛴᛵᛳ r2 = new ᛴᛴᛵᛳ(this);
        this.ᛲᛲᛸᲈ = r2;
        r2.ᛴᛱᛲᛵ(attributeSet, i);
        r2.ᲈᛵᲇᛶ();
        getEmojiTextViewHelper().ᛶᛴᛵᲁ(attributeSet, i);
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

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.getClass();
            Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        }
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.ᛲᛲᛸᲈ != null) {
            Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().ᲈᛵᲇᛶ(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        super.setAutoSizeTextTypeWithDefaults(i);
    }

    @Override // android.view.View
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().ᲇᛲᛲᛳ(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((ᲈᛳᛷᛷ) getEmojiTextViewHelper().ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).ᛵᲇᛴᲇ(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ.setAllCaps(z);
        }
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᛲᛲᛸᲈ(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        super.setTextSize(i, f);
    }
}
