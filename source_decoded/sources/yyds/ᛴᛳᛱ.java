package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛱ implements List, ᛵᛵᲈᲈ {
    public final int ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;
    public int ᲁᲈᲁᛶ;

    public ᛴᛳᛱ(List list, int i, int i2) {
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.ᛴᛱᛲᛵ.add(i + this.ᛲᛲᛸᲈ, obj);
        this.ᲁᲈᲁᛶ++;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        this.ᛴᛱᛲᛵ.addAll(i + this.ᛲᛲᛸᲈ, collection);
        int size = collection.size();
        this.ᲁᲈᲁᛶ += size;
        return size > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.ᲁᲈᲁᛶ - 1;
        int i2 = this.ᛲᛲᛸᲈ;
        if (i2 <= i) {
            while (true) {
                this.ᛴᛱᛲᛵ.remove(i);
                if (i == i2) {
                    break;
                } else {
                    i--;
                }
            }
        }
        this.ᲁᲈᲁᛶ = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = this.ᛲᛲᛸᲈ; i2 < i; i2++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.get(i2), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        return this.ᛴᛱᛲᛵ.get(i + this.ᛲᛲᛸᲈ);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.ᲁᲈᲁᛶ;
        int i2 = this.ᛲᛲᛸᲈ;
        for (int i3 = i2; i3 < i; i3++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.get(i3), obj)) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.ᲁᲈᲁᛶ == this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛲᛶᛸ(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i = this.ᲁᲈᲁᛶ - 1;
        int i2 = this.ᛲᛲᛸᲈ;
        if (i2 > i) {
            return -1;
        }
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ.get(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ᛲᛶᛸ(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = this.ᛲᛲᛸᲈ; i2 < i; i2++) {
            List list = this.ᛴᛱᛲᛵ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(list.get(i2), obj)) {
                list.remove(i2);
                this.ᲁᲈᲁᛶ--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i = this.ᲁᲈᲁᛶ;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i != this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i = this.ᲁᲈᲁᛶ;
        int i2 = i - 1;
        int i3 = this.ᛲᛲᛸᲈ;
        if (i3 <= i2) {
            while (true) {
                List list = this.ᛴᛱᛲᛵ;
                if (!collection.contains(list.get(i2))) {
                    list.remove(i2);
                    this.ᲁᲈᲁᛶ--;
                }
                if (i2 == i3) {
                    break;
                }
                i2--;
            }
        }
        return i != this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        return this.ᛴᛱᛲᛵ.set(i + this.ᛲᛲᛸᲈ, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.ᲁᲈᲁᛶ - this.ᛲᛲᛸᲈ;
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
    public final ListIterator listIterator(int i) {
        return new ᛲᛶᛸ(i, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i + 1;
        this.ᛴᛱᛲᛵ.add(i, obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.ᛴᛱᛲᛵ.addAll(this.ᲁᲈᲁᛶ, collection);
        int size = collection.size();
        this.ᲁᲈᲁᛶ += size;
        return size > 0;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        ᲁᲈᛳᛱ.ᛶᛴᛵᲁ(i, this);
        Object objRemove = this.ᛴᛱᛲᛵ.remove(i + this.ᛲᛲᛸᲈ);
        this.ᲁᲈᲁᛶ--;
        return objRemove;
    }
}
