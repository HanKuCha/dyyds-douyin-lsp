package yyds;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᲁᲈᛶ implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final int ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public ᛷᲀᛳᛳ ᛷᲈᛸᲀ;
    public final View ᛸᛳᛱᛷ;
    public ᛷᲀᛳᛳ ᲀᛵᛵᲁ;
    public final int[] ᲁᛱᲇᛳ = new int[2];
    public boolean ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;

    public ᛳᲁᲈᛶ(View view) {
        this.ᛸᛳᛱᛷ = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.ᛴᛱᛲᛵ = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.ᛲᛲᛸᲈ = tapTimeout;
        this.ᲁᲈᲁᛶ = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        ᲀᛳᛴᛷ r4;
        boolean z2 = this.ᲁᲈᛳᛸ;
        View view2 = this.ᛸᛳᛱᛷ;
        if (z2) {
            ᛱᲇᲈ r5 = ᲈᛵᲇᛶ();
            if (r5 != null && r5.ᛶᛴᛵᲁ() && (r4 = r5.ᛴᛱᛲᛵ()) != null && r4.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.ᲁᛱᲇᛳ;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                r4.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean z3 = r4.ᲈᛵᲇᛶ(motionEventObtainNoHistory, this.ᛶᛲᲁᲀ);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z4 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (z3 && z4) {
                    z = true;
                } else if (ᛸᛲᛵᲁ()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (ᛸᛲᛵᲁ()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.ᛶᛲᲁᲀ = motionEvent.getPointerId(0);
                    ᛷᲀᛳᛳ r14 = this.ᲀᛵᛵᲁ;
                    if (r14 == null) {
                        r14 = new ᛷᲀᛳᛳ(this, (byte) 0);
                        this.ᲀᛵᛵᲁ = r14;
                    }
                    view2.postDelayed(r14, this.ᛲᛲᛸᲈ);
                    ᛷᲀᛳᛳ r15 = this.ᛷᲈᛸᲀ;
                    if (r15 == null) {
                        r15 = new ᛷᲀᛳᛳ(this, (byte) 1);
                        this.ᛷᲈᛸᲀ = r15;
                    }
                    view2.postDelayed(r15, this.ᲁᲈᲁᛶ);
                } else if (actionMasked2 == 1) {
                    ᛶᛴᛵᲁ();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.ᛶᛲᲁᲀ);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.ᛴᛱᛲᛵ;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            ᛶᛴᛵᲁ();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (ᲇᛲᛲᛳ()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    ᛶᛴᛵᲁ();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.ᲁᲈᛳᛸ = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.ᲁᲈᛳᛸ = false;
        this.ᛶᛲᲁᲀ = -1;
        ᛷᲀᛳᛳ r1 = this.ᲀᛵᛵᲁ;
        if (r1 != null) {
            this.ᛸᛳᛱᛷ.removeCallbacks(r1);
        }
    }

    public final void ᛶᛴᛵᲁ() {
        ᛷᲀᛳᛳ r0 = this.ᛷᲈᛸᲀ;
        View view = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            view.removeCallbacks(r0);
        }
        ᛷᲀᛳᛳ r2 = this.ᲀᛵᛵᲁ;
        if (r2 != null) {
            view.removeCallbacks(r2);
        }
    }

    public boolean ᛸᛲᛵᲁ() {
        ᛱᲇᲈ r1 = ᲈᛵᲇᛶ();
        if (r1 == null || !r1.ᛶᛴᛵᲁ()) {
            return true;
        }
        r1.dismiss();
        return true;
    }

    public abstract boolean ᲇᛲᛲᛳ();

    public abstract ᛱᲇᲈ ᲈᛵᲇᛶ();
}
