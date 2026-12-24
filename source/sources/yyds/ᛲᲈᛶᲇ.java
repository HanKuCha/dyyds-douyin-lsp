package yyds;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᲈᛶᲇ implements ᛶᲈᲁᛱ {
    public final View ᛲᛲᛸᲈ;
    public final ᲈᛶᛳ ᛴᛱᛲᛵ;

    public ᛲᲈᛶᲇ(View view) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(view, "Argument must not be null");
        this.ᛲᛲᛸᲈ = view;
        this.ᛴᛱᛲᛵ = new ᲈᛶᛳ(view);
    }

    public final String toString() {
        return "Target for: " + this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛲᛸᲈ(ᛲᛴᲈᛸ r1) {
        this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ.remove(r1);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛲᛴᲁᛷ(Drawable drawable) {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛴᛱᛲᛵ(Drawable drawable) {
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᛷᲈᛸᲀ(ᛲᛴᲈᛸ r7) throws Throwable {
        ᲈᛶᛳ r6 = this.ᛴᛱᛲᛵ;
        ArrayList arrayList = r6.ᲈᛵᲇᛶ;
        View view = r6.ᛶᛴᛵᲁ;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = r6.ᛶᛴᛵᲁ(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int i2 = r6.ᛶᛴᛵᲁ(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE)) {
            r7.ᲁᲈᛳᛸ(i, i2);
            return;
        }
        if (!arrayList.contains(r7)) {
            arrayList.add(r7);
        }
        if (r6.ᲇᛲᛲᛳ == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ᛶᛵᛴᛷ r0 = new ᛶᛵᛴᛷ(r6);
            r6.ᲇᛲᛲᛳ = r0;
            viewTreeObserver.addOnPreDrawListener(r0);
        }
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final ᛸᛴᲁ ᛸᛳᛶᲁ() {
        Object tag = this.ᛲᛲᛸᲈ.getTag(1711866453);
        if (tag != null) {
            if (tag instanceof ᛸᛴᲁ) {
                return (ᛸᛴᲁ) tag;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲁᛵᲀᛵ(Drawable drawable) {
        ᲈᛶᛳ r1 = this.ᛴᛱᛲᛵ;
        ViewTreeObserver viewTreeObserver = r1.ᛶᛴᛵᲁ.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(r1.ᲇᛲᛲᛳ);
        }
        r1.ᲇᛲᛲᛳ = null;
        r1.ᲈᛵᲇᛶ.clear();
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛴᛱᲇ(ᛸᛴᲁ r2) {
        this.ᛲᛲᛸᲈ.setTag(1711866453, r2);
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛵᲇᛶ(Object obj) {
    }
}
