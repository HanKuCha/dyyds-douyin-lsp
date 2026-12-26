package com.android.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import yyds.ᛴᲁᛵᛴ;
import yyds.ᛶᲇᛸᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class CustomRecyclerView extends ᛶᲇᛸᛵ {
    public int ᛲᛱᛴᛸ;

    public CustomRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᛲᛱᛴᛸ = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛴᲁᛵᛴ.ᛶᛴᛵᲁ);
            this.ᛲᛱᛴᛸ = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // yyds.ᛶᲇᛸᛵ, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.ᛲᛱᛴᛸ > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode == 0 || size > this.ᛲᛱᛴᛸ) {
                i2 = View.MeasureSpec.makeMeasureSpec(this.ᛲᛱᛴᛸ, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setMaxHeight(int i) {
        this.ᛲᛱᛴᛸ = i;
        requestLayout();
    }

    public CustomRecyclerView(Context context) {
        super(context, null);
        this.ᛲᛱᛴᛸ = -1;
    }
}
