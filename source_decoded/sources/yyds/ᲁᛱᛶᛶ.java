package yyds;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛱᛶᛶ extends ᲁᛷᛲᛴ {
    public static void ᛳᲁᲇ(Iterable iterable, AbstractCollection abstractCollection) {
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static void ᛶᛱᛸᛲ(AbstractCollection abstractCollection, Object[] objArr) {
        abstractCollection.addAll(Arrays.asList(objArr));
    }

    public static Object ᛶᛷᛷᛶ(AbstractList abstractList) {
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(ᛸᲁᛴᛵ.ᛵᛷᛶ(abstractList));
    }

    public static void ᛸᛲᲁᲀ(List list, ᲀᛸᲁᛱ r7) {
        int i;
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof ᛸᛱᛳᛸ) && !(list instanceof ᲁᲀᛶᛲ)) {
                ᛶᛸᛵᛶ.ᛷᲀᛴᛱ(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) r7.ᲁᲈᲁᛶ(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            return;
        }
        int i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(list);
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = 0;
            while (true) {
                Object obj = list.get(i3);
                if (!((Boolean) r7.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                    if (i4 != i3) {
                        list.set(i4, obj);
                    }
                    i4++;
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
            i3 = i4;
        }
        if (i3 >= list.size() || i3 > (i = ᛸᲁᛴᛵ.ᛵᛷᛶ(list))) {
            return;
        }
        while (true) {
            list.remove(i);
            if (i == i3) {
                return;
            } else {
                i--;
            }
        }
    }
}
