package yyds;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛱᛶ implements ᛵᛶᛳᛷ {
    public final ᛴᲀᛶᛷ ᛶᛴᛵᲁ;
    public ᛴᲀᛶᛷ ᲈᛵᲇᛶ;

    public ᲇᲇᛱᛶ(LinkedHashMap linkedHashMap) {
        ᛴᲀᛶᛷ r0;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            r0 = null;
        } else {
            r0 = new ᛴᲀᛶᛷ(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                r0.ᲁᲈᛳᛸ(entry.getKey(), entry.getValue());
            }
        }
        this.ᛶᛴᛵᲁ = r0;
    }

    @Override // yyds.ᛵᛶᛳᛷ
    public final ᲁᛴᛱᛵ ᛶᛴᛵᲁ(String str, ᛷᛲᲁᛶ r5) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!ᛶᛸᛵᛶ.ᛱᛸᛷᛸ(str.charAt(i))) {
                ᛴᲀᛶᛷ r0 = this.ᲈᛵᲇᛶ;
                if (r0 == null) {
                    long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
                    r0 = new ᛴᲀᛶᛷ();
                    this.ᲈᛵᲇᛶ = r0;
                }
                Object arrayList = r0.ᛲᛲᛸᲈ(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    r0.ᲁᲈᛳᛸ(str, arrayList);
                }
                ((List) arrayList).add(r5);
                return new ᲁᛴᛱᛵ(r0, str, r5);
            }
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Registered key is empty or blank");
        return null;
    }

    @Override // yyds.ᛵᛶᛳᛷ
    public final Object ᲇᛲᛲᛳ(String str) {
        ᛴᲀᛶᛷ r5 = this.ᛶᛴᛵᲁ;
        List list = r5 != null ? (List) r5.ᲀᛵᛵᲁ(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && r5 != null) {
            List listSubList = list.subList(1, list.size());
            int i = r5.ᛴᛱᛲᛵ(str);
            if (i < 0) {
                i = ~i;
            }
            Object[] objArr = r5.ᲇᛲᛲᛳ;
            Object obj = objArr[i];
            r5.ᲈᛵᲇᛶ[i] = str;
            objArr[i] = listSubList;
        }
        return list.get(0);
    }

    @Override // yyds.ᛵᛶᛳᛷ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return ᛳᛲᛵᲁ.ᲈᛵᲇᛶ(obj);
    }
}
