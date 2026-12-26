package yyds;

import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲇᲇᛶ {
    public static final HashMap ᛶᛴᛵᲁ = new HashMap();

    static {
        ᛶᛴᛵᲁ(ᛲᲈᛴᛵ.class);
        ᛶᛴᛵᲁ(ᲇᲈᲈᛲ.class);
    }

    public static void ᛶᛴᛵᲁ(Class cls) {
        HashMap map = ᛶᛴᛵᲁ;
        synchronized (map) {
            LinkedHashSet linkedHashSet = (LinkedHashSet) map.get(Object.class);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                map.put(Object.class, linkedHashSet);
            }
            linkedHashSet.add(cls);
        }
    }
}
