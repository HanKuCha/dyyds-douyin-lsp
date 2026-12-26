package yyds;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᛶᛵ implements Iterable {
    public final WeakHashMap ᛴᛱᛲᛵ = new WeakHashMap();
    public final int ᛲᛲᛸᲈ = 0;

    public final boolean equals(Object obj) {
        ᛷᛵᲁᛲ r1;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲁᛱᛶᛵ)) {
            return false;
        }
        ᲁᛱᛶᛵ r6 = (ᲁᛱᛶᛵ) obj;
        if (this.ᛲᛲᛸᲈ != r6.ᛲᛲᛸᲈ) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = r6.iterator();
        while (true) {
            r1 = (ᛷᛵᲁᛲ) it;
            if (!r1.hasNext()) {
                break;
            }
            ᛷᛵᲁᛲ r3 = (ᛷᛵᲁᛲ) it2;
            if (!r3.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) r1.next();
            Object next = r3.next();
            if (entry == null) {
                if (next != null) {
                    return false;
                }
            } else if (!entry.equals(next)) {
                return false;
            }
        }
        return (r1.hasNext() || ((ᛷᛵᲁᛲ) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            ᛷᛵᲁᛲ r1 = (ᛷᛵᲁᛲ) it;
            if (!r1.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) r1.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ᛷᛵᲁᛲ r0 = new ᛷᛵᲁᛲ();
        this.ᛴᛱᛲᛵ.put(r0, Boolean.FALSE);
        return r0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ᛷᛵᲁᛲ r1 = (ᛷᛵᲁᛲ) it;
            if (!r1.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) r1.next()).toString());
            if (r1.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
