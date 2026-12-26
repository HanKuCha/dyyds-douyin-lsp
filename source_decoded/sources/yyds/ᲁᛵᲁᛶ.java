package yyds;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᲁᛶ {
    public final /* synthetic */ ᛶᲇᛸᛵ ᛶᛴᛵᲁ;

    public ᲁᛵᲁᛶ(ᛶᲇᛸᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final void ᛶᛴᛵᲁ() {
        ᛶᲇᛸᛵ r2 = this.ᛶᛴᛵᲁ;
        if (!r2.ᲇᲈᛷᲈ || !r2.ᛶᛱᛳᛸ) {
            r2.ᲀᲈᛳᲁ = true;
            r2.requestLayout();
        } else {
            ᛸᛵᲈᛵ r0 = r2.ᲁᛱᲇᛳ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            r2.postOnAnimation(r0);
        }
    }
}
