package yyds;

import com.kongzue.dialogx.util.views.MaxRelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᲀᲀ {
    public boolean ᛶᛴᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public float ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(ᛱᛷᲇᛸ r3, ᛳᛳᛸᛳ r4) {
        MaxRelativeLayout maxRelativeLayout;
        if (r3 == null || r4 == null || (maxRelativeLayout = r4.bkg) == null || r4.ᛴᛱᛲᛵ == null) {
            return;
        }
        if (r3.ᛳᲁᲇ()) {
            maxRelativeLayout.setOnTouchListener(new ᛸᛵᛴᛶ(this, r3, r4, maxRelativeLayout));
            return;
        }
        ᛷᲇᲀᛲ r2 = r4.ᛴᛱᛲᛵ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ(false);
        }
        maxRelativeLayout.setOnTouchListener(null);
    }
}
