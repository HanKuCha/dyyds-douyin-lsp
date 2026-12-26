package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import yyds.ᲀᛵᛴᛶ;
import yyds.ᲁᛴᲇᛸ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class BottomSheetBehavior<V extends View> extends ᲀᛵᛴᛶ {
    public final boolean ᛲᛲᛸᲈ;
    public boolean ᛸᛳᛱᛷ;
    public final byte ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        byte b;
        byte b2;
        byte b3;
        int i;
        this.ᛲᛲᛸᲈ = true;
        this.ᲀᛵᛵᲁ = (byte) 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᲁᛴᲇᛸ.ᛶᛴᛵᲁ);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(2);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            ᛵᛸᛵᛴ(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        } else {
            ᛵᛸᛵᛴ(i);
        }
        typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        if (this.ᛲᛲᛸᲈ != z) {
            this.ᛲᛲᛸᲈ = z;
            if (z && (b3 = this.ᲀᛵᛵᲁ) == 6) {
                b2 = b3;
                b = 3;
            } else {
                b = this.ᲀᛵᛵᲁ;
                b2 = b;
            }
            if (b2 != b) {
                this.ᲀᛵᛵᲁ = b;
                throw null;
            }
        }
        typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void ᛵᛸᛵᛴ(int i) {
        boolean z = this.ᛸᛳᛱᛷ;
        if (i == -1) {
            if (z) {
                return;
            }
            this.ᛸᛳᛱᛷ = true;
        } else if (z || this.ᲁᲈᲁᛶ != i) {
            this.ᛸᛳᛱᛷ = false;
            this.ᲁᲈᲁᛶ = Math.max(0, i);
        }
    }

    public BottomSheetBehavior() {
        this.ᛲᛲᛸᲈ = true;
        this.ᲀᛵᛵᲁ = (byte) 4;
    }
}
