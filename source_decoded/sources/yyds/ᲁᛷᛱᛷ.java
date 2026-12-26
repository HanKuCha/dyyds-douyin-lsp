package yyds;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛷᛱᛷ extends ᛳᛵᲀᛶ implements Serializable {
    public static final ᲁᛷᛱᛷ ᛲᛲᛸᲈ;
    public final ᛴᲈᛱᛷ ᛴᛱᛲᛵ;

    static {
        ᛴᲈᛱᛷ r1 = ᛴᲈᛱᛷ.ᲁᛵᲀᛵ;
        ᛲᛲᛸᲈ = new ᲁᛷᛱᛷ(ᛴᲈᛱᛷ.ᲁᛵᲀᛵ);
    }

    public ᲁᛷᛱᛷ() {
        this(new ᛴᲈᛱᛷ());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.ᛴᛱᛲᛵ.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.ᛴᛱᛲᛵ.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ᛴᲈᛱᛷ r2 = this.ᛴᛱᛲᛵ;
        r2.getClass();
        return new ᲁᛶᛸᛷ(r2, (byte) 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        ᛴᲈᛱᛷ r0 = this.ᛴᛱᛲᛵ;
        r0.ᲇᛲᛲᛳ();
        int i = r0.ᛴᛱᛲᛵ(obj);
        if (i < 0) {
            return false;
        }
        r0.ᛸᛳᛱᛷ(i);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ();
        return super.retainAll(collection);
    }

    @Override // yyds.ᛳᛵᲀᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᲁᛱᲇᛳ;
    }

    public ᲁᛷᛱᛷ(ᛴᲈᛱᛷ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }
}
