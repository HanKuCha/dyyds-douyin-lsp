package yyds;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲁᛴ extends ᛷᲀᛸᛶ implements ᛵᛴᛴᛷ {
    public final Window ᛲᛴᲁᛷ;
    public boolean ᛵᛷᛶ;
    public boolean ᛸᛳᛶᲁ;
    public boolean ᲁᛵᲀᛵ;
    public final ᛳᛷᲀᛴ ᲇᲈᛱᛵ;
    public boolean ᲈᛶᛱᛳ;

    public ᛲᛴᲁᛴ(Context context, Window window) {
        super(context);
        this.ᛲᛴᲁᛷ = window;
        this.ᲇᲈᛱᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(ᛱᛱᛱᛵ.ᛶᛴᛵᲁ);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(this, this);
        ᛸᛴᲀᲈ.ᲁᲈᛳᛸ(this, new ᛲᛴᛶᲀ(this));
    }

    @Override // yyds.ᛷᲀᛸᛶ
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.ᲈᛶᛱᛳ;
    }

    @Override // yyds.ᛷᲀᛸᛶ
    public final void ᛶᛴᛵᲁ(ᛶᲁᲀᲁ r7, int i) {
        r7.ᲇᛳᛸᛱ(1735448596);
        byte b = 4;
        int i2 = (r7.ᲁᲈᲁᛶ(this) ? 4 : 2) | i;
        if (r7.ᛶᛵ(i2 & 1, (i2 & 3) != 2)) {
            ((ᛶᲀᲇᲁ) this.ᲇᲈᛱᛵ.getValue()).ᛴᛱᛲᛵ(r7, 0);
        } else {
            r7.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r8 = r7.ᛸᛳᛶᲁ();
        if (r8 != null) {
            r8.ᛸᛲᛵᲁ = new ᛳᛱᲈᛳ(this, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // yyds.ᛷᲀᛸᛶ
    public final void ᛸᛳᛱᛷ(int i, int i2) {
        int i3;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.ᛸᛳᛱᛷ(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        Window window = this.ᛲᛴᲁᛷ;
        if (mode != Integer.MIN_VALUE || this.ᛵᛷᛶ || window.getAttributes().height != -2) {
            i3 = size2;
        } else if (!this.ᛸᛳᛶᲁ) {
            i3 = size2 + 1;
        } else if (Build.VERSION.SDK_INT < 32) {
            i3 = ᛸᲁᛲᲁ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(window);
        } else {
            i3 = size2;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i4 = size - paddingRight;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = i3 - paddingBottom;
        int i6 = i5 >= 0 ? i5 : 0;
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 != 0) {
            i = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
        }
        childAt.measure(i, i2);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        if (mode != Integer.MIN_VALUE) {
            iMin = mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2;
        } else {
            iMin = Math.min(size2, childAt.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, iMin);
        if (this.ᛸᛳᛶᲁ || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.ᛵᛷᛶ) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // yyds.ᛷᲀᛸᛶ
    public final void ᲁᲈᲁᛶ(int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i5 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i6 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r7) {
        if (!this.ᛸᛳᛶᲁ) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return r7.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ(iMax, iMax2, iMax3, iMax4);
            }
        }
        return r7;
    }
}
