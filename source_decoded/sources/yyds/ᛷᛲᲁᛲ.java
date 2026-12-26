package yyds;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲁᛲ extends ᛵᛵᛴ {
    public final Object[] ᛲᛲᛸᲈ;
    public final Object[] ᛴᛱᛲᛵ;
    public final int ᛸᛳᛱᛷ;
    public final int ᲁᲈᲁᛶ;

    public ᛷᛲᲁᛲ(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.ᛴᛱᛲᛵ = objArr;
        this.ᛲᛲᛸᲈ = objArr2;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = i2;
        if (!(ᛶᛴᛵᲁ() > 32)) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Trie-based persistent vector should have at least 33 elements, got " + ᛶᛴᛵᲁ());
        }
        int length = objArr2.length;
    }

    public static Object[] ᛵᛷᛶ(Object[] objArr, int i, int i2, Object obj) {
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[i3] = obj;
            return objArrCopyOf;
        }
        objArrCopyOf[i3] = ᛵᛷᛶ((Object[]) objArrCopyOf[i3], i - 5, i2, obj);
        return objArrCopyOf;
    }

    public static Object[] ᛷᲈᛸᲀ(Object[] objArr, int i, int i2, ᛶᲀᛸᛱ r7) {
        Object[] objArr2;
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        if (i == 5) {
            r7.ᛲᛲᛸᲈ = objArr[i3];
            objArr2 = null;
        } else {
            objArr2 = ᛷᲈᛸᲀ((Object[]) objArr[i3], i - 5, i2, r7);
        }
        if (objArr2 == null && i3 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[i3] = objArr2;
        return objArrCopyOf;
    }

    public static Object[] ᛸᛳᛱᛷ(Object[] objArr, int i, int i2, Object obj, ᛶᲀᛸᛱ r8) {
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3 + 1, i3, 31, objArr, objArrCopyOf);
            r8.ᛲᛲᛸᲈ = objArr[31];
            objArrCopyOf[i3] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i - 5;
        objArrCopyOf2[i3] = ᛸᛳᛱᛷ((Object[]) objArr[i3], i4, i2, obj, r8);
        while (true) {
            i3++;
            if (i3 >= 32 || objArrCopyOf2[i3] == null) {
                break;
            }
            objArrCopyOf2[i3] = ᛸᛳᛱᛷ((Object[]) objArr[i3], i4, 0, r8.ᛲᛲᛸᲈ, r8);
        }
        return objArrCopyOf2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        if (ᲇᲈᛱᛵ() <= i) {
            objArr = this.ᛲᛲᛸᲈ;
        } else {
            Object[] objArr2 = this.ᛴᛱᛲᛵ;
            for (int i2 = this.ᛸᛳᛱᛷ; i2 > 0; i2 -= 5) {
                objArr2 = objArr2[ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i, i2)];
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final ListIterator listIterator(int i) {
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, this.ᲁᲈᲁᛶ);
        return new ᛳᛳᛸᲈ(i, this.ᲁᲈᲁᛶ, (this.ᛸᛳᛱᛷ / 5) + 1, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᛲᛲᛸᲈ(int i) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        int i2 = ᲇᲈᛱᛵ();
        int i3 = this.ᛸᛳᛱᛷ;
        Object[] objArr = this.ᛴᛱᛲᛵ;
        return i >= i2 ? ᛲᛴᲁᛷ(objArr, i2, i3, i - i2) : ᛲᛴᲁᛷ(ᲁᛱᲇᛳ(objArr, i3, i, new ᛶᲀᛸᛱ(this.ᛲᛲᛸᲈ[0], (byte) 28)), i2, i3, 0);
    }

    public final ᛵᛵᛴ ᛲᛴᲁᛷ(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.ᲁᲈᲁᛶ - i;
        Object obj = null;
        if (i4 != 1) {
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new ᛷᛲᲁᛲ(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new ᛴᛶᲀᛴ(objArr);
        }
        ᛶᲀᛸᛱ r6 = new ᛶᲀᛸᛱ(obj, (byte) 28);
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr, i2, i - 1, r6);
        Object[] objArr4 = (Object[]) r6.ᛲᛲᛸᲈ;
        return objArr3[1] == null ? new ᛷᛲᲁᛲ((Object[]) objArr3[0], objArr4, i, i2 - 5) : new ᛷᛲᲁᛲ(objArr3, objArr4, i, i2);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᛴᛱᛲᛵ(ᛱᲀᛲᲀ r5) {
        ᲁᛳᲈᛱ r0 = new ᲁᛳᲈᛱ(this, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ);
        r0.ᛶᛱᛳᛸ(r5);
        return r0.ᲇᛲᛲᛳ();
    }

    public final Object[] ᛶᛲᲁᲀ(int i, Object[] objArr, Object[] objArr2) {
        int i2 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(ᛶᛴᛵᲁ() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[i2] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[i2] = ᛶᛲᲁᲀ(i - 5, (Object[]) objArrCopyOf[i2], objArr2);
        return objArrCopyOf;
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final ᛷᛲᲁᛲ ᲀᛵᛵᲁ(Object[] objArr, int i, Object obj) {
        int i2 = ᲇᲈᛱᛵ();
        int i3 = this.ᲁᲈᲁᛶ;
        int i4 = i3 - i2;
        Object[] objArr2 = this.ᛲᛲᛸᲈ;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i4 < 32) {
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, i4, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new ᛷᛲᲁᛲ(objArr, objArrCopyOf, i3 + 1, this.ᛸᛳᛱᛷ);
        }
        Object obj2 = objArr2[31];
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, i4 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return ᲁᲈᛳᛸ(objArr, objArrCopyOf, objArr3);
    }

    public final Object[] ᲁᛱᲇᛳ(Object[] objArr, int i, int i2, ᛶᲀᛸᛱ r9) {
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i3 + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = r9.ᛲᛲᛸᲈ;
            r9.ᛲᛲᛸᲈ = objArr[i3];
            return objArrCopyOf;
        }
        int i4 = objArr[31] == null ? ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(ᲇᲈᛱᛵ() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i5 = i - 5;
        int i6 = i3 + 1;
        if (i6 <= i4) {
            while (true) {
                objArrCopyOf2[i4] = ᲁᛱᲇᛳ((Object[]) objArrCopyOf2[i4], i5, 0, r9);
                if (i4 == i6) {
                    break;
                }
                i4--;
            }
        }
        objArrCopyOf2[i3] = ᲁᛱᲇᛳ((Object[]) objArrCopyOf2[i3], i5, i2, r9);
        return objArrCopyOf2;
    }

    public final ᛷᛲᲁᛲ ᲁᲈᛳᛸ(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.ᲁᲈᲁᛶ;
        int i2 = i >> 5;
        int i3 = this.ᛸᛳᛱᛷ;
        if (i2 <= (1 << i3)) {
            return new ᛷᛲᲁᛲ(ᛶᛲᲁᲀ(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new ᛷᛲᲁᛲ(ᛶᛲᲁᲀ(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲁᲈᲁᛶ(int i, Object obj) {
        int i2 = this.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, i2);
        int i3 = ᲇᲈᛱᛵ();
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object[] objArr2 = this.ᛲᛲᛸᲈ;
        int i4 = this.ᛸᛳᛱᛷ;
        if (i3 > i) {
            return new ᛷᛲᲁᛲ(ᛵᛷᛶ(objArr, i4, i, obj), objArr2, i2, i4);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new ᛷᛲᲁᛲ(objArr, objArrCopyOf, i2, i4);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲇᛲᛲᛳ(Object obj) {
        int i = ᲇᲈᛱᛵ();
        int i2 = this.ᲁᲈᲁᛶ;
        int i3 = i2 - i;
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object[] objArr2 = this.ᛲᛲᛸᲈ;
        if (i3 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i3] = obj;
            return new ᛷᛲᲁᛲ(objArr, objArrCopyOf, i2 + 1, this.ᛸᛳᛱᛷ);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return ᲁᲈᛳᛸ(objArr, objArr2, objArr3);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᲁᛳᲈᛱ ᲇᛸᛵᛶ() {
        return new ᲁᛳᲈᛱ(this, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ);
    }

    public final int ᲇᲈᛱᛵ() {
        return (this.ᲁᲈᲁᛶ - 1) & (-32);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲈᛵᲇᛶ(int i, Object obj) {
        int i2 = this.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, i2);
        if (i == i2) {
            return ᲇᛲᛲᛳ(obj);
        }
        int i3 = ᲇᲈᛱᛵ();
        Object[] objArr = this.ᛴᛱᛲᛵ;
        if (i >= i3) {
            return ᲀᛵᛵᲁ(objArr, i - i3, obj);
        }
        ᛶᲀᛸᛱ r0 = new ᛶᲀᛸᛱ((Object) null, (byte) 28);
        return ᲀᛵᛵᲁ(ᛸᛳᛱᛷ(objArr, this.ᛸᛳᛱᛷ, i, obj, r0), 0, r0.ᛲᛲᛸᲈ);
    }
}
