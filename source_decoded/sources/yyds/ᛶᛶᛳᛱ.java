package yyds;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroupOverlay;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛶᛳᛱ {
    public final int ᛲᛲᛸᲈ;
    public float ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public float ᛵᛷᛶ;
    public final Rect ᛵᲇᛴᲇ;
    public int ᛶᛲᲁᲀ;
    public final int ᛶᛴᛵᲁ;
    public final ᛴᛷᛲᛲ ᛷᲈᛸᲀ;
    public final ᲇᛱᛳᛶ ᛸᛲᛵᲁ;
    public final View ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public final View ᲀᛵᛵᲁ;
    public float ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public final CustomRecyclerView ᲇᛲᛲᛳ;
    public final ᲈᛸᲇᲇ ᲇᛸᛵᛶ;
    public float ᲇᲈᛱᛵ;
    public final int ᲈᛵᲇᛶ;
    public final ᲇᛷᲇᛱ ᲈᛶᛱᛳ;

    public ᛶᛶᛳᛱ(CustomRecyclerView customRecyclerView, ᲇᛱᛳᛶ r5, Drawable drawable, Drawable drawable2, ᲇᛵᛶᲁ r8, ᲈᛸᲇᲇ r9) {
        ᛶᲇᛸᛵ r0 = (ᛶᲇᛸᛵ) r5.ᛲᛲᛸᲈ;
        this.ᲈᛶᛱᛳ = new ᲇᛷᲇᛱ(this, (byte) 0);
        this.ᛵᲇᛴᲇ = new Rect();
        this.ᛶᛴᛵᲁ = customRecyclerView.getResources().getDimensionPixelSize(1711734872);
        Context context = customRecyclerView.getContext();
        this.ᲈᛵᲇᛶ = ViewConfiguration.get(context).getScaledTouchSlop();
        this.ᲇᛲᛲᛳ = customRecyclerView;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r9;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("trackDrawable.getIntrinsicWidth() < 0");
            throw null;
        }
        this.ᛴᛱᛲᛵ = intrinsicWidth;
        int intrinsicWidth2 = drawable2.getIntrinsicWidth();
        if (intrinsicWidth2 < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("thumbDrawable.getIntrinsicWidth() < 0");
            throw null;
        }
        this.ᛲᛲᛸᲈ = intrinsicWidth2;
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        if (intrinsicHeight < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("thumbDrawable.getIntrinsicHeight() < 0");
            throw null;
        }
        this.ᲁᲈᲁᛶ = intrinsicHeight;
        View view = new View(context);
        this.ᛸᛳᛱᛷ = view;
        view.setBackground(drawable);
        View view2 = new View(context);
        this.ᲀᛵᛵᲁ = view2;
        view2.setBackground(drawable2);
        ᛴᛷᛲᛲ r7 = new ᛴᛷᛲᛲ(context, null);
        this.ᛷᲈᛸᲀ = r7;
        r7.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r8.accept(r7);
        ViewGroupOverlay overlay = customRecyclerView.getOverlay();
        overlay.add(view);
        overlay.add(view2);
        overlay.add(r7);
        ᲇᛸᛵᛶ();
        r7.setAlpha(0.0f);
        r0.ᲁᲈᲁᛶ(new ᲀᲈᛵᛳ(new ᲇᛷᲇᛱ(this, (byte) 1)));
        r0.ᛸᛳᛱᛷ(new ᛸᛵᛵᛷ(new ᲇᛷᲇᛱ(this, (byte) 2), (byte) 2));
        r0.ᛸᛴᲈᛳ.add(new ᲇᛳᛷᲀ(new ᛵᛱᛵ(this, (byte) 3)));
    }

    public final void ᛲᛲᛸᲈ(boolean z) {
        if (this.ᲁᛵᲀᛵ != z) {
            this.ᲁᛵᲀᛵ = z;
            CustomRecyclerView customRecyclerView = this.ᲇᛲᛲᛳ;
            if (z) {
                customRecyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z2 = this.ᲁᛵᲀᛵ;
            View view = this.ᛸᛳᛱᛷ;
            view.setPressed(z2);
            boolean z3 = this.ᲁᛵᲀᛵ;
            View view2 = this.ᲀᛵᛵᲁ;
            view2.setPressed(z3);
            boolean z4 = this.ᲁᛵᲀᛵ;
            ᛴᛷᛲᛲ r4 = this.ᛷᲈᛸᲀ;
            ᲈᛸᲇᲇ r5 = this.ᲇᛸᛵᛶ;
            if (!z4) {
                ᲇᛸᛵᛶ();
                if (r5.ᲇᛲᛲᛳ) {
                    r5.ᲇᛲᛲᛳ = false;
                    r4.animate().alpha(0.0f).setDuration(200L).start();
                    return;
                }
                return;
            }
            customRecyclerView.removeCallbacks(this.ᲈᛶᛱᛳ);
            r5.ᛶᛴᛵᲁ(view, view2);
            if (r5.ᲇᛲᛲᛳ) {
                return;
            }
            r5.ᲇᛲᛲᛳ = true;
            r4.animate().alpha(1.0f).setDuration(150L).start();
        }
    }

    public final void ᛴᛱᛲᛵ(int i) {
        Rect rect = ᛶᛴᛵᲁ();
        int height = ((this.ᲇᛲᛲᛳ.getHeight() - rect.top) - rect.bottom) - this.ᲁᲈᲁᛶ;
        if (i < 0) {
            i = 0;
        } else if (i > height) {
            i = height;
        }
        int i2 = (int) ((((long) ᲈᛵᲇᛶ()) * ((long) i)) / ((long) height));
        ᲇᛱᛳᛶ r6 = this.ᛸᛲᛵᲁ;
        ᛶᲇᛸᛵ r1 = (ᛶᲇᛸᛵ) r6.ᛲᛲᛸᲈ;
        r1.ᛸᛸᛶᲈ();
        int paddingTop = i2 - r1.getPaddingTop();
        int i3 = r6.ᲇᲈᛷᲈ();
        int iMax = Math.max(0, paddingTop / i3);
        int i4 = (i3 * iMax) - paddingTop;
        LinearLayoutManager linearLayoutManager = r6.ᲇᛵᲀᛷ();
        if (linearLayoutManager == null) {
            return;
        }
        if (linearLayoutManager instanceof GridLayoutManager) {
            iMax *= ((GridLayoutManager) linearLayoutManager).ᲀᲈᛳᲁ;
        }
        linearLayoutManager.ᲁᲀᲈᛳ(iMax, i4 - r1.getPaddingTop());
    }

    public final Rect ᛶᛴᛵᲁ() {
        CustomRecyclerView customRecyclerView = this.ᲇᛲᛲᛳ;
        int paddingLeft = customRecyclerView.getPaddingLeft();
        int paddingTop = customRecyclerView.getPaddingTop();
        int paddingRight = customRecyclerView.getPaddingRight();
        int paddingBottom = customRecyclerView.getPaddingBottom();
        Rect rect = this.ᛵᲇᛴᲇ;
        rect.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
        return rect;
    }

    public final boolean ᛸᛲᛵᲁ(View view, float f, float f2) {
        CustomRecyclerView customRecyclerView = this.ᲇᛲᛲᛳ;
        int scrollX = customRecyclerView.getScrollX();
        int scrollY = customRecyclerView.getScrollY();
        return ᲇᛲᛲᛳ(f, view.getLeft() - scrollX, view.getRight() - scrollX, customRecyclerView.getWidth()) && ᲇᛲᛲᛳ(f2, view.getTop() - scrollY, view.getBottom() - scrollY, customRecyclerView.getHeight());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public final void ᲁᲈᲁᛶ() {
        int i;
        int i2 = ᲈᛵᲇᛶ();
        int paddingTop = 0;
        boolean z = i2 > 0;
        this.ᲁᲈᛳᛸ = z;
        if (z) {
            Rect rect = ᛶᛴᛵᲁ();
            long height = ((this.ᲇᛲᛲᛳ.getHeight() - rect.top) - rect.bottom) - this.ᲁᲈᲁᛶ;
            ᲇᛱᛳᛶ r4 = this.ᛸᛲᛵᲁ;
            ᛶᲇᛸᛵ r5 = (ᛶᲇᛸᛵ) r4.ᛲᛲᛸᲈ;
            int i3 = -1;
            if (r5.getChildCount() != 0) {
                View childAt = r5.getChildAt(0);
                if (r4.ᲇᛵᲀᛷ() == null) {
                    i = -1;
                } else {
                    i = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(childAt);
                }
            } else {
                i = -1;
            }
            LinearLayoutManager linearLayoutManager = r4.ᲇᛵᲀᛷ();
            if (linearLayoutManager == null) {
                i = -1;
            } else if (linearLayoutManager instanceof GridLayoutManager) {
                i /= ((GridLayoutManager) linearLayoutManager).ᲀᲈᛳᲁ;
            }
            if (i != -1) {
                int i4 = r4.ᲇᲈᛷᲈ();
                Rect rect2 = (Rect) r4.ᲁᲈᲁᛶ;
                if (r5.getChildCount() != 0) {
                    ᛶᲇᛸᛵ.ᲇᛱᲈᛵ(rect2, r5.getChildAt(0));
                    i3 = rect2.top;
                }
                paddingTop = ((i * i4) + r5.getPaddingTop()) - i3;
            }
            paddingTop = (int) ((height * ((long) paddingTop)) / ((long) i2));
        }
        this.ᛶᛲᲁᲀ = paddingTop;
    }

    public final boolean ᲇᛲᛲᛳ(float f, int i, int i2, int i3) {
        int i4 = i2 - i;
        int i5 = this.ᛶᛴᛵᲁ;
        if (i4 < i5) {
            int i6 = i - ((i5 - i4) / 2);
            if (i6 < 0) {
                i6 = 0;
            }
            int i7 = i6 + i5;
            if (i7 > i3) {
                i6 = i3 - i5;
                if (i6 < 0) {
                    i6 = 0;
                }
            } else {
                i3 = i7;
            }
            if (f >= i6 && f < i3) {
                return true;
            }
        } else if (f >= i && f < i2) {
            return true;
        }
        return false;
    }

    public final void ᲇᛸᛵᛶ() {
        CustomRecyclerView customRecyclerView = this.ᲇᛲᛲᛳ;
        ᲇᛷᲇᛱ r1 = this.ᲈᛶᛱᛳ;
        customRecyclerView.removeCallbacks(r1);
        this.ᲇᛸᛵᛶ.getClass();
        customRecyclerView.postDelayed(r1, 1500L);
    }

    public final int ᲈᛵᲇᛶ() {
        int i;
        int i2;
        ᲇᛱᛳᛶ r0 = this.ᛸᛲᛵᲁ;
        ᛶᲇᛸᛵ r1 = (ᛶᲇᛸᛵ) r0.ᛲᛲᛸᲈ;
        LinearLayoutManager linearLayoutManager = r0.ᲇᛵᲀᛷ();
        int paddingBottom = 0;
        if (linearLayoutManager == null || (i = linearLayoutManager.ᛱᛸᛷᛸ()) == 0) {
            i = 0;
        } else if (linearLayoutManager instanceof GridLayoutManager) {
            i = ((i - 1) / ((GridLayoutManager) linearLayoutManager).ᲀᲈᛳᲁ) + 1;
        }
        if (i != 0 && (i2 = r0.ᲇᲈᛷᲈ()) != 0) {
            paddingBottom = r1.getPaddingBottom() + (i * i2) + r1.getPaddingTop();
        }
        return paddingBottom - this.ᲇᛲᛲᛳ.getHeight();
    }
}
