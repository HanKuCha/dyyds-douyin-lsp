package yyds;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᛴᲇ implements ᛷᛵᲇᛴ {
    public final EditText ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;
    public final Button ᛷᲈᛸᲀ;
    public final Button ᛸᛳᛱᛷ;
    public final EditText ᲀᛵᛵᲁ;
    public final EditText ᲁᲈᛳᛸ;
    public final ImageButton ᲁᲈᲁᛶ;

    public ᛱᛱᛴᲇ(ScrollView scrollView, EditText editText, ImageButton imageButton, Button button, EditText editText2, Button button2, EditText editText3) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = imageButton;
        this.ᛸᛳᛱᛷ = button;
        this.ᲀᛵᛵᲁ = editText2;
        this.ᛷᲈᛸᲀ = button2;
        this.ᲁᲈᛳᛸ = editText3;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
