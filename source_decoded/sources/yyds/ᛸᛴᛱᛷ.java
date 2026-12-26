package yyds;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛴᛱᛷ implements Runnable {
    public final /* synthetic */ Toolbar ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛴᛱᛷ(Toolbar toolbar, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        Toolbar toolbar = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛲᛲᛷᛸ r1 = toolbar.ᛳᲁᲇ;
                ᛷᛲᛱ r2 = r1 == null ? null : r1.ᛲᛲᛸᲈ;
                if (r2 != null) {
                    r2.collapseActionView();
                }
                break;
            default:
                toolbar.ᛶᛲᲁᲀ();
                break;
        }
    }
}
