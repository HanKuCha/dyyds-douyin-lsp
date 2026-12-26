package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛷᛲᛴᛲ extends ᛶᲀᲈᛳ implements Map {
    public ᛳᛶᛱᛸ ᛷᲈᛸᲀ;
    public ᲈᛷᛱᛲ ᛸᛳᛱᛷ;
    public ᛲᛶᛵᲇ ᲀᛵᛵᲁ;

    @Override // java.util.Map
    public final Set entrySet() {
        ᲈᛷᛱᛲ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0;
        }
        ᲈᛷᛱᛲ r1 = new ᲈᛷᛱᛲ(this, (byte) 2);
        this.ᛸᛳᛱᛷ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ᛲᛶᛵᲇ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᛲᛶᛵᲇ r1 = new ᛲᛶᛵᲇ(this);
        this.ᲀᛵᛵᲁ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        ᲈᛵᲇᛶ(map.size() + this.ᲁᲈᲁᛶ);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        ᛳᛶᛱᛸ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            return r0;
        }
        ᛳᛶᛱᛸ r1 = new ᛳᛶᛱᛸ(this);
        this.ᛷᲈᛸᲀ = r1;
        return r1;
    }

    public final boolean ᛷᲈᛸᲀ(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean ᲁᲈᛳᛸ(Collection collection) {
        int i = this.ᲁᲈᲁᛶ;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.ᲁᲈᲁᛶ;
    }
}
