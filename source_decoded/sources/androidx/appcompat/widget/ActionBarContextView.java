package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import yyds.ᛱᛳᛷᛶ;
import yyds.ᛱᛳᲀᛳ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛶᛵᲈ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛷᛴᲀᲈ;
import yyds.ᲀᲀᛴᛱ;
import yyds.ᲀᲈᛳᲁ;
import yyds.ᲀᲈᲁᛷ;
import yyds.ᲇᛲᛳᲀ;
import yyds.ᲇᲀᛷᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ActionBarContextView extends ViewGroup {
    public final Context ᛲᛲᛸᲈ;
    public CharSequence ᛲᛴᲁᛷ;
    public final ᲀᲈᛳᲁ ᛴᛱᛲᛵ;
    public View ᛵᛷᛶ;
    public TextView ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public boolean ᛶᛲᲁᲀ;
    public ᲀᲀᛴᛱ ᛷᲈᛸᲀ;
    public ᛱᛳᲀᛳ ᛸᛳᛱᛷ;
    public View ᛸᛳᛶᲁ;
    public final int ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public CharSequence ᲁᛱᲇᛳ;
    public LinearLayout ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public ActionMenuView ᲁᲈᲁᛶ;
    public View ᲇᲈᛱᛵ;
    public final int ᲇᲈᛷᲈ;
    public final int ᲈᛴᛱᲇ;
    public TextView ᲈᛶᛱᛳ;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, 1711538206);
        this.ᛴᛱᛲᛵ = new ᲀᲈᛳᲁ(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(1711538180, typedValue, true) || typedValue.resourceId == 0) {
            this.ᛲᛲᛸᲈ = context;
        } else {
            this.ᛲᛲᛸᲈ = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛸᛲᛵᲁ, 1711538206, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : ᛶᛵᲈ.ᲁᛱᲇᛳ(context, resourceId);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        setBackground(drawable);
        this.ᛸᛴᲈᛳ = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.ᲈᛴᛱᲇ = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.ᲇᲈᛷᲈ = typedArrayObtainStyledAttributes.getResourceId(2, 1712062469);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int ᛲᛲᛸᲈ(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
            return -measuredWidth;
        }
        view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        return measuredWidth;
    }

    public static int ᛴᛱᛲᛵ(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.ᛷᲈᛸᲀ != null ? this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ : getVisibility();
    }

    public int getContentHeight() {
        return this.ᲀᛵᛵᲁ;
    }

    public CharSequence getSubtitle() {
        return this.ᛲᛴᲁᛷ;
    }

    public CharSequence getTitle() {
        return this.ᲁᛱᲇᛳ;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, ᛵᛸᛸᛵ.ᛶᛴᛵᲁ, 1711538183, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        ᛱᛳᲀᛳ r4 = this.ᛸᛳᛱᛷ;
        if (r4 != null) {
            Configuration configuration2 = r4.ᛲᛲᛸᲈ.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            r4.ᛵᲇᛴᲇ = i;
            ᛳᛱᛶᲈ r5 = r4.ᲁᲈᲁᛶ;
            if (r5 != null) {
                r5.ᲇᲈᛱᛵ(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ᛱᛳᲀᛳ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᛴᛱᛲᛵ();
            ᛱᛳᛷᛶ r1 = this.ᛸᛳᛱᛷ.ᲇᲈᛷᲈ;
            if (r1 == null || !r1.ᲈᛵᲇᛶ()) {
                return;
            }
            r1.ᛸᛳᛱᛷ.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.ᛶᛲᲁᲀ = false;
        }
        if (!this.ᛶᛲᲁᲀ) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.ᛶᛲᲁᲀ = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.ᛶᛲᲁᲀ = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean z2 = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(this);
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.ᲇᲈᛱᛵ;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ᲇᲈᛱᛵ.getLayoutParams();
            if (z2) {
                int i7 = marginLayoutParams.rightMargin;
                i5 = marginLayoutParams.leftMargin;
                i6 = paddingRight - i7;
            } else {
                int i8 = marginLayoutParams.leftMargin;
                i5 = marginLayoutParams.rightMargin;
                i6 = paddingRight + i8;
            }
            int i9 = ᛲᛲᛸᲈ(this.ᲇᲈᛱᛵ, i6, paddingTop, paddingTop2, z2) + i6;
            paddingRight = z2 ? i9 - i5 : i9 + i5;
        }
        LinearLayout linearLayout = this.ᲁᛵᲀᛵ;
        if (linearLayout != null && this.ᛸᛳᛶᲁ == null && linearLayout.getVisibility() != 8) {
            paddingRight += ᛲᛲᛸᲈ(this.ᲁᛵᲀᛵ, paddingRight, paddingTop, paddingTop2, z2);
        }
        View view2 = this.ᛸᛳᛶᲁ;
        if (view2 != null) {
            ᛲᛲᛸᲈ(view2, paddingRight, paddingTop, paddingTop2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.ᲁᲈᲁᛶ;
        if (actionMenuView != null) {
            ᛲᛲᛸᲈ(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.ᲀᛵᛵᲁ;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.ᲇᲈᛱᛵ;
        if (view != null) {
            int i3 = ᛴᛱᛲᛵ(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ᲇᲈᛱᛵ.getLayoutParams();
            paddingLeft = i3 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.ᲁᲈᲁᛶ;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.ᲁᛵᲀᛵ;
        if (linearLayout != null && this.ᛸᛳᛶᲁ == null) {
            if (this.ᛶᛱᛳᛸ) {
                linearLayout.measure(0, iMakeMeasureSpec);
                int measuredWidth = this.ᲁᛵᲀᛵ.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.ᲁᛵᲀᛵ.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = ᛴᛱᛲᛵ(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.ᛸᛳᛶᲁ;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.ᛸᛳᛶᲁ.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.ᲀᛵᛵᲁ > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ᲁᲈᛳᛸ = false;
        }
        if (!this.ᲁᲈᛳᛸ) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.ᲁᲈᛳᛸ = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.ᲁᲈᛳᛸ = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.ᲀᛵᛵᲁ = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.ᛸᛳᛶᲁ;
        if (view2 != null) {
            removeView(view2);
        }
        this.ᛸᛳᛶᲁ = view;
        if (view != null && (linearLayout = this.ᲁᛵᲀᛵ) != null) {
            removeView(linearLayout);
            this.ᲁᛵᲀᛵ = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.ᛲᛴᲁᛷ = charSequence;
        ᛸᛲᛵᲁ();
    }

    public void setTitle(CharSequence charSequence) {
        this.ᲁᛱᲇᛳ = charSequence;
        ᛸᛲᛵᲁ();
        ᛶᛷᛶᛵ.ᲇᛸᛵᛶ(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.ᛶᛱᛳᛸ) {
            requestLayout();
        }
        this.ᛶᛱᛳᛸ = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void ᛸᛲᛵᲁ() {
        if (this.ᲁᛵᲀᛵ == null) {
            LayoutInflater.from(getContext()).inflate(1712062464, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.ᲁᛵᲀᛵ = linearLayout;
            this.ᲈᛶᛱᛳ = (TextView) linearLayout.findViewById(1711865937);
            this.ᛵᲇᛴᲇ = (TextView) this.ᲁᛵᲀᛵ.findViewById(1711865936);
            int i = this.ᛸᛴᲈᛳ;
            if (i != 0) {
                this.ᲈᛶᛱᛳ.setTextAppearance(getContext(), i);
            }
            int i2 = this.ᲈᛴᛱᲇ;
            if (i2 != 0) {
                this.ᛵᲇᛴᲇ.setTextAppearance(getContext(), i2);
            }
        }
        this.ᲈᛶᛱᛳ.setText(this.ᲁᛱᲇᛳ);
        this.ᛵᲇᛴᲇ.setText(this.ᛲᛴᲁᛷ);
        boolean zIsEmpty = TextUtils.isEmpty(this.ᲁᛱᲇᛳ);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.ᛲᛴᲁᛷ);
        this.ᛵᲇᛴᲇ.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.ᲁᛵᲀᛵ.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.ᲁᛵᲀᛵ.getParent() == null) {
            addView(this.ᲁᛵᲀᛵ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ᲀᲀᛴᛱ ᛸᛳᛱᛷ(int i, long j) {
        ᲀᲀᛴᛱ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
        ᲀᲈᛳᲁ r1 = this.ᛴᛱᛲᛵ;
        if (i != 0) {
            ᲀᲀᛴᛱ r3 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(this);
            r3.ᛶᛴᛵᲁ(0.0f);
            r3.ᲇᛲᛲᛳ(j);
            r1.ᲇᛲᛲᛳ.ᛷᲈᛸᲀ = r3;
            r1.ᲈᛵᲇᛶ = i;
            r3.ᛸᛲᛵᲁ(r1);
            return r3;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ᲀᲀᛴᛱ r4 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(this);
        r4.ᛶᛴᛵᲁ(1.0f);
        r4.ᲇᛲᛲᛳ(j);
        r1.ᲇᛲᛲᛳ.ᛷᲈᛸᲀ = r4;
        r1.ᲈᛵᲇᛶ = i;
        r4.ᛸᛲᛵᲁ(r1);
        return r4;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: ᲁᲈᲁᛶ, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            ᲀᲀᛴᛱ r0 = this.ᛷᲈᛸᲀ;
            if (r0 != null) {
                r0.ᲈᛵᲇᛶ();
            }
            super.setVisibility(i);
        }
    }

    public final void ᲇᛲᛲᛳ(ᲇᛲᛳᲀ r6) {
        View view = this.ᲇᲈᛱᛵ;
        byte b = 0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.ᲇᲈᛷᲈ, (ViewGroup) this, false);
            this.ᲇᲈᛱᛵ = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.ᲇᲈᛱᛵ);
        }
        View viewFindViewById = this.ᲇᲈᛱᛵ.findViewById(1711865946);
        this.ᛵᛷᛶ = viewFindViewById;
        viewFindViewById.setOnClickListener(new ᛷᛴᲀᲈ(r6, b));
        ᛳᛱᛶᲈ r7 = r6.ᛸᛲᛵᲁ();
        ᛱᛳᲀᛳ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᛴᛱᛲᛵ();
            ᛱᛳᛷᛶ r1 = r0.ᲇᲈᛷᲈ;
            if (r1 != null && r1.ᲈᛵᲇᛶ()) {
                r1.ᛸᛳᛱᛷ.dismiss();
            }
        }
        ᛱᛳᲀᛳ r2 = new ᛱᛳᲀᛳ(getContext());
        this.ᛸᛳᛱᛷ = r2;
        r2.ᛵᛷᛶ = true;
        r2.ᛸᛳᛶᲁ = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        r7.ᲈᛵᲇᛶ(this.ᛸᛳᛱᛷ, this.ᛲᛲᛸᲈ);
        ᛱᛳᲀᛳ r8 = this.ᛸᛳᛱᛷ;
        ᲀᲈᲁᛷ r3 = r8.ᛶᛲᲁᲀ;
        if (r3 == null) {
            ᲀᲈᲁᛷ r4 = (ᲀᲈᲁᛷ) r8.ᛸᛳᛱᛷ.inflate(r8.ᛷᲈᛸᲀ, (ViewGroup) this, false);
            r8.ᛶᛲᲁᲀ = r4;
            r4.ᲈᛵᲇᛶ(r8.ᲁᲈᲁᛶ);
            r8.ᲇᛸᛵᛶ();
        }
        ᲀᲈᲁᛷ r5 = r8.ᛶᛲᲁᲀ;
        if (r3 != r5) {
            ((ActionMenuView) r5).setPresenter(r8);
        }
        ActionMenuView actionMenuView = (ActionMenuView) r5;
        this.ᲁᲈᲁᛶ = actionMenuView;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        actionMenuView.setBackground(null);
        addView(this.ᲁᲈᲁᛶ, layoutParams);
    }

    public final void ᲇᛸᛵᛶ() {
        removeAllViews();
        this.ᛸᛳᛶᲁ = null;
        this.ᲁᲈᲁᛶ = null;
        this.ᛸᛳᛱᛷ = null;
        View view = this.ᛵᛷᛶ;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
