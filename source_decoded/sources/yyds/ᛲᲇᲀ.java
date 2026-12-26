package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲇᲀ implements Collection, ᛸᛱᛳᛸ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛲᲇᲀ() {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = ᲁᲀᛶᛱ.ᛶᛴᛵᲁ();
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) obj2).ᲇᛲᛲᛳ(obj);
            default:
                return ((ᛴᲀᛶᛷ) obj2).ᛸᛲᛵᲁ(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((ᲁᲁᛷᛱ) obj).ᲇᛲᛲᛳ(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        if (!((ᛴᲀᛶᛷ) obj).ᛸᛲᛵᲁ(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) obj).ᛲᛲᛸᲈ == 0;
            default:
                return ((ᛴᲀᛶᛷ) obj).ᛸᛳᛱᛷ();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛳᛲᛶᛴ(new ᛶᛴᲀᛵ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ));
            default:
                return ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᛱᛱᛱᲁ(this, null, (byte) 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛷᛱ) obj).ᛲᛲᛸᲈ;
            default:
                return ((ᛴᲀᛶᛷ) obj).ᲇᛸᛵᛶ;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public ᛲᲇᲀ(ᛴᲀᛶᛷ r2) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }
}
