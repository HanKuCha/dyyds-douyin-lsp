package yyds;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᲇᲈ implements List, ᛵᛵᲈᲈ {
    public final int ᛲᛲᛸᲈ;
    public final ᛱᲀᲀᲈ ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᲀᛲᲇᲈ(ᛱᲀᲀᲈ r1, int i, int i2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r1.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        this.ᛸᛳᛱᛷ = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        ᛶᛴᛵᲁ();
        int i = this.ᛲᛲᛸᲈ + this.ᛸᛳᛱᛷ;
        ᛱᲀᲀᲈ r1 = this.ᛴᛱᛲᛵ;
        r1.add(i, obj);
        this.ᛸᛳᛱᛷ++;
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r1.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        ᛶᛴᛵᲁ();
        int i2 = i + this.ᛲᛲᛸᲈ;
        ᛱᲀᲀᲈ r0 = this.ᛴᛱᛲᛵ;
        boolean zAddAll = r0.addAll(i2, collection);
        if (zAddAll) {
            this.ᛸᛳᛱᛷ = collection.size() + this.ᛸᛳᛱᛷ;
            this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r0.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.ᛸᛳᛱᛷ > 0) {
            ᛶᛴᛵᲁ();
            int i = this.ᛸᛳᛱᛷ;
            int i2 = this.ᛲᛲᛸᲈ;
            ᛱᲀᲀᲈ r2 = this.ᛴᛱᛲᛵ;
            r2.ᛸᛲᛵᲁ(i2, i + i2);
            this.ᛸᛳᛱᛷ = 0;
            this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r2.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final Object get(int i) {
        ᛶᛴᛵᲁ();
        ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(i, this.ᛸᛳᛱᛷ);
        return this.ᛴᛱᛲᛵ.get(this.ᛲᛲᛸᲈ + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iNextInt;
        ᛶᛴᛵᲁ();
        int i = this.ᛸᛳᛱᛷ;
        int i2 = this.ᛲᛲᛸᲈ;
        Iterator it = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(i2, i + i2).iterator();
        do {
            ᲈᲈᛵᛱ r2 = (ᲈᲈᛵᛱ) it;
            if (!r2.ᲁᲈᲁᛶ) {
                return -1;
            }
            iNextInt = r2.nextInt();
        } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛴᛱᛲᛵ.get(iNextInt)));
        return iNextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛸᛳᛱᛷ == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        ᛶᛴᛵᲁ();
        int i = this.ᛸᛳᛱᛷ;
        int i2 = this.ᛲᛲᛸᲈ;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛴᛱᛲᛵ.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        ᛶᛴᛵᲁ();
        ᛷᛷᛳᛸ r0 = new ᛷᛷᛳᛸ();
        r0.ᛴᛱᛲᛵ = i - 1;
        return new ᲁᛸᛵᛷ(r0, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        ᛶᛴᛵᲁ();
        int i2 = this.ᛲᛲᛸᲈ + i;
        ᛱᲀᲀᲈ r3 = this.ᛴᛱᛲᛵ;
        Object objRemove = r3.remove(i2);
        this.ᛸᛳᛱᛷ--;
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r3.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        ᛵᛵᛴ r5;
        ᛷᛳᲇᛲ r9;
        boolean z;
        ᛶᛴᛵᲁ();
        ᛱᲀᲀᲈ r0 = this.ᛴᛱᛲᛵ;
        int i2 = this.ᛲᛲᛸᲈ;
        int i3 = this.ᛸᛳᛱᛷ + i2;
        int size = r0.size();
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r6 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r0.ᛴᛱᛲᛵ);
                i = r6.ᛸᛲᛵᲁ;
                r5 = r6.ᲇᛲᛲᛳ;
            }
            ᲁᛳᲈᛱ r4 = r5.ᲇᛸᛵᛶ();
            r4.subList(i2, i3).retainAll(collection);
            ᛵᛵᛴ r7 = r4.ᲇᛲᛲᛳ();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, r5)) {
                break;
            }
            ᲀᛸᛶᲀ r8 = r0.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r9 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r8, r0, r9), i, r7, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r9, r0);
        } while (!z);
        int size2 = size - r0.size();
        if (size2 <= 0) {
            return false;
        }
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        this.ᛸᛳᛱᛷ -= size2;
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(i, this.ᛸᛳᛱᛷ);
        ᛶᛴᛵᲁ();
        int i2 = i + this.ᛲᛲᛸᲈ;
        ᛱᲀᲀᲈ r0 = this.ᛴᛱᛲᛵ;
        Object obj2 = r0.set(i2, obj);
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r0.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.ᛸᛳᛱᛷ;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.ᛸᛳᛱᛷ) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("fromIndex or toIndex are out of bounds");
        }
        ᛶᛴᛵᲁ();
        int i3 = this.ᛲᛲᛸᲈ;
        return new ᲀᛲᲇᲈ(this.ᛴᛱᛲᛵ, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public final void ᛶᛴᛵᲁ() {
        if (((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        ᛶᛴᛵᲁ();
        int i2 = this.ᛲᛲᛸᲈ + i;
        ᛱᲀᲀᲈ r2 = this.ᛴᛱᛲᛵ;
        r2.add(i2, obj);
        this.ᛸᛳᛱᛷ++;
        this.ᲁᲈᲁᛶ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r2.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.ᛸᛳᛱᛷ, collection);
    }
}
