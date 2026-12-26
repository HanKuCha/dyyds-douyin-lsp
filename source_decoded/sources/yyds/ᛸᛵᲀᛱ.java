package yyds;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᲀᛱ implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ᲀᲀᛵᲈ ᛴᛱᛲᛵ;

    public ᛸᛵᲀᛱ(ᲀᲀᛵᲈ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
    }
}
