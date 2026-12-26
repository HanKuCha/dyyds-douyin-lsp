package yyds;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᲈᛴ implements GestureDetector.OnGestureListener {
    public final /* synthetic */ ᛴᲁᛴᲀ ᛶᛴᛵᲁ;

    public ᛴᛲᲈᛴ(ᛴᲁᛴᲀ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ᛴᲁᛴᲀ r2 = this.ᛶᛴᛵᲁ;
        ᲇᛱᛳᛳ r3 = (ᲇᛱᛳᛳ) r2.ᛸᛲᛵᲁ;
        if (!r2.ᲇᛲᛲᛳ) {
            int i = r2.ᲈᛵᲇᛶ;
            if (i == 1) {
                if (Math.abs(f) > Math.abs(f2)) {
                    r3.ᲁᲈᲁᛶ(new ᛸᛱᛲᲀ(f > 0.0f ? 1 : 2));
                    return true;
                }
            } else if (i == 2 && Math.abs(f2) > Math.abs(f)) {
                r3.ᲁᲈᲁᛶ(new ᛸᛱᛲᲀ(f2 > 0.0f ? 1 : 2));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }
}
