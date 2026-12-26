package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᲀᛵ implements ᛲᛳᛷᛳ, Set, ᛸᛱᛳᛸ {
    public final ᲁᲁᛷᛱ ᛲᛲᛸᲈ;
    public final ᲁᲁᛷᛱ ᛴᛱᛲᛵ;

    public ᛶᛴᲀᛵ(ᲁᲁᛷᛱ r1) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        ᲁᲁᛷᛱ r2 = this.ᛲᛲᛸᲈ;
        int i = r2.ᛲᛲᛸᲈ;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r2.ᛲᛲᛸᲈ(it.next());
        }
        return i != r2.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛶᛴᲀᛵ.class != obj.getClass()) {
            return false;
        }
        return this.ᛴᛱᛲᛵ.equals(((ᛶᛴᲀᛵ) obj).ᛴᛱᛲᛵ);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛳᛲᛶᛴ(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iNumberOfTrailingZeros;
        ᲁᲁᛷᛱ r1 = this.ᛲᛲᛸᲈ;
        int i = r1.ᛲᛲᛸᲈ;
        Iterator it = collection.iterator();
        while (true) {
            int i2 = 1;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i4 = iHashCode ^ (iHashCode << 16);
            int i5 = i4 & 127;
            int i6 = r1.ᛴᛱᛲᛵ;
            int i7 = (i4 >>> 7) & i6;
            while (true) {
                long[] jArr = r1.ᛶᛴᛵᲁ;
                int i8 = i7 >> 3;
                int i9 = (i7 & 7) << 3;
                long j = (jArr[i8] >>> i9) | ((jArr[i8 + i2] << (64 - i9)) & ((-i9) >> 63));
                long j2 = (((long) i5) * 72340172838076673L) ^ j;
                long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L);
                while (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i6;
                    int i10 = i2;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j3 &= j3 - 1;
                    i2 = i10;
                }
                int i11 = i2;
                if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i3 += 8;
                i7 = (i7 + i3) & i6;
                i2 = i11;
            }
            if (iNumberOfTrailingZeros >= 0) {
                r1.ᛸᛳᛱᛷ(iNumberOfTrailingZeros);
            }
        }
        return i != r1.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }
}
