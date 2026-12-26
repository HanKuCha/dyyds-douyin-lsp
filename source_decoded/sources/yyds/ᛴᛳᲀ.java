package yyds;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᲀ implements Runnable {
    public final /* synthetic */ SearchView ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛳᲀ(SearchView searchView, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        SearchView searchView = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                searchView.ᛵᛷᛶ();
                break;
            default:
                ᲇᲀᛷᛸ r1 = searchView.ᛶᛷᛷᛶ;
                if (r1 instanceof ᛵᛴᛲᛶ) {
                    r1.ᲈᛵᲇᛶ(null);
                }
                break;
        }
    }
}
