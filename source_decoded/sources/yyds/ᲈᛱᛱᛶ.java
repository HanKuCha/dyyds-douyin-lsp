package yyds;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲈᛱᛱᛶ {
    public final LinkedHashMap ᛶᛴᛵᲁ = new LinkedHashMap(100, 0.75f, true);
    public long ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᲈᛱᛱᛶ(long j) {
        this.ᲈᛵᲇᛶ = j;
    }

    public final synchronized Object ᛶᛴᛵᲁ(Object obj) {
        ᲈᛴᛸᛳ r2;
        r2 = (ᲈᛴᛸᛳ) this.ᛶᛴᛵᲁ.get(obj);
        return r2 != null ? r2.ᛶᛴᛵᲁ : null;
    }

    public final synchronized Object ᛸᛲᛵᲁ(Object obj, Object obj2) {
        int i = ᲈᛵᲇᛶ(obj2);
        long j = i;
        if (j >= this.ᲈᛵᲇᛶ) {
            ᲇᛲᛲᛳ(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.ᲇᛲᛲᛳ += j;
        }
        ᲈᛴᛸᛳ r0 = (ᲈᛴᛸᛳ) this.ᛶᛴᛵᲁ.put(obj, obj2 == null ? null : new ᲈᛴᛸᛳ(i, obj2));
        if (r0 != null) {
            this.ᲇᛲᛲᛳ -= (long) r0.ᲈᛵᲇᛶ;
            if (!r0.ᛶᛴᛵᲁ.equals(obj2)) {
                ᲇᛲᛲᛳ(obj, r0.ᛶᛴᛵᲁ);
            }
        }
        ᲇᛸᛵᛶ(this.ᲈᛵᲇᛶ);
        return r0 != null ? r0.ᛶᛴᛵᲁ : null;
    }

    public void ᲇᛲᛲᛳ(Object obj, Object obj2) {
    }

    public final synchronized void ᲇᛸᛵᛶ(long j) {
        while (this.ᲇᛲᛲᛳ > j) {
            Iterator it = this.ᛶᛴᛵᲁ.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            ᲈᛴᛸᛳ r2 = (ᲈᛴᛸᛳ) entry.getValue();
            this.ᲇᛲᛲᛳ -= (long) r2.ᲈᛵᲇᛶ;
            Object key = entry.getKey();
            it.remove();
            ᲇᛲᛲᛳ(key, r2.ᛶᛴᛵᲁ);
        }
    }

    public int ᲈᛵᲇᛶ(Object obj) {
        return 1;
    }
}
