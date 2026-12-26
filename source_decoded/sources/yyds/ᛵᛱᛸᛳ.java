package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛸᛳ implements ᛲᛳᛷᛳ, Set, ᛸᛱᛳᛸ {
    public final ᛷᛲᛱᲇ ᛲᛲᛸᲈ;
    public final ᛷᛲᛱᲇ ᛴᛱᛲᛵ;

    public ᛵᛱᛸᛳ(ᛷᛲᛱᲇ r1) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        ᛷᛲᛱᲇ r2 = this.ᛲᛲᛸᲈ;
        int i = r2.ᛸᛲᛵᲁ;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r2.ᛸᛳᛱᛷ(it.next());
        }
        return i != r2.ᛸᛲᛵᲁ;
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
        if (obj == null || ᛵᛱᛸᛳ.class != obj.getClass()) {
            return false;
        }
        return this.ᛴᛱᛲᛵ.equals(((ᛵᛱᛸᛳ) obj).ᛴᛱᛲᛵ);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ᛳᛲᛶᛴ(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.ᛲᛲᛸᲈ.ᛷᲈᛸᲀ(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iNumberOfTrailingZeros;
        ᛷᛲᛱᲇ r1 = this.ᛲᛲᛸᲈ;
        int i = r1.ᛸᛲᛵᲁ;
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
            int i6 = r1.ᲇᛲᛲᛳ;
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
                r1.ᲁᲈᛳᛸ(iNumberOfTrailingZeros);
            }
        }
        return i != r1.ᛸᛲᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0011->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053 A[EDGE_INSN: B:24:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:5:0x0011->B:17:0x0050], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        ᛷᛲᛱᲇ r0 = this.ᛲᛲᛸᲈ;
        Object[] objArr = r0.ᲈᛵᲇᛶ;
        int i = r0.ᛸᛲᛵᲁ;
        long[] jArr = r0.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!ᲈᛴᛱᛵ.ᲀᛱᛶ(collection, objArr[i5])) {
                                r0.ᲁᲈᛳᛸ(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != r0.ᛸᛲᛵᲁ;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ;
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
