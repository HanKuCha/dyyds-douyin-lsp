package yyds;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛸᛸ extends ᛱᲈᛳᛲ {
    public final /* synthetic */ byte ᛶᛲᲁᲀ;
    public final /* synthetic */ ᲇᲀᛱᲇ ᲁᛱᲇᛳ;

    public /* synthetic */ ᛱᛷᛸᛸ(ᲇᲀᛱᲇ r1, byte b) {
        this.ᛶᛲᲁᲀ = b;
        this.ᲁᛱᲇᛳ = r1;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᛶᛴᛵᲁ() {
        View view;
        byte b = this.ᛶᛲᲁᲀ;
        ᲇᲀᛱᲇ r3 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r3.ᛲᛴᲁᛷ && (view = r3.ᛲᛲᛸᲈ) != null) {
                    view.setTranslationY(0.0f);
                    r3.ᛸᛲᛵᲁ.setTranslationY(0.0f);
                }
                r3.ᛸᛲᛵᲁ.setVisibility(8);
                r3.ᛸᛲᛵᲁ.setTransitioning(false);
                r3.ᲁᛵᲀᛵ = null;
                ᛸᛴᲇ r0 = r3.ᛷᲈᛸᲀ;
                if (r0 != null) {
                    r0.ᲀᲈᛳᲁ(r3.ᲀᛵᛵᲁ);
                    r3.ᲀᛵᛵᲁ = null;
                    r3.ᛷᲈᛸᲀ = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = r3.ᲇᛲᛲᛳ;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                r3.ᲁᛵᲀᛵ = null;
                r3.ᛸᛲᛵᲁ.requestLayout();
                break;
        }
    }
}
