package yyds;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.app.CustomCardView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛶᛲ implements ᛷᛵᲇᛴ {
    public final SeekBar ᛲᛲᛸᲈ;
    public final CustomCardView ᛴᛱᛲᛵ;
    public final TextView ᲁᲈᲁᛶ;

    public ᛳᲇᛶᛲ(CustomCardView customCardView, SeekBar seekBar, TextView textView) {
        this.ᛴᛱᛲᛵ = customCardView;
        this.ᛲᛲᛸᲈ = seekBar;
        this.ᲁᲈᲁᛶ = textView;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
