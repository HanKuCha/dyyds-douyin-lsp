package yyds;

import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛳᲁ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;
    public final TextView ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final TextView ᲀᛵᛵᲁ;
    public final TextView ᲁᲈᛳᛸ;
    public final TextView ᲁᲈᲁᛶ;

    public ᲈᲈᛳᲁ(ScrollView scrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = textView3;
        this.ᲀᛵᛵᲁ = textView4;
        this.ᛷᲈᛸᲀ = textView5;
        this.ᲁᲈᛳᛸ = textView6;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
