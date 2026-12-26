package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛵᲇ implements Collection, ᛸᛱᛳᛸ {
    public static final ᲁᛵᛵᲇ ᲁᲈᲁᛶ = new ᲁᛵᛵᲇ(ᛶᛳᛲᲇ.ᛴᛱᛲᛵ);
    public final int ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;

    public ᲁᛵᛵᲇ(List list) {
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof ᛸᛸᛵᛴ)) {
            return false;
        }
        return this.ᛴᛱᛲᛵ.contains((ᛸᛸᛵᛴ) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.ᛴᛱᛲᛵ.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲁᛵᛵᲇ) {
            return this.ᛴᛱᛲᛵ.equals(((ᲁᛵᛵᲇ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.ᛴᛱᛲᛵ.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.ᛴᛱᛲᛵ + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }
}
