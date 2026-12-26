package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲀᛳᛴᛷ extends ListView {
    public int ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public final Rect ᛴᛱᛲᛵ;
    public ᛵᲁᲈᲁ ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final boolean ᲁᛱᲇᛳ;
    public ᛵᲀᲀᲇ ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public ᛸᛲᲀᛱ ᲇᲈᛱᛵ;

    public ᲀᛳᛴᛷ(Context context, boolean z) {
        super(context, null, 1711538444);
        this.ᛴᛱᛲᛵ = new Rect();
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᲈᲁᛶ = 0;
        this.ᛸᛳᛱᛷ = 0;
        this.ᲀᛵᛵᲁ = 0;
        this.ᲁᛱᲇᛳ = z;
        setCacheColorHint(0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.ᛴᛱᛲᛵ;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.ᛵᛷᛶ == null) {
            super.drawableStateChanged();
            ᛵᲀᲀᲇ r0 = this.ᲁᲈᛳᛸ;
            if (r0 != null) {
                r0.ᛲᛲᛸᲈ = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.ᛲᛴᲁᛷ && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.ᲁᛱᲇᛳ || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.ᲁᛱᲇᛳ || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.ᲁᛱᲇᛳ || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.ᲁᛱᲇᛳ && this.ᛶᛲᲁᲀ) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.ᛵᛷᛶ = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        byte b = 7;
        if (actionMasked == 10 && this.ᛵᛷᛶ == null) {
            ᛵᲁᲈᲁ r1 = new ᛵᲁᲈᲁ(this, b);
            this.ᛵᛷᛶ = r1;
            post(r1);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (ᲈᛵᛱᲈ.ᛸᛲᛵᲁ) {
                    try {
                        ᲈᛵᛱᲈ.ᛶᛴᛵᲁ.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        ᲈᛵᛱᲈ.ᲈᛵᲇᛶ.invoke(this, Integer.valueOf(iPointToPosition));
                        ᲈᛵᛱᲈ.ᲇᛲᛲᛳ.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                } else {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.ᛲᛴᲁᛷ && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.ᛷᲈᛸᲀ = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        ᛵᲁᲈᲁ r0 = this.ᛵᛷᛶ;
        if (r0 != null) {
            ᲀᛳᛴᛷ r1 = (ᲀᛳᛴᛷ) r0.ᛲᛲᛸᲈ;
            r1.ᛵᛷᛶ = null;
            r1.removeCallbacks(r0);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.ᛶᛲᲁᲀ = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        ᛵᲀᲀᲇ r0;
        if (drawable != null) {
            r0 = new ᛵᲀᲀᲇ(drawable);
            r0.ᛲᛲᛸᲈ = true;
        } else {
            r0 = null;
        }
        this.ᲁᲈᛳᛸ = r0;
        super.setSelector(r0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.ᛲᛲᛸᲈ = rect.left;
        this.ᲁᲈᲁᛶ = rect.top;
        this.ᛸᛳᛱᛷ = rect.right;
        this.ᲀᛵᛵᲁ = rect.bottom;
    }

    public final int ᛶᛴᛵᲁ(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : 0);
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:87:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    public final boolean ᲈᛵᲇᛶ(MotionEvent motionEvent, int i) {
        boolean z;
        boolean z2;
        View childAt;
        View childAt2;
        ᛸᛲᲀᛱ r3;
        int actionMasked = motionEvent.getActionMasked();
        boolean z3 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
                z3 = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z || z3) {
                this.ᛲᛴᲁᛷ = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.ᛷᲈᛸᲀ - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            r3 = this.ᲇᲈᛱᛵ;
            if (z) {
                if (r3 == null) {
                    r3 = new ᛸᛲᲀᛱ(this);
                    this.ᲇᲈᛱᛵ = r3;
                }
                r3.ᲈᛶᛱᛳ = true;
                r3.onTouch(this, motionEvent);
            } else if (r3 != null) {
                if (r3.ᲈᛶᛱᛳ) {
                    r3.ᛸᛲᛵᲁ();
                }
                r3.ᲈᛶᛱᛳ = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
            z3 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.ᛲᛴᲁᛷ = true;
                ᛱᲈᛷ.ᛶᛴᛵᲁ(this, f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.ᛷᲈᛸᲀ;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.ᛷᲈᛸᲀ = iPointToPosition;
                ᛱᲈᛷ.ᛶᛴᛵᲁ(childAt3, f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.ᛴᛱᛲᛵ;
                rect.set(left, top, right, bottom);
                rect.left -= this.ᛲᛲᛸᲈ;
                rect.top -= this.ᲁᲈᲁᛶ;
                rect.right += this.ᛸᛳᛱᛷ;
                rect.bottom += this.ᲀᛵᛵᲁ;
                if (ᛴᛵᛸᲇ.ᛶᛴᛵᲁ()) {
                    z2 = ᛶᲀᲁᲀ.ᛶᛴᛵᲁ(this);
                } else {
                    Field field = ᛳᛷᲁᛸ.ᛶᛴᛵᲁ;
                    if (field != null) {
                        try {
                            z2 = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                }
                if (childAt3.isEnabled() != z2) {
                    boolean z5 = !z2;
                    if (ᛴᛵᛸᲇ.ᛶᛴᛵᲁ()) {
                        ᛶᲀᲁᲀ.ᲈᛵᲇᛶ(this, z5);
                    } else {
                        Field field2 = ᛳᛷᲁᛸ.ᛶᛴᛵᲁ;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z5));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f, f2);
                }
                ᛵᲀᲀᲇ r0 = this.ᲁᲈᛳᛸ;
                if (r0 != null) {
                    r0.ᛲᛲᛸᲈ = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z3 = false;
                z = true;
            }
        }
        if (z) {
            this.ᛲᛴᲁᛷ = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.ᛷᲈᛸᲀ - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.ᛲᛴᲁᛷ = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.ᛷᲈᛸᲀ - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        r3 = this.ᲇᲈᛱᛵ;
        if (z) {
            if (r3 == null) {
                r3 = new ᛸᛲᲀᛱ(this);
                this.ᲇᲈᛱᛵ = r3;
            }
            r3.ᲈᛶᛱᛳ = true;
            r3.onTouch(this, motionEvent);
        } else if (r3 != null) {
            if (r3.ᲈᛶᛱᛳ) {
                r3.ᛸᛲᛵᲁ();
            }
            r3.ᲈᛶᛱᛳ = false;
        }
        return z;
    }
}
