package yyds;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᛴ implements Runnable {
    public final /* synthetic */ ActionBarOverlayLayout ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᲈᛴ(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ActionBarOverlayLayout actionBarOverlayLayout = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                actionBarOverlayLayout.ᲁᲈᲁᛶ();
                actionBarOverlayLayout.ᲁᛵᛵᛶ = actionBarOverlayLayout.ᛸᛳᛱᛷ.animate().translationY(0.0f).setListener(actionBarOverlayLayout.ᲇᲀᛴᛸ);
                break;
            default:
                actionBarOverlayLayout.ᲁᲈᲁᛶ();
                actionBarOverlayLayout.ᲁᛵᛵᛶ = actionBarOverlayLayout.ᛸᛳᛱᛷ.animate().translationY(-actionBarOverlayLayout.ᛸᛳᛱᛷ.getHeight()).setListener(actionBarOverlayLayout.ᲇᲀᛴᛸ);
                break;
        }
    }
}
