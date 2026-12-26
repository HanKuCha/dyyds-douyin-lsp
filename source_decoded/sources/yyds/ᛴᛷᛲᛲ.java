package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛴᛷᛲᛲ extends TextView {
    public final ᛴᛴᛵᛳ ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public Future ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public ᛸᛴᲇ ᲀᛵᛵᲁ;
    public ᛷᲇᛱᛲ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛷᛲᛲ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ᛴᛳᲁᲈ.ᛶᛴᛵᲁ(context);
        this.ᛸᛳᛱᛷ = false;
        this.ᲀᛵᛵᲁ = null;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ᛱᲁᲀᲀ getSuperCaller() {
        ᛸᛴᲇ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᛸᛴᲇ r1 = new ᛸᛴᲇ(this);
        this.ᲀᛵᛵᲁ = r1;
        return r1;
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
    public CharSequence getText() {
        Future future = this.ᛷᲈᛸᲀ;
        if (future != null) {
            try {
                this.ᛷᲈᛸᲀ = null;
                if (future.get() == null) {
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    public ᛵᛶᛵᛷ getTextMetricsParamsCompat() {
        return new ᛵᛶᛵᛷ(getTextMetricsParams());
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.ᛲᛲᛸᲈ.getClass();
        ᛳᛴᛱᛸ.ᛶᛱᛳᛸ(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.ᛷᲈᛸᲀ;
        if (future != null) {
            try {
                this.ᛷᲈᛸᲀ = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i) : null, i2 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i2) : null, i3 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i3) : null, i4 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i4) : null);
        ᛴᛴᛵᛳ r2 = this.ᛲᛲᛸᲈ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i) : null, i2 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i2) : null, i3 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i3) : null, i4 != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(context, i4) : null);
        ᛴᛴᛵᛳ r2 = this.ᛲᛲᛸᲈ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        super.setFirstBaselineToTopHeight(i);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        super.setLastBaselineToBottomHeight(i);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
            return;
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(ᛸᲈᛳᛶ r1) {
        throw null;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    public void setTextFuture(Future<ᛸᲈᛳᛶ> future) {
        this.ᛷᲈᛸᲀ = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(ᛵᛶᛵᛷ r6) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = r6.ᲈᛵᲇᛶ;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(r6.ᛶᛴᛵᲁ);
        setBreakStrategy(r6.ᲇᛲᛲᛳ);
        setHyphenationFrequency(r6.ᛸᛲᛵᲁ);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        super.setTextSize(i, f);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.ᛸᛳᛱᛷ) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            ᛲᛸᛲᲈ r1 = ᛲᲁᛸ.ᛶᛴᛵᲁ;
            if (context == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.ᛸᛳᛱᛷ = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.ᛸᛳᛱᛷ = false;
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ᛴᛴᛵᛳ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
    }

    public ᛴᛷᛲᛲ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
