package yyds;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛲᛷᲀ extends ᛷᛵᛷᛳ {
    public static LinkedHashSet ᛲᲀᛳᛶ(Set set, Iterable iterable) {
        int size;
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() << 1;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(size));
        linkedHashSet.addAll(set);
        ᲁᛱᛶᛶ.ᛳᲁᲇ(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set ᛳᲈᲁᛲ(LinkedHashSet linkedHashSet, Iterable iterable) {
        Collection<?> collection = iterable instanceof Collection ? (Collection) iterable : ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(iterable);
        if (collection.isEmpty()) {
            return ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashSet);
        }
        if (!(collection instanceof Set)) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(linkedHashSet);
            linkedHashSet2.removeAll(collection);
            return linkedHashSet2;
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        for (Object obj : linkedHashSet) {
            if (!((Set) collection).contains(obj)) {
                linkedHashSet3.add(obj);
            }
        }
        return linkedHashSet3;
    }

    public static Set ᲁᛵᛵᛶ(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }
}
