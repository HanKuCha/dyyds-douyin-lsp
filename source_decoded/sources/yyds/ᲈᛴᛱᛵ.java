package yyds;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛴᛱᛵ extends ᲁᛱᛶᛶ {
    public static Object ᛱᲀᛲᲀ(ArrayList arrayList, Comparator comparator) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static String ᛲᛲᛱᲀ(Iterable iterable, String str, String str2, String str3, ᲀᛸᲁᛱ r11, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            r11 = null;
        }
        StringBuilder sb = new StringBuilder();
        ᛸᲀᲇᛲ(iterable, sb, str4, str5, str6, "...", r11);
        return sb.toString();
    }

    public static Set ᛲᛵᛱᛲ(Iterable iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ᲈᲇᛱᲀ(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static List ᛲᛶᲀᲀ(Iterable iterable, Comparator comparator) {
        if (!(iterable instanceof Collection)) {
            List list = ᲈᛲᛵᛶ(iterable);
            ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(list, comparator);
            return list;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return ᛵᲈᛲᛴ(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return Arrays.asList(array);
    }

    public static List ᛲᛸᛱᛷ(Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            List list = ᲈᛲᛵᛶ(iterable);
            if (((ArrayList) list).size() > 1) {
                Collections.sort(list);
            }
            return list;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return ᛵᲈᛲᛴ(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return Arrays.asList(array);
    }

    public static Object ᛲᲁᛷᛶ(Iterable iterable) {
        if (iterable instanceof List) {
            return ᲀᛷᛲᲈ((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Collection is empty.");
        return null;
    }

    public static List ᛳᛱᲈᛳ(Iterable iterable) {
        return ᛵᲈᛲᛴ(ᛲᛵᛱᛲ(iterable));
    }

    public static Object ᛳᛵᲀᛶ(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Object ᛳᛶᲇᛵ(List list) {
        int size = list.size();
        if (size == 0) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("List has more than one element.");
        return null;
    }

    public static Set ᛳᛷᲀᛵ(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(collection.size()));
                ᲈᲇᛱᲀ(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            ᲈᲇᛱᲀ(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : Collections.singleton(linkedHashSet2.iterator().next());
            }
        }
        return ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
    }

    public static Comparable ᛵᛵᛴ(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List ᛵᲈᛲᛴ(Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            return ᛸᲁᛴᛵ.ᛲᲀᛳᛶ(ᲈᛲᛵᛶ(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return Collections.singletonList(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList ᛶᛱᲇᛶ(Collection collection, Object obj) {
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object ᛶᛵᛵᛷ(List list) {
        if (!list.isEmpty()) {
            return list.get(ᛸᲁᛴᛵ.ᛵᛷᛶ(list));
        }
        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("List is empty.");
        return null;
    }

    public static List ᛷᛵᲈᛱ(int i, List list) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        int size = list.size();
        if (i >= size) {
            return ᛵᲈᛲᛴ(list);
        }
        if (i == 1) {
            return Collections.singletonList(ᛶᛵᛵᛷ(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List ᛷᲀᛸᛶ(int i, List list) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ᛵᲈᛲᛴ(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        if (size == 1) {
            return Collections.singletonList(ᛶᛵᛵᛷ(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static ArrayList ᛷᲇᛲᛷ(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object ᛸᛲᛱᲀ(int i, List list) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static Object ᛸᛷᛶᛳ(List list) {
        ᛳᛵᛶᲁ r0 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(list.size()));
    }

    public static Object ᛸᛸᛶᲈ(List list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static final void ᛸᲀᲇᛲ(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, ᲀᛸᲁᛱ r7) {
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            ᛳᲁᛲᲁ.ᛴᛱᛲᛵ(sb, obj, r7);
        }
        sb.append(charSequence3);
    }

    public static Object ᛸᲁᲈᲀ(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static boolean ᲀᛱᛶ(Iterable iterable, Object obj) {
        int iIndexOf;
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                    throw null;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static Object ᲀᛷᛲᲈ(List list) {
        if (!list.isEmpty()) {
            return list.get(0);
        }
        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("List is empty.");
        return null;
    }

    public static List ᲇᛳᛸᛱ(List list) {
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return ᲇᲀᛵᛴ(list, size);
    }

    public static List ᲇᲀᛵᛴ(Iterable iterable, int i) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return ᛵᲈᛲᛴ(iterable);
            }
            if (i == 1) {
                return Collections.singletonList(ᛲᲁᛷᛶ(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return ᛸᲁᛴᛵ.ᛲᲀᛳᛶ(arrayList);
    }

    public static final List ᲈᛲᛵᛶ(Iterable iterable) {
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        ᲈᲇᛱᲀ(iterable, arrayList);
        return arrayList;
    }

    public static Object ᲈᛴᛸᲀ(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static ArrayList ᲈᛵᛷᛶ(Collection collection, Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            ᲁᛱᛶᛶ.ᛳᲁᲇ(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static int[] ᲈᛸᲇᛴ(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static final void ᲈᲇᛱᲀ(Iterable iterable, AbstractCollection abstractCollection) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }
}
