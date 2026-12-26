package yyds;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛵᲇ implements Set {
    public final /* synthetic */ ᛷᛲᛴᛲ ᛴᛱᛲᛵ;

    public ᛲᛶᛵᲇ(ᛷᛲᛴᛲ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.ᛴᛱᛲᛵ.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.ᛴᛱᛲᛵ.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        ᛷᛲᛴᛲ r0 = this.ᛴᛱᛲᛵ;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return r0.ᲁᲈᲁᛶ == set.size() && r0.ᛷᲈᛸᲀ(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        ᛷᛲᛴᛲ r4 = this.ᛴᛱᛲᛵ;
        int iHashCode = 0;
        for (int i = r4.ᲁᲈᲁᛶ - 1; i >= 0; i--) {
            Object obj = r4.ᛴᛱᛲᛵ(i);
            iHashCode += obj == null ? 0 : obj.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛲᛵᲇᛵ(this.ᛴᛱᛲᛵ, (byte) 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        ᛷᛲᛴᛲ r0 = this.ᛴᛱᛲᛵ;
        int i = r0.ᛸᛲᛵᲁ(obj);
        if (i < 0) {
            return false;
        }
        r0.ᲁᲈᲁᛶ(i);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.ᛴᛱᛲᛵ.ᲁᲈᛳᛸ(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        ᛷᛲᛴᛲ r3 = this.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(r3.ᛴᛱᛲᛵ(i2))) {
                r3.ᲁᲈᲁᛶ(i2);
            }
        }
        return i != r3.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ᛷᛲᛴᛲ r3 = this.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = r3.ᛴᛱᛲᛵ(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        ᛷᛲᛴᛲ r4 = this.ᛴᛱᛲᛵ;
        int i = r4.ᲁᲈᲁᛶ;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = r4.ᛴᛱᛲᛵ(i2);
        }
        return objArr;
    }
}
