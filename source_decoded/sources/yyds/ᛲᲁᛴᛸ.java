package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛴᛸ {
    public static ᲀᲁᛸ ᛶᛴᛵᲁ(ᲈᲀᛵ r3, ᛴᛳᲁᛱ r4) {
        ᛴᛱᛳᲁ r0 = ᲀᲁᛸ.ᲀᛵᛵᲁ;
        r0.getClass();
        ᲈᛴᛸᲀ r1 = new ᲈᛴᛸᲀ(r0, (byte) 0);
        while (r1.hasNext()) {
            ᲀᲁᛸ r2 = (ᲀᲁᛸ) r1.next();
            if (r2.ᛲᛲᛸᲈ == r3 && r2.ᲁᲈᲁᛶ == r4) {
                return r2;
            }
        }
        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Collection contains no element matching the predicate.");
        return null;
    }
}
