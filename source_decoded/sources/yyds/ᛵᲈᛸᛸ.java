package yyds;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛸᛸ implements ᛷᛵᲇᛴ {
    public final Button ᛲᛲᛸᲈ;
    public final LinearLayout ᛴᛱᛲᛵ;
    public final EditText ᛶᛲᲁᲀ;
    public final Button ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final TextView ᲀᛵᛵᲁ;
    public final CustomRecyclerView ᲁᛱᲇᛳ;
    public final LinearLayout ᲁᲈᛳᛸ;
    public final Button ᲁᲈᲁᛶ;

    public ᛵᲈᛸᛸ(LinearLayout linearLayout, Button button, Button button2, TextView textView, TextView textView2, Button button3, LinearLayout linearLayout2, EditText editText, CustomRecyclerView customRecyclerView) {
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᛲᛲᛸᲈ = button;
        this.ᲁᲈᲁᛶ = button2;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = textView2;
        this.ᛷᲈᛸᲀ = button3;
        this.ᲁᲈᛳᛸ = linearLayout2;
        this.ᛶᛲᲁᲀ = editText;
        this.ᲁᛱᲇᛳ = customRecyclerView;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
