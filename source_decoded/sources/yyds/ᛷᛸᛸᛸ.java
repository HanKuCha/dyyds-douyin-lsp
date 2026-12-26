package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛸᛸᛸ extends ViewGroup {
    public int ᛲᛲᛸᲈ;
    public int[] ᛲᛴᲁᛷ;
    public boolean ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public int[] ᲁᛱᲇᛳ;
    public int ᲁᛵᲀᛵ;
    public float ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public Drawable ᲇᲈᛱᛵ;
    public int ᲈᛶᛱᛳ;

    public ᛷᛸᛸᛸ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = 0;
        this.ᲀᛵᛵᲁ = 8388659;
        int[] iArr = ᛵᛸᛸᛵ.ᲁᛱᲇᛳ;
        ᲁᛴᛱᛵ r3 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) r3.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = (TypedArray) r3.ᛲᛲᛸᲈ;
        int i2 = typedArray2.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArray2.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = typedArray2.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.ᲁᲈᛳᛸ = typedArray2.getFloat(4, -1.0f);
        this.ᛲᛲᛸᲈ = typedArray2.getInt(3, -1);
        this.ᛶᛲᲁᲀ = typedArray2.getBoolean(7, false);
        setDividerDrawable(r3.ᛵᛷᛶ(5));
        this.ᲁᛵᲀᛵ = typedArray2.getInt(8, 0);
        this.ᲈᛶᛱᛳ = typedArray2.getDimensionPixelSize(6, 0);
        r3.ᲈᛴᛱᲇ();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ᲈᛲᲁᛴ;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.ᛲᛲᛸᲈ < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.ᛲᛲᛸᲈ;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.ᛲᛲᛸᲈ == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.ᲁᲈᲁᛶ;
        if (this.ᛸᛳᛱᛷ == 1 && (i = this.ᲀᛵᛵᲁ & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.ᛷᲈᛸᲀ) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.ᛷᲈᛸᲀ;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((ᲈᛲᲁᛴ) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.ᛲᛲᛸᲈ;
    }

    public Drawable getDividerDrawable() {
        return this.ᲇᲈᛱᛵ;
    }

    public int getDividerPadding() {
        return this.ᲈᛶᛱᛳ;
    }

    public int getDividerWidth() {
        return this.ᛵᛷᛶ;
    }

    public int getGravity() {
        return this.ᲀᛵᛵᲁ;
    }

    public int getOrientation() {
        return this.ᛸᛳᛱᛷ;
    }

    public int getShowDividers() {
        return this.ᲁᛵᲀᛵ;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        int bottom;
        if (this.ᲇᲈᛱᛵ != null) {
            int i2 = 0;
            if (this.ᛸᛳᛱᛷ == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i2 < virtualChildCount) {
                    View childAt = getChildAt(i2);
                    if (childAt != null && childAt.getVisibility() != 8 && ᲁᲈᲁᛶ(i2)) {
                        ᲇᛲᛲᛳ((childAt.getTop() - ((LinearLayout.LayoutParams) ((ᲈᛲᲁᛴ) childAt.getLayoutParams())).topMargin) - this.ᛸᛳᛶᲁ, canvas);
                    }
                    i2++;
                }
                if (ᲁᲈᲁᛶ(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.ᛸᛳᛶᲁ;
                    } else {
                        bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((ᲈᛲᲁᛴ) childAt2.getLayoutParams())).bottomMargin;
                    }
                    ᲇᛲᛲᛳ(bottom, canvas);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean z = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(this);
            while (i2 < virtualChildCount2) {
                View childAt3 = getChildAt(i2);
                if (childAt3 != null && childAt3.getVisibility() != 8 && ᲁᲈᲁᛶ(i2)) {
                    ᲈᛲᲁᛴ r6 = (ᲈᛲᲁᛴ) childAt3.getLayoutParams();
                    ᛸᛲᛵᲁ(z ? childAt3.getRight() + ((LinearLayout.LayoutParams) r6).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) r6).leftMargin) - this.ᛵᛷᛶ, canvas);
                }
                i2++;
            }
            if (ᲁᲈᲁᛶ(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 != null) {
                    ᲈᛲᲁᛴ r1 = (ᲈᛲᲁᛴ) childAt4.getLayoutParams();
                    if (z) {
                        left = childAt4.getLeft() - ((LinearLayout.LayoutParams) r1).leftMargin;
                        i = this.ᛵᛷᛶ;
                        right = left - i;
                    } else {
                        right = childAt4.getRight() + ((LinearLayout.LayoutParams) r1).rightMargin;
                    }
                } else if (z) {
                    right = getPaddingLeft();
                } else {
                    left = getWidth() - getPaddingRight();
                    i = this.ᛵᛷᛶ;
                    right = left - i;
                }
                ᛸᛲᛵᲁ(right, canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:76:0x019f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a4  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        int i12;
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int i16 = 8;
        char c = 2;
        if (this.ᛸᛳᛱᛷ == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i17 = i3 - i;
            int paddingRight = i17 - getPaddingRight();
            int paddingRight2 = (i17 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i18 = this.ᲀᛵᛵᲁ;
            int i19 = i18 & 112;
            int i20 = i18 & 8388615;
            if (i19 != 16) {
                paddingTop = i19 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.ᛷᲈᛸᲀ;
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.ᛷᲈᛸᲀ) / 2);
            }
            int i21 = 0;
            while (i21 < virtualChildCount) {
                View childAt = getChildAt(i21);
                if (childAt != null && childAt.getVisibility() != i16) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    ᲈᛲᲁᛴ r15 = (ᲈᛲᲁᛴ) childAt.getLayoutParams();
                    int i22 = ((LinearLayout.LayoutParams) r15).gravity;
                    if (i22 < 0) {
                        i22 = i20;
                    }
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i22, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i15 = ((LinearLayout.LayoutParams) r15).leftMargin + paddingLeft2;
                        } else {
                            i13 = paddingRight - measuredWidth;
                            i14 = ((LinearLayout.LayoutParams) r15).rightMargin;
                        }
                        if (ᲁᲈᲁᛶ(i21)) {
                            paddingTop += this.ᛸᛳᛶᲁ;
                        }
                        int i23 = paddingTop + ((LinearLayout.LayoutParams) r15).topMargin;
                        childAt.layout(i15, i23, measuredWidth + i15, i23 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) r15).bottomMargin + i23;
                    } else {
                        i13 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) r15).leftMargin;
                        i14 = ((LinearLayout.LayoutParams) r15).rightMargin;
                    }
                    i15 = i13 - i14;
                    if (ᲁᲈᲁᛶ(i21)) {
                        paddingTop += this.ᛸᛳᛶᲁ;
                    }
                    int i24 = paddingTop + ((LinearLayout.LayoutParams) r15).topMargin;
                    childAt.layout(i15, i24, measuredWidth + i15, i24 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) r15).bottomMargin + i24;
                }
                i21++;
                c = c;
                i16 = 8;
            }
            return;
        }
        boolean z2 = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(this);
        int paddingTop2 = getPaddingTop();
        int i25 = i4 - i2;
        int paddingBottom = i25 - getPaddingBottom();
        int paddingBottom2 = (i25 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i26 = this.ᲀᛵᛵᲁ;
        int i27 = 8388615 & i26;
        int i28 = i26 & 112;
        boolean z3 = this.ᛴᛱᛲᛵ;
        int[] iArr = this.ᲁᛱᲇᛳ;
        int[] iArr2 = this.ᛲᛴᲁᛷ;
        WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i27, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.ᛷᲈᛸᲀ;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.ᛷᲈᛸᲀ) / 2);
        }
        if (z2) {
            i6 = virtualChildCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i29 = 0;
        while (i29 < virtualChildCount2) {
            int i30 = (i5 * i29) + i6;
            View childAt2 = getChildAt(i30);
            if (childAt2 == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    ᲈᛲᲁᛴ r1 = (ᲈᛲᲁᛴ) childAt2.getLayoutParams();
                    int i31 = paddingLeft;
                    if (z3) {
                        i8 = paddingTop2;
                        baseline = ((LinearLayout.LayoutParams) r1).height != -1 ? childAt2.getBaseline() : -1;
                        i9 = ((LinearLayout.LayoutParams) r1).gravity;
                        if (i9 < 0) {
                            i9 = i28;
                        }
                        i10 = i9 & 112;
                        if (i10 != 16) {
                            if (i10 != 48) {
                                i11 = i8 + ((LinearLayout.LayoutParams) r1).topMargin;
                                if (baseline != -1) {
                                    i11 = (iArr[1] - baseline) + i11;
                                }
                            } else if (i10 != 80) {
                                i11 = i8;
                            } else {
                                i11 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) r1).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                                }
                            }
                            if (ᲁᲈᲁᛶ(i30)) {
                                i12 = i31 + this.ᛵᛷᛶ;
                            } else {
                                i12 = i31;
                            }
                            int i32 = i12 + ((LinearLayout.LayoutParams) r1).leftMargin;
                            childAt2.layout(i32, i11, i32 + measuredWidth2, i11 + measuredHeight3);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) r1).rightMargin + i32;
                        } else {
                            i11 = ((paddingBottom2 - measuredHeight3) / 2) + i8 + ((LinearLayout.LayoutParams) r1).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) r1).bottomMargin;
                        }
                        i11 -= measuredHeight;
                        if (ᲁᲈᲁᛶ(i30)) {
                            i12 = i31 + this.ᛵᛷᛶ;
                        } else {
                            i12 = i31;
                        }
                        int i33 = i12 + ((LinearLayout.LayoutParams) r1).leftMargin;
                        childAt2.layout(i33, i11, i33 + measuredWidth2, i11 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) r1).rightMargin + i33;
                    } else {
                        i8 = paddingTop2;
                    }
                    i9 = ((LinearLayout.LayoutParams) r1).gravity;
                    if (i9 < 0) {
                        i9 = i28;
                    }
                    i10 = i9 & 112;
                    if (i10 != 16) {
                        if (i10 != 48) {
                            i11 = i8 + ((LinearLayout.LayoutParams) r1).topMargin;
                            if (baseline != -1) {
                                i11 = (iArr[1] - baseline) + i11;
                            }
                        } else if (i10 != 80) {
                            i11 = i8;
                        } else {
                            i11 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) r1).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (ᲁᲈᲁᛶ(i30)) {
                            i12 = i31 + this.ᛵᛷᛶ;
                        } else {
                            i12 = i31;
                        }
                        int i34 = i12 + ((LinearLayout.LayoutParams) r1).leftMargin;
                        childAt2.layout(i34, i11, i34 + measuredWidth2, i11 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) r1).rightMargin + i34;
                    } else {
                        i11 = ((paddingBottom2 - measuredHeight3) / 2) + i8 + ((LinearLayout.LayoutParams) r1).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) r1).bottomMargin;
                    }
                    i11 -= measuredHeight;
                    if (ᲁᲈᲁᛶ(i30)) {
                        i12 = i31 + this.ᛵᛷᛶ;
                    } else {
                        i12 = i31;
                    }
                    int i35 = i12 + ((LinearLayout.LayoutParams) r1).leftMargin;
                    childAt2.layout(i35, i11, i35 + measuredWidth2, i11 + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) r1).rightMargin + i35;
                }
                i29++;
                i6 = i7;
                paddingTop2 = i8;
            }
            i8 = paddingTop2;
            i29++;
            i6 = i7;
            paddingTop2 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:221:0x04be  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:226:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:230:0x0501  */
    /* JADX WARN: Code duplicated, block: B:236:0x0511  */
    /* JADX WARN: Code duplicated, block: B:239:0x0518 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x051a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0521 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x0523  */
    /* JADX WARN: Code duplicated, block: B:348:0x0742  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0137  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int iMax;
        int i6;
        int baseline;
        int i7;
        int i8;
        int i9;
        int[] iArr2;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        ᲈᛲᲁᛴ r14;
        View view;
        int i12;
        int[] iArr3;
        int i13;
        int i14;
        boolean z3;
        int i15;
        int measuredHeight;
        boolean z4;
        boolean z5;
        int iMax2;
        int i16;
        int baseline2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z6;
        int i22;
        int i23;
        int i24;
        View view2;
        boolean z7;
        ᛷᛸᛸᛸ r0 = this;
        int i25 = -2;
        int iMax3 = 0;
        int i26 = 1073741824;
        int i27 = 8;
        if (r0.ᛸᛳᛱᛷ == 1) {
            r0.ᛷᲈᛸᲀ = 0;
            int virtualChildCount = r0.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i28 = r0.ᛲᛲᛸᲈ;
            boolean z8 = r0.ᛶᛲᲁᲀ;
            int i29 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z9 = false;
            int i30 = 0;
            boolean z10 = false;
            boolean z11 = true;
            float f = 0.0f;
            int iMax6 = 0;
            while (i29 < virtualChildCount) {
                int i31 = mode;
                View childAt = r0.getChildAt(i29);
                if (childAt == null) {
                    r0.ᛷᲈᛸᲀ = r0.ᛷᲈᛸᲀ;
                } else {
                    if (childAt.getVisibility() != i27) {
                        if (r0.ᲁᲈᲁᛶ(i29)) {
                            r0.ᛷᲈᛸᲀ += r0.ᛸᛳᛶᲁ;
                        }
                        ᲈᛲᲁᛴ r11 = (ᲈᛲᲁᛴ) childAt.getLayoutParams();
                        float f2 = ((LinearLayout.LayoutParams) r11).weight;
                        f += f2;
                        if (mode2 == i26 && ((LinearLayout.LayoutParams) r11).height == 0 && f2 > 0.0f) {
                            int i32 = r0.ᛷᲈᛸᲀ;
                            r0.ᛷᲈᛸᲀ = Math.max(i32, ((LinearLayout.LayoutParams) r11).topMargin + i32 + ((LinearLayout.LayoutParams) r11).bottomMargin);
                            view2 = childAt;
                            i21 = mode2;
                            i22 = i28;
                            z6 = z8;
                            i23 = i29;
                            z9 = true;
                            i24 = i31;
                        } else {
                            if (((LinearLayout.LayoutParams) r11).height != 0 || f2 <= 0.0f) {
                                i20 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) r11).height = i25;
                                i20 = 0;
                            }
                            i21 = mode2;
                            z6 = z8;
                            i22 = i28;
                            i23 = i29;
                            i24 = i31;
                            r0.measureChildWithMargins(childAt, i, 0, i2, f == 0.0f ? r0.ᛷᲈᛸᲀ : 0);
                            if (i20 != Integer.MIN_VALUE) {
                                ((LinearLayout.LayoutParams) r11).height = i20;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i33 = r0.ᛷᲈᛸᲀ;
                            view2 = childAt;
                            r0.ᛷᲈᛸᲀ = Math.max(i33, i33 + measuredHeight2 + ((LinearLayout.LayoutParams) r11).topMargin + ((LinearLayout.LayoutParams) r11).bottomMargin);
                            if (z6) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i22 >= 0 && i22 == i23 + 1) {
                            r0.ᲁᲈᲁᛶ = r0.ᛷᲈᛸᲀ;
                        }
                        if (i23 < i22 && ((LinearLayout.LayoutParams) r11).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i24 == 1073741824 || ((LinearLayout.LayoutParams) r11).width != -1) {
                            z7 = false;
                        } else {
                            z7 = true;
                            z10 = true;
                        }
                        int i34 = ((LinearLayout.LayoutParams) r11).leftMargin + ((LinearLayout.LayoutParams) r11).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i34;
                        iMax3 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z12 = z7;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i30, measuredState);
                        if (z11) {
                            i30 = iCombineMeasuredStates;
                            boolean z13 = ((LinearLayout.LayoutParams) r11).width == -1;
                            if (((LinearLayout.LayoutParams) r11).weight > 0.0f) {
                                if (!z12) {
                                    i34 = measuredWidth;
                                }
                                iMax5 = Math.max(iMax5, i34);
                            } else {
                                if (!z12) {
                                    i34 = measuredWidth;
                                }
                                iMax4 = Math.max(iMax4, i34);
                            }
                            z11 = z13;
                        } else {
                            i30 = iCombineMeasuredStates;
                        }
                        if (((LinearLayout.LayoutParams) r11).weight > 0.0f) {
                            if (!z12) {
                                i34 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i34);
                        } else {
                            if (!z12) {
                                i34 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i34);
                        }
                        z11 = z13;
                    }
                    i29 = i23 + 1;
                    i28 = i22;
                    mode = i24;
                    z8 = z6;
                    mode2 = i21;
                    i25 = -2;
                    i26 = 1073741824;
                    i27 = 8;
                }
                i21 = mode2;
                i22 = i28;
                z6 = z8;
                i23 = i29;
                i24 = i31;
                i29 = i23 + 1;
                i28 = i22;
                mode = i24;
                z8 = z6;
                mode2 = i21;
                i25 = -2;
                i26 = 1073741824;
                i27 = 8;
            }
            int i35 = mode;
            int i36 = mode2;
            boolean z14 = z8;
            int i37 = i30;
            int i38 = i2;
            if (r0.ᛷᲈᛸᲀ > 0 && r0.ᲁᲈᲁᛶ(virtualChildCount)) {
                r0.ᛷᲈᛸᲀ += r0.ᛸᛳᛶᲁ;
            }
            if (z14 && (i36 == Integer.MIN_VALUE || i36 == 0)) {
                r0.ᛷᲈᛸᲀ = 0;
                for (int i39 = 0; i39 < virtualChildCount; i39++) {
                    View childAt2 = r0.getChildAt(i39);
                    if (childAt2 == null) {
                        r0.ᛷᲈᛸᲀ = r0.ᛷᲈᛸᲀ;
                    } else if (childAt2.getVisibility() != 8) {
                        ᲈᛲᲁᛴ r7 = (ᲈᛲᲁᛴ) childAt2.getLayoutParams();
                        int i40 = r0.ᛷᲈᛸᲀ;
                        r0.ᛷᲈᛸᲀ = Math.max(i40, i40 + iMax6 + ((LinearLayout.LayoutParams) r7).topMargin + ((LinearLayout.LayoutParams) r7).bottomMargin);
                    }
                }
            }
            int paddingBottom = r0.getPaddingBottom() + r0.getPaddingTop() + r0.ᛷᲈᛸᲀ;
            r0.ᛷᲈᛸᲀ = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, r0.getSuggestedMinimumHeight()), i38, 0);
            int i41 = (iResolveSizeAndState & 16777215) - r0.ᛷᲈᛸᲀ;
            if (z9 || (i41 != 0 && f > 0.0f)) {
                float f3 = r0.ᲁᲈᛳᛸ;
                if (f3 > 0.0f) {
                    f = f3;
                }
                r0.ᛷᲈᛸᲀ = 0;
                int iCombineMeasuredStates2 = i37;
                int i42 = 0;
                while (i42 < virtualChildCount) {
                    View childAt3 = r0.getChildAt(i42);
                    if (childAt3.getVisibility() == 8) {
                        i42 = i42;
                    } else {
                        ᲈᛲᲁᛴ r12 = (ᲈᛲᲁᛴ) childAt3.getLayoutParams();
                        float f4 = ((LinearLayout.LayoutParams) r12).weight;
                        if (f4 > 0.0f) {
                            int i43 = (int) ((i41 * f4) / f);
                            f -= f4;
                            i41 -= i43;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, r0.getPaddingRight() + r0.getPaddingLeft() + ((LinearLayout.LayoutParams) r12).leftMargin + ((LinearLayout.LayoutParams) r12).rightMargin, ((LinearLayout.LayoutParams) r12).width);
                            if (((LinearLayout.LayoutParams) r12).height == 0) {
                                i19 = 1073741824;
                                if (i36 == 1073741824) {
                                    if (i43 <= 0) {
                                        i43 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i43, 1073741824));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i19 = 1073741824;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i43;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i19));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i44 = ((LinearLayout.LayoutParams) r12).leftMargin + ((LinearLayout.LayoutParams) r12).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i44;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i35 != 1073741824) {
                            i18 = -1;
                            if (((LinearLayout.LayoutParams) r12).width == -1) {
                                measuredWidth2 = i44;
                            }
                        } else {
                            i18 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z15 = z11 && ((LinearLayout.LayoutParams) r12).width == i18;
                        int i45 = r0.ᛷᲈᛸᲀ;
                        r0.ᛷᲈᛸᲀ = Math.max(i45, childAt3.getMeasuredHeight() + i45 + ((LinearLayout.LayoutParams) r12).topMargin + ((LinearLayout.LayoutParams) r12).bottomMargin);
                        z11 = z15;
                    }
                    i42++;
                }
                r0.ᛷᲈᛸᲀ = r0.getPaddingBottom() + r0.getPaddingTop() + r0.ᛷᲈᛸᲀ;
                i37 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z14 && i36 != 1073741824) {
                    for (int i46 = 0; i46 < virtualChildCount; i46++) {
                        View childAt4 = r0.getChildAt(i46);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((ᲈᛲᲁᛴ) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824));
                        }
                    }
                }
            }
            if (z11 || i35 == 1073741824) {
                iMax4 = iMax3;
            }
            r0.setMeasuredDimension(View.resolveSizeAndState(Math.max(r0.getPaddingRight() + r0.getPaddingLeft() + iMax4, r0.getSuggestedMinimumWidth()), i, i37), iResolveSizeAndState);
            if (z10) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(r0.getMeasuredWidth(), 1073741824);
                int i47 = 0;
                while (i47 < virtualChildCount) {
                    View childAt5 = r0.getChildAt(i47);
                    if (childAt5.getVisibility() != 8) {
                        ᲈᛲᲁᛴ r6 = (ᲈᛲᲁᛴ) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) r6).width == -1) {
                            int i48 = ((LinearLayout.LayoutParams) r6).height;
                            ((LinearLayout.LayoutParams) r6).height = childAt5.getMeasuredHeight();
                            r0.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i38, 0);
                            ((LinearLayout.LayoutParams) r6).height = i48;
                        }
                    }
                    i47++;
                    i38 = i2;
                }
                return;
            }
            return;
        }
        int i49 = i;
        r0.ᛷᲈᛸᲀ = 0;
        int virtualChildCount2 = r0.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i49);
        int mode4 = View.MeasureSpec.getMode(i2);
        int[] iArr4 = r0.ᲁᛱᲇᛳ;
        if (iArr4 == null || (iArr = r0.ᛲᛴᲁᛷ) == null) {
            iArr4 = new int[4];
            r0.ᲁᛱᲇᛳ = iArr4;
            iArr = new int[4];
            r0.ᛲᛴᲁᛷ = iArr;
        }
        int[] iArr5 = iArr4;
        int[] iArr6 = iArr;
        iArr5[3] = -1;
        char c = 2;
        iArr5[2] = -1;
        iArr5[1] = -1;
        iArr5[0] = -1;
        iArr6[3] = -1;
        iArr6[2] = -1;
        iArr6[1] = -1;
        iArr6[0] = -1;
        boolean z16 = r0.ᛴᛱᛲᛵ;
        boolean z17 = r0.ᛶᛲᲁᲀ;
        boolean z18 = mode3 == 1073741824;
        float f5 = 0.0f;
        boolean z19 = true;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        int iMax7 = 0;
        int iMax8 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z20 = false;
        boolean z21 = false;
        while (i50 < virtualChildCount2) {
            char c2 = c;
            View childAt6 = r0.getChildAt(i50);
            if (childAt6 == null) {
                r0.ᛷᲈᛸᲀ = r0.ᛷᲈᛸᲀ;
                i11 = i50;
                i16 = i52;
                iArr3 = iArr5;
                iArr2 = iArr6;
                z = z16;
                z2 = z17;
            } else {
                int i53 = i51;
                if (childAt6.getVisibility() == 8) {
                    i49 = i;
                    i11 = i50;
                    i16 = i52;
                    iArr2 = iArr6;
                    z = z16;
                    z2 = z17;
                    i51 = i53;
                    iArr3 = iArr5;
                } else {
                    if (r0.ᲁᲈᲁᛶ(i50)) {
                        r0.ᛷᲈᛸᲀ += r0.ᛵᛷᛶ;
                    }
                    ᲈᛲᲁᛴ r2 = (ᲈᛲᲁᛴ) childAt6.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) r2).weight;
                    f5 += f6;
                    int i54 = i50;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) r2).width == 0 && f6 > 0.0f) {
                        int i55 = r0.ᛷᲈᛸᲀ;
                        int i56 = ((LinearLayout.LayoutParams) r2).leftMargin;
                        if (z18) {
                            r0.ᛷᲈᛸᲀ = i56 + ((LinearLayout.LayoutParams) r2).rightMargin + i55;
                        } else {
                            r0.ᛷᲈᛸᲀ = Math.max(i55, i55 + i56 + ((LinearLayout.LayoutParams) r2).rightMargin);
                        }
                        if (z16) {
                            childAt6.measure(0, 0);
                            view = childAt6;
                            z = z16;
                            z2 = z17;
                            i12 = i53;
                            i11 = i54;
                            r14 = r2;
                            iArr3 = iArr5;
                            iArr2 = iArr6;
                            i49 = i;
                            i13 = i52;
                            i10 = iMax7;
                        } else {
                            view = childAt6;
                            z = z16;
                            z2 = z17;
                            z21 = true;
                            i12 = i53;
                            i11 = i54;
                            i14 = 1073741824;
                            r14 = r2;
                            iArr3 = iArr5;
                            iArr2 = iArr6;
                            i49 = i;
                            i13 = i52;
                            i10 = iMax7;
                        }
                        if (mode4 == i14 && ((LinearLayout.LayoutParams) r14).height == -1) {
                            z3 = true;
                            z20 = true;
                        } else {
                            z3 = false;
                        }
                        i15 = ((LinearLayout.LayoutParams) r14).topMargin + ((LinearLayout.LayoutParams) r14).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i15;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z) {
                            baseline2 = view.getBaseline();
                            z4 = z3;
                            if (baseline2 != -1) {
                                i17 = ((LinearLayout.LayoutParams) r14).gravity;
                                if (i17 < 0) {
                                    i17 = r0.ᲀᛵᛵᲁ;
                                }
                                int i57 = (((i17 & 112) >> 4) & (-2)) >> 1;
                                iArr3[i57] = Math.max(iArr3[i57], baseline2);
                                iArr2[i57] = Math.max(iArr2[i57], measuredHeight - baseline2);
                            }
                        } else {
                            z4 = z3;
                        }
                        int iMax9 = Math.max(i12, measuredHeight);
                        if (z19 || ((LinearLayout.LayoutParams) r14).height != -1) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (((LinearLayout.LayoutParams) r14).weight > 0.0f) {
                            if (!z4) {
                                i15 = measuredHeight;
                            }
                            iMax7 = Math.max(i10, i15);
                            iMax2 = i13;
                        } else {
                            if (!z4) {
                                i15 = measuredHeight;
                            }
                            iMax2 = Math.max(i13, i15);
                            iMax7 = i10;
                        }
                        int i58 = iMax2;
                        i51 = iMax9;
                        i16 = i58;
                        z19 = z5;
                    } else {
                        if (((LinearLayout.LayoutParams) r2).width != 0 || f6 <= 0.0f) {
                            i9 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) r2).width = -2;
                            i9 = 0;
                        }
                        iArr2 = iArr6;
                        i10 = iMax7;
                        i11 = i54;
                        z = z16;
                        z2 = z17;
                        int i59 = i9;
                        r14 = r2;
                        view = childAt6;
                        i12 = i53;
                        i49 = i;
                        iArr3 = iArr5;
                        i13 = i52;
                        r0.measureChildWithMargins(view, i49, f5 == 0.0f ? r0.ᛷᲈᛸᲀ : 0, i2, 0);
                        if (i59 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) r14).width = i59;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        int i60 = r0.ᛷᲈᛸᲀ;
                        int i61 = ((LinearLayout.LayoutParams) r14).leftMargin;
                        if (z18) {
                            r0.ᛷᲈᛸᲀ = i61 + measuredWidth3 + ((LinearLayout.LayoutParams) r14).rightMargin + i60;
                        } else {
                            r0.ᛷᲈᛸᲀ = Math.max(i60, i60 + measuredWidth3 + i61 + ((LinearLayout.LayoutParams) r14).rightMargin);
                        }
                        if (z2) {
                            iMax8 = Math.max(measuredWidth3, iMax8);
                        }
                    }
                    i14 = 1073741824;
                    if (mode4 == i14) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    i15 = ((LinearLayout.LayoutParams) r14).topMargin + ((LinearLayout.LayoutParams) r14).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i15;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z) {
                        baseline2 = view.getBaseline();
                        z4 = z3;
                        if (baseline2 != -1) {
                            i17 = ((LinearLayout.LayoutParams) r14).gravity;
                            if (i17 < 0) {
                                i17 = r0.ᲀᛵᛵᲁ;
                            }
                            int i510 = (((i17 & 112) >> 4) & (-2)) >> 1;
                            iArr3[i510] = Math.max(iArr3[i510], baseline2);
                            iArr2[i510] = Math.max(iArr2[i510], measuredHeight - baseline2);
                        }
                    } else {
                        z4 = z3;
                    }
                    int iMax10 = Math.max(i12, measuredHeight);
                    if (z19) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (((LinearLayout.LayoutParams) r14).weight > 0.0f) {
                        if (!z4) {
                            i15 = measuredHeight;
                        }
                        iMax7 = Math.max(i10, i15);
                        iMax2 = i13;
                    } else {
                        if (!z4) {
                            i15 = measuredHeight;
                        }
                        iMax2 = Math.max(i13, i15);
                        iMax7 = i10;
                    }
                    int i511 = iMax2;
                    i51 = iMax10;
                    i16 = i511;
                    z19 = z5;
                }
            }
            i52 = i16;
            i50 = i11 + 1;
            c = c2;
            iArr5 = iArr3;
            iArr6 = iArr2;
            z16 = z;
            z17 = z2;
        }
        int[] iArr7 = iArr5;
        int[] iArr8 = iArr6;
        char c3 = c;
        boolean z22 = z16;
        boolean z23 = z17;
        int i62 = i51;
        int i63 = i52;
        int i64 = iMax7;
        if (r0.ᛷᲈᛸᲀ > 0 && r0.ᲁᲈᲁᛶ(virtualChildCount2)) {
            r0.ᛷᲈᛸᲀ += r0.ᛵᛷᛶ;
        }
        int i65 = iArr7[1];
        int iMax11 = (i65 == -1 && iArr7[0] == -1 && iArr7[c3] == -1 && iArr7[3] == -1) ? i62 : Math.max(i62, Math.max(iArr8[3], Math.max(iArr8[0], Math.max(iArr8[1], iArr8[c3]))) + Math.max(iArr7[3], Math.max(iArr7[0], Math.max(i65, iArr7[c3]))));
        if (z23 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            r0.ᛷᲈᛸᲀ = 0;
            for (int i66 = 0; i66 < virtualChildCount2; i66++) {
                View childAt7 = r0.getChildAt(i66);
                if (childAt7 == null) {
                    r0.ᛷᲈᛸᲀ = r0.ᛷᲈᛸᲀ;
                } else if (childAt7.getVisibility() != 8) {
                    ᲈᛲᲁᛴ r5 = (ᲈᛲᲁᛴ) childAt7.getLayoutParams();
                    int i67 = r0.ᛷᲈᛸᲀ;
                    if (z18) {
                        r0.ᛷᲈᛸᲀ = ((LinearLayout.LayoutParams) r5).leftMargin + iMax8 + ((LinearLayout.LayoutParams) r5).rightMargin + i67;
                    } else {
                        r0.ᛷᲈᛸᲀ = Math.max(i67, i67 + iMax8 + ((LinearLayout.LayoutParams) r5).leftMargin + ((LinearLayout.LayoutParams) r5).rightMargin);
                    }
                }
            }
        }
        int paddingRight = r0.getPaddingRight() + r0.getPaddingLeft() + r0.ᛷᲈᛸᲀ;
        r0.ᛷᲈᛸᲀ = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, r0.getSuggestedMinimumWidth()), i49, 0);
        int i68 = (iResolveSizeAndState2 & 16777215) - r0.ᛷᲈᛸᲀ;
        if (z21 || (i68 != 0 && f5 > 0.0f)) {
            float f7 = r0.ᲁᲈᛳᛸ;
            if (f7 > 0.0f) {
                f5 = f7;
            }
            iArr7[3] = -1;
            iArr7[c3] = -1;
            iArr7[1] = -1;
            iArr7[0] = -1;
            iArr8[3] = -1;
            iArr8[c3] = -1;
            iArr8[1] = -1;
            iArr8[0] = -1;
            r0.ᛷᲈᛸᲀ = 0;
            iMax11 = -1;
            int i69 = 0;
            while (i69 < virtualChildCount2) {
                View childAt8 = r0.getChildAt(i69);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    ᲈᛲᲁᛴ r15 = (ᲈᛲᲁᛴ) childAt8.getLayoutParams();
                    float f8 = ((LinearLayout.LayoutParams) r15).weight;
                    if (f8 > 0.0f) {
                        int i70 = (int) ((i68 * f8) / f5);
                        f5 -= f8;
                        i68 -= i70;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, r0.getPaddingBottom() + r0.getPaddingTop() + ((LinearLayout.LayoutParams) r15).topMargin + ((LinearLayout.LayoutParams) r15).bottomMargin, ((LinearLayout.LayoutParams) r15).height);
                        if (((LinearLayout.LayoutParams) r15).width == 0) {
                            i8 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i70 <= 0) {
                                    i70 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i70, 1073741824), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i8 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i70;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i8), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    int i71 = r0.ᛷᲈᛸᲀ;
                    if (z18) {
                        r0.ᛷᲈᛸᲀ = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) r15).leftMargin + ((LinearLayout.LayoutParams) r15).rightMargin + i71;
                    } else {
                        r0.ᛷᲈᛸᲀ = Math.max(i71, childAt8.getMeasuredWidth() + i71 + ((LinearLayout.LayoutParams) r15).leftMargin + ((LinearLayout.LayoutParams) r15).rightMargin);
                    }
                    boolean z24 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) r15).height == -1;
                    int i72 = ((LinearLayout.LayoutParams) r15).topMargin + ((LinearLayout.LayoutParams) r15).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i72;
                    iMax11 = Math.max(iMax11, measuredHeight4);
                    if (!z24) {
                        i72 = measuredHeight4;
                    }
                    int iMax12 = Math.max(i63, i72);
                    if (z19) {
                        i6 = -1;
                        boolean z25 = ((LinearLayout.LayoutParams) r15).height == -1;
                        if (z22 && (baseline = childAt8.getBaseline()) != i6) {
                            i7 = ((LinearLayout.LayoutParams) r15).gravity;
                            if (i7 < 0) {
                                i7 = r0.ᲀᛵᛵᲁ;
                            }
                            int i73 = (((i7 & 112) >> 4) & (-2)) >> 1;
                            iArr7[i73] = Math.max(iArr7[i73], baseline);
                            iArr8[i73] = Math.max(iArr8[i73], measuredHeight4 - baseline);
                        }
                        z19 = z25;
                        i63 = iMax12;
                    } else {
                        i6 = -1;
                    }
                    if (z22) {
                        i7 = ((LinearLayout.LayoutParams) r15).gravity;
                        if (i7 < 0) {
                            i7 = r0.ᲀᛵᛵᲁ;
                        }
                        int i74 = (((i7 & 112) >> 4) & (-2)) >> 1;
                        iArr7[i74] = Math.max(iArr7[i74], baseline);
                        iArr8[i74] = Math.max(iArr8[i74], measuredHeight4 - baseline);
                    }
                    z19 = z25;
                    i63 = iMax12;
                }
                i69++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i3 = iResolveSizeAndState2;
            i4 = -16777216;
            r0.ᛷᲈᛸᲀ = r0.getPaddingRight() + r0.getPaddingLeft() + r0.ᛷᲈᛸᲀ;
            int i75 = iArr7[1];
            if (i75 == -1 && iArr7[0] == -1 && iArr7[c3] == -1 && iArr7[3] == -1) {
                i5 = 0;
            } else {
                i5 = 0;
                iMax11 = Math.max(iMax11, Math.max(iArr8[3], Math.max(iArr8[0], Math.max(iArr8[1], iArr8[c3]))) + Math.max(iArr7[3], Math.max(iArr7[0], Math.max(i75, iArr7[c3]))));
            }
            iMax = i63;
        } else {
            iMax = Math.max(i63, i64);
            if (z23 && mode3 != 1073741824) {
                for (int i76 = 0; i76 < virtualChildCount2; i76++) {
                    View childAt9 = r0.getChildAt(i76);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((ᲈᛲᲁᛴ) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = iResolveSizeAndState2;
            i4 = -16777216;
            i5 = 0;
        }
        if (!z19 && mode4 != 1073741824) {
            iMax11 = iMax;
        }
        r0.setMeasuredDimension(i3 | (iCombineMeasuredStates3 & i4), View.resolveSizeAndState(Math.max(r0.getPaddingBottom() + r0.getPaddingTop() + iMax11, r0.getSuggestedMinimumHeight()), i2, iCombineMeasuredStates3 << 16));
        if (z20) {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(r0.getMeasuredHeight(), 1073741824);
            int i77 = i5;
            while (i77 < virtualChildCount2) {
                View childAt10 = r0.getChildAt(i77);
                if (childAt10.getVisibility() != 8) {
                    ᲈᛲᲁᛴ r8 = (ᲈᛲᲁᛴ) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) r8).height == -1) {
                        int i78 = ((LinearLayout.LayoutParams) r8).width;
                        ((LinearLayout.LayoutParams) r8).width = childAt10.getMeasuredWidth();
                        r0.measureChildWithMargins(childAt10, i49, 0, iMakeMeasureSpec2, 0);
                        ((LinearLayout.LayoutParams) r8).width = i78;
                    }
                }
                i77++;
                r0 = this;
                i49 = i;
            }
        }
    }

    public void setBaselineAligned(boolean z) {
        this.ᛴᛱᛲᛵ = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.ᛲᛲᛸᲈ = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.ᲇᲈᛱᛵ) {
            return;
        }
        this.ᲇᲈᛱᛵ = drawable;
        boolean z = false;
        if (drawable != null) {
            this.ᛵᛷᛶ = drawable.getIntrinsicWidth();
            this.ᛸᛳᛶᲁ = drawable.getIntrinsicHeight();
        } else {
            this.ᛵᛷᛶ = 0;
            this.ᛸᛳᛶᲁ = 0;
            z = true;
        }
        setWillNotDraw(z);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.ᲈᛶᛱᛳ = i;
    }

    public void setGravity(int i) {
        if (this.ᲀᛵᛵᲁ != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.ᲀᛵᛵᲁ = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.ᲀᛵᛵᲁ;
        if ((8388615 & i3) != i2) {
            this.ᲀᛵᛵᲁ = (i3 & (-8388616)) | i2;
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.ᛶᛲᲁᲀ = z;
    }

    public void setOrientation(int i) {
        if (this.ᛸᛳᛱᛷ != i) {
            this.ᛸᛳᛱᛷ = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.ᲁᛵᲀᛵ) {
            requestLayout();
        }
        this.ᲁᛵᲀᛵ = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.ᲀᛵᛵᲁ;
        if ((i3 & 112) != i2) {
            this.ᲀᛵᛵᲁ = (i3 & (-113)) | i2;
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.ᲁᲈᛳᛸ = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᛲᛲᛸᲈ, reason: merged with bridge method [inline-methods] */
    public ᲈᛲᲁᛴ generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ᲈᛲᲁᛴ(layoutParams);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᛴᛱᛲᛵ, reason: merged with bridge method [inline-methods] */
    public ᲈᛲᲁᛴ generateLayoutParams(AttributeSet attributeSet) {
        return new ᲈᛲᲁᛴ(getContext(), attributeSet);
    }

    public final void ᛸᛲᛵᲁ(int i, Canvas canvas) {
        this.ᲇᲈᛱᛵ.setBounds(i, getPaddingTop() + this.ᲈᛶᛱᛳ, this.ᛵᛷᛶ + i, (getHeight() - getPaddingBottom()) - this.ᲈᛶᛱᛳ);
        this.ᲇᲈᛱᛵ.draw(canvas);
    }

    public final boolean ᲁᲈᲁᛶ(int i) {
        if (i == 0) {
            return (this.ᲁᛵᲀᛵ & 1) != 0;
        }
        int childCount = getChildCount();
        int i2 = this.ᲁᛵᲀᛵ;
        if (i == childCount) {
            return (i2 & 4) != 0;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void ᲇᛲᛲᛳ(int i, Canvas canvas) {
        this.ᲇᲈᛱᛵ.setBounds(getPaddingLeft() + this.ᲈᛶᛱᛳ, i, (getWidth() - getPaddingRight()) - this.ᲈᛶᛱᛳ, this.ᛸᛳᛶᲁ + i);
        this.ᲇᲈᛱᛵ.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᲇᛸᛵᛶ, reason: merged with bridge method [inline-methods] */
    public ᲈᛲᲁᛴ generateDefaultLayoutParams() {
        int i = this.ᛸᛳᛱᛷ;
        if (i == 0) {
            return new ᲈᛲᲁᛴ(-2, -2);
        }
        if (i == 1) {
            return new ᲈᛲᲁᛴ(-1, -2);
        }
        return null;
    }
}
