package yyds;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛴᛵ {
    public final HashMap ᛶᛴᛵᲁ = new HashMap();
    public final HashMap ᲈᛵᲇᛶ;

    public ᛴᛴᛴᛵ(HashMap map) {
        this.ᲈᛵᲇᛶ = map;
        for (Map.Entry entry : map.entrySet()) {
            ᛶᛴᛳᛲ r1 = (ᛶᛴᛳᛲ) entry.getValue();
            List arrayList = (List) this.ᛶᛴᛵᲁ.get(r1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.ᛶᛴᛵᲁ.put(r1, arrayList);
            }
            arrayList.add((ᛸᲁᛶᛵ) entry.getKey());
        }
    }

    public static void ᛶᛴᛵᲁ(List list, ᛴᛶᛲᛲ r6, ᛶᛴᛳᛲ r7, ᛷᛵᲇᛶ r8) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ᛸᲁᛶᛵ r2 = (ᛸᲁᛶᛵ) list.get(size);
                Method method = r2.ᲈᛵᲇᛶ;
                try {
                    byte b = r2.ᛶᛴᛵᲁ;
                    if (b == 0) {
                        method.invoke(r8, null);
                    } else if (b == 1) {
                        method.invoke(r8, r6);
                    } else if (b == 2) {
                        method.invoke(r8, r6, r7);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
