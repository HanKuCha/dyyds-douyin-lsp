package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛷᲇᛶ {
    public static final ᲇᲈᛲᲈ ᛶᛴᛵᲁ;

    static {
        String property;
        ᲇᲈᛲᲈ r0;
        int i = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r3 = r2.ᲀᛵᛵᲁ;
            r0 = r2;
            if (r2 == null) {
                r0 = ᛴᲀᲁᛳ.ᲁᛱᲇᛳ;
            }
        } else {
            r0 = ᛴᲀᲁᛳ.ᲁᛱᲇᛳ;
        }
        ᛶᛴᛵᲁ = r0;
    }
}
