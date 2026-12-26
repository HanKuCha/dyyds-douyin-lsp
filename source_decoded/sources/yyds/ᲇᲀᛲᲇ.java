package yyds;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛲᲇ implements ᛷᛵᲇᛴ {
    public final Switch ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;
    public final Button ᛶᛲᲁᲀ;
    public final Button ᛷᲈᛸᲀ;
    public final TextView ᛸᛳᛱᛷ;
    public final Button ᲀᛵᛵᲁ;
    public final TextView ᲁᛱᲇᛳ;
    public final Button ᲁᲈᛳᛸ;
    public final Button ᲁᲈᲁᛶ;

    public ᲇᲀᛲᲇ(ScrollView scrollView, Switch r2, Button button, TextView textView, Button button2, Button button3, Button button4, Button button5, TextView textView2) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = button2;
        this.ᛷᲈᛸᲀ = button3;
        this.ᲁᲈᛳᛸ = button4;
        this.ᛶᛲᲁᲀ = button5;
        this.ᲁᛱᲇᛳ = textView2;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
