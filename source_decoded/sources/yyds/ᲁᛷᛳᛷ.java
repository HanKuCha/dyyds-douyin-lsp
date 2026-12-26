package yyds;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛳᛷ implements ᲁᛷᛷᛶ {
    public volatile Map ᲇᛲᛲᛳ;
    public final Map ᲈᛵᲇᛶ;

    public ᲁᛷᛳᛷ(Map map) {
        this.ᲈᛵᲇᛶ = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲁᛷᛳᛷ) {
            return this.ᲈᛵᲇᛶ.equals(((ᲁᛷᛳᛷ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.ᲈᛵᲇᛶ + '}';
    }

    public final HashMap ᛶᛴᛵᲁ() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.ᲈᛵᲇᛶ.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = ((ᛵᛸᛶᛷ) list.get(i)).ᛶᛴᛵᲁ;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put((String) entry.getKey(), string);
            }
        }
        return map;
    }

    public final Map ᲈᛵᲇᛶ() {
        if (this.ᲇᛲᛲᛳ == null) {
            synchronized (this) {
                if (this.ᲇᛲᛲᛳ == null) {
                    this.ᲇᛲᛲᛳ = Collections.unmodifiableMap(ᛶᛴᛵᲁ());
                }
            }
        }
        return this.ᲇᛲᛲᛳ;
    }
}
