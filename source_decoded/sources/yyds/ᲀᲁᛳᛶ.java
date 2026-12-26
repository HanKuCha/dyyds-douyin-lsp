package yyds;

import android.view.View;
import android.widget.GridLayout;
import android.widget.ScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛳᛶ implements ᛷᛵᲇᛴ {
    public final GridLayout ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;

    public ᲀᲁᛳᛶ(ScrollView scrollView, GridLayout gridLayout) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = gridLayout;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
