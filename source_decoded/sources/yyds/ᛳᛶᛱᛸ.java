package yyds;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛱᛸ implements Collection {
    public final /* synthetic */ ᛷᛲᛴᛲ ᛴᛱᛲᛵ;

    public ᛳᛶᛱᛸ(ᛷᛲᛴᛲ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.ᛴᛱᛲᛵ.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛲᛵᲇᛵ(this.ᛴᛱᛲᛵ, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ᛷᛲᛴᛲ r0 = this.ᛴᛱᛲᛵ;
        int i = r0.ᛶᛴᛵᲁ(obj);
        if (i < 0) {
            return false;
        }
        r0.ᲁᲈᲁᛶ(i);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ᛷᛲᛴᛲ r5 = this.ᛴᛱᛲᛵ;
        int i = r5.ᲁᲈᲁᛶ;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(r5.ᲀᛵᛵᲁ(i2))) {
                r5.ᲁᲈᲁᛶ(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ᛷᛲᛴᛲ r5 = this.ᛴᛱᛲᛵ;
        int i = r5.ᲁᲈᲁᛶ;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(r5.ᲀᛵᛵᲁ(i2))) {
                r5.ᲁᲈᲁᛶ(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ᛷᛲᛴᛲ r3 = this.ᛴᛱᛲᛵ;
        int i = r3.ᲁᲈᲁᛶ;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = r3.ᲀᛵᛵᲁ(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ᛷᛲᛴᛲ r4 = this.ᛴᛱᛲᛵ;
        int i = r4.ᲁᲈᲁᛶ;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = r4.ᲀᛵᛵᲁ(i2);
        }
        return objArr;
    }
}
