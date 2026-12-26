package yyds;

import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᛵᛸ {
    public static final ᛸᲁᛵᛸ ᛶᛴᛵᲁ = new ᛸᲁᛵᛸ();

    public static final void ᛶᛴᛵᲁ(ᛶᲀᛳᛲ r5, ᛱᛸᲁᛳ r6) {
        String str;
        boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛴᛱᛲᛵ, "收藏/大图表情");
        boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛴᛱᛲᛵ, "图片");
        r6.ᛲᛲᛸᲈ.setText((CharSequence) r5.ᛴᛱᛲᛵ);
        TextView textView = r6.ᲁᲈᲁᛶ;
        if (z) {
            str = "表情内容";
        } else {
            str = z2 ? "图片路径" : "消息内容";
        }
        textView.setText(str);
        ((EditText) r6.ᲁᛱᲇᛳ).setVisibility((z || z2) ? 8 : 0);
        ((LinearLayout) r6.ᛸᛳᛶᲁ).setVisibility(z ? 0 : 8);
        ((LinearLayout) r6.ᲁᛵᲀᛵ).setVisibility(z2 ? 0 : 8);
    }
}
