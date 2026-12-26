package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛶᲇᲇ {
    public static final ThreadLocal ᛶᛴᛵᲁ = new ThreadLocal();
    public static final int[] ᲈᛵᲇᛶ = {-16842910};
    public static final int[] ᲇᛲᛲᛳ = {R.attr.state_focused};
    public static final int[] ᛸᛲᛵᲁ = {R.attr.state_pressed};
    public static final int[] ᲇᛸᛵᛶ = {R.attr.state_checked};
    public static final int[] ᛴᛱᛲᛵ = new int[0];
    public static final int[] ᛲᛲᛸᲈ = new int[1];

    public static void ᛶᛴᛵᲁ(Context context, View view) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ᛵᛸᛸᛵ.ᲀᛵᛵᲁ);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList ᛸᛲᛵᲁ(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = ᛲᛲᛸᲈ;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int ᲇᛲᛲᛳ(Context context, int i) {
        int[] iArr = ᛲᛲᛸᲈ;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int ᲈᛵᲇᛶ(Context context, int i) {
        ColorStateList colorStateList = ᛸᛲᛵᲁ(context, i);
        if (colorStateList != null && colorStateList.isStateful()) {
            return colorStateList.getColorForState(ᲈᛵᲇᛶ, colorStateList.getDefaultColor());
        }
        ThreadLocal threadLocal = ᛶᛴᛵᲁ;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        int i2 = ᲇᛲᛲᛳ(context, i);
        int iRound = Math.round(Color.alpha(i2) * f);
        int i3 = ᛶᛸᛴᲇ.ᛶᛴᛵᲁ;
        if (iRound >= 0 && iRound <= 255) {
            return (i2 & 16777215) | (iRound << 24);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("alpha must be between 0 and 255.");
        return 0;
    }
}
