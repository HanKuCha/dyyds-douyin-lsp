package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import yyds.ᛷᲇᲀᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class DialogScrollView extends ScrollView implements ᛷᲇᲀᛲ {
    public boolean ᛴᛱᛲᛵ;

    public DialogScrollView(Context context) {
        super(context);
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public int getScrollDistance() {
        return getScrollY();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ᛴᛱᛲᛵ) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public final boolean ᛶᛴᛵᲁ() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getHeight() < childAt.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛷᲇᲀᛲ
    public final void ᲈᛵᲇᛶ(boolean z) {
        this.ᛴᛱᛲᛵ = z;
    }

    public DialogScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
