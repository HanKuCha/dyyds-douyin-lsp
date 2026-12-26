package yyds;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛲᛳ implements Runnable {
    public final /* synthetic */ ᲇᛷᲀᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛵᛲᛳ(ᲇᛷᲀᛳ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᛷᲀᛳ r1 = this.ᛲᛲᛸᲈ;
        byte b2 = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if ((r1.ᛸᲀᲇᛲ & 1) != 0) {
                    r1.ᛵᛷᛶ(0);
                }
                if ((r1.ᛸᲀᲇᛲ & 4096) != 0) {
                    r1.ᛵᛷᛶ(108);
                }
                r1.ᛸᛲᛱᲀ = false;
                r1.ᛸᲀᲇᛲ = 0;
                break;
            default:
                r1.ᛲᲀᛳᛶ.showAtLocation(r1.ᛳᲈᲁᛲ, 55, 0, 0);
                ᲀᲀᛴᛱ r0 = r1.ᲇᲀᛴᛸ;
                if (r0 != null) {
                    r0.ᲈᛵᲇᛶ();
                }
                if (r1.ᲇᛵᲀᛷ && (viewGroup = r1.ᲀᲈᛳᲁ) != null) {
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    if (viewGroup.isLaidOut()) {
                        r1.ᛳᲈᲁᛲ.setAlpha(0.0f);
                        ᲀᲀᛴᛱ r2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(r1.ᛳᲈᲁᛲ);
                        r2.ᛶᛴᛵᲁ(1.0f);
                        r1.ᲇᲀᛴᛸ = r2;
                        r2.ᛸᛲᛵᲁ(new ᛶᛷ(this, b2));
                    }
                }
                r1.ᛳᲈᲁᛲ.setAlpha(1.0f);
                r1.ᛳᲈᲁᛲ.setVisibility(0);
                break;
        }
    }
}
