package yyds;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛳᛸᛳ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final RelativeLayout ᛴᛱᛲᛵ;
    public final TextView ᛶᛲᲁᲀ;
    public final TextView ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final TextView ᲀᛵᛵᲁ;
    public final TextView ᲁᛱᲇᛳ;
    public final TextView ᲁᲈᛳᛸ;
    public final SeekBar ᲁᲈᲁᛶ;

    public ᛷᛳᛸᛳ(RelativeLayout relativeLayout, TextView textView, SeekBar seekBar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.ᛴᛱᛲᛵ = relativeLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = seekBar;
        this.ᛸᛳᛱᛷ = textView2;
        this.ᲀᛵᛵᲁ = textView3;
        this.ᛷᲈᛸᲀ = textView4;
        this.ᲁᲈᛳᛸ = textView5;
        this.ᛶᛲᲁᲀ = textView6;
        this.ᲁᛱᲇᛳ = textView7;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
