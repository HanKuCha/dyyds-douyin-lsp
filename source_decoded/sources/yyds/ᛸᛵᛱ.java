package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛱ implements ᛷᛵᲇᛴ {
    public final EditText ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;
    public final EditText ᛷᲈᛸᲀ;
    public final EditText ᛸᛳᛱᛷ;
    public final EditText ᲀᛵᛵᲁ;
    public final EditText ᲁᲈᛳᛸ;
    public final EditText ᲁᲈᲁᛶ;

    public ᛸᛵᛱ(ScrollView scrollView, EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = editText2;
        this.ᛸᛳᛱᛷ = editText3;
        this.ᲀᛵᛵᲁ = editText4;
        this.ᛷᲈᛸᲀ = editText5;
        this.ᲁᲈᛳᛸ = editText6;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
