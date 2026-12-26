package yyds;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᛷᛲ implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ᛲᛲᲀᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᲈᛶ ᛴᛱᛲᛵ;

    public ᛷᛳᛷᛲ(ᛲᛲᲀᛳ r1, ᛱᲈᛶ r2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.ᛲᛲᛸᲈ.ᲁᛱᲀᲈ.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.ᛴᛱᛲᛵ);
        }
    }
}
