package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᲈᛵ extends Spinner {
    public static final int[] ᲁᛱᲇᛳ = {R.attr.spinnerMode};
    public final Context ᛲᛲᛸᲈ;
    public final ᛲᲁᛴᲁ ᛴᛱᛲᛵ;
    public final Rect ᛶᛲᲁᲀ;
    public final ᲈᛳᛲᛲ ᛷᲈᛸᲀ;
    public SpinnerAdapter ᛸᛳᛱᛷ;
    public final boolean ᲀᛵᛵᲁ;
    public int ᲁᲈᛳᛸ;
    public final ᛶᛲᛸᛱ ᲁᲈᲁᛶ;

    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    public ᛱᛵᲈᛵ(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, 1711538829);
        this.ᛶᛲᲁᲀ = new Rect();
        ᛱᛶᲇᲇ.ᛶᛴᛵᲁ(getContext(), this);
        int[] iArr = ᛵᛸᛸᛵ.ᛸᛴᲈᛳ;
        ᲁᛴᛱᛵ r2 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, 1711538829);
        TypedArray typedArray = (TypedArray) r2.ᛲᛲᛸᲈ;
        this.ᛴᛱᛲᛵ = new ᛲᲁᛴᲁ(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.ᛲᛲᛸᲈ = new ᲁᲈᲈᲈ(context, resourceId);
        } else {
            this.ᛲᛲᛸᲈ = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᲁᛱᲇᛳ, 1711538829, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        ᛳᛳᛴᛶ r1 = new ᛳᛳᛴᛶ(this);
                        this.ᛷᲈᛸᲀ = r1;
                        r1.ᲁᲈᲁᛶ = typedArray.getString(2);
                    } else if (i == 1) {
                        ᛲᛲᲀᛳ r4 = new ᛲᛲᲀᛳ(this, this.ᛲᛲᛸᲈ, attributeSet);
                        ᲁᛴᛱᛵ r3 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(this.ᛲᛲᛸᲈ, attributeSet, iArr, 1711538829);
                        this.ᲁᲈᛳᛸ = ((TypedArray) r3.ᛲᛲᛸᲈ).getLayoutDimension(3, -2);
                        r4.ᲇᛸᛵᛶ(r3.ᛵᛷᛶ(1));
                        r4.ᲇᛵᲀᛷ = typedArray.getString(2);
                        r3.ᲈᛴᛱᲇ();
                        this.ᛷᲈᛸᲀ = r4;
                        this.ᲁᲈᲁᛶ = new ᛶᛲᛸᛱ(this, this, r4);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(1712062641);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    r2.ᲈᛴᛱᲇ();
                    this.ᲀᛵᛵᲁ = true;
                    spinnerAdapter = this.ᛸᛳᛱᛷ;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.ᛸᛳᛱᛷ = null;
                    }
                    this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(attributeSet, 1711538829);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            ᛳᛳᛴᛶ r5 = new ᛳᛳᛴᛶ(this);
            this.ᛷᲈᛸᲀ = r5;
            r5.ᲁᲈᲁᛶ = typedArray.getString(2);
        } else if (i == 1) {
            ᛲᛲᲀᛳ r6 = new ᛲᛲᲀᛳ(this, this.ᛲᛲᛸᲈ, attributeSet);
            ᲁᛴᛱᛵ r7 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(this.ᛲᛲᛸᲈ, attributeSet, iArr, 1711538829);
            this.ᲁᲈᛳᛸ = ((TypedArray) r7.ᛲᛲᛸᲈ).getLayoutDimension(3, -2);
            r6.ᲇᛸᛵᛶ(r7.ᛵᛷᛶ(1));
            r6.ᲇᛵᲀᛷ = typedArray.getString(2);
            r7.ᲈᛴᛱᲇ();
            this.ᛷᲈᛸᲀ = r6;
            this.ᲁᲈᲁᛶ = new ᛶᛲᛸᛱ(this, this, r6);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(1712062641);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        r2.ᲈᛴᛱᲇ();
        this.ᲀᛵᛵᲁ = true;
        spinnerAdapter = this.ᛸᛳᛱᛷ;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.ᛸᛳᛱᛷ = null;
        }
        this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(attributeSet, 1711538829);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ᛲᲁᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        return r0 != null ? r0.ᲈᛵᲇᛶ() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        return r0 != null ? r0.ᛷᲈᛸᲀ() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.ᛷᲈᛸᲀ != null ? this.ᲁᲈᛳᛸ : super.getDropDownWidth();
    }

    public final ᲈᛳᛲᛲ getInternalPopup() {
        return this.ᛷᲈᛸᲀ;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        return r0 != null ? r0.ᲇᛲᛲᛳ() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        return r0 != null ? r0.ᲁᲈᛳᛸ() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ᲈᛳᛲᛲ r1 = this.ᛷᲈᛸᲀ;
        if (r1 == null || !r1.ᛶᛴᛵᲁ()) {
            return;
        }
        r1.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ᛷᲈᛸᲀ == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), ᛶᛴᛵᲁ(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        ᛷᲇᛷᛱ r3 = (ᛷᲇᛷᛱ) parcelable;
        super.onRestoreInstanceState(r3.getSuperState());
        if (!r3.ᛴᛱᛲᛵ || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ᛱᲈᛶ(this, (byte) 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        ᛷᲇᛷᛱ r0 = new ᛷᲇᛷᛱ(super.onSaveInstanceState());
        ᲈᛳᛲᛲ r2 = this.ᛷᲈᛸᲀ;
        r0.ᛴᛱᛲᛵ = r2 != null && r2.ᛶᛴᛵᲁ();
        return r0;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ᛶᛲᛸᛱ r0 = this.ᲁᲈᲁᛶ;
        if (r0 == null || !r0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 == null) {
            return super.performClick();
        }
        if (r0.ᛶᛴᛵᲁ()) {
            return true;
        }
        r0.ᲀᛵᛵᲁ(ᛷᛳᛵᛳ.ᲈᛵᲇᛶ(this), ᛷᛳᛵᛳ.ᛶᛴᛵᲁ(this));
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.ᲀᛵᛵᲁ) {
            this.ᛸᛳᛱᛷ = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            Context context = this.ᛲᛲᛸᲈ;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            ᛶᛲᲁᛲ r3 = new ᛶᛲᲁᛲ();
            r3.ᛴᛱᛲᛵ = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                r3.ᛲᛲᛸᲈ = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ᲀᛷᛶ.ᛶᛴᛵᲁ((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            r0.ᛶᛲᲁᲀ(r3);
        }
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            r0.ᲁᲈᲁᛶ(i);
            r0.ᛸᛳᛱᛷ(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᛲᛲᛸᲈ(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.ᛷᲈᛸᲀ != null) {
            this.ᲁᲈᛳᛸ = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᲇᛸᛵᛶ(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        ᲈᛳᛲᛲ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ(charSequence);
        } else {
            super.setPrompt(charSequence);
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

    public final int ᛶᛴᛵᲁ(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.ᛶᛲᲁᲀ;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }
}
