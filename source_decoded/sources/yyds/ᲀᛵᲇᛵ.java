package yyds;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᲇᛵ extends TouchDelegate {
    public boolean ᛴᛱᛲᛵ;
    public final View ᛶᛴᛵᲁ;
    public final Rect ᛸᛲᛵᲁ;
    public final Rect ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final Rect ᲈᛵᲇᛶ;

    public ᲀᛵᲇᛵ(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.ᲇᛸᛵᛶ = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.ᲈᛵᲇᛶ = rect3;
        Rect rect4 = new Rect();
        this.ᛸᛲᛵᲁ = rect4;
        Rect rect5 = new Rect();
        this.ᲇᛲᛲᛳ = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i = -scaledTouchSlop;
        rect4.inset(i, i);
        rect5.set(rect2);
        this.ᛶᛴᛵᲁ = view;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z2 = this.ᛴᛱᛲᛵ;
                if (z2 && !this.ᛸᛲᛵᲁ.contains(x, y)) {
                    z3 = z2;
                    z = false;
                }
            } else if (action == 3) {
                z2 = this.ᛴᛱᛲᛵ;
                this.ᛴᛱᛲᛵ = false;
            } else {
                z = true;
                z3 = false;
            }
            z3 = z2;
            z = true;
        } else if (this.ᲈᛵᲇᛶ.contains(x, y)) {
            this.ᛴᛱᛲᛵ = true;
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        Rect rect = this.ᲇᛲᛲᛳ;
        View view = this.ᛶᛴᛵᲁ;
        if (!z || rect.contains(x, y)) {
            motionEvent.setLocation(x - rect.left, y - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
