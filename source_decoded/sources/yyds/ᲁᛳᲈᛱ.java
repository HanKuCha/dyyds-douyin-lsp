package yyds;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᲈᛱ extends ᛶᛵᛵᛷ implements Collection, ᲁᲀᛶᛲ {
    public Object[] ᛲᛲᛸᲈ;
    public ᛵᛵᛴ ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public Object[] ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public ᲀᛷᲇᛵ ᲀᛵᛵᲁ = new ᲀᛷᲇᛵ(8);
    public Object[] ᲁᲈᛳᛸ;
    public Object[] ᲁᲈᲁᛶ;

    public ᲁᛳᲈᛱ(ᛵᛵᛴ r2, Object[] objArr, Object[] objArr2, int i) {
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = objArr;
        this.ᲁᲈᲁᛶ = objArr2;
        this.ᛸᛳᛱᛷ = i;
        this.ᛷᲈᛸᲀ = objArr;
        this.ᲁᲈᛳᛸ = objArr2;
        this.ᛶᛲᲁᲀ = r2.ᛶᛴᛵᲁ();
    }

    public static void ᛸᛲᛵᲁ(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, ᛶᛴᛵᲁ());
        if (i == ᛶᛴᛵᲁ()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int i2 = ᛲᲀᛳᛶ();
        if (i >= i2) {
            ᲁᲈᲁᛶ(this.ᛷᲈᛸᲀ, i - i2, obj);
        } else {
            ᛶᲀᛸᛱ r7 = new ᛶᲀᛸᛱ((Object) null, (byte) 28);
            ᲁᲈᲁᛶ(ᛲᛲᛸᲈ(this.ᛷᲈᛸᲀ, this.ᛸᛳᛱᛷ, i, obj, r7), 0, r7.ᛲᛲᛸᲈ);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArr;
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, this.ᛶᛲᲁᲀ);
        if (i == this.ᛶᛲᲁᲀ) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.ᛶᛲᲁᲀ - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr2 = this.ᲁᲈᛳᛸ;
            Object[] objArr3 = ᛷᲈᛸᲀ(objArr2);
            System.arraycopy(objArr2, i3, objArr3, size2 + 1, ᛱᛸᛷᛸ() - i3);
            ᛸᛲᛵᲁ(objArr3, i3, collection.iterator());
            this.ᲁᲈᛳᛸ = objArr3;
            this.ᛶᛲᲁᲀ = collection.size() + this.ᛶᛲᲁᲀ;
            return true;
        }
        Object[][] objArr4 = new Object[size][];
        int i4 = ᛱᛸᛷᛸ();
        int size3 = collection.size() + this.ᛶᛲᲁᲀ;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= ᛲᲀᛳᛶ()) {
            objArr = ᛶᛲᲁᲀ();
            collection2 = collection;
            ᲇᲀᛴᛸ(collection2, i, this.ᲁᲈᛳᛸ, i4, objArr4, size, objArr);
            objArr4 = objArr4;
        } else {
            collection2 = collection;
            Object[] objArr5 = this.ᲁᲈᛳᛸ;
            if (size3 > i4) {
                int i5 = size3 - i4;
                Object[] objArr6 = ᲁᲈᛳᛸ(i5, objArr5);
                ᛴᛱᛲᛵ(collection2, i, i5, objArr4, size, objArr6);
                objArr4 = objArr4;
                objArr = objArr6;
            } else {
                objArr = ᛶᛲᲁᲀ();
                int i6 = i4 - size3;
                System.arraycopy(objArr5, i6, objArr, 0, i4 - i6);
                int i7 = 32 - i6;
                Object[] objArr7 = ᲁᲈᛳᛸ(i7, this.ᲁᲈᛳᛸ);
                int i8 = size - 1;
                objArr4[i8] = objArr7;
                ᛴᛱᛲᛵ(collection2, i, i7, objArr4, i8, objArr7);
                collection2 = collection2;
            }
        }
        this.ᛷᲈᛸᲀ = ᲁᛵᲀᛵ(this.ᛷᲈᛸᲀ, i2, objArr4);
        this.ᲁᲈᛳᛸ = objArr;
        this.ᛶᛲᲁᲀ = collection2.size() + this.ᛶᛲᲁᲀ;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        if (ᛲᲀᛳᛶ() <= i) {
            objArr = this.ᲁᲈᛳᛸ;
        } else {
            Object[] objArr2 = this.ᛷᲈᛸᲀ;
            for (int i2 = this.ᛸᛳᛱᛷ; i2 > 0; i2 -= 5) {
                objArr2 = objArr2[ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i, i2)];
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, this.ᛶᛲᲁᲀ);
        return new ᛶᛸᛲᛳ(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return ᛶᛱᛳᛸ(new ᛱᲀᛲᲀ(collection, (byte) 1));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        if (ᛲᲀᛳᛶ() > i) {
            ᛶᲀᛸᛱ r7 = new ᛶᲀᛸᛱ((Object) null, (byte) 28);
            this.ᛷᲈᛸᲀ = ᲁᛵᛵᛶ(this.ᛷᲈᛸᲀ, this.ᛸᛳᛱᛷ, i, obj, r7);
            return r7.ᛲᛲᛸᲈ;
        }
        Object[] objArr = ᛷᲈᛸᲀ(this.ᲁᲈᛳᛸ);
        if (objArr != this.ᲁᲈᛳᛸ) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        this.ᲁᲈᛳᛸ = objArr;
        return obj2;
    }

    public final int ᛱᛸᛷᛸ() {
        int i = this.ᛶᛲᲁᲀ;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    public final Object[] ᛲᛲᛸᲈ(Object[] objArr, int i, int i2, Object obj, ᛶᲀᛸᛱ r12) {
        Object obj2;
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        if (i == 0) {
            r12.ᛲᛲᛸᲈ = objArr[31];
            Object[] objArr2 = ᛷᲈᛸᲀ(objArr);
            System.arraycopy(objArr, i3, objArr2, i3 + 1, 31 - i3);
            objArr2[i3] = obj;
            return objArr2;
        }
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr);
        int i4 = i - 5;
        objArr3[i3] = ᛲᛲᛸᲈ((Object[]) objArr3[i3], i4, i2, obj, r12);
        while (true) {
            i3++;
            if (i3 >= 32 || (obj2 = objArr3[i3]) == null) {
                break;
            }
            objArr3[i3] = ᛲᛲᛸᲈ((Object[]) obj2, i4, 0, r12.ᛲᛲᛸᲈ, r12);
        }
        return objArr3;
    }

    public final Object[] ᛲᛴᲁᛷ(Object[] objArr, int i, int i2) {
        if (!(i2 >= 0)) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i, i2);
        Object obj = ᛲᛴᲁᛷ((Object[]) objArr[i3], i, i2 - 5);
        if (i3 < 31) {
            int i4 = i3 + 1;
            if (objArr[i4] != null) {
                if (ᛸᛳᛱᛷ(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArr2 = ᛶᛲᲁᲀ();
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                objArr = objArr2;
            }
        }
        if (obj == objArr[i3]) {
            return objArr;
        }
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr);
        objArr3[i3] = obj;
        return objArr3;
    }

    public final int ᛲᲀᛳᛶ() {
        int i = this.ᛶᛲᲁᲀ;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object ᛳᲈᲁᛲ(Object[] objArr, int i, int i2, int i3) {
        int i4 = ᛶᛴᛵᲁ() - i;
        Object[] objArr2 = this.ᲁᲈᛳᛸ;
        if (i4 == 1) {
            Object obj = objArr2[0];
            ᛵᛷᛶ(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr2);
        int i5 = i3 + 1;
        System.arraycopy(objArr2, i5, objArr3, i3, i4 - i5);
        objArr3[i4 - 1] = null;
        this.ᛷᲈᛸᲀ = objArr;
        this.ᲁᲈᛳᛸ = objArr3;
        this.ᛶᛲᲁᲀ = (i + i4) - 1;
        this.ᛸᛳᛱᛷ = i2;
        return obj2;
    }

    public final void ᛴᛱᛲᛵ(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.ᛷᲈᛸᲀ == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("root is null");
            return;
        }
        int i4 = i >> 5;
        ᛲᛲᛱᲀ r1 = ᲀᛵᛵᲁ(ᛲᲀᛳᛶ() >> 5);
        int i5 = i3;
        Object[] objArr3 = objArr2;
        while (r1.ᛴᛱᛲᛵ - 1 != i4) {
            Object[] objArr4 = (Object[]) r1.previous();
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 32 - i2, 32, objArr4, objArr3);
            objArr3 = ᲁᲈᛳᛸ(i2, objArr4);
            i5--;
            objArr[i5] = objArr3;
        }
        Object[] objArr5 = (Object[]) r1.previous();
        int i6 = i3 - (((ᛲᲀᛳᛶ() >> 5) - 1) - i4);
        if (i6 < i3) {
            objArr2 = objArr[i6];
        }
        ᲇᲀᛴᛸ(collection, i, objArr5, 32, objArr, i6, objArr2);
    }

    public final void ᛵᛷᛶ(Object[] objArr, int i, int i2) {
        Object obj = null;
        if (i2 == 0) {
            this.ᛷᲈᛸᲀ = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.ᲁᲈᛳᛸ = objArr;
            this.ᛶᛲᲁᲀ = i;
            this.ᛸᛳᛱᛷ = i2;
            return;
        }
        ᛶᲀᛸᛱ r2 = new ᛶᲀᛸᛱ(obj, (byte) 28);
        Object[] objArr2 = ᲇᲈᛱᛵ(objArr, i2, i, r2);
        this.ᲁᲈᛳᛸ = (Object[]) r2.ᛲᛲᛸᲈ;
        this.ᛶᛲᲁᲀ = i;
        if (objArr2[1] == null) {
            this.ᛷᲈᛸᲀ = (Object[]) objArr2[0];
            this.ᛸᛳᛱᛷ = i2 - 5;
        } else {
            this.ᛷᲈᛸᲀ = objArr2;
            this.ᛸᛳᛱᛷ = i2;
        }
    }

    public final Object[] ᛵᲇᛴᲇ(int i, Object[] objArr, Object[] objArr2) {
        int i2 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(ᛶᛴᛵᲁ() - 1, i);
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr);
        if (i == 5) {
            objArr3[i2] = objArr2;
            return objArr3;
        }
        objArr3[i2] = ᛵᲇᛴᲇ(i - 5, (Object[]) objArr3[i2], objArr2);
        return objArr3;
    }

    public final boolean ᛶᛱᛳᛸ(ᲀᛸᲁᛱ r16) {
        int i;
        ᲀᛸᲁᛱ r1 = r16;
        int i2 = ᛱᛸᛷᛸ();
        Object[] objArr = null;
        ᛶᲀᛸᛱ r5 = new ᛶᲀᛸᛱ((Object) objArr, (byte) 28);
        boolean z = false;
        if (this.ᛷᲈᛸᲀ != null) {
            ᛲᛲᛱᲀ r12 = ᲀᛵᛵᲁ(0);
            int i3 = 32;
            while (true) {
                if (i3 != 32) {
                    int i4 = (r12.ᛴᛱᛲᛵ - 1) << 5;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = i3;
                    while (r12.hasNext()) {
                        i5 = ᛸᛴᲈᛳ(r1, (Object[]) r12.next(), 32, i5, r5, arrayList2, arrayList);
                        r1 = r16;
                    }
                    int i6 = ᛸᛴᲈᛳ(r16, this.ᲁᲈᛳᛸ, i2, i5, r5, arrayList2, arrayList);
                    Object[] objArr2 = (Object[]) r5.ᛲᛲᛸᲈ;
                    Arrays.fill(objArr2, i6, 32, (Object) null);
                    boolean zIsEmpty = arrayList.isEmpty();
                    Object[] objArr3 = this.ᛷᲈᛸᲀ;
                    if (!zIsEmpty) {
                        objArr3 = ᛸᛳᛶᲁ(objArr3, i4, this.ᛸᛳᛱᛷ, arrayList.iterator());
                    }
                    int size = i4 + (arrayList.size() << 5);
                    if ((size & 31) != 0) {
                        ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("invalid size");
                    }
                    if (size == 0) {
                        this.ᛸᛳᛱᛷ = 0;
                    } else {
                        int i7 = size - 1;
                        while (true) {
                            i = this.ᛸᛳᛱᛷ;
                            if ((i7 >> i) != 0) {
                                break;
                            }
                            this.ᛸᛳᛱᛷ = i - 5;
                            objArr3 = objArr3[0];
                        }
                        objArr = ᛲᛴᲁᛷ(objArr3, i7, i);
                    }
                    this.ᛷᲈᛸᲀ = objArr;
                    this.ᲁᲈᛳᛸ = objArr2;
                    this.ᛶᛲᲁᲀ = size + i6;
                } else {
                    if (!r12.hasNext()) {
                        int i8 = ᲈᛴᛱᲇ(r1, this.ᲁᲈᛳᛸ, i2, r5);
                        Object obj = r5.ᛲᛲᛸᲈ;
                        if (i8 == i2) {
                            i8 = i2;
                        } else {
                            Object[] objArr4 = (Object[]) obj;
                            Arrays.fill(objArr4, i8, i2, (Object) null);
                            this.ᲁᲈᛳᛸ = objArr4;
                            this.ᛶᛲᲁᲀ -= i2 - i8;
                        }
                        if (i8 == 0) {
                            ᛵᛷᛶ(this.ᛷᲈᛸᲀ, this.ᛶᛲᲁᲀ, this.ᛸᛳᛱᛷ);
                        }
                        if (i8 == i2) {
                            break;
                        }
                        break;
                    }
                    i3 = ᲈᛴᛱᲇ(r1, (Object[]) r12.next(), 32, r5);
                }
                z = true;
                break;
            }
        } else {
            int i9 = ᲈᛴᛱᲇ(r1, this.ᲁᲈᛳᛸ, i2, r5);
            Object obj2 = r5.ᛲᛲᛸᲈ;
            if (i9 == i2) {
                i9 = i2;
            } else {
                Object[] objArr5 = (Object[]) obj2;
                Arrays.fill(objArr5, i9, i2, (Object) null);
                this.ᲁᲈᛳᛸ = objArr5;
                this.ᛶᛲᲁᲀ -= i2 - i9;
            }
            if (i9 != i2) {
                z = true;
                break;
            }
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] ᛶᛲᲁᲀ() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ᲀᛵᛵᲁ;
        return objArr;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛶᛲᲁᲀ;
    }

    public final Object[] ᛷᲈᛸᲀ(Object[] objArr) {
        if (objArr == null) {
            return ᛶᛲᲁᲀ();
        }
        if (ᛸᛳᛱᛷ(objArr)) {
            return objArr;
        }
        Object[] objArr2 = ᛶᛲᲁᲀ();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, length, 6, objArr, objArr2);
        return objArr2;
    }

    public final boolean ᛸᛳᛱᛷ(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.ᲀᛵᛵᲁ;
    }

    public final Object[] ᛸᛳᛶᲁ(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArr2 = ᛷᲈᛸᲀ(objArr);
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i, i2);
        int i4 = i2 - 5;
        objArr2[i3] = ᛸᛳᛶᲁ((Object[]) objArr2[i3], i, i4, it);
        while (true) {
            i3++;
            if (i3 >= 32 || !it.hasNext()) {
                break;
            }
            objArr2[i3] = ᛸᛳᛶᲁ((Object[]) objArr2[i3], 0, i4, it);
        }
        return objArr2;
    }

    public final int ᛸᛴᲈᛳ(ᲀᛸᲁᛱ r7, Object[] objArr, int i, int i2, ᛶᲀᛸᛱ r11, ArrayList arrayList, ArrayList arrayList2) {
        if (ᛸᛳᛱᛷ(objArr)) {
            arrayList.add(objArr);
        }
        Object[] objArr2 = (Object[]) r11.ᛲᛲᛸᲈ;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (!((Boolean) r7.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : ᛶᛲᲁᲀ();
                    i2 = 0;
                }
                objArr3[i2] = obj;
                i2++;
            }
        }
        r11.ᛲᛲᛸᲈ = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final ᛲᛲᛱᲀ ᲀᛵᛵᲁ(int i) {
        Object[] objArr = this.ᛷᲈᛸᲀ;
        if (objArr == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Invalid root");
            return null;
        }
        int i2 = ᛲᲀᛳᛶ() >> 5;
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, i2);
        int i3 = this.ᛸᛳᛱᛷ;
        return i3 == 0 ? new ᛵᲈᛸᲈ(i, objArr) : new ᛸᛲᛴᛸ(objArr, i, i2, i3 / 5);
    }

    public final Object[] ᲁᛱᲇᛳ(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.ᲀᛵᛵᲁ;
        return objArr;
    }

    public final Object[] ᲁᛵᛵᛶ(Object[] objArr, int i, int i2, Object obj, ᛶᲀᛸᛱ r13) {
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        Object[] objArr2 = ᛷᲈᛸᲀ(objArr);
        if (i != 0) {
            objArr2[i3] = ᲁᛵᛵᛶ((Object[]) objArr2[i3], i - 5, i2, obj, r13);
            return objArr2;
        }
        if (objArr2 != objArr) {
            ((AbstractList) this).modCount++;
        }
        r13.ᛲᛲᛸᲈ = objArr2[i3];
        objArr2[i3] = obj;
        return objArr2;
    }

    public final Object[] ᲁᛵᲀᛵ(Object[] objArr, int i, Object[][] objArr2) {
        ᲈᛴᛸᲀ r0 = new ᲈᛴᛸᲀ(objArr2, (byte) 1);
        int i2 = i >> 5;
        int i3 = this.ᛸᛳᛱᛷ;
        Object[] objArr3 = i2 < (1 << i3) ? ᛸᛳᛶᲁ(objArr, i, i3, r0) : ᛷᲈᛸᲀ(objArr);
        while (r0.hasNext()) {
            this.ᛸᛳᛱᛷ += 5;
            objArr3 = ᲁᛱᲇᛳ(objArr3);
            int i4 = this.ᛸᛳᛱᛷ;
            ᛸᛳᛶᲁ(objArr3, 1 << i4, i4, r0);
        }
        return objArr3;
    }

    public final Object[] ᲁᲈᛳᛸ(int i, Object[] objArr) {
        if (ᛸᛳᛱᛷ(objArr)) {
            System.arraycopy(objArr, 0, objArr, i, 32 - i);
            return objArr;
        }
        Object[] objArr2 = ᛶᛲᲁᲀ();
        System.arraycopy(objArr, 0, objArr2, i, 32 - i);
        return objArr2;
    }

    public final void ᲁᲈᲁᛶ(Object[] objArr, int i, Object obj) {
        int i2 = ᛱᛸᛷᛸ();
        Object[] objArr2 = ᛷᲈᛸᲀ(this.ᲁᲈᛳᛸ);
        Object[] objArr3 = this.ᲁᲈᛳᛸ;
        if (i2 >= 32) {
            Object obj2 = objArr3[31];
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, 31, objArr3, objArr2);
            objArr2[i] = obj;
            ᲈᛶᛱᛳ(objArr, objArr2, ᲁᛱᲇᛳ(obj2));
            return;
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, i2, objArr3, objArr2);
        objArr2[i] = obj;
        this.ᛷᲈᛸᲀ = objArr;
        this.ᲁᲈᛳᛸ = objArr2;
        this.ᛶᛲᲁᲀ++;
    }

    public final ᛵᛵᛴ ᲇᛲᛲᛳ() {
        ᛵᛵᛴ r0;
        Object[] objArr = this.ᛷᲈᛸᲀ;
        if (objArr == this.ᛲᛲᛸᲈ && this.ᲁᲈᛳᛸ == this.ᲁᲈᲁᛶ) {
            r0 = this.ᛴᛱᛲᛵ;
        } else {
            this.ᲀᛵᛵᲁ = new ᲀᛷᲇᛵ((byte) 8);
            this.ᛲᛲᛸᲈ = objArr;
            Object[] objArr2 = this.ᲁᲈᛳᛸ;
            this.ᲁᲈᲁᛶ = objArr2;
            if (objArr == null) {
                r0 = objArr2.length == 0 ? ᛴᛶᲀᛴ.ᛲᛲᛸᲈ : new ᛴᛶᲀᛴ(Arrays.copyOf(this.ᲁᲈᛳᛸ, ᛶᛴᛵᲁ()));
            } else {
                r0 = new ᛷᛲᲁᛲ(objArr, objArr2, ᛶᛴᛵᲁ(), this.ᛸᛳᛱᛷ);
            }
        }
        this.ᛴᛱᛲᛵ = r0;
        return r0;
    }

    public final int ᲇᛸᛵᛶ() {
        return ((AbstractList) this).modCount;
    }

    public final void ᲇᲀᛴᛸ(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArr4;
        if (i3 < 1) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("requires at least one nullBuffer");
        }
        Object[] objArr5 = ᛷᲈᛸᲀ(objArr);
        objArr2[0] = objArr5;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(size + 1, i4, i2, objArr5, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArr4 = objArr5;
            } else {
                objArr4 = ᛶᛲᲁᲀ();
                i3--;
                objArr2[i3] = objArr4;
            }
            int i7 = i2 - i6;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, i7, i2, objArr5, objArr3);
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(size + 1, i4, i7, objArr5, objArr4);
            objArr3 = objArr4;
        }
        Iterator it = collection.iterator();
        ᛸᛲᛵᲁ(objArr5, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArr6 = ᛶᛲᲁᲀ();
            ᛸᛲᛵᲁ(objArr6, 0, it);
            objArr2[i8] = objArr6;
        }
        ᛸᛲᛵᲁ(objArr3, 0, it);
    }

    public final Object[] ᲇᲈᛱᛵ(Object[] objArr, int i, int i2, ᛶᲀᛸᛱ r8) {
        Object[] objArr2;
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2 - 1, i);
        if (i == 5) {
            r8.ᛲᛲᛸᲈ = objArr[i3];
            objArr2 = null;
        } else {
            objArr2 = ᲇᲈᛱᛵ((Object[]) objArr[i3], i - 5, i2, r8);
        }
        if (objArr2 == null && i3 == 0) {
            return null;
        }
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr);
        objArr3[i3] = objArr2;
        return objArr3;
    }

    public final Object[] ᲇᲈᛷᲈ(Object[] objArr, int i, int i2, ᛶᲀᛸᛱ r9) {
        int i3 = ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i2, i);
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] objArr2 = ᛷᲈᛸᲀ(objArr);
            int i4 = i3 + 1;
            System.arraycopy(objArr, i4, objArr2, i3, 32 - i4);
            objArr2[31] = r9.ᛲᛲᛸᲈ;
            r9.ᛲᛲᛸᲈ = obj;
            return objArr2;
        }
        int i5 = objArr[31] == null ? ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(ᛲᲀᛳᛶ() - 1, i) : 31;
        Object[] objArr3 = ᛷᲈᛸᲀ(objArr);
        int i6 = i - 5;
        int i7 = i3 + 1;
        if (i7 <= i5) {
            while (true) {
                objArr3[i5] = ᲇᲈᛷᲈ((Object[]) objArr3[i5], i6, 0, r9);
                if (i5 == i7) {
                    break;
                }
                i5--;
            }
        }
        objArr3[i3] = ᲇᲈᛷᲈ((Object[]) objArr3[i3], i6, i2, r9);
        return objArr3;
    }

    public final int ᲈᛴᛱᲇ(ᲀᛸᲁᛱ r7, Object[] objArr, int i, ᛶᲀᛸᛱ r10) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) r7.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = ᛷᲈᛸᲀ(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArr2[i2] = obj;
                i2++;
            }
        }
        r10.ᛲᛲᛸᲈ = objArr2;
        return i2;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final Object ᲈᛵᲇᛶ(int i) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        ((AbstractList) this).modCount++;
        int i2 = ᛲᲀᛳᛶ();
        if (i >= i2) {
            return ᛳᲈᲁᛲ(this.ᛷᲈᛸᲀ, i2, this.ᛸᛳᛱᛷ, i - i2);
        }
        ᛶᲀᛸᛱ r1 = new ᛶᲀᛸᛱ(this.ᲁᲈᛳᛸ[0], (byte) 28);
        ᛳᲈᲁᛲ(ᲇᲈᛷᲈ(this.ᛷᲈᛸᲀ, this.ᛸᛳᛱᛷ, i, r1), i2, this.ᛸᛳᛱᛷ, 0);
        return r1.ᛲᛲᛸᲈ;
    }

    public final void ᲈᛶᛱᛳ(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.ᛶᛲᲁᲀ;
        int i2 = i >> 5;
        int i3 = this.ᛸᛳᛱᛷ;
        if (i2 > (1 << i3)) {
            this.ᛷᲈᛸᲀ = ᛵᲇᛴᲇ(this.ᛸᛳᛱᛷ + 5, ᲁᛱᲇᛳ(objArr), objArr2);
            this.ᲁᲈᛳᛸ = objArr3;
            this.ᛸᛳᛱᛷ += 5;
            this.ᛶᛲᲁᲀ++;
            return;
        }
        if (objArr == null) {
            this.ᛷᲈᛸᲀ = objArr2;
            this.ᲁᲈᛳᛸ = objArr3;
            this.ᛶᛲᲁᲀ = i + 1;
        } else {
            this.ᛷᲈᛸᲀ = ᛵᲇᛴᲇ(i3, objArr, objArr2);
            this.ᲁᲈᛳᛸ = objArr3;
            this.ᛶᛲᲁᲀ++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int i = ᛱᛸᛷᛸ();
        if (i < 32) {
            Object[] objArr = ᛷᲈᛸᲀ(this.ᲁᲈᛳᛸ);
            objArr[i] = obj;
            this.ᲁᲈᛳᛸ = objArr;
            this.ᛶᛲᲁᲀ = ᛶᛴᛵᲁ() + 1;
        } else {
            ᲈᛶᛱᛳ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, ᲁᛱᲇᛳ(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i = ᛱᛸᛷᛸ();
        Iterator it = collection.iterator();
        if (32 - i >= collection.size()) {
            Object[] objArr = ᛷᲈᛸᲀ(this.ᲁᲈᛳᛸ);
            ᛸᛲᛵᲁ(objArr, i, it);
            this.ᲁᲈᛳᛸ = objArr;
            this.ᛶᛲᲁᲀ = collection.size() + this.ᛶᛲᲁᲀ;
            return true;
        }
        int size = ((collection.size() + i) - 1) / 32;
        Object[][] objArr2 = new Object[size][];
        Object[] objArr3 = ᛷᲈᛸᲀ(this.ᲁᲈᛳᛸ);
        ᛸᛲᛵᲁ(objArr3, i, it);
        objArr2[0] = objArr3;
        for (int i2 = 1; i2 < size; i2++) {
            Object[] objArr4 = ᛶᛲᲁᲀ();
            ᛸᛲᛵᲁ(objArr4, 0, it);
            objArr2[i2] = objArr4;
        }
        this.ᛷᲈᛸᲀ = ᲁᛵᲀᛵ(this.ᛷᲈᛸᲀ, ᛲᲀᛳᛶ(), objArr2);
        Object[] objArr5 = ᛶᛲᲁᲀ();
        ᛸᛲᛵᲁ(objArr5, 0, it);
        this.ᲁᲈᛳᛸ = objArr5;
        this.ᛶᛲᲁᲀ = collection.size() + this.ᛶᛲᲁᲀ;
        return true;
    }
}
