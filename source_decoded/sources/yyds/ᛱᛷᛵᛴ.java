package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛵᛴ implements ᛷᛵᲇᛴ {
    public final Switch ᛲᛲᛸᲈ;
    public final TextView ᛲᛴᲁᛷ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final LinearLayout ᛶᛲᲁᲀ;
    public final ImageView ᛷᲈᛸᲀ;
    public final Switch ᛸᛳᛱᛷ;
    public final LinearLayout ᲀᛵᛵᲁ;
    public final EditText ᲁᛱᲇᛳ;
    public final TextView ᲁᲈᛳᛸ;
    public final EditText ᲁᲈᲁᛶ;

    public ᛱᛷᛵᛴ(LinearLayout linearLayout, Switch r2, EditText editText, Switch r4, LinearLayout linearLayout2, ImageView imageView, TextView textView, LinearLayout linearLayout3, EditText editText2, TextView textView2) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = editText;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = linearLayout2;
        this.ᛷᲈᛸᲀ = imageView;
        this.ᲁᲈᛳᛸ = textView;
        this.ᛶᛲᲁᲀ = linearLayout3;
        this.ᲁᛱᲇᛳ = editText2;
        this.ᛲᛴᲁᛷ = textView2;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
