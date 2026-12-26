package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛲᛱ extends ViewGroup {
    public final HashMap ᛲᛲᛸᲈ;
    public final HashMap ᛴᛱᛲᛵ;

    public ᛸᛴᛲᛱ(Context context) {
        super(context);
        setClipChildren(false);
        this.ᛴᛱᛲᛵ = new HashMap();
        this.ᛲᛲᛸᲈ = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, ᲀᛷᲈᲁ> getHolderToLayoutNode() {
        return this.ᛴᛱᛲᛵ;
    }

    public final HashMap<ᲀᛷᲈᲁ, Object> getLayoutNodeToHolder() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Iterator it = this.ᛴᛱᛲᛵ.keySet().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("widthMeasureSpec should be EXACTLY");
        }
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        Iterator it = this.ᛴᛱᛲᛵ.keySet().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) this.ᛴᛱᛲᛵ.get(childAt);
            if (childAt.isLayoutRequested() && r4 != null) {
                ᲀᛷᲈᲁ.ᛶᛱᛸᛲ(r4, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
