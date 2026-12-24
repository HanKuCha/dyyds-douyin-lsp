package yyds;

import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲁᛵᛸ {
    public static final ᛸᲁᛵᛸ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-112550162731008L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-112563047632896L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-112597407371264L);
        ᛶᛴᛵᲁ = new ᛸᲁᛵᛸ();
    }

    public static final void ᛶᛴᛵᲁ(ᛶᲀᛳᛲ r5, ᛱᛸᲁᛳ r6) {
        String str;
        boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111356161822720L));
        boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111390521561088L));
        r6.ᛲᛲᛸᲈ.setText((CharSequence) r5.ᛴᛱᛲᛵ);
        TextView textView = r6.ᲁᲈᲁᛶ;
        if (z) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111403406462976L);
        } else {
            str = z2 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111424881299456L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111446356135936L);
        }
        textView.setText(str);
        ((EditText) r6.ᲁᛱᲇᛳ).setVisibility((z || z2) ? 8 : 0);
        ((LinearLayout) r6.ᛸᛳᛶᲁ).setVisibility(z ? 0 : 8);
        ((LinearLayout) r6.ᲁᛵᲀᛵ).setVisibility(z2 ? 0 : 8);
    }
}
