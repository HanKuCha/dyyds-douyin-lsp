package yyds;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᛷᛸ implements ᛳᛳᲇᛱ {
    public ᛷᛲᛱ ᛲᛲᛸᲈ;
    public ᛳᛱᛶᲈ ᛴᛱᛲᛵ;
    public final /* synthetic */ Toolbar ᲁᲈᲁᛶ;

    public ᛲᛲᛷᛸ(Toolbar toolbar) {
        this.ᲁᲈᲁᛶ = toolbar;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛲᛲᛸᲈ(ᲀᛲᲁᛲ r1) {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛸᛳᛱᛷ(ᛷᛲᛱ r7) {
        Toolbar toolbar = this.ᲁᲈᲁᛶ;
        KeyEvent.Callback callback = toolbar.ᲁᛱᲇᛳ;
        if (callback instanceof ᛱᛷᛳᛶ) {
            ((ᛱᛷᛳᛶ) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.ᲁᛱᲇᛳ);
        toolbar.removeView(toolbar.ᛶᛲᲁᲀ);
        toolbar.ᲁᛱᲇᛳ = null;
        ArrayList arrayList = toolbar.ᛷᲀᛴᛱ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.ᛲᛲᛸᲈ = null;
        toolbar.requestLayout();
        r7.ᛵᛸᛵᛴ = false;
        r7.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        toolbar.ᲈᛶᛱᛳ();
        return true;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲀᛵᛵᲁ(ᛷᛲᛱ r6) {
        Toolbar toolbar = this.ᲁᲈᲁᛶ;
        toolbar.ᲇᛲᛲᛳ();
        ViewParent parent = toolbar.ᛶᛲᲁᲀ.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.ᛶᛲᲁᲀ);
            }
            toolbar.addView(toolbar.ᛶᛲᲁᲀ);
        }
        View actionView = r6.getActionView();
        toolbar.ᲁᛱᲇᛳ = actionView;
        this.ᛲᛲᛸᲈ = r6;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.ᲁᛱᲇᛳ);
            }
            ᛱᛲᲈᛴ r5 = Toolbar.ᲁᲈᲁᛶ();
            r5.ᛶᛴᛵᲁ = (toolbar.ᲁᛵᲀᛵ & 112) | 8388611;
            r5.ᲈᛵᲇᛶ = (byte) 2;
            toolbar.ᲁᛱᲇᛳ.setLayoutParams(r5);
            toolbar.addView(toolbar.ᲁᛱᲇᛳ);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((ᛱᛲᲈᛴ) childAt.getLayoutParams()).ᲈᛵᲇᛶ != 2 && childAt != toolbar.ᛴᛱᛲᛵ) {
                toolbar.removeViewAt(childCount);
                toolbar.ᛷᲀᛴᛱ.add(childAt);
            }
        }
        toolbar.requestLayout();
        r6.ᛵᛸᛵᛴ = true;
        r6.ᲁᛵᲀᛵ.ᲇᲈᛱᛵ(false);
        KeyEvent.Callback callback = toolbar.ᲁᛱᲇᛳ;
        if (callback instanceof ᛱᛷᛳᛶ) {
            ((ᛱᛷᛳᛶ) callback).onActionViewExpanded();
        }
        toolbar.ᲈᛶᛱᛳ();
        return true;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛲᛲᛳ(Context context, ᛳᛱᛶᲈ r3) {
        ᛷᛲᛱ r0;
        ᛳᛱᛶᲈ r2 = this.ᛴᛱᛲᛵ;
        if (r2 != null && (r0 = this.ᛲᛲᛸᲈ) != null) {
            r2.ᛸᛲᛵᲁ(r0);
        }
        this.ᛴᛱᛲᛵ = r3;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛸᛵᛶ() {
        if (this.ᛲᛲᛸᲈ != null) {
            ᛳᛱᛶᲈ r0 = this.ᛴᛱᛲᛵ;
            if (r0 != null) {
                int size = r0.ᛷᲈᛸᲀ.size();
                for (int i = 0; i < size; i++) {
                    if (this.ᛴᛱᛲᛵ.getItem(i) == this.ᛲᛲᛸᲈ) {
                        return;
                    }
                }
            }
            ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ);
        }
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1, boolean z) {
    }
}
