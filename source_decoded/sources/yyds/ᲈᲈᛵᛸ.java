package yyds;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᲈᛵᛸ {
    public static final AtomicLong ᛶᛴᛵᲁ = new AtomicLong(System.currentTimeMillis());
    public static volatile ᛲᛶᛵᛴ ᲇᛲᛲᛳ;
    public static final ᛲᲁᲇᛱ ᲈᛵᲇᛶ;

    static {
        ᛸᛶᲇᲇ r0 = ᲈᛳᛷᛷ.ᛸᛲᛵᲁ();
        ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᲈᛵᲇᛶ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r0, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ));
    }

    public static void ᛶᛴᛵᲁ() {
        ᛶᛴᛵᲁ.set(System.currentTimeMillis());
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        long j = ᛷᛸᛵᛴ.ᛷᲇᛲᛷ();
        ᛲᛶᛵᛴ r1 = ᲇᛲᛲᛳ;
        if (j <= 0) {
            if (r1 != null) {
                r1.ᲇᛲᛲᛳ(null);
            }
            ᲇᛲᛲᛳ = null;
        } else if (r1 == null || !r1.ᲈᛵᲇᛶ()) {
            ᲇᛲᛲᛳ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲈᛵᲇᛶ, new ᲀᛵᛲᛵ(2, null));
        }
    }
}
