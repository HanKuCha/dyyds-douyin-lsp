package yyds;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᛱᲁ implements List, ᛸᛱᛳᛸ {
    public final ᛸᛱᛴᛸ ᛴᛱᛲᛵ = new ᛸᛱᛴᛸ(16);
    public final ᛳᛶᲀ ᛲᛲᛸᲈ = new ᛳᛶᲀ(16);
    public int ᲁᲈᲁᛶ = -1;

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
        this.ᲁᲈᲁᛶ = -1;
        this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ = 0;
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
        return (ᲁᛱᛵᲁ) this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof ᲁᛱᛵᲁ)) {
            return -1;
        }
        ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) obj;
        int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(this);
        if (i < 0) {
            return -1;
        }
        int i2 = 0;
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i2), r4)) {
            if (i2 == i) {
                return -1;
            }
            i2++;
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᲇᛵᲈᛸ(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof ᲁᛱᛵᲁ) {
            ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) obj;
            for (int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(this); -1 < i; i--) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i), r4)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ᲇᛵᲈᛸ(this, 0, 7);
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
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new ᛶᛳᛱᛷ(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public final long ᛶᛴᛵᲁ() {
        long j = ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(Float.POSITIVE_INFINITY, false, false);
        int i = this.ᲁᲈᲁᛶ + 1;
        int i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(this);
        if (i > i2) {
            return j;
        }
        while (i >= 0) {
            ᛳᛶᲀ r4 = this.ᛲᛲᛸᲈ;
            if (i >= r4.ᲈᛵᲇᛶ) {
                break;
            }
            long j2 = r4.ᛶᛴᛵᲁ[i];
            if (ᲈᲀᛳᛷ.ᛸᛲᛵᲁ(j2, j) < 0) {
                j = j2;
            }
            if ((ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(j) < 0.0f && ᲈᲀᛳᛷ.ᲁᛵᲀᛵ(j)) || i == i2) {
                return j;
            }
            i++;
        }
        ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
        throw null;
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        ᛳᛶᲀ r2;
        int i3;
        if (i < i2) {
            this.ᛴᛱᛲᛵ.ᲁᲈᛳᛸ(i, i2);
            if (i < 0 || i > (i3 = (r2 = this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ) || i2 < 0 || i2 > i3) {
                ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                throw null;
            }
            if (i2 < i) {
                ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("The end index must be < start index");
                throw null;
            }
            if (i2 != i) {
                if (i2 < i3) {
                    long[] jArr = r2.ᛶᛴᛵᲁ;
                    ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr, jArr, i, i2, i3);
                }
                r2.ᲈᛵᲇᛶ -= i2 - i;
            }
        }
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

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ᲇᛵᲈᛸ(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
