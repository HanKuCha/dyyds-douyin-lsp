package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛵᛴ extends ᲇᛴᲈᲈ {
    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final List subList(int i, int i2) {
        return new ᲁᲀᛱᛷ(this, i, i2);
    }

    public abstract ᛵᛵᛴ ᛲᛲᛸᲈ(int i);

    public abstract ᛵᛵᛴ ᛴᛱᛲᛵ(ᛱᲀᛲᲀ r1);

    public ᛵᛵᛴ ᛸᛲᛵᲁ(Collection collection) {
        ᲁᛳᲈᛱ r0 = ᲇᛸᛵᛶ();
        r0.addAll(collection);
        return r0.ᲇᛲᛲᛳ();
    }

    public abstract ᛵᛵᛴ ᲁᲈᲁᛶ(int i, Object obj);

    public abstract ᛵᛵᛴ ᲇᛲᛲᛳ(Object obj);

    public abstract ᲁᛳᲈᛱ ᲇᛸᛵᛶ();

    public abstract ᛵᛵᛴ ᲈᛵᲇᛶ(int i, Object obj);
}
