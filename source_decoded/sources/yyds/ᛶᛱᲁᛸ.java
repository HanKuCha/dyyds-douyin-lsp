package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲁᛸ extends CheckedTextView {
    public final ᛲᲁᛴᲁ ᛲᛲᛸᲈ;
    public final ᛱᛶᛷᛳ ᛴᛱᛲᛵ;
    public ᛷᲇᛱᛲ ᛸᛳᛱᛷ;
    public final ᛴᛴᛵᛳ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛱᲁᛸ(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, 1711538316);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        ᛴᛴᛵᛳ r9 = new ᛴᛴᛵᛳ(this);
        this.ᲁᲈᲁᛶ = r9;
        r9.ᛴᛱᛲᛵ(attributeSet, 1711538316);
        r9.ᲈᛵᲇᛶ();
        ᛲᲁᛴᲁ r10 = new ᛲᲁᛴᲁ(this);
        this.ᛲᛲᛸᲈ = r10;
        r10.ᛷᲈᛸᲀ(attributeSet, 1711538316);
        this.ᛴᛱᛲᛵ = new ᛱᛶᛷᛳ(this);
        Context context2 = getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᲁᲈᛳᛸ;
        ᲁᛴᛱᛵ r11 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context2, attributeSet, iArr, 1711538316);
        TypedArray typedArray = (TypedArray) r11.ᛲᛲᛸᲈ;
        Context context3 = getContext();
        TypedArray typedArray2 = (TypedArray) r11.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context3, iArr, attributeSet, typedArray2, 1711538316, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(r11.ᲇᲈᛱᛵ(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArray.getInt(3, -1), null));
            }
            r11.ᲈᛴᛱᲇ();
            getEmojiTextViewHelper().ᛶᛴᛵᲁ(attributeSet, 1711538316);
        } catch (Throwable th) {
            r11.ᲈᛴᛱᲇ();
            throw th;
        }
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

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
        ᛲᲁᛴᲁ r1 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ();
        }
        ᛱᛶᛷᛳ r2 = this.ᛴᛱᛲᛵ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCheckMarkTintList() {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return (ColorStateList) r0.ᛶᛴᛵᲁ;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        ᛳᛴᛱᛸ.ᛶᛱᛳᛸ(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            if (r0.ᲇᛸᛵᛶ) {
                r0.ᲇᛸᛵᛶ = false;
            } else {
                r0.ᲇᛸᛵᛶ = true;
                r0.ᲈᛵᲇᛶ();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().ᲇᛲᛲᛳ(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ = colorStateList;
            r0.ᲇᛲᛲᛳ = true;
            r0.ᲈᛵᲇᛶ();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ᛱᛶᛷᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ = mode;
            r0.ᛸᛲᛵᲁ = true;
            r0.ᲈᛵᲇᛶ();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ᛴᛴᛵᛳ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᛲᛲᛸᲈ(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }
}
