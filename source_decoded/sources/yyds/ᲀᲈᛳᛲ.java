package yyds;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛳᛲ implements ᲇᲁᛶᛴ {
    public final /* synthetic */ ᲇᛷᛱᛴ ᛶᛴᛵᲁ;

    public ᲀᲈᛳᛲ(ᲇᛷᛱᛴ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final void ᛶᛴᛵᲁ(MotionEvent motionEvent) {
        ᲇᛷᛱᛴ r8 = this.ᛶᛴᛵᲁ;
        ᛵᲁᲈᲁ r0 = r8.ᲁᛵᲀᛵ;
        r8.ᛶᛱᛳᛸ.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = r8.ᲈᛶᛱᛳ;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (r8.ᲁᲈᛳᛸ != -1) {
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(r8.ᲁᲈᛳᛸ);
            if (iFindPointerIndex >= 0) {
                r8.ᛸᛳᛱᛷ(actionMasked, iFindPointerIndex, motionEvent);
            }
            ᛳᛵᲁᲈ r4 = r8.ᲇᛲᛲᛳ;
            if (r4 != null) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (iFindPointerIndex >= 0) {
                            r8.ᛵᛷᛶ(r8.ᛲᛴᲁᛷ, iFindPointerIndex, motionEvent);
                            r8.ᛲᛴᲁᛷ(r4);
                            r8.ᛸᛳᛶᲁ.removeCallbacks(r0);
                            r0.run();
                            r8.ᛸᛳᛶᲁ.invalidate();
                            return;
                        }
                        return;
                    }
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == r8.ᲁᲈᛳᛸ) {
                                r8.ᲁᲈᛳᛸ = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                r8.ᛵᛷᛶ(r8.ᛲᛴᲁᛷ, actionIndex, motionEvent);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker2 = r8.ᲈᛶᛱᛳ;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                }
                r8.ᲇᲈᛱᛵ(null, 0);
                r8.ᲁᲈᛳᛸ = -1;
            }
        }
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final void ᲇᛲᛲᛳ(boolean z) {
        if (z) {
            this.ᛶᛴᛵᲁ.ᲇᲈᛱᛵ(null, 0);
        }
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final boolean ᲈᛵᲇᛶ(MotionEvent motionEvent) {
        int iFindPointerIndex;
        ᲇᛷᛱᛴ r8 = this.ᛶᛴᛵᲁ;
        r8.ᛶᛱᛳᛸ.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        ᛲᲀᛶᲇ r1 = null;
        if (actionMasked == 0) {
            r8.ᲁᲈᛳᛸ = motionEvent.getPointerId(0);
            r8.ᛸᛲᛵᲁ = motionEvent.getX();
            r8.ᲇᛸᛵᛶ = motionEvent.getY();
            VelocityTracker velocityTracker = r8.ᲈᛶᛱᛳ;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            r8.ᲈᛶᛱᛳ = VelocityTracker.obtain();
            if (r8.ᲇᛲᛲᛳ == null) {
                ArrayList arrayList = r8.ᲇᲈᛱᛵ;
                if (!arrayList.isEmpty()) {
                    View view = r8.ᲁᲈᛳᛸ(motionEvent);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ᛲᲀᛶᲇ r6 = (ᛲᲀᛶᲇ) arrayList.get(size);
                        if (r6.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ == view) {
                            r1 = r6;
                            break;
                        }
                    }
                }
                if (r1 != null) {
                    ᛳᛵᲁᲈ r0 = r1.ᲇᛸᛵᛶ;
                    r8.ᛸᛲᛵᲁ -= r1.ᛸᛳᛱᛷ;
                    r8.ᲇᛸᛵᛶ -= r1.ᲀᛵᛵᲁ;
                    r8.ᛷᲈᛸᲀ(r0, true);
                    if (r8.ᛶᛴᛵᲁ.remove(r0.ᛶᛴᛵᲁ)) {
                        r8.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(r8.ᛸᛳᛶᲁ, r0);
                    }
                    r8.ᲇᲈᛱᛵ(r0, r1.ᛴᛱᛲᛵ);
                    r8.ᛵᛷᛶ(r8.ᛲᛴᲁᛷ, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            r8.ᲁᲈᛳᛸ = -1;
            r8.ᲇᲈᛱᛵ(null, 0);
        } else {
            int i = r8.ᲁᲈᛳᛸ;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                r8.ᛸᛳᛱᛷ(actionMasked, iFindPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = r8.ᲈᛶᛱᛳ;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return r8.ᲇᛲᛲᛳ != null;
    }
}
