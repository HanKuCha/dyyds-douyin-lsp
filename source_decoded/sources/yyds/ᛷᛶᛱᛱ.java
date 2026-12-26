package yyds;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᛱᛱ extends ᛶᛵᛵᛷ implements RandomAccess, Serializable {
    public final int ᛲᛲᛸᲈ;
    public Object[] ᛴᛱᛲᛵ;
    public final ᛷᛶᛱᛱ ᛸᛳᛱᛷ;
    public final ᛸᛴᛵᲈ ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛷᛶᛱᛱ(Object[] objArr, int i, int i2, ᛷᛶᛱᛱ r4, ᛸᛴᛵᲈ r5) {
        this.ᛴᛱᛲᛵ = objArr;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        ((AbstractList) this).modCount = ((AbstractList) r5).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        ᲇᛸᛵᛶ(this.ᛲᛲᛸᲈ + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        int size = collection.size();
        ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        ᛴᛱᛲᛵ();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.ᛴᛱᛲᛵ;
            int i = this.ᲁᲈᲁᛶ;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[this.ᛲᛲᛸᲈ + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        ᛴᛱᛲᛵ();
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i = this.ᲁᲈᲁᛶ;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.ᛲᛲᛸᲈ + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        ᛴᛱᛲᛵ();
        for (int i = 0; i < this.ᲁᲈᲁᛶ; i++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        ᛴᛱᛲᛵ();
        return this.ᲁᲈᲁᛶ == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        ᛴᛱᛲᛵ();
        for (int i = this.ᲁᲈᲁᛶ - 1; i >= 0; i--) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return new ᲇᛵᲈᛸ(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        ᲈᛵᲇᛶ(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        return ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        return ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i3 = this.ᛲᛲᛸᲈ;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        ᛵᛳᲁᲈ.ᛸᛲᛵᲁ(i, i2, this.ᲁᲈᲁᛶ);
        return new ᛷᛶᛱᛱ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ + i, i2 - i, this, this.ᲀᛵᛵᲁ);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        ᛴᛱᛲᛵ();
        int length = objArr.length;
        int i = this.ᲁᲈᲁᛶ;
        Object[] objArr2 = this.ᛴᛱᛲᛵ;
        int i2 = this.ᛲᛲᛸᲈ;
        if (length < i) {
            return Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, i2, i + i2, objArr2, objArr);
        int i3 = this.ᲁᲈᲁᛶ;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        ᛴᛱᛲᛵ();
        return ᛵᛳᲁᲈ.ᛲᲀᛳᛶ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this);
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ) {
            throw new UnsupportedOperationException();
        }
    }

    public final void ᛴᛱᛲᛵ() {
        if (((AbstractList) this.ᲀᛵᛵᲁ).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final int ᛶᛴᛵᲁ() {
        ᛴᛱᛲᛵ();
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᛸᛲᛵᲁ(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        ᛸᛴᛵᲈ r0 = this.ᲀᛵᛵᲁ;
        ᛷᛶᛱᛱ r1 = this.ᛸᛳᛱᛷ;
        if (r1 != null) {
            r1.ᛸᛲᛵᲁ(i, collection, i2);
        } else {
            ᛸᛴᛵᲈ r2 = ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
            r0.ᛸᛲᛵᲁ(i, collection, i2);
        }
        this.ᛴᛱᛲᛵ = r0.ᛴᛱᛲᛵ;
        this.ᲁᲈᲁᛶ += i2;
    }

    public final void ᛸᛳᛱᛷ(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        ᛷᛶᛱᛱ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᛸᛳᛱᛷ(i, i2);
        } else {
            ᛸᛴᛵᲈ r1 = ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
            this.ᲀᛵᛵᲁ.ᛸᛳᛱᛷ(i, i2);
        }
        this.ᲁᲈᲁᛶ -= i2;
    }

    public final int ᲀᛵᛵᲁ(int i, int i2, Collection collection, boolean z) {
        int i3;
        ᛷᛶᛱᛱ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            i3 = r0.ᲀᛵᛵᲁ(i, i2, collection, z);
        } else {
            ᛸᛴᛵᲈ r1 = ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
            i3 = this.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ(i, i2, collection, z);
        }
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.ᲁᲈᲁᛶ -= i3;
        return i3;
    }

    public final Object ᲁᲈᲁᛶ(int i) {
        Object obj;
        ((AbstractList) this).modCount++;
        ᛷᛶᛱᛱ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            obj = r0.ᲁᲈᲁᛶ(i);
        } else {
            ᛸᛴᛵᲈ r1 = ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
            obj = this.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ(i);
        }
        this.ᲁᲈᲁᛶ--;
        return obj;
    }

    public final void ᲇᛸᛵᛶ(int i, Object obj) {
        ((AbstractList) this).modCount++;
        ᛸᛴᛵᲈ r0 = this.ᲀᛵᛵᲁ;
        ᛷᛶᛱᛱ r1 = this.ᛸᛳᛱᛷ;
        if (r1 != null) {
            r1.ᲇᛸᛵᛶ(i, obj);
        } else {
            ᛸᛴᛵᲈ r2 = ᛸᛴᛵᲈ.ᛸᛳᛱᛷ;
            r0.ᲇᛸᛵᛶ(i, obj);
        }
        this.ᛴᛱᛲᛵ = r0.ᛴᛱᛲᛵ;
        this.ᲁᲈᲁᛶ++;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final Object ᲈᛵᲇᛶ(int i) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ + i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        ᲇᛸᛵᛶ(this.ᛲᛲᛸᲈ + this.ᲁᲈᲁᛶ, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        ᛴᛱᛲᛵ();
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i = this.ᲁᲈᲁᛶ;
        int i2 = this.ᛲᛲᛸᲈ;
        return ᲁᲇᲁᲈ.ᛸᛲᲁᲀ(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ᛲᛲᛸᲈ();
        ᛴᛱᛲᛵ();
        int size = collection.size();
        ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ + this.ᲁᲈᲁᛶ, collection, size);
        return size > 0;
    }
}
