package yyds;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛲᲇᲀ {
    public static final ᛱᲇᛵ ᛴᛱᛲᛵ;
    public static final String ᛶᛴᛵᲁ;
    public static final int ᛸᛲᛵᲁ;
    public static final int ᲇᛲᛲᛳ;
    public static final long ᲇᛸᛵᛶ;
    public static final long ᲈᛵᲇᛶ;

    static {
        String property;
        int i = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        ᛶᛴᛵᲁ = property;
        ᲈᛵᲇᛶ = ᲈᲀᛳᛷ.ᛲᲀᛳᛶ("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = ᛵᲀᛷᲀ.ᛶᛴᛵᲁ;
        if (i2 < 2) {
            i2 = 2;
        }
        ᲇᛲᛲᛳ = ᲈᲀᛳᛷ.ᲁᛵᛵᛶ("kotlinx.coroutines.scheduler.core.pool.size", i2, 8);
        ᛸᛲᛵᲁ = ᲈᲀᛳᛷ.ᲁᛵᛵᛶ("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);
        ᲇᛸᛵᛶ = TimeUnit.SECONDS.toNanos(ᲈᲀᛳᛷ.ᛲᲀᛳᛶ("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        ᛴᛱᛲᛵ = ᛱᲇᛵ.ᲁᛱᲇᛳ;
    }
}
