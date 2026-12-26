package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛴ implements ᛷᛵᲇᛴ {
    public final TextView ᛲᛲᛸᲈ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final EditText ᛸᛳᛱᛷ;
    public final TextView ᲁᲈᲁᛶ;

    public ᲈᲀᛴ(LinearLayout linearLayout, TextView textView, TextView textView2, EditText editText) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = editText;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
