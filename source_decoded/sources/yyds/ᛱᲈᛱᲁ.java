package yyds;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛱᲁ implements View.OnTouchListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᲈᛱᲁ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᲁᛷ r6 = (ᛴᲈᲁᛷ) obj;
                if (motionEvent.getAction() != 1 || r6.ᲇᛴᲈᲈ.getCompoundDrawables()[2] == null) {
                    return false;
                }
                if (motionEvent.getX() < (r6.ᲇᛴᲈᲈ.getWidth() - r6.ᲇᛴᲈᲈ.getPaddingRight()) - r6.ᲁᲈᲁᛶ(40.0f)) {
                    return false;
                }
                r6.ᲇᛴᲈᲈ.setText("");
                return true;
            default:
                ᛴᛱᛲᛷ r7 = (ᛴᛱᛲᛷ) obj;
                ᛷᛸᛱᛱ r8 = r7.ᛸᛴᲈᛳ;
                Handler handler = r7.ᛳᲈᲁᛲ;
                ᛱᲀᛵᛵ r9 = r7.ᛱᛸᛷᛸ;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && r9 != null && r9.isShowing() && x >= 0 && x < r9.getWidth() && y >= 0 && y < r9.getHeight()) {
                    handler.postDelayed(r8, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(r8);
                }
                return false;
        }
    }
}
