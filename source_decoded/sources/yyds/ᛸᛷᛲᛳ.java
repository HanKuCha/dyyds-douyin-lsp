package yyds;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛷᛲᛳ {
    public static String ᛶᛴᛵᲁ(Object obj) {
        if (obj instanceof ᛸᛷᛲᛳ) {
            return "VagueType";
        }
        Class<ᛸᛷᛲᛳ> cls = ᛸᛷᛲᛳ.class;
        if (obj instanceof Class) {
            Class<ᛸᛷᛲᛳ> cls2 = ᛸᲁᲇᛱ.ᛲᛴᲁᛷ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls));
            return !obj.equals(cls2 != null ? cls2 : ᛸᛷᛲᛳ.class) ? ((Class) obj).toString() : "VagueType";
        }
        if (obj instanceof ᛱᛲᛸᲁ) {
            return !obj.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls)) ? obj.toString() : "VagueType";
        }
        if (!(obj instanceof Collection)) {
            return obj.toString();
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            arrayList.add(next != null ? ᛶᛴᛵᲁ(next) : null);
        }
        return arrayList.toString();
    }
}
