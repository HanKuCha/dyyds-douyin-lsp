package yyds;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛳᲈ extends GestureDetector.SimpleOnGestureListener {
    public boolean ᛶᛴᛵᲁ = true;
    public final /* synthetic */ ᲇᛷᛱᛴ ᲈᛵᲇᛶ;

    public ᛷᛵᛳᲈ(ᲇᛷᛱᛴ r1) {
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        ᲇᛷᛱᛴ r3;
        View view;
        ᛳᛵᲁᲈ r0;
        if (!this.ᛶᛴᛵᲁ || (view = (r3 = this.ᲈᛵᲇᛶ).ᲁᲈᛳᛸ(motionEvent)) == null || (r0 = r3.ᛸᛳᛶᲁ.ᛵᛱᛲᛴ(view)) == null || (ᲇᲀᛱᲁ.ᲈᛵᲇᛶ(196611, r3.ᛸᛳᛶᲁ.getLayoutDirection()) & 16711680) == 0) {
            return;
        }
        int pointerId = motionEvent.getPointerId(0);
        int i = r3.ᲁᲈᛳᛸ;
        if (pointerId == i) {
            int iFindPointerIndex = motionEvent.findPointerIndex(i);
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            r3.ᛸᛲᛵᲁ = x;
            r3.ᲇᛸᛵᛶ = y;
            r3.ᛸᛳᛱᛷ = 0.0f;
            r3.ᲁᲈᲁᛶ = 0.0f;
            r3.ᲇᲈᛱᛵ(r0, 2);
        }
    }
}
