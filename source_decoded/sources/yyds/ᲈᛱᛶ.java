package yyds;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛶ {
    public static final ᲈᛲᛶᛱ ᲇᛸᛵᛶ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᲈᛱᛶ.class);
    public final Object ᛶᛴᛵᲁ;
    public final HashMap ᛸᛲᛵᲁ;
    public final ᛷᛷᛴᲈ ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲈᛱᛶ(Object obj, Object obj2, ᛷᛷᛴᲈ r3, HashMap map) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = obj2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = map;
    }

    public final Object ᛶᛴᛵᲁ(ᛳᛷᲈᛵ r5) {
        boolean z = r5.ᲈᛵᲇᛶ;
        ᛷᛷᛴᲈ r2 = this.ᲇᛲᛲᛳ;
        Object obj = this.ᲈᛵᲇᛶ;
        if (!z) {
            return r5.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, obj, r2).ᲇᛲᛲᛳ(true);
        }
        HashMap map = this.ᛸᛲᛵᲁ;
        if (!map.containsKey(r5)) {
            Object obj2 = r5.ᛶᛴᛵᲁ(obj, obj, r2).ᲇᛲᛲᛳ(true);
            map.put(r5, obj2);
            return obj2;
        }
        ᲇᛸᛵᛶ.ᛶᛲᲁᲀ("Using cached result for root path: " + r5.ᛶᛴᛵᲁ.toString());
        return map.get(r5);
    }
}
