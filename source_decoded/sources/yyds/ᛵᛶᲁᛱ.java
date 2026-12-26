package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᲁᛱ {
    public final ᛵᲁᛲᲇ ᛶᛴᛵᲁ;
    public final ᲇᲈᲈᲇ ᲈᛵᲇᛶ;

    public ᛵᛶᲁᛱ(ᛵᛲᛸ r5, ᛲᲁᛸᛳ r6) {
        this.ᛶᛴᛵᲁ = r5.ᛸᛲᛵᲁ;
        List list = r5.ᛸᛳᛱᛷ((4 & 1) != 0 ? !r5.ᲈᛵᲇᛶ : false, (4 & 2) == 0);
        this.ᲈᛵᲇᛶ = new ᲇᲈᲈᲇ(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛵᛲᛸ r2 = (ᛵᛲᛸ) list.get(i);
            if (r6.ᛶᛴᛵᲁ(r2.ᛴᛱᛲᛵ)) {
                this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r2.ᛴᛱᛲᛵ);
            }
        }
    }
}
