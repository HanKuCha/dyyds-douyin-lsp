package yyds;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Switch;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᲀᛸ implements ᛷᛵᲇᛴ {
    public final RadioGroup ᛲᛲᛸᲈ;
    public final ScrollView ᛴᛱᛲᛵ;

    public ᛲᛱᲀᛸ(ScrollView scrollView, Switch r2, Switch r3, Switch r4, Switch r5, Switch r6, Switch r7, Switch r8, Switch r9, Switch r10, Switch r11, RadioGroup radioGroup) {
        this.ᛴᛱᛲᛵ = scrollView;
        this.ᛲᛲᛸᲈ = radioGroup;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        return this.ᛴᛱᛲᛵ;
    }
}
