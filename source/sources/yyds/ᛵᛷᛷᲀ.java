package yyds;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷᛷᲀ extends ViewGroup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛷᛷᲀ(Context context) {
        super(context, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403501367791616L);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404244397133824L);
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404214332362752L);
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int iMax = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403875029946368L);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (paddingLeft2 > getPaddingLeft() && paddingLeft2 + measuredWidth > paddingLeft) {
                    paddingLeft2 = getPaddingLeft();
                    paddingTop += iMax;
                    iMax = 0;
                }
                int i6 = marginLayoutParams.leftMargin + paddingLeft2;
                int i7 = marginLayoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, childAt.getMeasuredWidth() + i6, childAt.getMeasuredHeight() + i7);
                paddingLeft2 += measuredWidth;
                iMax = Math.max(iMax, measuredHeight);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ᛵᛷᛷᲀ r7;
        int i3;
        int i4;
        int size = View.MeasureSpec.getMode(i) == 0 ? Integer.MAX_VALUE : (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childCount = getChildCount();
        int i5 = 0;
        int iMax = 0;
        int i6 = 0;
        int iMax2 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                r7 = this;
                i3 = i;
                i4 = i2;
                r7.measureChildWithMargins(childAt, i3, 0, i4, 0);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403535727529984L);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i6 <= 0 || i6 + measuredWidth <= size) {
                    i6 += measuredWidth;
                    iMax2 = Math.max(iMax2, measuredHeight);
                } else {
                    paddingBottom += iMax2;
                    iMax = Math.max(iMax, i6);
                    i6 = measuredWidth;
                    iMax2 = measuredHeight;
                }
            } else {
                r7 = this;
                i3 = i;
                i4 = i2;
            }
            i5++;
            this = r7;
            i = i3;
            i2 = i4;
        }
        ᛵᛷᛷᲀ r8 = this;
        r8.setMeasuredDimension(View.resolveSize(r8.getPaddingRight() + r8.getPaddingLeft() + Math.max(iMax, i6), i), View.resolveSize(paddingBottom + iMax2, i2));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }
}
