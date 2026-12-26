package yyds;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᲀᲇ extends ListView implements ᛷᲇᲀᛲ {
    public boolean ᛲᛲᛸᲈ;
    public ᛱᛴᛴᲁ ᛴᛱᛲᛵ;

    public ᲀᛸᲀᲇ(Context context, int i) {
        super(new ᲁᲈᲈᲈ(context, 1712259271));
        setVerticalScrollBarEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ᛱᛴᛴᲁ r0;
        if ((motionEvent.getActionMasked() & 255) == 0 && (r0 = this.ᛴᛱᛲᛵ) != null) {
            r0.ᛶᛴᛵᲁ();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ᛱᛴᛴᲁ getBottomMenuListViewTouchEvent() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public int getScrollDistance() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return 0;
        }
        int firstVisiblePosition = getFirstVisiblePosition();
        return (childAt.getHeight() * firstVisiblePosition) + (-childAt.getTop());
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ᛲᛲᛸᲈ) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public final boolean ᛶᛴᛵᲁ() {
        return true;
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public final void ᲈᛵᲇᛶ(boolean z) {
        this.ᛲᛲᛸᲈ = z;
    }

    public ᲀᛸᲀᲇ(Context context) {
        super(context);
        setVerticalScrollBarEnabled(false);
    }
}
