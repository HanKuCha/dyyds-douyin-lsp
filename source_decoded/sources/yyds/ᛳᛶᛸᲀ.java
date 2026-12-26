package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛸᲀ implements List, ᛵᛵᲈᲈ {
    public final ᛵᲈᛴᛳ ᛴᛱᛲᛵ;

    public ᛳᛶᛸᲀ(ᛵᲈᛴᛳ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        ᛵᲈᛴᛳ r1 = this.ᛴᛱᛲᛵ;
        return r1.ᲇᛸᛵᛶ(r1.ᲁᲈᲁᛶ, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        return this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛲᛶᛸ(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        ᛵᲈᛴᛳ r2 = this.ᛴᛱᛲᛵ;
        Object[] objArr = r2.ᛴᛱᛲᛵ;
        for (int i = r2.ᲁᲈᲁᛶ - 1; i >= 0; i--) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ᛲᛶᛸ(0, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        return this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ᛵᲈᛴᛳ r2 = this.ᛴᛱᛲᛵ;
        int i = r2.ᲁᲈᲁᛶ;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r2.ᲀᛵᛵᲁ(it.next());
        }
        return i != r2.ᲁᲈᲁᛶ;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        ᛵᲈᛴᛳ r3 = this.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(r3.ᛴᛱᛲᛵ[i2])) {
                r3.ᛷᲈᛸᲀ(i2);
            }
        }
        return i != r3.ᲁᲈᲁᛶ;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        Object[] objArr = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        ᲁᲈᛳᛱ.ᲈᛵᲇᛶ(this, i, i2);
        return new ᛴᛳᛱ(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ᛲᛶᛸ(i, this);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ(obj);
    }
}
