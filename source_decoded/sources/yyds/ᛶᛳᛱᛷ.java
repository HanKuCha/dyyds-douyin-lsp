package yyds;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛱᛷ implements List, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛶᛱᲁ ᲁᲈᲁᛶ;

    public ᛶᛳᛱᛷ(ᛷᛶᛱᲁ r1, int i, int i2) {
        this.ᲁᲈᲁᛶ = r1;
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof ᲁᛱᛵᲁ) && indexOf((ᲁᛱᛵᲁ) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((ᲁᛱᛵᲁ) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (ᲁᛱᛵᲁ) this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i + this.ᛴᛱᛲᛵ);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof ᲁᛱᛵᲁ)) {
            return -1;
        }
        ᲁᛱᛵᲁ r5 = (ᲁᛱᛵᲁ) obj;
        int i = this.ᛴᛱᛲᛵ;
        int i2 = this.ᛲᛲᛸᲈ;
        if (i > i2) {
            return -1;
        }
        int i3 = i;
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i3), r5)) {
            if (i3 == i2) {
                return -1;
            }
            i3++;
        }
        return i3 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.ᛴᛱᛲᛵ;
        return new ᲇᛵᲈᛸ(this.ᲁᲈᲁᛶ, i, i, this.ᛲᛲᛸᲈ);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof ᲁᛱᛵᲁ)) {
            return -1;
        }
        ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) obj;
        int i = this.ᛲᛲᛸᲈ;
        int i2 = this.ᛴᛱᛲᛵ;
        if (i2 > i) {
            return -1;
        }
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i), r4)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.ᛴᛱᛲᛵ;
        int i3 = this.ᛲᛲᛸᲈ;
        return new ᲇᛵᲈᛸ(this.ᲁᲈᲁᛶ, i + i2, i2, i3);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.ᛲᛲᛸᲈ - this.ᛴᛱᛲᛵ;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        int i3 = this.ᛴᛱᛲᛵ;
        return new ᛶᛳᛱᛷ(this.ᲁᲈᲁᛶ, i + i3, i3 + i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i = this.ᛴᛱᛲᛵ;
        return new ᲇᛵᲈᛸ(this.ᲁᲈᲁᛶ, i, i, this.ᛲᛲᛸᲈ);
    }
}
