package yyds;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛳᲀ implements AbsListView.OnScrollListener {
    public final /* synthetic */ ᛴᛱᛲᛷ ᛶᛴᛵᲁ;

    public ᲈᲇᛳᲀ(ᛴᛱᛲᛷ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ᛴᛱᛲᛷ r2 = this.ᛶᛴᛵᲁ;
        ᛷᛸᛱᛱ r3 = r2.ᛸᛴᲈᛳ;
        ᛱᲀᛵᛵ r0 = r2.ᛱᛸᛷᛸ;
        if (i != 1 || r0.getInputMethodMode() == 2 || r0.getContentView() == null) {
            return;
        }
        r2.ᛳᲈᲁᛲ.removeCallbacks(r3);
        r3.run();
    }
}
