package yyds;

import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᛳᛱ {
    public final ᛳᛷᲈᛵ ᛶᛴᛵᲁ;

    public ᲁᛱᛳᛱ(String str, ᛶᲈᛷᛴ[] r2) {
        this.ᛶᛴᛵᲁ = ᲇᛱᛳᛶ.ᛶᛲᲁᲀ(str, r2);
    }

    public static ᲇᲀᛲ ᛶᛴᛵᲁ(String str) {
        ᛲᲀᲁᲁ r0 = ᛲᲀᲁᲁ.ᲈᛵᲇᛶ;
        ᛶᛴᛲᲀ r1 = ᛷᛷᛴᲈ.ᛶᛴᛵᲁ();
        r0.getClass();
        r1.ᛲᛲᛸᲈ = new ᛶᲀᛸᛱ((byte) 0);
        ((EnumSet) r1.ᛸᛳᛱᛷ).addAll(EnumSet.noneOf(ᲀᲇᛷᛷ.class));
        ᛷᛷᛴᲈ r2 = r1.ᲈᛵᲇᛶ();
        ᛵᛳᲁᲈ.ᲈᛶᛱᛳ(str, "json string can not be null or empty");
        ᛶᲀᛸᛱ r3 = r2.ᛶᛴᛵᲁ;
        try {
            ᛸᛵᛸᲇ r4 = new ᛸᛵᛸᲇ(-8193);
            ᛸᲈᲈᲀ r5 = (ᛸᲈᲈᲀ) r3.ᛲᛲᛸᲈ;
            ᛵᛴᛲ r6 = r4.ᛶᛴᛵᲁ;
            if (r6 == null) {
                r6 = new ᛵᛴᛲ(-8193);
                r4.ᛶᛴᛵᲁ = r6;
            }
            return new ᲇᲀᛲ(r6.ᛸᛲᛵᲁ(str, r5), r2);
        } catch (ᛴᛷᛱᛷ e) {
            throw new ᛲᛲᛴᛱ(e);
        }
    }

    public static Object ᲈᛵᲇᛶ(String str, String str2, ᛶᲈᛷᛴ... r7) {
        ᛲᲀᲁᲁ r0 = ᛲᲀᲁᲁ.ᲈᛵᲇᛶ;
        ᛶᛴᛲᲀ r1 = ᛷᛷᛴᲈ.ᛶᛴᛵᲁ();
        r0.getClass();
        r1.ᛲᛲᛸᲈ = new ᛶᲀᛸᛱ((byte) 0);
        ((EnumSet) r1.ᛸᛳᛱᛷ).addAll(EnumSet.noneOf(ᲀᲇᛷᛷ.class));
        ᛷᛷᛴᲈ r2 = r1.ᲈᛵᲇᛶ();
        ᛵᛳᲁᲈ.ᲈᛶᛱᛳ(str, "json string can not be null or empty");
        ᛶᲀᛸᛱ r3 = r2.ᛶᛴᛵᲁ;
        try {
            ᛸᛵᛸᲇ r4 = new ᛸᛵᛸᲇ(-8193);
            ᛸᲈᲈᲀ r5 = (ᛸᲈᲈᲀ) r3.ᛲᛲᛸᲈ;
            ᛵᛴᛲ r6 = r4.ᛶᛴᛵᲁ;
            if (r6 == null) {
                r6 = new ᛵᛴᛲ(-8193);
                r4.ᛶᛴᛵᲁ = r6;
            }
            return new ᲇᲀᛲ(r6.ᛸᛲᛵᲁ(str, r5), r2).ᛶᛴᛵᲁ(str2, r7);
        } catch (ᛴᛷᛱᛷ e) {
            throw new ᛲᛲᛴᛱ(e);
        }
    }
}
