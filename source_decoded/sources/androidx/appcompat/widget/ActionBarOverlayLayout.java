package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import java.util.WeakHashMap;
import yyds.ᛱᛲᛱᛴ;
import yyds.ᛱᛳᲀᛳ;
import yyds.ᛱᛵᲁᲇ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᲁᛵᲁ;
import yyds.ᛲᛲᛷᛸ;
import yyds.ᛲᲈᛷᛳ;
import yyds.ᛲᲈᲀᛲ;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛳᲇᛵ;
import yyds.ᛴᛵᲇᛶ;
import yyds.ᛴᲀᛱᛵ;
import yyds.ᛵᛳᛱᛳ;
import yyds.ᛶᛵᲈ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᲈᛴ;
import yyds.ᛸᛵᲈ;
import yyds.ᛸᛸᛳᛶ;
import yyds.ᛸᲁᲀᛲ;
import yyds.ᛸᲈᛲᲀ;
import yyds.ᲀᛶᛴᲁ;
import yyds.ᲀᲀᛲᛳ;
import yyds.ᲀᲇᲈᲇ;
import yyds.ᲁᛲᲈᛶ;
import yyds.ᲁᲀᲈᛳ;
import yyds.ᲇᛸᲁᛷ;
import yyds.ᲇᛸᲈ;
import yyds.ᲇᲀᛱᲇ;
import yyds.ᲈᛶᛵᲁ;
import yyds.ᲈᛸᛲᛶ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ActionBarOverlayLayout extends ViewGroup implements ᛳᲇᛵ, ᛸᛵᲈ, ᲇᛸᲈ {
    public static final int[] ᛶᲈᛸ = {1711538181, R.attr.windowContentOverlay};
    public final ᛶᲈᛴ ᛱᛸᛷᛸ;
    public int ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public OverScroller ᛲᲀᛳᛶ;
    public ᛲᲈᛷᛳ ᛳᲈᲁᛲ;
    public int ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public final Rect ᛵᲇᛴᲇ;
    public ᲀᲇᲈᲇ ᛶᛱᛳᛸ;
    public boolean ᛶᛲᲁᲀ;
    public Drawable ᛷᲈᛸᲀ;
    public ActionBarContainer ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public ᲀᲇᲈᲇ ᛸᛴᲈᛳ;
    public ᛴᛵᲇᛶ ᲀᛵᛵᲁ;
    public final ᛸᛸᛳᛶ ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲇᛳ;
    public ViewPropertyAnimator ᲁᛵᛵᛶ;
    public final Rect ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public ContentFrameLayout ᲁᲈᲁᛶ;
    public final ᛶᲈᛴ ᲇᛵᲀᛷ;
    public final ᲁᛲᲈᛶ ᲇᲀᛴᛸ;
    public boolean ᲇᲈᛱᛵ;
    public ᲀᲇᲈᲇ ᲇᲈᛷᲈ;
    public ᲀᲇᲈᲇ ᲈᛴᛱᲇ;
    public final Rect ᲈᛶᛱᛳ;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᛵᲀᛵ = new Rect();
        this.ᲈᛶᛱᛳ = new Rect();
        this.ᛵᲇᛴᲇ = new Rect();
        ᲀᲇᲈᲇ r3 = ᲀᲇᲈᲇ.ᲈᛵᲇᛶ;
        this.ᛸᛴᲈᛳ = r3;
        this.ᲈᛴᛱᲇ = r3;
        this.ᛶᛱᛳᛸ = r3;
        this.ᲇᲈᛷᲈ = r3;
        this.ᲇᲀᛴᛸ = new ᲁᛲᲈᛶ(this, (byte) 0);
        this.ᛱᛸᛷᛸ = new ᛶᲈᛴ(this, (byte) 0);
        this.ᲇᛵᲀᛷ = new ᛶᲈᛴ(this, (byte) 1);
        ᛸᛳᛱᛷ(context);
        this.ᲀᲈᛳᲁ = new ᛸᛸᛳᛶ();
    }

    public static boolean ᛲᛲᛸᲈ(View view, Rect rect, boolean z) {
        boolean z2;
        ᲁᲀᲈᛳ r4 = (ᲁᲀᲈᛳ) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) r4).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) r4).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) r4).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) r4).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) r4).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) r4).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) r4).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) r4).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ᲁᲀᲈᛳ;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.ᛷᲈᛸᲀ == null || this.ᲁᲈᛳᛸ) {
            return;
        }
        if (this.ᛸᛳᛱᛷ.getVisibility() == 0) {
            translationY = (int) (this.ᛸᛳᛱᛷ.getTranslationY() + this.ᛸᛳᛱᛷ.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.ᛷᲈᛸᲀ.setBounds(0, translationY, getWidth(), this.ᛷᲈᛸᲀ.getIntrinsicHeight() + translationY);
        this.ᛷᲈᛸᲀ.draw(canvas);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ᲁᲀᲈᛳ(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ᲁᲀᲈᛳ(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.ᛸᛳᛱᛷ;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ᛸᛸᛳᛶ r1 = this.ᲀᲈᛳᲁ;
        return r1.ᛶᛴᛵᲁ | r1.ᲈᛵᲇᛶ;
    }

    public CharSequence getTitle() {
        ᛷᲈᛸᲀ();
        return ((ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        ᛷᲈᛸᲀ();
        ᲀᲇᲈᲇ r7 = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(this, windowInsets);
        ᛱᛲᛱᛴ r1 = r7.ᛶᛴᛵᲁ;
        boolean z = ᛲᛲᛸᲈ(this.ᛸᛳᛱᛷ, new Rect(r1.ᛷᲈᛸᲀ().ᛶᛴᛵᲁ, r1.ᛷᲈᛸᲀ().ᲈᛵᲇᛶ, r1.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ, r1.ᛷᲈᛸᲀ().ᛸᛲᛵᲁ), false);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        Rect rect = this.ᲁᛵᲀᛵ;
        ᛸᲈᛲᲀ.ᛶᛴᛵᲁ(this, r7, rect);
        ᲀᲇᲈᲇ r8 = r1.ᲁᛱᲇᛳ(rect.left, rect.top, rect.right, rect.bottom);
        this.ᛸᛴᲈᛳ = r8;
        boolean z2 = true;
        if (!this.ᲈᛴᛱᲇ.equals(r8)) {
            this.ᲈᛴᛱᲇ = this.ᛸᛴᲈᛳ;
            z = true;
        }
        Rect rect2 = this.ᲈᛶᛱᛳ;
        if (rect2.equals(rect)) {
            z2 = z;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return r1.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ.ᲇᛲᛲᛳ().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ().ᲈᛵᲇᛶ();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ᛸᛳᛱᛷ(getContext());
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ᲁᲈᲁᛶ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ᲁᲀᲈᛳ r0 = (ᲁᲀᲈᛳ) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) r0).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) r0).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        ᛲᲈᲀᛲ r6;
        ᛷᲈᛸᲀ();
        measureChildWithMargins(this.ᛸᛳᛱᛷ, i, 0, i2, 0);
        ᲁᲀᲈᛳ r12 = (ᲁᲀᲈᛳ) this.ᛸᛳᛱᛷ.getLayoutParams();
        int iMax = Math.max(0, this.ᛸᛳᛱᛷ.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r12).leftMargin + ((ViewGroup.MarginLayoutParams) r12).rightMargin);
        int iMax2 = Math.max(0, this.ᛸᛳᛱᛷ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).topMargin + ((ViewGroup.MarginLayoutParams) r12).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.ᛸᛳᛱᛷ.getMeasuredState());
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.ᛴᛱᛲᛵ;
            if (this.ᲁᛱᲇᛳ && this.ᛸᛳᛱᛷ.getTabContainer() != null) {
                measuredHeight += this.ᛴᛱᛲᛵ;
            }
        } else {
            measuredHeight = this.ᛸᛳᛱᛷ.getVisibility() != 8 ? this.ᛸᛳᛱᛷ.getMeasuredHeight() : 0;
        }
        Rect rect = this.ᲁᛵᲀᛵ;
        Rect rect2 = this.ᛵᲇᛴᲇ;
        rect2.set(rect);
        ᲀᲇᲈᲇ r7 = this.ᛸᛴᲈᛳ;
        this.ᛶᛱᛳᛸ = r7;
        if (this.ᛶᛲᲁᲀ || z) {
            ᛱᛵᲁᲇ r14 = ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(r7.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ().ᛶᛴᛵᲁ, this.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ().ᲈᛵᲇᛶ + measuredHeight, this.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ, this.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ().ᛸᛲᛵᲁ);
            ᲀᲇᲈᲇ r3 = this.ᛶᛱᛳᛸ;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                r6 = new ᲈᛸᛲᛶ(r3);
            } else if (i3 >= 35) {
                r6 = new ᲈᛶᛵᲁ(r3);
            } else if (i3 >= 34) {
                r6 = new ᛵᛳᛱᛳ(r3);
            } else {
                r6 = i3 >= 31 ? new ᲀᛶᛴᲁ(r3) : new ᛱᲁᛵᲁ(r3);
            }
            r6.ᛸᛲᛵᲁ(r14);
            this.ᛶᛱᛳᛸ = r6.ᲈᛵᲇᛶ();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.ᛶᛱᛳᛸ = r7.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ(0, measuredHeight, 0, 0);
        }
        ᛲᛲᛸᲈ(this.ᲁᲈᲁᛶ, rect2, true);
        if (!this.ᲇᲈᛷᲈ.equals(this.ᛶᛱᛳᛸ)) {
            ᲀᲇᲈᲇ r15 = this.ᛶᛱᛳᛸ;
            this.ᲇᲈᛷᲈ = r15;
            ContentFrameLayout contentFrameLayout = this.ᲁᲈᲁᛶ;
            WindowInsets windowInsets = r15.ᲈᛵᲇᛶ();
            if (windowInsets != null) {
                WindowInsets windowInsets2 = ᲀᲀᛲᛳ.ᛶᛴᛵᲁ(contentFrameLayout, windowInsets);
                if (!windowInsets2.equals(windowInsets)) {
                    ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(contentFrameLayout, windowInsets2);
                }
            }
        }
        measureChildWithMargins(this.ᲁᲈᲁᛶ, i, 0, i2, 0);
        ᲁᲀᲈᛳ r16 = (ᲁᲀᲈᛳ) this.ᲁᲈᲁᛶ.getLayoutParams();
        int iMax3 = Math.max(iMax, this.ᲁᲈᲁᛶ.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r16).leftMargin + ((ViewGroup.MarginLayoutParams) r16).rightMargin);
        int iMax4 = Math.max(iMax2, this.ᲁᲈᲁᛶ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r16).topMargin + ((ViewGroup.MarginLayoutParams) r16).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.ᲁᲈᲁᛶ.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.ᛲᛴᲁᛷ || !z) {
            return false;
        }
        this.ᛲᲀᛳᛶ.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.ᛲᲀᛳᛶ.getFinalY() > this.ᛸᛳᛱᛷ.getHeight()) {
            ᲁᲈᲁᛶ();
            this.ᲇᛵᲀᛷ.run();
        } else {
            ᲁᲈᲁᛶ();
            this.ᛱᛸᛷᛸ.run();
        }
        this.ᲇᲈᛱᛵ = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.ᛵᛷᛶ + i2;
        this.ᛵᛷᛶ = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        ᲇᲀᛱᲇ r0;
        ᛴᲀᛱᛵ r1;
        this.ᲀᲈᛳᲁ.ᛶᛴᛵᲁ = i;
        this.ᛵᛷᛶ = getActionBarHideOffset();
        ᲁᲈᲁᛶ();
        ᛲᲈᛷᛳ r2 = this.ᛳᲈᲁᛲ;
        if (r2 == null || (r1 = (r0 = (ᲇᲀᛱᲇ) r2).ᲁᛵᲀᛵ) == null) {
            return;
        }
        r1.ᛶᛴᛵᲁ();
        r0.ᲁᛵᲀᛵ = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.ᛸᛳᛱᛷ.getVisibility() != 0) {
            return false;
        }
        return this.ᛲᛴᲁᛷ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.ᛲᛴᲁᛷ || this.ᲇᲈᛱᛵ) {
            return;
        }
        if (this.ᛵᛷᛶ <= this.ᛸᛳᛱᛷ.getHeight()) {
            ᲁᲈᲁᛶ();
            postDelayed(this.ᛱᛸᛷᛸ, 600L);
        } else {
            ᲁᲈᲁᛶ();
            postDelayed(this.ᲇᛵᲀᛷ, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        ᛷᲈᛸᲀ();
        int i2 = this.ᛸᛳᛶᲁ ^ i;
        this.ᛸᛳᛶᲁ = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        ᛲᲈᛷᛳ r4 = this.ᛳᲈᲁᛲ;
        if (r4 != null) {
            ᲇᲀᛱᲇ r5 = (ᲇᲀᛱᲇ) r4;
            r5.ᛲᛴᲁᛷ = !z2;
            if (z || !z2) {
                if (r5.ᲇᲈᛱᛵ) {
                    r5.ᲇᲈᛱᛵ = false;
                    r5.ᲇᛸᛵᛶ(true);
                }
            } else if (!r5.ᲇᲈᛱᛵ) {
                r5.ᲇᲈᛱᛵ = true;
                r5.ᲇᛸᛵᛶ(true);
            }
        }
        if ((i2 & 256) == 0 || this.ᛳᲈᲁᛲ == null) {
            return;
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.ᛲᛲᛸᲈ = i;
        ᛲᲈᛷᛳ r0 = this.ᛳᲈᲁᛲ;
        if (r0 != null) {
            ((ᲇᲀᛱᲇ) r0).ᲁᛱᲇᛳ = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        ᲁᲈᲁᛶ();
        this.ᛸᛳᛱᛷ.setTranslationY(-Math.max(0, Math.min(i, this.ᛸᛳᛱᛷ.getHeight())));
    }

    public void setActionBarVisibilityCallback(ᛲᲈᛷᛳ r2) {
        this.ᛳᲈᲁᛲ = r2;
        if (getWindowToken() != null) {
            ((ᲇᲀᛱᲇ) this.ᛳᲈᲁᛲ).ᲁᛱᲇᛳ = this.ᛲᛲᛸᲈ;
            int i = this.ᛸᛳᛶᲁ;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.ᲁᛱᲇᛳ = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.ᛲᛴᲁᛷ) {
            this.ᛲᛴᲁᛷ = z;
            if (z) {
                return;
            }
            ᲁᲈᲁᛶ();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        ᛷᲈᛸᲀ();
        ᛸᲁᲀᛲ r1 = (ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ;
        r1.ᛸᛲᛵᲁ = i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(r1.ᛶᛴᛵᲁ.getContext(), i) : null;
        r1.ᲇᛲᛲᛳ();
    }

    public void setLogo(int i) {
        ᛷᲈᛸᲀ();
        ᛸᲁᲀᛲ r1 = (ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ;
        r1.ᲇᛸᛵᛶ = i != 0 ? ᛶᛵᲈ.ᲁᛱᲇᛳ(r1.ᛶᛴᛵᲁ.getContext(), i) : null;
        r1.ᲇᛲᛲᛳ();
    }

    public void setOverlayMode(boolean z) {
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᲈᛳᛸ = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        ᛷᲈᛸᲀ();
        ((ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ).ᛷᲈᛸᲀ = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        ᛷᲈᛸᲀ();
        ᛸᲁᲀᛲ r2 = (ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ;
        if (r2.ᛲᛲᛸᲈ) {
            return;
        }
        Toolbar toolbar = r2.ᛶᛴᛵᲁ;
        r2.ᲁᲈᲁᛶ = charSequence;
        if ((r2.ᲈᛵᲇᛶ & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (r2.ᛲᛲᛸᲈ) {
                ᛶᛷᛶᛵ.ᲇᛸᛵᛶ(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // yyds.ᛸᛵᲈ
    public final boolean ᛴᛱᛲᛵ(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᛶᛴᛵᲁ(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    public final void ᛷᲈᛸᲀ() {
        ᛴᛵᲇᛶ wrapper;
        if (this.ᲁᲈᲁᛶ == null) {
            this.ᲁᲈᲁᛶ = (ContentFrameLayout) findViewById(1711865932);
            this.ᛸᛳᛱᛷ = (ActionBarContainer) findViewById(1711865933);
            KeyEvent.Callback callbackFindViewById = findViewById(1711865931);
            if (callbackFindViewById instanceof ᛴᛵᲇᛶ) {
                wrapper = (ᛴᛵᲇᛶ) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.ᲀᛵᛵᲁ = wrapper;
        }
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᛸᛲᛵᲁ(int i, int i2, int[] iArr, int i3) {
    }

    public final void ᛸᛳᛱᛷ(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(ᛶᲈᛸ);
        this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.ᛷᲈᛸᲀ = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.ᲁᲈᛳᛸ = context.getApplicationInfo().targetSdkVersion < 19;
        this.ᛲᲀᛳᛶ = new OverScroller(context);
    }

    public final void ᲀᛵᛵᲁ(int i) {
        ᛷᲈᛸᲀ();
        if (i == 2) {
            ((ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void ᲁᲈᛳᛸ(ᛳᛱᛶᲈ r4, ᲇᛸᲁᛷ r5) {
        ᛷᲈᛸᲀ();
        ᛸᲁᲀᛲ r3 = (ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ;
        Toolbar toolbar = r3.ᛶᛴᛵᲁ;
        ᛱᛳᲀᛳ r1 = r3.ᛶᛲᲁᲀ;
        if (r1 == null) {
            r1 = new ᛱᛳᲀᛳ(toolbar.getContext());
            r3.ᛶᛲᲁᲀ = r1;
        }
        r1.ᲀᛵᛵᲁ = r5;
        if (r4 == null && toolbar.ᛴᛱᛲᛵ == null) {
            return;
        }
        toolbar.ᛴᛱᛲᛵ();
        ᛳᛱᛶᲈ r6 = toolbar.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ;
        if (r6 == r4) {
            return;
        }
        if (r6 != null) {
            r6.ᛸᛳᛶᲁ(toolbar.ᛴᛸᲁᛷ);
            r6.ᛸᛳᛶᲁ(toolbar.ᛳᲁᲇ);
        }
        if (toolbar.ᛳᲁᲇ == null) {
            toolbar.ᛳᲁᲇ = new ᛲᛲᛷᛸ(toolbar);
        }
        r1.ᛸᛴᲈᛳ = true;
        Context context = toolbar.ᛲᛴᲁᛷ;
        if (r4 != null) {
            r4.ᲈᛵᲇᛶ(r1, context);
            r4.ᲈᛵᲇᛶ(toolbar.ᛳᲁᲇ, toolbar.ᛲᛴᲁᛷ);
        } else {
            r1.ᲇᛲᛲᛳ(context, null);
            toolbar.ᛳᲁᲇ.ᲇᛲᛲᛳ(toolbar.ᛲᛴᲁᛷ, null);
            r1.ᲇᛸᛵᛶ();
            toolbar.ᛳᲁᲇ.ᲇᛸᛵᛶ();
        }
        toolbar.ᛴᛱᛲᛵ.setPopupTheme(toolbar.ᲇᲈᛱᛵ);
        toolbar.ᛴᛱᛲᛵ.setPresenter(r1);
        toolbar.ᛴᛸᲁᛷ = r1;
        toolbar.ᲈᛶᛱᛳ();
    }

    public final void ᲁᲈᲁᛶ() {
        removeCallbacks(this.ᛱᛸᛷᛸ);
        removeCallbacks(this.ᲇᛵᲀᛷ);
        ViewPropertyAnimator viewPropertyAnimator = this.ᲁᛵᛵᛶ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᲇᛲᛲᛳ(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // yyds.ᲇᛸᲈ
    public final void ᲇᛸᛵᛶ(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ᲈᛵᲇᛶ(viewGroup, i, i2, i3, i4, i5);
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᲈᛵᲇᛶ(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(viewGroup, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ᲁᲀᲈᛳ(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        ᛷᲈᛸᲀ();
        ᛸᲁᲀᛲ r0 = (ᛸᲁᲀᛲ) this.ᲀᛵᛵᲁ;
        r0.ᛸᛲᛵᲁ = drawable;
        r0.ᲇᛲᛲᛳ();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }
}
