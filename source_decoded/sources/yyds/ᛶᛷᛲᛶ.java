package yyds;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛲᛶ {
    public final String ᛶᛴᛵᲁ;
    public final Map ᲈᛵᲇᛶ;

    public ᛶᛷᛲᛶ(String str, Map map) {
        this.ᛶᛴᛵᲁ = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            linkedHashMap.put(str2 != null ? str2.toLowerCase(Locale.US) : null, (String) entry.getValue());
        }
        this.ᲈᛵᲇᛶ = Collections.unmodifiableMap(linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᛷᛲᛶ)) {
            return false;
        }
        ᛶᛷᛲᛶ r3 = (ᛶᛷᛲᛶ) obj;
        return r3.ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ) && r3.ᲈᛵᲇᛶ.equals(this.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛶᛴᛵᲁ, 899, 31);
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ + " authParams=" + this.ᲈᛵᲇᛶ;
    }
}
