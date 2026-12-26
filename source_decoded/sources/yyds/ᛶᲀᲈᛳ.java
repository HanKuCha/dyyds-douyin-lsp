package yyds;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᲀᲈᛳ {
    public int ᲁᲈᲁᛶ;
    public int[] ᛴᛱᛲᛵ = ᛵᛳᲁᲈ.ᲇᛲᛲᛳ;
    public Object[] ᛲᛲᛸᲈ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;

    public ᛶᲀᲈᛳ(int i) {
    }

    public void clear() {
        int i = this.ᲁᲈᲁᛶ;
        if (i > 0) {
            this.ᛴᛱᛲᛵ = ᛵᛳᲁᲈ.ᲇᛲᛲᛳ;
            this.ᛲᛲᛸᲈ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
            i = 0;
            this.ᲁᲈᲁᛶ = 0;
        }
        if (i > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return ᛸᛲᛵᲁ(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return ᛶᛴᛵᲁ(obj) >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof ᛶᲀᲈᛳ) {
                int i = this.ᲁᲈᲁᛶ;
                if (i != ((ᛶᲀᲈᛳ) obj).ᲁᲈᲁᛶ) {
                    return false;
                }
                ᛶᲀᲈᛳ r8 = (ᛶᲀᲈᛳ) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object obj2 = ᛴᛱᛲᛵ(i2);
                    Object obj3 = ᲀᛵᛵᲁ(i2);
                    Object obj4 = r8.get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !r8.containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(obj4)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.ᲁᲈᲁᛶ != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.ᲁᲈᲁᛶ;
            for (int i4 = 0; i4 < i3; i4++) {
                Object obj5 = ᛴᛱᛲᛵ(i4);
                Object obj6 = ᲀᛵᛵᲁ(i4);
                Object obj7 = ((Map) obj).get(obj5);
                if (obj6 == null) {
                    if (obj7 != null || !((Map) obj).containsKey(obj5)) {
                        return false;
                    }
                } else if (!obj6.equals(obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object get(Object obj) {
        int i = ᛸᛲᛵᲁ(obj);
        if (i >= 0) {
            return this.ᛲᛲᛸᲈ[(i << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int i = ᛸᛲᛵᲁ(obj);
        return i >= 0 ? this.ᛲᛲᛸᲈ[(i << 1) + 1] : obj2;
    }

    public int hashCode() {
        int[] iArr = this.ᛴᛱᛲᛵ;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        int i = this.ᲁᲈᲁᛶ;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += iArr[i3] ^ (obj != null ? obj.hashCode() : 0);
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.ᲁᲈᲁᛶ <= 0;
    }

    public Object put(Object obj, Object obj2) {
        int i;
        int iHashCode;
        int i2 = this.ᲁᲈᲁᛶ;
        if (obj != null) {
            iHashCode = obj.hashCode();
            i = ᲇᛲᛲᛳ(iHashCode, obj);
        } else {
            i = ᲇᛸᛵᛶ();
            iHashCode = 0;
        }
        if (i >= 0) {
            int i3 = (i << 1) + 1;
            Object[] objArr = this.ᛲᛲᛸᲈ;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~i;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            this.ᛴᛱᛲᛵ = Arrays.copyOf(iArr, i5);
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i5 << 1);
            if (i2 != this.ᲁᲈᲁᛶ) {
                throw new ConcurrentModificationException();
            }
        }
        if (i4 < i2) {
            int[] iArr2 = this.ᛴᛱᛲᛵ;
            int i6 = i4 + 1;
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i6, i4, i2, iArr2, iArr2);
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i6 << 1, i4 << 1, this.ᲁᲈᲁᛶ << 1, objArr2, objArr2);
        }
        int i7 = this.ᲁᲈᲁᛶ;
        if (i2 == i7) {
            int[] iArr3 = this.ᛴᛱᛲᛵ;
            if (i4 < iArr3.length) {
                iArr3[i4] = iHashCode;
                Object[] objArr3 = this.ᛲᛲᛸᲈ;
                int i8 = i4 << 1;
                objArr3[i8] = obj;
                objArr3[i8 + 1] = obj2;
                this.ᲁᲈᲁᛶ = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int i = ᛸᛲᛵᲁ(obj);
        if (i < 0 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, ᲀᛵᛵᲁ(i))) {
            return false;
        }
        ᲁᲈᲁᛶ(i);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int i = ᛸᛲᛵᲁ(obj);
        if (i < 0 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, ᲀᛵᛵᲁ(i))) {
            return false;
        }
        ᛸᛳᛱᛷ(i, obj3);
        return true;
    }

    public final int size() {
        return this.ᲁᲈᲁᛶ;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ᲁᲈᲁᛶ * 28);
        sb.append('{');
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = ᛴᛱᛲᛵ(i2);
            if (obj != sb) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = ᲀᛵᛵᲁ(i2);
            if (obj2 != sb) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public void ᛲᛲᛸᲈ(ᛷᛲᛴᛲ r5) {
        int i = r5.ᲁᲈᲁᛶ;
        ᲈᛵᲇᛶ(this.ᲁᲈᲁᛶ + i);
        if (this.ᲁᲈᲁᛶ != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(r5.ᛴᛱᛲᛵ(i2), r5.ᲀᛵᛵᲁ(i2));
            }
        } else if (i > 0) {
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(0, 0, i, r5.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ);
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 0, i << 1, r5.ᛲᛲᛸᲈ, this.ᛲᛲᛸᲈ);
            this.ᲁᲈᲁᛶ = i;
        }
    }

    public final Object ᛴᛱᛲᛵ(int i) {
        if (i >= 0 && i < this.ᲁᲈᲁᛶ) {
            return this.ᛲᛲᛸᲈ[i << 1];
        }
        ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final int ᛶᛴᛵᲁ(Object obj) {
        int i = this.ᲁᲈᲁᛶ << 1;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int ᛸᛲᛵᲁ(Object obj) {
        return obj == null ? ᲇᛸᛵᛶ() : ᲇᛲᛲᛳ(obj.hashCode(), obj);
    }

    public Object ᛸᛳᛱᛷ(int i, Object obj) {
        if (i < 0 || i >= this.ᲁᲈᲁᛶ) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.ᛲᛲᛸᲈ;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object ᲀᛵᛵᲁ(int i) {
        if (i >= 0 && i < this.ᲁᲈᲁᛶ) {
            return this.ᛲᛲᛸᲈ[(i << 1) + 1];
        }
        ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public Object ᲁᲈᲁᛶ(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ᲁᲈᲁᛶ)) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.ᛲᛲᛸᲈ;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.ᛲᛲᛸᲈ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.ᛲᛲᛸᲈ;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.ᛴᛱᛲᛵ = Arrays.copyOf(iArr, i7);
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i7 << 1);
            if (i2 != this.ᲁᲈᲁᛶ) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(0, 0, i, iArr, this.ᛴᛱᛲᛵ);
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 0, i3, objArr, this.ᛲᛲᛸᲈ);
            }
            if (i < i4) {
                int i8 = i + 1;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i, i8, i2, iArr, this.ᛴᛱᛲᛵ);
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i8 << 1, i2 << 1, objArr, this.ᛲᛲᛸᲈ);
            }
        }
        if (i2 != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException();
        }
        this.ᲁᲈᲁᛶ = i4;
        return obj;
    }

    public final int ᲇᛲᛲᛳ(int i, Object obj) {
        int i2 = this.ᲁᲈᲁᛶ;
        if (i2 == 0) {
            return -1;
        }
        int i3 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(i2, i, this.ᛴᛱᛲᛵ);
        if (i3 < 0 || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[i3 << 1])) {
            return i3;
        }
        int i4 = i3 + 1;
        while (i4 < i2 && this.ᛴᛱᛲᛵ[i4] == i) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = i3 - 1; i5 >= 0 && this.ᛴᛱᛲᛵ[i5] == i; i5--) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public final int ᲇᛸᛵᛶ() {
        int i = this.ᲁᲈᲁᛶ;
        if (i == 0) {
            return -1;
        }
        int i2 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(i, 0, this.ᛴᛱᛲᛵ);
        if (i2 < 0 || this.ᛲᛲᛸᲈ[i2 << 1] == null) {
            return i2;
        }
        int i3 = i2 + 1;
        while (i3 < i && this.ᛴᛱᛲᛵ[i3] == 0) {
            if (this.ᛲᛲᛸᲈ[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = i2 - 1; i4 >= 0 && this.ᛴᛱᛲᛵ[i4] == 0; i4--) {
            if (this.ᛲᛲᛸᲈ[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final void ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (iArr.length < i) {
            this.ᛴᛱᛲᛵ = Arrays.copyOf(iArr, i);
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i << 1);
        }
        if (this.ᲁᲈᲁᛶ != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object remove(Object obj) {
        int i = ᛸᛲᛵᲁ(obj);
        if (i >= 0) {
            return ᲁᲈᲁᛶ(i);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int i = ᛸᛲᛵᲁ(obj);
        if (i >= 0) {
            return ᛸᛳᛱᛷ(i, obj2);
        }
        return null;
    }
}
