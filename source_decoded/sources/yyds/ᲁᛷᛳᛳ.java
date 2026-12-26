package yyds;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛳᛳ extends ContentFrameLayout {
    public final /* synthetic */ ᲇᛷᲀᛳ ᲁᛱᲇᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛷᛳᛳ(ᲇᛷᲀᛳ r1, ᲁᲈᲈᲈ r2) {
        super(r2);
        this.ᲁᛱᲇᛳ = r1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.ᲁᛱᲇᛳ.ᲇᲈᛱᛵ(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                ᲇᛷᲀᛳ r3 = this.ᲁᛱᲇᛳ;
                r3.ᛲᛴᲁᛷ(r3.ᛵᲇᛴᲇ(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }
}
