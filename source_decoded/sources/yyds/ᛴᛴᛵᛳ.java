package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛵᛳ {
    public ᲈᛲᛶ ᛲᛲᛸᲈ;
    public ᲈᛲᛶ ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public final TextView ᛶᛴᛵᲁ;
    public ᲈᛲᛶ ᛸᛲᛵᲁ;
    public final ᛷᛲᲈᲇ ᛸᛳᛱᛷ;
    public Typeface ᲁᲈᛳᛸ;
    public ᲈᛲᛶ ᲁᲈᲁᛶ;
    public ᲈᛲᛶ ᲇᛲᛲᛳ;
    public ᲈᛲᛶ ᲇᛸᛵᛶ;
    public ᲈᛲᛶ ᲈᛵᲇᛶ;
    public int ᲀᛵᛵᲁ = 0;
    public int ᛷᲈᛸᲀ = -1;

    public ᛴᛴᛵᛳ(TextView textView) {
        this.ᛶᛴᛵᲁ = textView;
        this.ᛸᛳᛱᛷ = new ᛷᛲᲈᲇ(textView);
    }

    public static ᲈᛲᛶ ᲇᛲᛲᛳ(Context context, ᛲᲈᛲᲇ r2, int i) {
        ColorStateList colorStateList;
        synchronized (r2) {
            colorStateList = r2.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(context, i);
        }
        if (colorStateList == null) {
            return null;
        }
        ᲈᛲᛶ r3 = new ᲈᛲᛶ();
        r3.ᲈᛵᲇᛶ = true;
        r3.ᲇᛲᛲᛳ = colorStateList;
        return r3;
    }

    public final void ᛲᛲᛸᲈ(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, ᛵᛸᛸᛵ.ᲈᛴᛱᲇ);
        ᲁᛴᛱᛵ r0 = new ᲁᛴᛱᛵ(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.ᛶᛴᛵᲁ;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        ᲀᛵᛵᲁ(context, r0);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            ᲈᛴᲇᲇ.ᛸᛲᛵᲁ(textView, string);
        }
        r0.ᲈᛴᛱᲇ();
        Typeface typeface = this.ᲁᲈᛳᛸ;
        if (typeface != null) {
            textView.setTypeface(typeface, this.ᲀᛵᛵᲁ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛴᛱᛲᛵ(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        int i2;
        ColorStateList colorStateList;
        int resourceId;
        int i3;
        int resourceId2;
        TextView textView = this.ᛶᛴᛵᲁ;
        Context context = textView.getContext();
        ᛲᲈᛲᲇ r9 = ᛲᲈᛲᲇ.ᛶᛴᛵᲁ();
        int[] iArr = ᛵᛸᛸᛵ.ᲁᲈᲁᛶ;
        ᲁᛴᛱᛵ r10 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, i);
        Context context2 = textView.getContext();
        TypedArray typedArray = (TypedArray) r10.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(textView, context2, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = (TypedArray) r10.ᛲᛲᛸᲈ;
        int resourceId3 = typedArray2.getResourceId(0, -1);
        if (typedArray2.hasValue(3)) {
            this.ᲈᛵᲇᛶ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(3, 0));
        }
        if (typedArray2.hasValue(1)) {
            this.ᲇᛲᛲᛳ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(1, 0));
        }
        if (typedArray2.hasValue(4)) {
            this.ᛸᛲᛵᲁ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(4, 0));
        }
        if (typedArray2.hasValue(2)) {
            this.ᲇᛸᛵᛶ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(2, 0));
        }
        if (typedArray2.hasValue(5)) {
            this.ᛴᛱᛲᛵ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(5, 0));
        }
        if (typedArray2.hasValue(6)) {
            this.ᛲᛲᛸᲈ = ᲇᛲᛲᛳ(context, r9, typedArray2.getResourceId(6, 0));
        }
        r10.ᲈᛴᛱᲇ();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = ᛵᛸᛸᛵ.ᲈᛴᛱᲇ;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            ᲁᛴᛱᛵ r6 = new ᲁᛴᛱᛵ(context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            ᲀᛵᛵᲁ(context, r6);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            r6.ᲈᛴᛱᲇ();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        ᲁᛴᛱᛵ r7 = new ᲁᛴᛱᛵ(context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        ᲀᛵᛵᲁ(context, r7);
        r7.ᲈᛴᛱᲇ();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.ᲁᲈᛳᛸ;
        if (typeface != null) {
            if (this.ᛷᲈᛸᲀ == -1) {
                textView.setTypeface(typeface, this.ᲀᛵᛵᲁ);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            ᲈᛴᲇᲇ.ᛸᛲᛵᲁ(textView, string);
        }
        if (string2 != null) {
            ᛸᛵᛷᛲ.ᲈᛵᲇᛶ(textView, ᛸᛵᛷᛲ.ᛶᛴᛵᲁ(string2));
        }
        ᛷᛲᲈᲇ r11 = this.ᛸᛳᛱᛷ;
        Context context3 = r11.ᲁᲈᲁᛶ;
        int[] iArr3 = ᛵᛸᛸᛵ.ᛸᛳᛱᛷ;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = r11.ᛲᛲᛸᲈ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            r11.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i2 = 0;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            i2 = 0;
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr4[i4] = typedArrayObtainTypedArray.getDimensionPixelSize(i4, -1);
                }
                int[] iArr5 = ᛷᛲᲈᲇ.ᛶᛴᛵᲁ(iArr4);
                r11.ᲇᛸᛵᛶ = iArr5;
                int length2 = iArr5.length;
                boolean z5 = length2 > 0;
                r11.ᛴᛱᛲᛵ = z5;
                if (z5) {
                    r11.ᛶᛴᛵᲁ = 1;
                    r11.ᲇᛲᛲᛳ = iArr5[0];
                    r11.ᛸᛲᛵᲁ = iArr5[length2 - 1];
                    r11.ᲈᛵᲇᛶ = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!r11.ᲈᛵᲇᛶ()) {
            r11.ᛶᛴᛵᲁ = i2;
        } else if (r11.ᛶᛴᛵᲁ == 1) {
            if (!r11.ᛴᛱᛲᛵ) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i3 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i3 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i3, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= 0.0f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                r11.ᛶᛴᛵᲁ = 1;
                r11.ᲇᛲᛲᛳ = dimension2;
                r11.ᛸᛲᛵᲁ = dimension3;
                r11.ᲈᛵᲇᛶ = dimension;
                r11.ᛴᛱᛲᛵ = i2;
            }
            if (r11.ᲈᛵᲇᛶ() && r11.ᛶᛴᛵᲁ == 1 && (!r11.ᛴᛱᛲᛵ || r11.ᲇᛸᛵᛶ.length == 0)) {
                int iFloor = ((int) Math.floor((r11.ᛸᛲᛵᲁ - r11.ᲇᛲᛲᛳ) / r11.ᲈᛵᲇᛶ)) + 1;
                int[] iArr6 = new int[iFloor];
                for (int i5 = 0; i5 < iFloor; i5++) {
                    iArr6[i5] = Math.round((i5 * r11.ᲈᛵᲇᛶ) + r11.ᲇᛲᛲᛳ);
                }
                r11.ᲇᛸᛵᛶ = ᛷᛲᲈᲇ.ᛶᛴᛵᲁ(iArr6);
            }
        }
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        if (r11.ᛶᛴᛵᲁ != 0) {
            int[] iArr7 = r11.ᲇᛸᛵᛶ;
            if (iArr7.length > 0) {
                if (ᲈᛴᲇᲇ.ᛶᛴᛵᲁ(textView) != -1.0f) {
                    ᲈᛴᲇᲇ.ᲈᛵᲇᛶ(textView, Math.round(r11.ᲇᛲᛲᛳ), Math.round(r11.ᛸᛲᛵᲁ), Math.round(r11.ᲈᛵᲇᛶ), 0);
                } else {
                    ᲈᛴᲇᲇ.ᲇᛲᛲᛳ(textView, iArr7, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawable = resourceId4 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawable2 = resourceId5 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawable3 = resourceId6 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawable4 = resourceId7 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawable5 = resourceId8 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawable6 = resourceId9 != -1 ? r9.ᲈᛵᲇᛶ(context, resourceId9) : null;
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArr = ᛳᲀᛲᲈ.ᛶᛴᛵᲁ(textView);
            if (drawable5 == null) {
                drawable5 = drawableArr[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArr[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArr[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArr[3];
            }
            ᛳᲀᛲᲈ.ᲈᛵᲇᛶ(textView, drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            Drawable[] drawableArr2 = ᛳᲀᛲᲈ.ᛶᛴᛵᲁ(textView);
            Drawable drawable7 = drawableArr2[0];
            if (drawable7 == null && drawableArr2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawable == null) {
                    drawable = compoundDrawables[0];
                }
                if (drawable2 == null) {
                    drawable2 = compoundDrawables[1];
                }
                if (drawable3 == null) {
                    drawable3 = compoundDrawables[2];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            } else {
                if (drawable2 == null) {
                    drawable2 = drawableArr2[1];
                }
                Drawable drawable8 = drawableArr2[2];
                if (drawable4 == null) {
                    drawable4 = drawableArr2[3];
                }
                ᛳᲀᛲᲈ.ᲈᛵᲇᛶ(textView, drawable7, drawable2, drawable8, drawable4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            if (dimensionPixelSize < 0) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            textView.setFirstBaselineToTopHeight(dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            if (dimensionPixelSize2 < 0) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            int i6 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
            if (dimensionPixelSize2 > Math.abs(i6)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize2 - i6);
            }
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 < 0) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            int fontMetricsInt2 = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt2) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt2, 1.0f);
            }
        }
    }

    public final void ᛶᛴᛵᲁ(Drawable drawable, ᲈᛲᛶ r3) {
        if (drawable == null || r3 == null) {
            return;
        }
        int[] drawableState = this.ᛶᛴᛵᲁ.getDrawableState();
        PorterDuff.Mode mode = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
        ᛱᛶᛶᲇ.ᛸᛳᛱᛷ(drawable, r3, drawableState);
    }

    public final ColorStateList ᛸᛲᛵᲁ() {
        ᲈᛲᛶ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            return (ColorStateList) r0.ᲇᛲᛲᛳ;
        }
        return null;
    }

    public final void ᛸᛳᛱᛷ(PorterDuff.Mode mode) {
        ᲈᛲᛶ r0 = this.ᲁᲈᲁᛶ;
        if (r0 == null) {
            r0 = new ᲈᛲᛶ();
            this.ᲁᲈᲁᛶ = r0;
        }
        ᲈᛲᛶ r1 = r0;
        r0.ᛸᛲᛵᲁ = mode;
        r0.ᛶᛴᛵᲁ = mode != null;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r1;
        this.ᛸᛲᛵᲁ = r1;
        this.ᲇᛸᛵᛶ = r1;
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r1;
    }

    public final void ᲀᛵᛵᲁ(Context context, ᲁᛴᛱᛵ r11) {
        String string;
        int i = this.ᲀᛵᛵᲁ;
        TypedArray typedArray = (TypedArray) r11.ᛲᛲᛸᲈ;
        this.ᲀᛵᛵᲁ = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.ᛷᲈᛸᲀ = i2;
        if (i2 != -1) {
            this.ᲀᛵᛵᲁ &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.ᛶᛲᲁᲀ = false;
                int i3 = typedArray.getInt(1, 1);
                if (i3 == 1) {
                    this.ᲁᲈᛳᛸ = Typeface.SANS_SERIF;
                    return;
                } else if (i3 == 2) {
                    this.ᲁᲈᛳᛸ = Typeface.SERIF;
                    return;
                } else {
                    if (i3 == 3) {
                        this.ᲁᲈᛳᛸ = Typeface.MONOSPACE;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.ᲁᲈᛳᛸ = null;
        int i4 = typedArray.hasValue(12) ? 12 : 10;
        int i5 = this.ᛷᲈᛸᲀ;
        int i6 = this.ᲀᛵᛵᲁ;
        if (!context.isRestricted()) {
            try {
                Typeface typeface = r11.ᲁᛵᲀᛵ(i4, this.ᲀᛵᛵᲁ, new ᲈᲀᲇᲀ(this, i5, i6, new WeakReference(this.ᛶᛴᛵᲁ)));
                if (typeface != null) {
                    if (this.ᛷᲈᛸᲀ != -1) {
                        this.ᲁᲈᛳᛸ = ᛷᛵᲈᛲ.ᛶᛴᛵᲁ(Typeface.create(typeface, 0), this.ᛷᲈᛸᲀ, (this.ᲀᛵᛵᲁ & 2) != 0);
                    } else {
                        this.ᲁᲈᛳᛸ = typeface;
                    }
                }
                this.ᛶᛲᲁᲀ = this.ᲁᲈᛳᛸ == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.ᲁᲈᛳᛸ != null || (string = typedArray.getString(i4)) == null) {
            return;
        }
        if (this.ᛷᲈᛸᲀ != -1) {
            this.ᲁᲈᛳᛸ = ᛷᛵᲈᛲ.ᛶᛴᛵᲁ(Typeface.create(string, 0), this.ᛷᲈᛸᲀ, (this.ᲀᛵᛵᲁ & 2) != 0);
        } else {
            this.ᲁᲈᛳᛸ = Typeface.create(string, this.ᲀᛵᛵᲁ);
        }
    }

    public final void ᲁᲈᲁᛶ(ColorStateList colorStateList) {
        ᲈᛲᛶ r0 = this.ᲁᲈᲁᛶ;
        if (r0 == null) {
            r0 = new ᲈᛲᛶ();
            this.ᲁᲈᲁᛶ = r0;
        }
        ᲈᛲᛶ r1 = r0;
        r0.ᲇᛲᛲᛳ = colorStateList;
        r0.ᲈᛵᲇᛶ = colorStateList != null;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r1;
        this.ᛸᛲᛵᲁ = r1;
        this.ᲇᛸᛵᛶ = r1;
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r1;
    }

    public final PorterDuff.Mode ᲇᛸᛵᛶ() {
        ᲈᛲᛶ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            return (PorterDuff.Mode) r0.ᛸᛲᛵᲁ;
        }
        return null;
    }

    public final void ᲈᛵᲇᛶ() {
        ᲈᛲᛶ r0 = this.ᲈᛵᲇᛶ;
        TextView textView = this.ᛶᛴᛵᲁ;
        if (r0 != null || this.ᲇᛲᛲᛳ != null || this.ᛸᛲᛵᲁ != null || this.ᲇᛸᛵᛶ != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            ᛶᛴᛵᲁ(compoundDrawables[0], this.ᲈᛵᲇᛶ);
            ᛶᛴᛵᲁ(compoundDrawables[1], this.ᲇᛲᛲᛳ);
            ᛶᛴᛵᲁ(compoundDrawables[2], this.ᛸᛲᛵᲁ);
            ᛶᛴᛵᲁ(compoundDrawables[3], this.ᲇᛸᛵᛶ);
        }
        if (this.ᛴᛱᛲᛵ == null && this.ᛲᛲᛸᲈ == null) {
            return;
        }
        Drawable[] drawableArr = ᛳᲀᛲᲈ.ᛶᛴᛵᲁ(textView);
        ᛶᛴᛵᲁ(drawableArr[0], this.ᛴᛱᛲᛵ);
        ᛶᛴᛵᲁ(drawableArr[2], this.ᛲᛲᛸᲈ);
    }
}
