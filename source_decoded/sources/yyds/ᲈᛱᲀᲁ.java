package yyds;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛱᲀᲁ {
    public static final Layout.Alignment ᛶᛴᛵᲁ;
    public static final Layout.Alignment ᲈᛵᲇᛶ;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        ᛶᛴᛵᲁ = alignment;
        ᲈᛵᲇᛶ = alignment2;
    }
}
