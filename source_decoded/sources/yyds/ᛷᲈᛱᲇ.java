package yyds;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲈᛱᲇ {
    public ᛷᲈᛱᲇ ᛶᛴᛵᲁ;
    public ᛷᲈᛱᲇ ᲈᛵᲇᛶ;
    public Boolean ᲇᛲᛲᛳ = null;
    public Boolean ᛸᛲᛵᲁ = null;
    public int ᲇᛸᛵᛶ = -1;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        if (ᲇᛸᛵᛶ()) {
            return ᲈᛵᲇᛶ();
        }
        return ᲈᛵᲇᛶ() + ᛸᛳᛱᛷ().toString();
    }

    public boolean ᛲᛲᛸᲈ() {
        return false;
    }

    public final boolean ᛴᛱᛲᛵ() {
        Boolean bool = this.ᲇᛲᛲᛳ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = ᛲᛲᛸᲈ();
        if (z && !ᲇᛸᛵᛶ()) {
            z = this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ();
        }
        this.ᲇᛲᛲᛳ = Boolean.valueOf(z);
        return z;
    }

    public void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r6, Object obj, ᛱᛵᛵᛵ r8) {
        ᛷᛷᛴᲈ r7 = r8.ᛶᛴᛵᲁ;
        ᛶᲀᛸᛱ r0 = r7.ᛶᛴᛵᲁ;
        if (obj instanceof Map) {
            Iterator it = r0.ᲁᛵᲀᛵ(obj).iterator();
            while (it.hasNext()) {
                ᛸᛲᛵᲁ(str, obj, r8, Collections.singletonList((String) it.next()));
            }
        } else if (obj instanceof List) {
            for (int i = 0; i < r7.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj); i++) {
                try {
                    ᲇᛲᛲᛳ(i, str, obj, r8);
                } catch (ᛶᲈᛲᲁ e) {
                    if (r7.ᲇᛲᛲᛳ.contains(ᲀᲇᛷᛷ.ᲀᛵᛵᲁ)) {
                        throw e;
                    }
                }
            }
        }
    }

    public final void ᛸᛲᛵᲁ(String str, Object obj, ᛱᛵᛵᛵ r19, List list) {
        Object obj2;
        ᛷᛷᛴᲈ r4 = r19.ᛶᛴᛵᲁ;
        Object obj3 = ᛶᲀᛸᛱ.ᲁᲈᲁᛶ;
        int size = list.size();
        ᲈᲇᲁᛴ r9 = ᲈᲇᲁᛴ.ᛲᛲᛸᲈ;
        ᲀᲇᛷᛷ r11 = ᲀᲇᛷᛷ.ᲀᛵᛵᲁ;
        Object obj4 = null;
        ᲀᲇᛷᛷ r13 = ᲀᲇᛷᛷ.ᛴᛱᛲᛵ;
        if (size != 1) {
            String str2 = str + "[" + ᛵᛳᲁᲈ.ᲇᲈᛱᛵ(", ", "'", list) + "]";
            ((ᛸᲈᲈᲀ) r4.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                ᛶᲀᛸᛱ r8 = r4.ᛶᛴᛵᲁ;
                Set set = r4.ᲇᛲᛲᛳ;
                if (r8.ᲁᛵᲀᛵ(obj).contains(str3)) {
                    Map map = (Map) obj;
                    obj2 = !map.containsKey(str3) ? obj3 : map.get(str3);
                    if (obj2 != obj3) {
                        linkedHashMap.put(str3.toString(), obj2);
                    } else if (set.contains(r13)) {
                        obj2 = null;
                        linkedHashMap.put(str3.toString(), obj2);
                    }
                } else if (set.contains(r13)) {
                    obj2 = null;
                    linkedHashMap.put(str3.toString(), obj2);
                } else if (set.contains(r11)) {
                    throw new ᛶᲈᛲᲁ("Missing property in path ".concat(str2));
                }
            }
            r19.ᛶᛴᛵᲁ(str2, r9, linkedHashMap);
            return;
        }
        String str4 = (String) list.get(0);
        String str5 = ᛵᛳᲁᲈ.ᛲᛲᛸᲈ(str, "['", str4, "']");
        ᛶᲀᛸᛱ r6 = r4.ᛶᛴᛵᲁ;
        Map map2 = (Map) obj;
        Object obj5 = !map2.containsKey(str4) ? obj3 : map2.get(str4);
        if (obj5 == obj3) {
            boolean z = ᲇᛸᛵᛶ();
            ᲀᲇᛷᛷ r3 = ᲀᲇᛷᛷ.ᛸᛳᛱᛷ;
            if (!z) {
                if (!((ᲁᲈᲁᛶ() && ᛲᛲᛸᲈ()) || r4.ᲇᛲᛲᛳ.contains(r11)) || r4.ᲇᛲᛲᛳ.contains(r3)) {
                    return;
                }
                throw new ᛶᲈᛲᲁ("Missing property in path " + str5);
            }
            Set set2 = r4.ᲇᛲᛲᛳ;
            Set set3 = r4.ᲇᛲᛲᛳ;
            if (!set2.contains(r13)) {
                if (set3.contains(r3) || !set3.contains(r11)) {
                    return;
                }
                throw new ᛶᲈᛲᲁ("No results for path: " + str5);
            }
        } else {
            obj4 = obj5;
        }
        if (!ᲇᛸᛵᛶ()) {
            ᛸᛳᛱᛷ().ᛶᛴᛵᲁ(str5, r9, obj4, r19);
            return;
        }
        String str6 = ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("[", String.valueOf(this.ᲇᛸᛵᛶ), "]");
        if (str6.equals("[-1]") || r19.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ().equals(str6)) {
            r19.ᛶᛴᛵᲁ(str5, r9, obj4);
        }
    }

    public final ᛷᲈᛱᲇ ᛸᛳᛱᛷ() {
        if (!ᲇᛸᛵᛶ()) {
            return this.ᲈᛵᲇᛶ;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Current path token is a leaf");
        return null;
    }

    public final boolean ᲁᲈᲁᛶ() {
        Boolean boolValueOf = this.ᛸᛲᛵᲁ;
        if (boolValueOf == null) {
            ᛷᲈᛱᲇ r0 = this.ᛶᛴᛵᲁ;
            boolValueOf = Boolean.valueOf(r0 == null || (r0.ᛲᛲᛸᲈ() && this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ()));
            this.ᛸᛲᛵᲁ = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public final void ᲇᛲᛲᛳ(int i, String str, Object obj, ᛱᛵᛵᛵ r7) {
        String str2 = ᛵᛳᲁᲈ.ᛲᛲᛸᲈ(str, "[", String.valueOf(i), "]");
        ᛷᛷᛴᲈ r0 = r7.ᛶᛴᛵᲁ;
        if (i < 0) {
            i += r0.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj);
        }
        try {
            ᛶᲀᛸᛱ r1 = r0.ᛶᛴᛵᲁ;
            Object obj2 = ((List) obj).get(i);
            boolean z = ᲇᛸᛵᛶ();
            ᲇᛴᛷ r2 = ᲈᲇᲁᛴ.ᛲᛲᛸᲈ;
            if (z) {
                r7.ᛶᛴᛵᲁ(str2, r2, obj2);
            } else {
                ᛸᛳᛱᛷ().ᛶᛴᛵᲁ(str2, r2, obj2, r7);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲈᛵᲇᛶ == null;
    }

    public String ᲈᛵᲇᛶ() {
        return "..";
    }
}
