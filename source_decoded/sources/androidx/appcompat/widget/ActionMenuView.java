package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import yyds.ᛱᛳᛷᛶ;
import yyds.ᛱᛳᲀᛳ;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛳᲀᛵᛷ;
import yyds.ᛳᲁᛳᲇ;
import yyds.ᛴᛳᛳᛵ;
import yyds.ᛷᛲᛱ;
import yyds.ᛷᛲᛴᛵ;
import yyds.ᛷᛸᛸᛸ;
import yyds.ᛸᛴᲀᲈ;
import yyds.ᲀᛴᛱᲀ;
import yyds.ᲀᲈᲁᛷ;
import yyds.ᲇᛵᲀᛸ;
import yyds.ᲇᲀᛷᛳ;
import yyds.ᲈᛲᲁᛴ;
import yyds.ᲈᲀᛸᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ActionMenuView extends ᛷᛸᛸᛸ implements ᛳᲀᛵᛷ, ᲀᲈᲁᛷ {
    public final int ᛱᛸᛷᛸ;
    public boolean ᛲᲀᛳᛶ;
    public ᛸᛴᲀᲈ ᛳᲈᲁᛲ;
    public ᛳᛱᛶᲈ ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public Context ᛸᛴᲈᛳ;
    public int ᲁᛵᛵᛶ;
    public ᛳᲁᛳᲇ ᲇᛵᲀᛷ;
    public final int ᲇᲀᛴᛸ;
    public ᛱᛳᲀᛳ ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.ᲇᲀᛴᛸ = (int) (56.0f * f);
        this.ᛱᛸᛷᛸ = (int) (f * 4.0f);
        this.ᛸᛴᲈᛳ = context;
        this.ᲈᛴᛱᲇ = 0;
    }

    public static ᲇᛵᲀᛸ ᛸᛳᛱᛷ() {
        ᲇᛵᲀᛸ r0 = new ᲇᛵᲀᛸ(-2, -2);
        r0.ᛶᛴᛵᲁ = false;
        ((LinearLayout.LayoutParams) r0).gravity = 16;
        return r0;
    }

    public static ᲇᛵᲀᛸ ᲀᛵᛵᲁ(ViewGroup.LayoutParams layoutParams) {
        ᲇᛵᲀᛸ r0;
        if (layoutParams == null) {
            return ᛸᛳᛱᛷ();
        }
        if (layoutParams instanceof ᲇᛵᲀᛸ) {
            ᲇᛵᲀᛸ r1 = (ᲇᛵᲀᛸ) layoutParams;
            r0 = new ᲇᛵᲀᛸ(r1);
            r0.ᛶᛴᛵᲁ = r1.ᛶᛴᛵᲁ;
        } else {
            r0 = new ᲇᛵᲀᛸ(layoutParams);
        }
        if (((LinearLayout.LayoutParams) r0).gravity <= 0) {
            ((LinearLayout.LayoutParams) r0).gravity = 16;
        }
        return r0;
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ᲇᛵᲀᛸ;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return ᛸᛳᛱᛷ();
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ᲇᛵᲀᛸ(getContext(), attributeSet);
    }

    public Menu getMenu() {
        ᛳᛱᛶᲈ r0 = this.ᛵᲇᛴᲇ;
        if (r0 != null) {
            return r0;
        }
        Context context = getContext();
        ᛳᛱᛶᲈ r1 = new ᛳᛱᛶᲈ(context);
        this.ᛵᲇᛴᲇ = r1;
        r1.ᲀᛵᛵᲁ = new ᛷᛲᛴᛵ((Object) this, (byte) 2);
        ᛱᛳᲀᛳ r2 = new ᛱᛳᲀᛳ(context);
        this.ᲇᲈᛷᲈ = r2;
        r2.ᛵᛷᛶ = true;
        r2.ᛸᛳᛶᲁ = true;
        r2.ᲀᛵᛵᲁ = new ᛴᛳᛳᛵ((byte) 15);
        this.ᛵᲇᛴᲇ.ᲈᛵᲇᛶ(r2, this.ᛸᛴᲈᛳ);
        ᛱᛳᲀᛳ r3 = this.ᲇᲈᛷᲈ;
        r3.ᛶᛲᲁᲀ = this;
        ᛳᛱᛶᲈ r4 = r3.ᲁᲈᲁᛶ;
        this.ᛵᲇᛴᲇ = r4;
        return r4;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        ᛱᛳᲀᛳ r1 = this.ᲇᲈᛷᲈ;
        ᲀᛴᛱᲀ r0 = r1.ᲁᛱᲇᛳ;
        if (r0 != null) {
            return r0.getDrawable();
        }
        if (r1.ᲇᲈᛱᛵ) {
            return r1.ᛲᛴᲁᛷ;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.ᲈᛴᛱᲇ;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ᛱᛳᲀᛳ r1 = this.ᲇᲈᛷᲈ;
        if (r1 != null) {
            r1.ᲇᛸᛵᛶ();
            if (this.ᲇᲈᛷᲈ.ᛷᲈᛸᲀ()) {
                this.ᲇᲈᛷᲈ.ᛴᛱᛲᛵ();
                this.ᲇᲈᛷᲈ.ᲁᲈᛳᛸ();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ᛱᛳᲀᛳ r1 = this.ᲇᲈᛷᲈ;
        if (r1 != null) {
            r1.ᛴᛱᛲᛵ();
            ᛱᛳᛷᛶ r2 = r1.ᲇᲈᛷᲈ;
            if (r2 == null || !r2.ᲈᛵᲇᛶ()) {
                return;
            }
            r2.ᛸᛳᛱᛷ.dismiss();
        }
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.ᛲᲀᛳᛶ) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                ᲇᛵᲀᛸ r11 = (ᲇᛵᲀᛸ) childAt.getLayoutParams();
                if (r11.ᛶᛴᛵᲁ) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (ᛷᲈᛸᲀ(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) r11).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) r11).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) r11).leftMargin) + ((LinearLayout.LayoutParams) r11).rightMargin;
                    ᛷᲈᛸᲀ(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                ᲇᛵᲀᛸ r6 = (ᲇᛵᲀᛸ) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !r6.ᛶᛴᛵᲁ) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) r6).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) r6).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            ᲇᛵᲀᛸ r7 = (ᲇᛵᲀᛸ) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !r7.ᛶᛴᛵᲁ) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) r7).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) r7).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v37 */
    @Override // yyds.ᛷᛸᛸᛸ, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        ᛳᛱᛶᲈ r2;
        boolean z = this.ᛲᲀᛳᛶ;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.ᛲᲀᛳᛶ = z2;
        if (z != z2) {
            this.ᲁᛵᛵᛶ = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.ᛲᲀᛳᛶ && (r2 = this.ᛵᲇᛴᲇ) != null && size != this.ᲁᛵᛵᛶ) {
            this.ᲁᛵᛵᛶ = size;
            r2.ᲇᲈᛱᛵ(true);
        }
        int childCount = getChildCount();
        if (!this.ᛲᲀᛳᛶ || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                ᲇᛵᲀᛸ r3 = (ᲇᛵᲀᛸ) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) r3).rightMargin = 0;
                ((LinearLayout.LayoutParams) r3).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.ᲇᲀᛴᛸ;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.ᛱᛸᛷᛸ;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                ᲇᛵᲀᛸ r5 = (ᲇᛵᲀᛸ) childAt.getLayoutParams();
                r5.ᛴᛱᛲᛵ = false;
                r5.ᲇᛲᛲᛳ = 0;
                r5.ᲈᛵᲇᛶ = 0;
                r5.ᛸᛲᛵᲁ = false;
                ((LinearLayout.LayoutParams) r5).leftMargin = 0;
                ((LinearLayout.LayoutParams) r5).rightMargin = 0;
                r5.ᲇᛸᛵᛶ = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = r5.ᛶᛴᛵᲁ ? 1 : i10;
                ᲇᛵᲀᛸ r6 = (ᲇᛵᲀᛸ) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                r6.ᛸᛲᛵᲁ = !r6.ᛶᛴᛵᲁ && z6;
                r6.ᲈᛵᲇᛶ = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (r5.ᛸᛲᛵᲁ) {
                    i15++;
                }
                if (r5.ᛶᛴᛵᲁ) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                ᲇᛵᲀᛸ r4 = (ᲇᛵᲀᛸ) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (r4.ᛸᛲᛵᲁ) {
                    int i28 = r4.ᲈᛵᲇᛶ;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                ᲇᛵᲀᛸ r7 = (ᲇᛵᲀᛸ) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && r7.ᲇᛸᛵᛶ) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    r7.ᲈᛵᲇᛶ += r11;
                    r7.ᛴᛱᛲᛵ = r11;
                    i23--;
                } else if (r7.ᲈᛵᲇᛶ == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((ᲇᛵᲀᛸ) getChildAt(0).getLayoutParams()).ᲇᛸᛵᛶ) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((ᲇᛵᲀᛸ) getChildAt(i31).getLayoutParams()).ᲇᛸᛵᛶ) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    ᲇᛵᲀᛸ r8 = (ᲇᛵᲀᛸ) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        r8.ᲇᛲᛲᛳ = i32;
                        r8.ᛴᛱᛲᛵ = true;
                        if (i33 == 0 && !r8.ᲇᛸᛵᛶ) {
                            ((LinearLayout.LayoutParams) r8).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (r8.ᛶᛴᛵᲁ) {
                        r8.ᲇᛲᛲᛳ = i32;
                        r8.ᛴᛱᛲᛵ = true;
                        ((LinearLayout.LayoutParams) r8).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) r8).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) r8).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                ᲇᛵᲀᛸ r9 = (ᲇᛵᲀᛸ) childAt4.getLayoutParams();
                if (r9.ᛴᛱᛲᛵ) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((r9.ᲈᛵᲇᛶ * i22) + r9.ᲇᛲᛲᛳ, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.ᲇᲈᛷᲈ.ᛸᛴᲈᛳ = z;
    }

    public void setOnMenuItemClickListener(ᛳᲁᛳᲇ r1) {
        this.ᲇᛵᲀᛷ = r1;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        ᛱᛳᲀᛳ r1 = this.ᲇᲈᛷᲈ;
        ᲀᛴᛱᲀ r0 = r1.ᲁᛱᲇᛳ;
        if (r0 != null) {
            r0.setImageDrawable(drawable);
        } else {
            r1.ᲇᲈᛱᛵ = true;
            r1.ᛲᛴᲁᛷ = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.ᛶᛱᛳᛸ = z;
    }

    public void setPopupTheme(int i) {
        if (this.ᲈᛴᛱᲇ != i) {
            this.ᲈᛴᛱᲇ = i;
            if (i == 0) {
                this.ᛸᛴᲈᛳ = getContext();
            } else {
                this.ᛸᛴᲈᛳ = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ᛱᛳᲀᛳ r1) {
        this.ᲇᲈᛷᲈ = r1;
        r1.ᛶᛲᲁᲀ = this;
        this.ᛵᲇᛴᲇ = r1.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛷᛸᛸᛸ
    /* JADX INFO: renamed from: ᛲᛲᛸᲈ */
    public final /* bridge */ /* synthetic */ ᲈᛲᲁᛴ generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ᲀᛵᛵᲁ(layoutParams);
    }

    @Override // yyds.ᛷᛸᛸᛸ
    /* JADX INFO: renamed from: ᛴᛱᛲᛵ */
    public final ᲈᛲᲁᛴ generateLayoutParams(AttributeSet attributeSet) {
        return new ᲇᛵᲀᛸ(getContext(), attributeSet);
    }

    @Override // yyds.ᛳᲀᛵᛷ
    public final boolean ᛶᛴᛵᲁ(ᛷᛲᛱ r3) {
        return this.ᛵᲇᛴᲇ.ᛵᛷᛶ(r3, null, 0);
    }

    public final boolean ᛷᲈᛸᲀ(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof ᲈᲀᛸᛲ)) {
            z = ((ᲈᲀᛸᛲ) childAt).ᲈᛵᲇᛶ();
        }
        return (i <= 0 || !(childAt2 instanceof ᲈᲀᛸᛲ)) ? z : z | ((ᲈᲀᛸᛲ) childAt2).ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛷᛸᛸᛸ
    /* JADX INFO: renamed from: ᲇᛸᛵᛶ */
    public final /* bridge */ /* synthetic */ ᲈᛲᲁᛴ generateDefaultLayoutParams() {
        return ᛸᛳᛱᛷ();
    }

    @Override // yyds.ᲀᲈᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1) {
        this.ᛵᲇᛴᲇ = r1;
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ᲀᛵᛵᲁ(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
