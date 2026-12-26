package yyds;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛳᲁ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final ScrollView ᲁᲈᲁᛶ;

    public ᲇᲇᛳᲁ(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ScrollView scrollView, TextView textView2) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = scrollView;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
