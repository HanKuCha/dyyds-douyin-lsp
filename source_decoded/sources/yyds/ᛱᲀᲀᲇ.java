package yyds;

import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᲀᲇ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final TextView ᛲᛴᲁᛷ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final LinearLayout ᛶᛲᲁᲀ;
    public final LinearLayout ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final ProgressBar ᲀᛵᛵᲁ;
    public final Button ᲁᛱᲇᛳ;
    public final HorizontalScrollView ᲁᲈᛳᛸ;
    public final TextView ᲁᲈᲁᛶ;

    public ᛱᲀᲀᲇ(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, ProgressBar progressBar, LinearLayout linearLayout2, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout3, Button button, TextView textView4) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = textView3;
        this.ᲀᛵᛵᲁ = progressBar;
        this.ᛷᲈᛸᲀ = linearLayout2;
        this.ᲁᲈᛳᛸ = horizontalScrollView;
        this.ᛶᛲᲁᲀ = linearLayout3;
        this.ᲁᛱᲇᛳ = button;
        this.ᛲᛴᲁᛷ = textView4;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
