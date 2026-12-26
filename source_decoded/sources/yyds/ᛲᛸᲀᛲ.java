package yyds;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛲᛸᲀᛲ implements ᛴᛴᲇᲈ {
    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r1, ᛳᛶᲀᛲ r2) {
        if (r2.ᛶᛴᛵᲁ == Date.class) {
            return new ᛵᛶᛱᛸ(ᲁᛷᛶᲁ.ᛶᛴᛵᲁ, 0);
        }
        return null;
    }
}
