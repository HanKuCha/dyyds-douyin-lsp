package yyds;

import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲈᲁᛶ extends ᛳᛵᲁᲈ {
    public final /* synthetic */ ᛸᛳᛱᛷ ᛵᲇᛴᲇ;
    public final ᲇᛴᲀᲈ ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲈᲁᛶ(ᛸᛳᛱᛷ r3, ᲇᛴᲀᲈ r4) {
        super((LinearLayout) r4.ᛲᛲᛸᲈ);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-400270021890048L);
        this.ᛵᲇᛴᲇ = r3;
        this.ᲈᛶᛱᛳ = r4;
    }

    public static String ᛸᛳᛶᲁ(int i, String str) {
        String strReplace = str.replace('\n', ' ').replace('\r', ' ');
        return strReplace.length() <= i ? strReplace : ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(i, strReplace).concat("…");
    }
}
