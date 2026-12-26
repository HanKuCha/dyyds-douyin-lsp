package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛳᛲᛸ extends ᛷᲈᛱᲇ {
    public final boolean ᲀᛵᛵᲁ(String str, Object obj, ᛱᛵᛵᛵ r4) {
        ᛷᛷᛴᲈ r5 = r4.ᛶᛴᛵᲁ;
        ᲀᲇᛷᛷ r0 = ᲀᲇᛷᛷ.ᛸᛳᛱᛷ;
        if (obj == null) {
            if (!ᲁᲈᲁᛶ() || r5.ᲇᛲᛲᛳ.contains(r0)) {
                return false;
            }
            throw new ᛶᲈᛲᲁ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("The path ", str, " is null"));
        }
        ᛶᲀᛸᛱ r2 = r5.ᛶᛴᛵᲁ;
        if (obj instanceof List) {
            return true;
        }
        if (!ᲁᲈᲁᛶ() || r5.ᲇᛲᛲᛳ.contains(r0)) {
            return false;
        }
        throw new ᛶᲈᛲᲁ(String.format("Filter: %s can only be applied to arrays. Current context is: %s", toString(), obj));
    }
}
