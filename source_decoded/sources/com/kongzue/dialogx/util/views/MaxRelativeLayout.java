package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import yyds.ᛱᲇᲇᲈ;
import yyds.ᛵᛵᲁᲀ;
import yyds.ᛸᛷᲇᛵ;
import yyds.ᛸᛸᲈᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class MaxRelativeLayout extends RelativeLayout {
    public int ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public View.OnTouchListener ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    public MaxRelativeLayout(Context context) {
        super(context);
        this.ᲁᲈᛳᛸ = -1;
        ᛶᛴᛵᲁ(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.ᲁᛱᲇᛳ;
        if (onTouchListener != null) {
            this.ᛲᛴᲁᛷ = onTouchListener.onTouch(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getDialogXSafetyMode() {
        return this.ᛷᲈᛸᲀ;
    }

    public ᛵᛵᲁᲀ getOnYChanged() {
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.ᛶᛲᲁᲀ != 0) {
            WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.ᛲᛴᲁᛷ;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int i3 = this.ᲁᲈᛳᛸ;
        if (i3 == -1 && size2 != 0) {
            this.ᲁᲈᛳᛸ = size2;
            i3 = size2;
        }
        if (this.ᲀᛵᛵᲁ) {
            this.ᛴᛱᛲᛵ = Math.min(this.ᛴᛱᛲᛵ, Math.min(size2, i3));
        }
        int i4 = this.ᛲᛲᛸᲈ;
        if (size > i4 && i4 != 0) {
            size = getPaddingBottom() + i4 + getPaddingTop();
        }
        int i5 = this.ᛴᛱᛲᛵ;
        if (size2 > i5 && i5 != 0) {
            size2 = getPaddingLeft() + i5 + getPaddingRight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
    }

    public void setContentView(View view) {
    }

    public void setMinHeight(int i) {
        if (i > 0) {
            this.ᛸᛳᛱᛷ = i;
        }
    }

    public void setMinWidth(int i) {
        if (i > 0) {
            this.ᲁᲈᲁᛶ = i;
        }
    }

    public void setNavBarHeight(int i) {
        this.ᛶᛲᲁᲀ = i;
        invalidate();
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.ᲁᛱᲇᛳ = onTouchListener;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    @Override // android.view.View
    public void setY(float f) {
        super.setY(f);
    }

    public final void ᛶᛴᛵᲁ(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛸᛸᲈᲀ.ᲈᛵᲇᛶ);
            this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.ᲁᲈᲁᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        int minimumWidth = this.ᲁᲈᲁᛶ;
        if (minimumWidth == 0) {
            minimumWidth = getMinimumWidth();
        }
        this.ᲁᲈᲁᛶ = minimumWidth;
        int minimumHeight = this.ᛸᛳᛱᛷ;
        if (minimumHeight == 0) {
            minimumHeight = getMinimumHeight();
        }
        this.ᛸᛳᛱᛷ = minimumHeight;
        if (isInEditMode()) {
            return;
        }
        animate().setUpdateListener(new ᛸᛷᲇᛵ());
    }

    public MaxRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᲁᲈᛳᛸ = -1;
        ᛶᛴᛵᲁ(context, attributeSet);
    }
}
