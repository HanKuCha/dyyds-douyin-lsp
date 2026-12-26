package yyds;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᛱᛷ implements Map, Serializable, ᲇᛵᛲᛵ {
    public static final ᛴᲈᛱᛷ ᲁᛵᲀᛵ;
    public Object[] ᛲᛲᛸᲈ;
    public ᛸᛵᛳᛴ ᛲᛴᲁᛷ;
    public Object[] ᛴᛱᛲᛵ;
    public ᛸᛵᛳᛴ ᛵᛷᛶ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int[] ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public int[] ᲁᲈᲁᛶ;
    public ᲁᛵᛷᲀ ᲇᲈᛱᛵ;

    static {
        ᛴᲈᛱᛷ r0 = new ᛴᲈᛱᛷ(0);
        r0.ᛸᛳᛶᲁ = true;
        ᲁᛵᲀᛵ = r0;
    }

    public ᛴᲈᛱᛷ(int i) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.ᛴᛱᛲᛵ = objArr;
        this.ᛲᛲᛸᲈ = null;
        this.ᲁᲈᲁᛶ = iArr;
        this.ᛸᛳᛱᛷ = new int[iHighestOneBit];
        this.ᲀᛵᛵᲁ = 2;
        this.ᛷᲈᛸᲀ = 0;
        this.ᲁᲈᛳᛸ = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    @Override // java.util.Map
    public final void clear() {
        ᲇᛲᛲᛳ();
        int i = this.ᛷᲈᛸᲀ - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.ᲁᲈᲁᛶ;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.ᛸᛳᛱᛷ[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(this.ᛴᛱᛲᛵ, 0, this.ᛷᲈᛸᲀ);
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (objArr != null) {
            ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(objArr, 0, this.ᛷᲈᛸᲀ);
        }
        this.ᲁᛱᲇᛳ = 0;
        this.ᛷᲈᛸᲀ = 0;
        this.ᛶᛲᲁᲀ++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return ᛴᛱᛲᛵ(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i;
        int i2 = this.ᛷᲈᛸᲀ;
        while (true) {
            i = -1;
            i2--;
            if (i2 >= 0) {
                if (this.ᲁᲈᲁᛶ[i2] >= 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ[i2], obj)) {
                    i = i2;
                    break;
                }
            } else {
                break;
            }
        }
        return i >= 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ᛸᛵᛳᛴ r0 = this.ᛵᛷᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛸᛵᛳᛴ r1 = new ᛸᛵᛳᛴ(this, (byte) 0);
        this.ᛵᛷᛶ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.ᲁᛱᲇᛳ == map.size()) {
                for (Object obj2 : map.entrySet()) {
                    if (obj2 != null) {
                        try {
                            Map.Entry entry = (Map.Entry) obj2;
                            int i = ᛴᛱᛲᛵ(entry.getKey());
                            if (!(i < 0 ? false : ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ[i], entry.getValue()))) {
                            }
                        } catch (ClassCastException unused) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int i = ᛴᛱᛲᛵ(obj);
        if (i < 0) {
            return null;
        }
        return this.ᛲᛲᛸᲈ[i];
    }

    @Override // java.util.Map
    public final int hashCode() {
        ᲁᛶᛸᛷ r0 = new ᲁᛶᛸᛷ(this, (byte) 0);
        int i = 0;
        while (r0.hasNext()) {
            int i2 = r0.ᛴᛱᛲᛵ;
            ᛴᲈᛱᛷ r3 = (ᛴᲈᛱᛷ) r0.ᛸᛳᛱᛷ;
            if (i2 >= r3.ᛷᲈᛸᲀ) {
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return 0;
            }
            r0.ᛴᛱᛲᛵ = i2 + 1;
            r0.ᛲᛲᛸᲈ = i2;
            Object obj = r3.ᛴᛱᛲᛵ[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object obj2 = r3.ᛲᛲᛸᲈ[r0.ᛲᛲᛸᲈ];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            r0.ᲇᛲᛲᛳ();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.ᲁᛱᲇᛳ == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ᛸᛵᛳᛴ r0 = this.ᛲᛴᲁᛷ;
        if (r0 != null) {
            return r0;
        }
        ᛸᛵᛳᛴ r1 = new ᛸᛵᛳᛴ(this, (byte) 1);
        this.ᛲᛴᲁᛷ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        ᲇᛲᛲᛳ();
        int i = ᛶᛴᛵᲁ(obj);
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (objArr == null) {
            int length = this.ᛴᛱᛲᛵ.length;
            if (length < 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.ᛲᛲᛸᲈ = objArr;
        }
        if (i >= 0) {
            objArr[i] = obj2;
            return null;
        }
        int i2 = (-i) - 1;
        Object obj3 = objArr[i2];
        objArr[i2] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        ᲇᛲᛲᛳ();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        ᲇᛸᛵᛶ(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int i = ᛶᛴᛵᲁ(entry.getKey());
            Object[] objArr = this.ᛲᛲᛸᲈ;
            if (objArr == null) {
                int length = this.ᛴᛱᛲᛵ.length;
                if (length < 0) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.ᛲᛲᛸᲈ = objArr;
                }
            }
            if (i >= 0) {
                objArr[i] = entry.getValue();
            } else {
                int i2 = (-i) - 1;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(entry.getValue(), objArr[i2])) {
                    objArr[i2] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        ᲇᛲᛲᛳ();
        int i = ᛴᛱᛲᛵ(obj);
        if (i < 0) {
            return null;
        }
        Object obj2 = this.ᛲᛲᛸᲈ[i];
        ᛸᛳᛱᛷ(i);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.ᲁᛱᲇᛳ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.ᲁᛱᲇᛳ * 3) + 2);
        sb.append("{");
        int i = 0;
        ᲁᛶᛸᛷ r1 = new ᲁᛶᛸᛷ(this, (byte) 0);
        while (r1.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = r1.ᛴᛱᛲᛵ;
            ᛴᲈᛱᛷ r3 = (ᛴᲈᛱᛷ) r1.ᛸᛳᛱᛷ;
            if (i2 >= r3.ᛷᲈᛸᲀ) {
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
            }
            r1.ᛴᛱᛲᛵ = i2 + 1;
            r1.ᛲᛲᛸᲈ = i2;
            Object obj = r3.ᛴᛱᛲᛵ[i2];
            if (obj == r3) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object obj2 = r3.ᛲᛲᛸᲈ[r1.ᛲᛲᛸᲈ];
            if (obj2 == r3) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            r1.ᲇᛲᛲᛳ();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        ᲁᛵᛷᲀ r0 = this.ᲇᲈᛱᛵ;
        if (r0 != null) {
            return r0;
        }
        ᲁᛵᛷᲀ r1 = new ᲁᛵᛷᲀ(this, (byte) 0);
        this.ᲇᲈᛱᛵ = r1;
        return r1;
    }

    public final int ᛲᛲᛸᲈ(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.ᲁᲈᛳᛸ;
    }

    public final int ᛴᛱᛲᛵ(Object obj) {
        int length = ᛲᛲᛸᲈ(obj);
        int i = this.ᲀᛵᛵᲁ;
        while (true) {
            int i2 = this.ᛸᛳᛱᛷ[length];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            length = length == 0 ? this.ᛸᛳᛱᛷ.length - 1 : length - 1;
        }
    }

    public final int ᛶᛴᛵᲁ(Object obj) {
        ᲇᛲᛲᛳ();
        while (true) {
            int length = ᛲᛲᛸᲈ(obj);
            int i = this.ᲀᛵᛵᲁ << 1;
            int length2 = this.ᛸᛳᛱᛷ.length / 2;
            if (i > length2) {
                i = length2;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.ᛸᛳᛱᛷ;
                int i3 = iArr[length];
                if (i3 == 0) {
                    int i4 = this.ᛷᲈᛸᲀ;
                    Object[] objArr = this.ᛴᛱᛲᛵ;
                    if (i4 >= objArr.length) {
                        ᲇᛸᛵᛶ(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.ᛷᲈᛸᲀ = i5;
                    objArr[i4] = obj;
                    this.ᲁᲈᲁᛶ[i4] = length;
                    iArr[length] = i5;
                    this.ᲁᛱᲇᛳ++;
                    this.ᛶᛲᲁᲀ++;
                    if (i2 > this.ᲀᛵᛵᲁ) {
                        this.ᲀᛵᛵᲁ = i2;
                    }
                    return i4;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    ᲁᲈᲁᛶ(this.ᛸᛳᛱᛷ.length << 1);
                    break;
                }
                length = length == 0 ? this.ᛸᛳᛱᛷ.length - 1 : length - 1;
            }
        }
    }

    public final void ᛸᛲᛵᲁ(boolean z) {
        int i;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.ᛷᲈᛸᲀ;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.ᲁᲈᲁᛶ;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.ᛴᛱᛲᛵ;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.ᛸᛳᛱᛷ[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(this.ᛴᛱᛲᛵ, i3, i);
        if (objArr != null) {
            ᛵᛳᲁᲈ.ᲇᲈᛷᲈ(objArr, i3, this.ᛷᲈᛸᲀ);
        }
        this.ᛷᲈᛸᲀ = i3;
    }

    public final void ᛸᛳᛱᛷ(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        this.ᛴᛱᛲᛵ[i] = null;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (objArr != null) {
            objArr[i] = null;
        }
        int length = this.ᲁᲈᲁᛶ[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.ᛸᛳᛱᛷ.length - 1 : length - 1;
                int[] iArr2 = this.ᛸᛳᛱᛷ;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.ᲀᛵᛵᲁ) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ[i3]) - length;
                    iArr = this.ᛸᛳᛱᛷ;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.ᲁᲈᲁᛶ[i3] = i5;
        }
        this.ᲁᲈᲁᛶ[i] = -1;
        this.ᲁᛱᲇᛳ--;
        this.ᛶᛲᲁᲀ++;
    }

    public final void ᲁᲈᲁᛶ(int i) {
        int[] iArr;
        this.ᛶᛲᲁᲀ++;
        int i2 = 0;
        if (this.ᛷᲈᛸᲀ > this.ᲁᛱᲇᛳ) {
            ᛸᛲᛵᲁ(false);
        }
        this.ᛸᛳᛱᛷ = new int[i];
        this.ᲁᲈᛳᛸ = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.ᛷᲈᛸᲀ) {
            int i3 = i2 + 1;
            int length = ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ[i2]);
            int i4 = this.ᲀᛵᛵᲁ;
            while (true) {
                iArr = this.ᛸᛳᛱᛷ;
                if (iArr[length] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                length = length == 0 ? iArr.length - 1 : length - 1;
            }
            iArr[length] = i3;
            this.ᲁᲈᲁᛶ[i2] = length;
            i2 = i3;
        }
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᛸᛳᛶᲁ) {
            throw new UnsupportedOperationException();
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int length = objArr.length;
        int i2 = this.ᛷᲈᛸᲀ;
        int i3 = length - i2;
        int i4 = i2 - this.ᲁᛱᲇᛳ;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            ᛸᛲᛵᲁ(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.ᛴᛱᛲᛵ = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            this.ᛲᛲᛸᲈ = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.ᲁᲈᲁᛶ = Arrays.copyOf(this.ᲁᲈᲁᛶ, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.ᛸᛳᛱᛷ.length) {
                ᲁᲈᲁᛶ(iHighestOneBit);
            }
        }
    }

    public final ᛴᲈᛱᛷ ᲈᛵᲇᛶ() {
        ᲇᛲᛲᛳ();
        this.ᛸᛳᛶᲁ = true;
        return this.ᲁᛱᲇᛳ > 0 ? this : ᲁᛵᲀᛵ;
    }

    public ᛴᲈᛱᛷ() {
        this(8);
    }
}
