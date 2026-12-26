package yyds;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᲇᛳ implements Collection, Set, ᲁᲀᛶᛲ, ᛲᛳᛷᛳ {
    public int ᲁᲈᲁᛶ;
    public int[] ᛴᛱᛲᛵ = ᛵᛳᲁᲈ.ᲇᛲᛲᛳ;
    public Object[] ᛲᛲᛸᲈ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;

    public ᲇᛵᲇᛳ(int i) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int i2;
        int i3 = this.ᲁᲈᲁᛶ;
        if (obj == null) {
            i2 = ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            i2 = ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, obj, iHashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i4 = ~i2;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.ᛲᛲᛸᲈ;
            int[] iArr2 = new int[i5];
            this.ᛴᛱᛲᛵ = iArr2;
            this.ᛲᛲᛸᲈ = new Object[i5];
            if (i3 != this.ᲁᲈᲁᛶ) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                ᲁᲇᲁᲈ.ᛶᛵ(0, iArr.length, 6, iArr, iArr2);
                ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, objArr.length, 6, objArr, this.ᛲᛲᛸᲈ);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.ᛴᛱᛲᛵ;
            int i6 = i4 + 1;
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i6, i4, i3, iArr3, iArr3);
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i6, i4, i3, objArr2, objArr2);
        }
        int i7 = this.ᲁᲈᲁᛶ;
        if (i3 == i7) {
            int[] iArr4 = this.ᛴᛱᛲᛵ;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                this.ᛲᛲᛸᲈ[i4] = obj;
                this.ᲁᲈᲁᛶ = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.ᲁᲈᲁᛶ;
        int i = this.ᲁᲈᲁᛶ;
        int[] iArr = this.ᛴᛱᛲᛵ;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.ᛲᛲᛸᲈ;
            int[] iArr2 = new int[size];
            this.ᛴᛱᛲᛵ = iArr2;
            this.ᛲᛲᛸᲈ = new Object[size];
            if (i > 0) {
                ᲁᲇᲁᲈ.ᛶᛵ(0, i, 6, iArr, iArr2);
                ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, this.ᲁᲈᲁᛶ, 6, objArr, this.ᛲᛲᛸᲈ);
            }
        }
        if (this.ᲁᲈᲁᛶ != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.ᲁᲈᲁᛶ;
        if (i != 0) {
            this.ᛴᛱᛲᛵ = ᛵᛳᲁᲈ.ᲇᛲᛲᛳ;
            this.ᛲᛲᛸᲈ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
            i = 0;
            this.ᲁᲈᲁᛶ = 0;
        }
        if (i != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, null, 0) : ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.ᲁᲈᲁᛶ != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.ᛲᛲᛸᲈ[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.ᛴᛱᛲᛵ;
        int i = this.ᲁᲈᲁᛶ;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.ᲁᲈᲁᛶ <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ᛲᛵᲇᛵ(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = obj == null ? ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, null, 0) : ᲈᲀᛳᛷ.ᲇᲈᛱᛵ(this, obj, obj.hashCode());
        if (i < 0) {
            return false;
        }
        ᛶᛴᛵᲁ(i);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.ᲁᲈᲁᛶ - 1; -1 < i; i--) {
            if (!ᲈᛴᛱᛵ.ᲀᛱᛶ(collection, this.ᛲᛲᛸᲈ[i])) {
                ᛶᛴᛵᲁ(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        int i = this.ᲁᲈᲁᛶ;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 0, this.ᲁᲈᲁᛶ, this.ᛲᛲᛸᲈ, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ᲁᲈᲁᛶ * 14);
        sb.append('{');
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.ᛲᛲᛸᲈ[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final Object ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.ᛲᛲᛸᲈ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i4, i2, objArr2, objArr2);
            }
            this.ᛲᛲᛸᲈ[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.ᛴᛱᛲᛵ = iArr2;
            this.ᛲᛲᛸᲈ = new Object[i5];
            if (i > 0) {
                ᲁᲇᲁᲈ.ᛶᛵ(0, i, 6, iArr, iArr2);
                ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, this.ᛲᛲᛸᲈ);
            }
            if (i < i3) {
                int i6 = i + 1;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i, i6, i2, iArr, this.ᛴᛱᛲᛵ);
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i6, i2, objArr, this.ᛲᛲᛸᲈ);
            }
        }
        if (i2 != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException();
        }
        this.ᲁᲈᲁᛶ = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ᲁᲇᲁᲈ.ᛸᛲᲁᲀ(this.ᛲᛲᛸᲈ, 0, this.ᲁᲈᲁᛶ);
    }
}
