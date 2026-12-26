package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.WeakHashMap;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛳᲀᛸᛸ;
import yyds.ᛴᛸᛷᲀ;
import yyds.ᛵᲈᲈᛶ;
import yyds.ᛶᛱᲈᲇ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᛸᛵᛶ;
import yyds.ᛶᲈᛳᛱ;
import yyds.ᛷᛲᛴᛵ;
import yyds.ᛸᛴᛷᛷ;
import yyds.ᛸᛸᛳᛶ;
import yyds.ᲀᲇᛲᲁ;
import yyds.ᲀᲈᛵᲇ;
import yyds.ᲇᛴᛱᛵ;
import yyds.ᲇᛸᲈ;
import yyds.ᲈᛵᛳᛴ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class NestedScrollView extends FrameLayout implements ᲇᛸᲈ, ᛶᲈᛳᛱ {
    public static final ᛶᛱᲈᲇ ᛵᛸᛵᛴ = new ᛶᛱᲈᲇ();
    public static final int[] ᲁᛱᲀᲈ = {R.attr.fillViewport};
    public final ᛸᛸᛳᛶ ᛱᛸᛷᛸ;
    public long ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public int ᛲᲀᛳᛶ;
    public final int[] ᛳᲈᲁᛲ;
    public final float ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public final int ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public int ᛶᛲᲁᲀ;
    public final ᲀᲇᛲᲁ ᛶᲈᛸ;
    public final EdgeEffect ᛷᲈᛸᲀ;
    public final OverScroller ᛸᛳᛱᛷ;
    public VelocityTracker ᛸᛳᛶᲁ;
    public final int ᛸᛴᲈᛳ;
    public final EdgeEffect ᲀᛵᛵᲁ;
    public float ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲇᛳ;
    public int ᲁᛵᛵᛶ;
    public boolean ᲁᛵᲀᛵ;
    public ᲇᛴᛱᛵ ᲁᲈᛳᛸ;
    public final Rect ᲁᲈᲁᛶ;
    public final ᛳᲀᛸᛸ ᲇᛵᲀᛷ;
    public ᲈᛵᛳᛴ ᲇᲀᛴᛸ;
    public View ᲇᲈᛱᛵ;
    public final int[] ᲇᲈᛷᲈ;
    public final int ᲈᛴᛱᲇ;
    public boolean ᲈᛶᛱᛳ;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538727);
        this.ᲁᲈᲁᛶ = new Rect();
        this.ᲁᛱᲇᛳ = true;
        this.ᛲᛴᲁᛷ = false;
        this.ᲇᲈᛱᛵ = null;
        this.ᛵᛷᛶ = false;
        this.ᲈᛶᛱᛳ = true;
        this.ᛶᛱᛳᛸ = -1;
        this.ᲇᲈᛷᲈ = new int[2];
        this.ᛳᲈᲁᛲ = new int[2];
        this.ᛶᲈᛸ = new ᲀᲇᛲᲁ(getContext(), new ᛷᛲᛴᛵ((Object) this, (byte) 28));
        int i = Build.VERSION.SDK_INT;
        this.ᲀᛵᛵᲁ = i >= 31 ? ᛴᛸᛷᲀ.ᛶᛴᛵᲁ(context, attributeSet) : new EdgeEffect(context);
        this.ᛷᲈᛸᲀ = i >= 31 ? ᛴᛸᛷᲀ.ᛶᛴᛵᲁ(context, attributeSet) : new EdgeEffect(context);
        this.ᛴᛱᛲᛵ = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.ᛸᛳᛱᛷ = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.ᛵᲇᛴᲇ = viewConfiguration.getScaledTouchSlop();
        this.ᛸᛴᲈᛳ = viewConfiguration.getScaledMinimumFlingVelocity();
        this.ᲈᛴᛱᲇ = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᲁᛱᲀᲈ, 1711538727, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.ᛱᛸᛷᛸ = new ᛸᛸᛳᛶ();
        this.ᲇᛵᲀᛷ = new ᛳᲀᛸᛸ(this);
        setNestedScrollingEnabled(true);
        ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(this, ᛵᛸᛵᛴ);
    }

    private ᲇᛴᛱᛵ getScrollFeedbackProvider() {
        ᲇᛴᛱᛵ r0 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            return r0;
        }
        ᲇᛴᛱᛵ r1 = new ᲇᛴᛱᛵ(this);
        this.ᲁᲈᛳᛸ = r1;
        return r1;
    }

    public static boolean ᲁᲈᛳᛸ(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && ᲁᲈᛳᛸ((View) parent, nestedScrollView);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i;
        int scrollRange;
        int overScrollMode;
        OverScroller overScroller = this.ᛸᛳᛱᛷ;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i2 = currY - this.ᲁᛵᛵᛶ;
        int height = getHeight();
        EdgeEffect edgeEffect = this.ᲀᛵᛵᲁ;
        EdgeEffect edgeEffect2 = this.ᛷᲈᛸᲀ;
        if (i2 <= 0 || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
            if (i2 < 0 && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) != 0.0f) {
                float f = height;
                iRound = Math.round(ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect2, (i2 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (iRound != i2) {
                    edgeEffect2.finish();
                }
            }
            int i3 = i2;
            this.ᲁᛵᛵᛶ = currY;
            iArr = this.ᛳᲈᲁᛲ;
            iArr[1] = 0;
            this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(0, i3, 1, iArr, null);
            i = i3 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                ᲀᲈᛵᲇ.ᛶᛴᛵᲁ(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i != 0) {
                int scrollY = getScrollY();
                ᲇᲈᛱᛵ(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i4 = i - scrollY2;
                iArr[1] = 0;
                this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(0, scrollY2, 0, i4, this.ᲇᲈᛷᲈ, 1, iArr);
                i = i4 - iArr[1];
            }
            if (i != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                ᲈᛴᛱᲇ(1);
            }
            if (overScroller.isFinished()) {
                ᲈᛴᛱᲇ(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect, ((-i2) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i2) {
            edgeEffect.finish();
        }
        i2 -= iRound;
        int i5 = i2;
        this.ᲁᛵᛵᛶ = currY;
        iArr = this.ᛳᲈᲁᛲ;
        iArr[1] = 0;
        this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(0, i5, 1, iArr, null);
        i = i5 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            ᲀᲈᛵᲇ.ᛶᛴᛵᲁ(this, Math.abs(overScroller.getCurrVelocity()));
        }
        if (i != 0) {
            int scrollY3 = getScrollY();
            ᲇᲈᛱᛵ(i, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i6 = i - scrollY4;
            iArr[1] = 0;
            this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(0, scrollY4, 0, i6, this.ᲇᲈᛷᲈ, 1, iArr);
            i = i6 - iArr[1];
        }
        if (i != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            ᲈᛴᛱᲇ(1);
        }
        if (overScroller.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            ᲈᛴᛱᲇ(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || ᛸᛳᛱᛷ(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.ᲇᛵᲀᛷ.ᛶᛴᛵᲁ(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.ᲇᛵᲀᛷ.ᲈᛵᲇᛶ(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.ᲀᛵᛵᲁ;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            } else {
                paddingLeft = 0;
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.ᛷᲈᛸᲀ;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        ᛸᛸᛳᛶ r1 = this.ᛱᛸᛷᛸ;
        return r1.ᛶᛴᛵᲁ | r1.ᲈᛵᲇᛶ;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        float f = this.ᲀᲈᛳᲁ;
        if (f != 0.0f) {
            return f;
        }
        TypedValue typedValue = new TypedValue();
        Context context = getContext();
        if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Expected theme to define listPreferredItemHeight.");
            return 0.0f;
        }
        float dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
        this.ᲀᲈᛳᲁ = dimension;
        return dimension;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.ᲇᛵᲀᛷ.ᛴᛱᛲᛵ(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), 0);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ᛲᛴᲁᛷ = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.ᛵᛷᛶ) {
            if (ᛶᛸᛵᛶ.ᛶᛱᛳᛸ(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i = 9;
                width = (int) motionEvent.getX();
            } else if (ᛶᛸᛵᛶ.ᛶᛱᛳᛸ(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i = 26;
                axisValue = axisValue2;
            } else {
                i = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                ᲁᛵᲀᛵ(-((int) (getVerticalScrollFactorCompat() * axisValue)), i, motionEvent, width, 1, ᛶᛸᛵᛶ.ᛶᛱᛳᛸ(motionEvent, 8194));
                if (i == 0) {
                    return true;
                }
                this.ᛶᲈᛸ.ᛶᛴᛵᲁ(motionEvent, i);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.ᛵᛷᛶ) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.ᛸᛳᛱᛷ;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y < childAt.getTop() - scrollY || y >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!ᛸᛴᲈᛳ(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.ᛵᛷᛶ = z;
                    velocityTracker = this.ᛸᛳᛶᲁ;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.ᛸᛳᛶᲁ = null;
                    }
                } else {
                    this.ᛶᛲᲁᲀ = y;
                    this.ᛶᛱᛳᛸ = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.ᛸᛳᛶᲁ;
                    if (velocityTracker3 == null) {
                        this.ᛸᛳᛶᲁ = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.ᛸᛳᛶᲁ.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!ᛸᛴᲈᛳ(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.ᛵᛷᛶ = z;
                    this.ᲇᛵᲀᛷ.ᛲᛲᛸᲈ(2, 0);
                }
            } else {
                if (!ᛸᛴᲈᛳ(motionEvent)) {
                    z = false;
                }
                this.ᛵᛷᛶ = z;
                velocityTracker = this.ᛸᛳᛶᲁ;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.ᛸᛳᛶᲁ = null;
                }
            }
        } else if (i == 1) {
            this.ᛵᛷᛶ = false;
            this.ᛶᛱᛳᛸ = -1;
            velocityTracker2 = this.ᛸᛳᛶᲁ;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.ᛸᛳᛶᲁ = null;
            }
            if (this.ᛸᛳᛱᛷ.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            ᲈᛴᛱᲇ(0);
        } else if (i == 2) {
            int i2 = this.ᛶᛱᛳᛸ;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.ᛶᛲᲁᲀ) > this.ᛵᲇᛴᲇ && (getNestedScrollAxes() & 2) == 0) {
                        this.ᛵᛷᛶ = true;
                        this.ᛶᛲᲁᲀ = y2;
                        VelocityTracker velocityTrackerObtain = this.ᛸᛳᛶᲁ;
                        if (velocityTrackerObtain == null) {
                            velocityTrackerObtain = VelocityTracker.obtain();
                            this.ᛸᛳᛶᲁ = velocityTrackerObtain;
                        }
                        velocityTrackerObtain.addMovement(motionEvent);
                        this.ᛲᲀᛳᛶ = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.ᛵᛷᛶ = false;
            this.ᛶᛱᛳᛸ = -1;
            velocityTracker2 = this.ᛸᛳᛶᲁ;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.ᛸᛳᛶᲁ = null;
            }
            if (this.ᛸᛳᛱᛷ.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            ᲈᛴᛱᲇ(0);
        } else if (i == 6) {
            ᛲᛴᲁᛷ(motionEvent);
        }
        return this.ᛵᛷᛶ;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.ᲁᛱᲇᛳ = false;
        View view = this.ᲇᲈᛱᛵ;
        if (view != null && ᲁᲈᛳᛸ(view, this)) {
            View view2 = this.ᲇᲈᛱᛵ;
            Rect rect = this.ᲁᲈᲁᛶ;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int i6 = ᲁᲈᲁᛶ(rect);
            if (i6 != 0) {
                scrollBy(0, i6);
            }
        }
        this.ᲇᲈᛱᛵ = null;
        if (!this.ᛲᛴᲁᛷ) {
            if (this.ᲇᲀᛴᛸ != null) {
                scrollTo(getScrollX(), this.ᲇᲀᛴᛸ.ᛴᛱᛲᛵ);
                this.ᲇᲀᛴᛸ = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i5 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.ᛲᛴᲁᛷ = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.ᲁᛵᲀᛵ || View.MeasureSpec.getMode(i2) == 0 || getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int measuredHeight = childAt.getMeasuredHeight();
        int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
        if (measuredHeight < measuredHeight2) {
            childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        ᲀᛵᛵᲁ((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.ᲇᛵᲀᛷ.ᲈᛵᲇᛶ(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(i, i2, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ᲁᛱᲇᛳ(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        ᛶᛴᛵᲁ(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || !ᛶᛲᲁᲀ(viewFindNextFocus, 0, getHeight())) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ᲈᛵᛳᛴ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ᲈᛵᛳᛴ r2 = (ᲈᛵᛳᛴ) parcelable;
        super.onRestoreInstanceState(r2.getSuperState());
        this.ᲇᲀᛴᛸ = r2;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ᲈᛵᛳᛴ r1 = new ᲈᛵᛳᛴ(super.onSaveInstanceState());
        r1.ᛴᛱᛲᛵ = getScrollY();
        return r1;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !ᛶᛲᲁᲀ(viewFindFocus, 0, i4)) {
            return;
        }
        Rect rect = this.ᲁᲈᲁᛶ;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int i5 = ᲁᲈᲁᛶ(rect);
        if (i5 != 0) {
            if (this.ᲈᛶᛱᛳ) {
                ᛵᲇᛴᲇ(0, i5, false);
            } else {
                scrollBy(0, i5);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return ᛴᛱᛲᛵ(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        ᲇᛲᛲᛳ(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x012d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float f;
        int iRound;
        int i;
        int iAbs;
        int i2;
        ViewParent parent2;
        if (this.ᛸᛳᛶᲁ == null) {
            this.ᛸᛳᛶᲁ = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ᛲᲀᛳᛶ = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.ᛲᲀᛳᛶ);
        ᛳᲀᛸᛸ r4 = this.ᲇᛵᲀᛷ;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.ᲀᛵᛵᲁ;
            EdgeEffect edgeEffect2 = this.ᛷᲈᛸᲀ;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.ᛸᛳᛶᲁ;
                velocityTracker.computeCurrentVelocity(1000, this.ᲈᛴᛱᲇ);
                int yVelocity = (int) velocityTracker.getYVelocity(this.ᛶᛱᛳᛸ);
                if (Math.abs(yVelocity) >= this.ᛸᛴᲈᛳ) {
                    if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
                        int i3 = -yVelocity;
                        if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) == 0.0f) {
                            float f3 = i3;
                            if (!r4.ᲈᛵᲇᛶ(0.0f, f3)) {
                                dispatchNestedFling(0.0f, f3, true);
                                ᲀᛵᛵᲁ(i3);
                            }
                        } else if (ᲈᛶᛱᛳ(edgeEffect2, i3)) {
                            edgeEffect2.onAbsorb(i3);
                        } else {
                            ᲀᛵᛵᲁ(i3);
                        }
                    } else if (ᲈᛶᛱᛳ(edgeEffect, yVelocity)) {
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        ᲀᛵᛵᲁ(-yVelocity);
                    }
                } else if (this.ᛸᛳᛱᛷ.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.ᛶᛱᛳᛸ = -1;
                this.ᛵᛷᛶ = false;
                VelocityTracker velocityTracker2 = this.ᛸᛳᛶᲁ;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.ᛸᛳᛶᲁ = null;
                }
                ᲈᛴᛱᲇ(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.ᛶᛱᛳᛸ);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.ᛶᛱᛳᛸ + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i4 = this.ᛶᛲᲁᲀ - y;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i4 / getHeight();
                    if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) != 0.0f) {
                        f = -ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect, -height, x);
                        if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) != 0.0f) {
                        f = ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect2, height, 1.0f - x);
                        if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f2 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i = i4 - iRound;
                        if (!this.ᛵᛷᛶ) {
                            iAbs = Math.abs(i);
                            i2 = this.ᛵᲇᛴᲇ;
                            if (iAbs > i2) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.ᛵᛷᛶ = true;
                                if (i > 0) {
                                    i -= i2;
                                } else {
                                    i += i2;
                                }
                            }
                        }
                        if (this.ᛵᛷᛶ) {
                            int i5 = ᲁᛵᲀᛵ(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.ᛶᛲᲁᲀ = y - i5;
                            this.ᛲᲀᛳᛶ += i5;
                        }
                    }
                    f2 = f;
                    iRound = Math.round(f2 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i = i4 - iRound;
                    if (!this.ᛵᛷᛶ) {
                        iAbs = Math.abs(i);
                        i2 = this.ᛵᲇᛴᲇ;
                        if (iAbs > i2) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.ᛵᛷᛶ = true;
                            if (i > 0) {
                                i -= i2;
                            } else {
                                i += i2;
                            }
                        }
                    }
                    if (this.ᛵᛷᛶ) {
                        int i6 = ᲁᛵᲀᛵ(i, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.ᛶᛲᲁᲀ = y - i6;
                        this.ᛲᲀᛳᛶ += i6;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.ᛵᛷᛶ && getChildCount() > 0) {
                    if (this.ᛸᛳᛱᛷ.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.ᛶᛱᛳᛸ = -1;
                this.ᛵᛷᛶ = false;
                VelocityTracker velocityTracker3 = this.ᛸᛳᛶᲁ;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.ᛸᛳᛶᲁ = null;
                }
                ᲈᛴᛱᲇ(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.ᛶᛲᲁᲀ = (int) motionEvent.getY(actionIndex);
                this.ᛶᛱᛳᛸ = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                ᛲᛴᲁᛷ(motionEvent);
                this.ᛶᛲᲁᲀ = (int) motionEvent.getY(motionEvent.findPointerIndex(this.ᛶᛱᛳᛸ));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.ᛵᛷᛶ && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.ᛸᛳᛱᛷ;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                ᲈᛴᛱᲇ(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.ᛶᛲᲁᲀ = y2;
            this.ᛶᛱᛳᛸ = pointerId;
            r4.ᛲᛲᛸᲈ(2, 0);
        }
        VelocityTracker velocityTracker4 = this.ᛸᛳᛶᲁ;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.ᲁᛱᲇᛳ) {
            this.ᲇᲈᛱᛵ = view2;
        } else {
            Rect rect = this.ᲁᲈᲁᛶ;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int i = ᲁᲈᲁᛶ(rect);
            if (i != 0) {
                scrollBy(0, i);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int i = ᲁᲈᲁᛶ(rect);
        boolean z2 = i != 0;
        if (z2) {
            if (z) {
                scrollBy(0, i);
                return z2;
            }
            ᛵᲇᛴᲇ(0, i, false);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.ᛸᛳᛶᲁ) != null) {
            velocityTracker.recycle();
            this.ᛸᛳᛶᲁ = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.ᲁᛱᲇᛳ = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.ᲁᛵᲀᛵ) {
            this.ᲁᛵᲀᛵ = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ᛳᲀᛸᛸ r2 = this.ᲇᛵᲀᛷ;
        if (r2.ᛸᛲᛵᲁ) {
            ViewGroup viewGroup = r2.ᲇᛲᛲᛳ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            viewGroup.stopNestedScroll();
        }
        r2.ᛸᛲᛵᲁ = z;
    }

    public void setOnScrollChangeListener(ᛵᲈᲈᛶ r1) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.ᲈᛶᛱᛳ = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.ᲇᛵᲀᛷ.ᛲᛲᛸᲈ(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        ᲈᛴᛱᲇ(0);
    }

    public final boolean ᛲᛲᛸᲈ(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !ᛶᛲᲁᲀ(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            ᲁᛵᲀᛵ(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.ᲁᲈᲁᛶ;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            ᲁᛵᲀᛵ(ᲁᲈᲁᛶ(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (view != null && view.isFocused() && !ᛶᛲᲁᲀ(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final void ᛲᛴᲁᛷ(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.ᛶᛱᛳᛸ) {
            int i = actionIndex == 0 ? 1 : 0;
            this.ᛶᛲᲁᲀ = (int) motionEvent.getY(i);
            this.ᛶᛱᛳᛸ = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.ᛸᛳᛶᲁ;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // yyds.ᛸᛵᲈ
    public final boolean ᛴᛱᛲᛵ(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    public final void ᛵᛷᛶ(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.ᲁᲈᲁᛶ;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        ᛸᛳᛶᲁ(i, i2, i3);
    }

    public final void ᛵᲇᛴᲇ(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.ᛲᛲᛸᲈ > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.ᛸᛳᛱᛷ.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z) {
                this.ᲇᛵᲀᛷ.ᛲᛲᛸᲈ(2, 1);
            } else {
                ᲈᛴᛱᲇ(1);
            }
            this.ᲁᛵᛵᛶ = getScrollY();
            postInvalidateOnAnimation();
        } else {
            OverScroller overScroller = this.ᛸᛳᛱᛷ;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                ᲈᛴᛱᲇ(1);
            }
            scrollBy(i, i2);
        }
        this.ᛲᛲᛸᲈ = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean ᛶᛲᲁᲀ(View view, int i, int i2) {
        Rect rect = this.ᲁᲈᲁᛶ;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᛶᛴᛵᲁ(View view, View view2, int i, int i2) {
        ᛸᛸᛳᛶ r2 = this.ᛱᛸᛷᛸ;
        if (i2 == 1) {
            r2.ᲈᛵᲇᛶ = i;
        } else {
            r2.ᛶᛴᛵᲁ = i;
        }
        this.ᲇᛵᲀᛷ.ᛲᛲᛸᲈ(2, i2);
    }

    public final boolean ᛷᲈᛸᲀ(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.ᲁᲈᲁᛶ;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return ᛸᛳᛶᲁ(i, rect.top, rect.bottom);
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᛸᛲᛵᲁ(int i, int i2, int[] iArr, int i3) {
        this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(i, i2, i3, iArr, null);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    public final boolean ᛸᛳᛱᛷ(KeyEvent keyEvent) {
        View viewFindFocus;
        View viewFindNextFocus;
        this.ᲁᲈᲁᛶ.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? ᛷᲈᛸᲀ(33) : ᛲᛲᛸᲈ(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? ᛷᲈᛸᲀ(130) : ᛲᛲᛸᲈ(130);
                    }
                    if (keyCode == 62) {
                        ᛵᛷᛶ(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return ᛷᲈᛸᲀ(33);
                    }
                    if (keyCode == 93) {
                        return ᛷᲈᛸᲀ(130);
                    }
                    if (keyCode == 122) {
                        ᛵᛷᛶ(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        ᛵᛷᛶ(130);
                        return false;
                    }
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
        } else if (isFocused()) {
            viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus == null) {
            }
        }
        return false;
    }

    public final boolean ᛸᛳᛶᲁ(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = !z2 ? bottom <= view.getBottom() : top >= view.getTop();
                    if (!z3) {
                        if (z4) {
                            z3 = true;
                        } else if (z5) {
                        }
                        view = view2;
                    } else if (z4 && z5) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i2 < scrollY || i3 > i4) {
            ᲁᛵᲀᛵ(z2 ? i2 - scrollY : i3 - i4, -1, null, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i);
        }
        return z;
    }

    public final boolean ᛸᛴᲈᛳ(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.ᲀᛵᛵᲁ;
        if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) != 0.0f) {
            ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.ᛷᲈᛸᲀ;
        if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) == 0.0f) {
            return z;
        }
        ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void ᲀᛵᛵᲁ(int i) {
        if (getChildCount() > 0) {
            this.ᛸᛳᛱᛷ.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.ᲇᛵᲀᛷ.ᛲᛲᛸᲈ(2, 1);
            this.ᲁᛵᛵᛶ = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                ᲀᲈᛵᲇ.ᛶᛴᛵᲁ(this, Math.abs(this.ᛸᛳᛱᛷ.getCurrVelocity()));
            }
        }
    }

    public final void ᲁᛱᲇᛳ(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    public final int ᲁᛵᲀᛵ(int i, int i2, MotionEvent motionEvent, int i3, int i4, boolean z) {
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        ᛳᲀᛸᛸ r10 = this.ᲇᛵᲀᛷ;
        if (i4 == 1) {
            r10.ᛲᛲᛸᲈ(2, i4);
        }
        boolean z4 = this.ᲇᛵᲀᛷ.ᲇᛲᛲᛳ(0, i, i4, this.ᛳᲈᲁᛲ, this.ᲇᲈᛷᲈ);
        int[] iArr = this.ᲇᲈᛷᲈ;
        int[] iArr2 = this.ᛳᲈᲁᛲ;
        if (z4) {
            i5 = i - iArr2[1];
            i6 = iArr[1];
        } else {
            i5 = i;
            i6 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z5 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z6 = ᲇᲈᛱᛵ(i5, 0, scrollY, scrollRange) && !r10.ᛴᛱᛲᛵ(i4);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().ᛶᛴᛵᲁ.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i2, scrollY2);
        }
        iArr2[1] = 0;
        this.ᲇᛵᲀᛷ.ᛸᛲᛵᲁ(0, scrollY2, 0, i5 - scrollY2, this.ᲇᲈᛷᲈ, i4, iArr2);
        int i7 = i6 + iArr[1];
        int i8 = i5 - iArr2[1];
        int i9 = scrollY + i8;
        EdgeEffect edgeEffect = this.ᛷᲈᛸᲀ;
        EdgeEffect edgeEffect2 = this.ᲀᛵᛵᲁ;
        if (i9 >= 0) {
            if (i9 > scrollRange && z5) {
                ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect, i8 / getHeight(), 1.0f - (i3 / getWidth()));
                if (motionEvent != null) {
                    z2 = false;
                    getScrollFeedbackProvider().ᛶᛴᛵᲁ.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i2, false);
                } else {
                    z2 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z3 = z2;
            } else {
                z3 = z6;
            }
            if (z3 && i4 == 0 && (velocityTracker = this.ᛸᛳᛶᲁ) != null) {
                velocityTracker.clear();
            }
            if (i4 == 1) {
                ᲈᛴᛱᲇ(i4);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i7;
        }
        if (z5) {
            ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect2, (-i8) / getHeight(), i3 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().ᛶᛴᛵᲁ.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i2, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z2 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z3 = z2;
        } else {
            postInvalidateOnAnimation();
            z3 = z2;
        }
        if (z3) {
            velocityTracker.clear();
        }
        if (i4 == 1) {
            ᲈᛴᛱᲇ(i4);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i7;
    }

    public final int ᲁᲈᲁᛶ(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᲇᛲᛲᛳ(View view, int i) {
        ᛸᛸᛳᛶ r0 = this.ᛱᛸᛷᛸ;
        if (i == 1) {
            r0.ᲈᛵᲇᛶ = 0;
        } else {
            r0.ᛶᛴᛵᲁ = 0;
        }
        ᲈᛴᛱᲇ(i);
    }

    @Override // yyds.ᲇᛸᲈ
    public final void ᲇᛸᛵᛶ(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ᲁᛱᲇᛳ(i4, i5, iArr);
    }

    public final boolean ᲇᲈᛱᛵ(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        int i6;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i7 = i3 + i;
        if (i2 > 0 || i2 < 0) {
            i5 = 0;
            z = true;
        } else {
            i5 = i2;
            z = false;
        }
        if (i7 <= i4) {
            if (i7 < 0) {
                i6 = 0;
            } else {
                i6 = i7;
                z2 = false;
            }
            if (z2 && !this.ᲇᛵᲀᛷ.ᛴᛱᛲᛵ(1)) {
                this.ᛸᛳᛱᛷ.springBack(i5, i6, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i5, i6);
            return !z || z2;
        }
        i6 = i4;
        z2 = true;
        if (z2) {
            this.ᛸᛳᛱᛷ.springBack(i5, i6, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i5, i6);
        if (z) {
        }
    }

    public final void ᲈᛴᛱᲇ(int i) {
        this.ᲇᛵᲀᛷ.ᲁᲈᲁᛶ(i);
    }

    @Override // yyds.ᛸᛵᲈ
    public final void ᲈᛵᲇᛶ(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5) {
        ᲁᛱᲇᛳ(i4, i5, null);
    }

    public final boolean ᲈᛶᛱᛳ(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float f = ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i) * 0.35f;
        float f2 = this.ᛴᛱᛲᛵ * 0.015f;
        return ((float) (Math.exp(1.7362676463664735d * Math.log((double) (fAbs / f2))) * ((double) f2))) < f;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ScrollView can host only one direct child");
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }
}
