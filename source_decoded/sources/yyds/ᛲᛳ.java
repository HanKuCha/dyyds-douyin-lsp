package yyds;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳ {
    public volatile boolean ᛸᛲᛵᲁ;
    public final ᲀᛷᲇᛵ ᛶᛴᛵᲁ = new ᲀᛷᲇᛵ(16);
    public final LinkedHashMap ᲈᛵᲇᛶ = new LinkedHashMap();
    public final LinkedHashSet ᲇᛲᛲᛳ = new LinkedHashSet();

    public static void ᛶᛴᛵᲁ(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                ᲁᛲᲀᛸ.ᛲᛲᛸᲈ(autoCloseable);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
