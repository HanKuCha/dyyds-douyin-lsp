package yyds;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛵᲈ extends ᛶᛵᛵᛷ implements RandomAccess, Serializable {
    public static final ᛸᛴᛵᲈ ᛸᛳᛱᛷ;
    public int ᛲᛲᛸᲈ;
    public Object[] ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    static {
        ᛸᛴᛵᲈ r0 = new ᛸᛴᛵᲈ(0);
        r0.ᲁᲈᲁᛶ = true;
        ᛸᛳᛱᛷ = r0;
    }

    public ᛸᛴᛵᲈ(int i) {
        if (i >= 0) {
            this.ᛴᛱᛲᛵ = new Object[i];
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        ((AbstractList) this).modCount++;
        ᛲᛲᛸᲈ(i, 1);
        this.ᛴᛱᛲᛵ[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        int size = collection.size();
        ᛸᛲᛵᲁ(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        ᛴᛱᛲᛵ();
        ᛸᛳᛱᛷ(0, this.ᛲᛲᛸᲈ);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.ᛴᛱᛲᛵ;
            int i = this.ᛲᛲᛸᲈ;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return this.ᛴᛱᛲᛵ[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i = this.ᛲᛲᛸᲈ;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.ᛲᛲᛸᲈ; i++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.ᛲᛲᛸᲈ == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.ᛲᛲᛸᲈ - 1; i >= 0; i--) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return new ᲇᛵᲈᛸ(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        ᛴᛱᛲᛵ();
        return ᲀᛵᛵᲁ(0, this.ᛲᛲᛸᲈ, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        ᛴᛱᛲᛵ();
        return ᲀᛵᛵᲁ(0, this.ᛲᛲᛸᲈ, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        ᛵᛳᲁᲈ.ᛸᛲᛵᲁ(i, i2, this.ᛲᛲᛸᲈ);
        return new ᛷᛶᛱᛱ(this.ᛴᛱᛲᛵ, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.ᛲᛲᛸᲈ;
        Object[] objArr2 = this.ᛴᛱᛲᛵ;
        if (length < i) {
            return Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 0, i, objArr2, objArr);
        int i2 = this.ᛲᛲᛸᲈ;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return ᛵᛳᲁᲈ.ᛲᲀᛳᛶ(this.ᛴᛱᛲᛵ, 0, this.ᛲᛲᛸᲈ, this);
    }

    public final void ᛲᛲᛸᲈ(int i, int i2) {
        int i3 = this.ᛲᛲᛸᲈ + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.ᛴᛱᛲᛵ;
        if (i3 > objArrCopyOf.length) {
            int length = objArrCopyOf.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            this.ᛴᛱᛲᛵ = objArrCopyOf;
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + i2, i, this.ᛲᛲᛸᲈ, objArrCopyOf, objArrCopyOf);
        this.ᛲᛲᛸᲈ += i2;
    }

    public final void ᛴᛱᛲᛵ() {
        if (this.ᲁᲈᲁᛶ) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final void ᛸᛲᛵᲁ(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        ᛲᛲᛸᲈ(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.ᛴᛱᛲᛵ[i + i3] = it.next();
        }
    }

    public final void ᛸᛳᛱᛷ(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + i2, this.ᛲᛲᛸᲈ, objArr, objArr);
        Object[] objArr2 = this.ᛴᛱᛲᛵ;
        int i3 = this.ᛲᛲᛸᲈ;
        ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(objArr2, i3 - i2, i3);
        this.ᛲᛲᛸᲈ -= i2;
    }

    public final int ᲀᛵᛵᲁ(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.ᛴᛱᛲᛵ;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.ᛴᛱᛲᛵ;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + i4, i2 + i, this.ᛲᛲᛸᲈ, objArr, objArr);
        Object[] objArr3 = this.ᛴᛱᛲᛵ;
        int i7 = this.ᛲᛲᛸᲈ;
        ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.ᛲᛲᛸᲈ -= i6;
        return i6;
    }

    public final Object ᲁᲈᲁᛶ(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object obj = objArr[i];
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 1, this.ᛲᛲᛸᲈ, objArr, objArr);
        Object[] objArr2 = this.ᛴᛱᛲᛵ;
        int i2 = this.ᛲᛲᛸᲈ;
        objArr2[i2 - 1] = null;
        this.ᛲᛲᛸᲈ = i2 - 1;
        return obj;
    }

    public final void ᲇᛸᛵᛶ(int i, Object obj) {
        ((AbstractList) this).modCount++;
        ᛲᛲᛸᲈ(i, 1);
        this.ᛴᛱᛲᛵ[i] = obj;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final Object ᲈᛵᲇᛶ(int i) {
        ᛴᛱᛲᛵ();
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return ᲁᲈᲁᛶ(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ᲁᲇᲁᲈ.ᛸᛲᲁᲀ(this.ᛴᛱᛲᛵ, 0, this.ᛲᛲᛸᲈ);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ᛴᛱᛲᛵ();
        int size = collection.size();
        ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ᛴᛱᛲᛵ();
        int i = this.ᛲᛲᛸᲈ;
        ((AbstractList) this).modCount++;
        ᛲᛲᛸᲈ(i, 1);
        this.ᛴᛱᛲᛵ[i] = obj;
        return true;
    }
}
