package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import yyds.ᛲᛸᛱᲀ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᲁᛵᲈᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ActionBarContainer extends FrameLayout {
    public View ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public Drawable ᛷᲈᛸᲀ;
    public Drawable ᛸᛳᛱᛷ;
    public Drawable ᲀᛵᛵᲁ;
    public final int ᲁᛱᲇᛳ;
    public final boolean ᲁᲈᛳᛸ;
    public View ᲁᲈᲁᛶ;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ᛲᛸᛱᲀ r0 = new ᛲᛸᛱᲀ(this);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        setBackground(r0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛶᛴᛵᲁ);
        boolean z = false;
        this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getDrawable(0);
        this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getDrawable(2);
        this.ᲁᛱᲇᛳ = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == 1711867031) {
            this.ᲁᲈᛳᛸ = true;
            this.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.ᲁᲈᛳᛸ ? !(this.ᛸᛳᛱᛷ != null || this.ᲀᛵᛵᲁ != null) : this.ᛷᲈᛸᲀ == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.ᛸᛳᛱᛷ;
        if (drawable != null && drawable.isStateful()) {
            this.ᛸᛳᛱᛷ.setState(getDrawableState());
        }
        Drawable drawable2 = this.ᲀᛵᛵᲁ;
        if (drawable2 != null && drawable2.isStateful()) {
            this.ᲀᛵᛵᲁ.setState(getDrawableState());
        }
        Drawable drawable3 = this.ᛷᲈᛸᲀ;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.ᛷᲈᛸᲀ.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.ᛸᛳᛱᛷ;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.ᲀᛵᛵᲁ;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.ᛷᲈᛸᲀ;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.ᛲᛲᛸᲈ = findViewById(1711865931);
        this.ᲁᲈᲁᛶ = findViewById(1711865939);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.ᛴᛱᛲᛵ || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.ᲁᲈᛳᛸ) {
            Drawable drawable = this.ᛷᲈᛸᲀ;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.ᛸᛳᛱᛷ == null) {
                z2 = false;
            } else if (this.ᛲᛲᛸᲈ.getVisibility() == 0) {
                this.ᛸᛳᛱᛷ.setBounds(this.ᛲᛲᛸᲈ.getLeft(), this.ᛲᛲᛸᲈ.getTop(), this.ᛲᛲᛸᲈ.getRight(), this.ᛲᛲᛸᲈ.getBottom());
            } else {
                View view = this.ᲁᲈᲁᛶ;
                if (view == null || view.getVisibility() != 0) {
                    this.ᛸᛳᛱᛷ.setBounds(0, 0, 0, 0);
                } else {
                    this.ᛸᛳᛱᛷ.setBounds(this.ᲁᲈᲁᛶ.getLeft(), this.ᲁᲈᲁᛶ.getTop(), this.ᲁᲈᲁᛶ.getRight(), this.ᲁᲈᲁᛶ.getBottom());
                }
            }
            this.ᛶᛲᲁᲀ = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.ᛲᛲᛸᲈ == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.ᲁᛱᲇᛳ) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.ᛲᛲᛸᲈ == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.ᛸᛳᛱᛷ;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.ᛸᛳᛱᛷ);
        }
        this.ᛸᛳᛱᛷ = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.ᛲᛲᛸᲈ;
            if (view != null) {
                this.ᛸᛳᛱᛷ.setBounds(view.getLeft(), this.ᛲᛲᛸᲈ.getTop(), this.ᛲᛲᛸᲈ.getRight(), this.ᛲᛲᛸᲈ.getBottom());
            }
        }
        boolean z = false;
        if (!this.ᲁᲈᛳᛸ ? !(this.ᛸᛳᛱᛷ != null || this.ᲀᛵᛵᲁ != null) : this.ᛷᲈᛸᲀ == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.ᛷᲈᛸᲀ;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.ᛷᲈᛸᲀ);
        }
        this.ᛷᲈᛸᲀ = drawable;
        boolean z = this.ᲁᲈᛳᛸ;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.ᛷᲈᛸᲀ) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.ᛸᛳᛱᛷ != null || this.ᲀᛵᛵᲁ != null) : this.ᛷᲈᛸᲀ == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.ᲀᛵᛵᲁ;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.ᲀᛵᛵᲁ);
        }
        this.ᲀᛵᛵᲁ = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.ᛶᛲᲁᲀ && this.ᲀᛵᛵᲁ != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.ᲁᲈᛳᛸ ? !(this.ᛸᛳᛱᛷ != null || this.ᲀᛵᛵᲁ != null) : this.ᛷᲈᛸᲀ == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(ᲁᛵᲈᛳ r1) {
    }

    public void setTransitioning(boolean z) {
        this.ᛴᛱᛲᛵ = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.ᛸᛳᛱᛷ;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.ᲀᛵᛵᲁ;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.ᛷᲈᛸᲀ;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.ᛸᛳᛱᛷ;
        boolean z = this.ᲁᲈᛳᛸ;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.ᲀᛵᛵᲁ && this.ᛶᛲᲁᲀ) {
            return true;
        }
        return (drawable == this.ᛷᲈᛸᲀ && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }
}
