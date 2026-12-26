package yyds;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛸᛶ extends ᛶᛵᛵᛷ {
    public static final Object[] ᛸᛳᛱᛷ = new Object[0];
    public Object[] ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public int ᲁᲈᲁᛶ;

    public ᛴᛳᛸᛶ(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = ᛸᛳᛱᛷ;
        } else {
            if (i <= 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.ᛲᛲᛸᲈ = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        ᛸᛳᛱᛷ();
        ᛸᛲᛵᲁ(this.ᲁᲈᲁᛶ + 1);
        int i3 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i);
        int i4 = this.ᲁᲈᲁᛶ;
        int i5 = (i4 + 1) >> 1;
        int i6 = this.ᛴᛱᛲᛵ;
        if (i < i5) {
            int length = i3 == 0 ? this.ᛲᛲᛸᲈ.length - 1 : i3 - 1;
            int length2 = i6 == 0 ? this.ᛲᛲᛸᲈ.length - 1 : i6 - 1;
            Object[] objArr = this.ᛲᛲᛸᲈ;
            if (length >= i6) {
                objArr[length2] = objArr[i6];
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i6, i6 + 1, length + 1, objArr, objArr);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i6 - 1, i6, objArr.length, objArr, objArr);
                Object[] objArr2 = this.ᛲᛲᛸᲈ;
                objArr2[objArr2.length - 1] = objArr2[0];
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 1, length + 1, objArr2, objArr2);
            }
            this.ᛲᛲᛸᲈ[length] = obj;
            this.ᛴᛱᛲᛵ = length2;
        } else {
            int i7 = ᲁᲈᲁᛶ(i4 + i6);
            Object[] objArr3 = this.ᛲᛲᛸᲈ;
            if (i3 < i7) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3 + 1, i3, i7, objArr3, objArr3);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(1, 0, i7, objArr3, objArr3);
                Object[] objArr4 = this.ᛲᛲᛸᲈ;
                objArr4[0] = objArr4[objArr4.length - 1];
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3 + 1, i3, objArr4.length - 1, objArr4, objArr4);
            }
            this.ᛲᛲᛸᲈ[i3] = obj;
        }
        this.ᲁᲈᲁᛶ++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.ᲁᲈᲁᛶ) {
            return addAll(collection);
        }
        ᛸᛳᛱᛷ();
        ᛸᛲᛵᲁ(collection.size() + this.ᲁᲈᲁᛶ);
        int i3 = ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ + this.ᛴᛱᛲᛵ);
        int i4 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i);
        int size = collection.size();
        if (i >= ((this.ᲁᲈᲁᛶ + 1) >> 1)) {
            int i5 = i4 + size;
            Object[] objArr = this.ᛲᛲᛸᲈ;
            if (i4 < i3) {
                int i6 = size + i3;
                if (i6 <= objArr.length) {
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5, i4, i3, objArr, objArr);
                } else if (i5 >= objArr.length) {
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5 - objArr.length, i4, i3, objArr, objArr);
                } else {
                    int length = i3 - (i6 - objArr.length);
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, length, i3, objArr, objArr);
                    Object[] objArr2 = this.ᛲᛲᛸᲈ;
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5, i4, length, objArr2, objArr2);
                }
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(size, 0, i3, objArr, objArr);
                Object[] objArr3 = this.ᛲᛲᛸᲈ;
                if (i5 >= objArr3.length) {
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5 - objArr3.length, i4, objArr3.length, objArr3, objArr3);
                } else {
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.ᛲᛲᛸᲈ;
                    ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5, i4, objArr4.length - size, objArr4, objArr4);
                }
            }
            ᲇᛲᛲᛳ(i4, collection);
            return true;
        }
        int i7 = this.ᛴᛱᛲᛵ;
        int length2 = i7 - size;
        Object[] objArr5 = this.ᛲᛲᛸᲈ;
        if (i4 < i7) {
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(length2, i7, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.ᛲᛲᛸᲈ;
            if (size >= i4) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(objArr6.length - size, 0, i4, objArr6, objArr6);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.ᛲᛲᛸᲈ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, size, i4, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(length2, i7, i4, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i8 = i4 - i7;
            int length3 = objArr5.length - length2;
            if (length3 >= i8) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(length2, i7, i4, objArr5, objArr5);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(length2, i7, i7 + length3, objArr5, objArr5);
                Object[] objArr8 = this.ᛲᛲᛸᲈ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, this.ᛴᛱᛲᛵ + length3, i4, objArr8, objArr8);
            }
        }
        this.ᛴᛱᛲᛵ = length2;
        ᲇᛲᛲᛳ(ᛴᛱᛲᛵ(i4 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        ᛸᛳᛱᛷ();
        ᛸᛲᛵᲁ(this.ᲁᲈᲁᛶ + 1);
        int length = this.ᛴᛱᛲᛵ;
        if (length == 0) {
            length = this.ᛲᛲᛸᲈ.length;
        }
        int i = length - 1;
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ[i] = obj;
        this.ᲁᲈᲁᛶ++;
    }

    public final void addLast(Object obj) {
        ᛸᛳᛱᛷ();
        ᛸᛲᛵᲁ(ᛶᛴᛵᲁ() + 1);
        this.ᛲᛲᛸᲈ[ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ)] = obj;
        this.ᲁᲈᲁᛶ = ᛶᛴᛵᲁ() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            ᛸᛳᛱᛷ();
            ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ, ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ));
        }
        this.ᛴᛱᛲᛵ = 0;
        this.ᲁᲈᲁᛶ = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = ᛶᛴᛵᲁ();
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return this.ᛲᛲᛸᲈ[ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int i2 = ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ);
        int length = this.ᛴᛱᛲᛵ;
        if (length < i2) {
            while (length < i2) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[length])) {
                    i = this.ᛴᛱᛲᛵ;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.ᛴᛱᛲᛵ) < i2) {
            return -1;
        }
        int length2 = this.ᛲᛲᛸᲈ.length;
        while (length < length2) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[length])) {
                i = this.ᛴᛱᛲᛵ;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[i3])) {
                length = i3 + this.ᛲᛲᛸᲈ.length;
                i = this.ᛴᛱᛲᛵ;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return ᛶᛴᛵᲁ() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("ArrayDeque is empty.");
            return null;
        }
        return this.ᛲᛲᛸᲈ[ᲁᲈᲁᛶ(ᛸᲁᛴᛵ.ᛵᛷᛶ(this) + this.ᛴᛱᛲᛵ)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int i2 = ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ);
        int i3 = this.ᛴᛱᛲᛵ;
        if (i3 < i2) {
            length = i2 - 1;
            if (i3 <= length) {
                while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i = this.ᛴᛱᛲᛵ;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.ᛴᛱᛲᛵ >= i2) {
            do {
                i2--;
                objArr = this.ᛲᛲᛸᲈ;
                if (-1 >= i2) {
                    length = objArr.length - 1;
                    int i4 = this.ᛴᛱᛲᛵ;
                    if (i4 <= length) {
                        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛲᛲᛸᲈ[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i = this.ᛴᛱᛲᛵ;
                    }
                }
                return length - i;
            } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, objArr[i2]));
            length = i2 + this.ᛲᛲᛸᲈ.length;
            i = this.ᛴᛱᛲᛵ;
            return length - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        ᲈᛵᲇᛶ(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i;
        Object[] objArr;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.ᛲᛲᛸᲈ.length != 0) {
            int i2 = ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ);
            int i3 = this.ᛴᛱᛲᛵ;
            if (i3 < i2) {
                i = i3;
                while (true) {
                    objArr = this.ᛲᛲᛸᲈ;
                    if (i3 >= i2) {
                        break;
                    }
                    Object obj = objArr[i3];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.ᛲᛲᛸᲈ[i] = obj;
                        i++;
                    }
                    i3++;
                }
                Arrays.fill(objArr, i, i2, (Object) null);
            } else {
                int length = this.ᛲᛲᛸᲈ.length;
                boolean z2 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.ᛲᛲᛸᲈ;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.ᛲᛲᛸᲈ[i4] = obj2;
                        i4++;
                    }
                    i3++;
                }
                i = ᲁᲈᲁᛶ(i4);
                for (int i5 = 0; i5 < i2; i5++) {
                    Object[] objArr3 = this.ᛲᛲᛸᲈ;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.ᛲᛲᛸᲈ[i] = obj3;
                        i = ᲇᛸᛵᛶ(i);
                    }
                }
                z = z2;
            }
            if (z) {
                ᛸᛳᛱᛷ();
                this.ᲁᲈᲁᛶ = ᛴᛱᛲᛵ(i - this.ᛴᛱᛲᛵ);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("ArrayDeque is empty.");
            return null;
        }
        ᛸᛳᛱᛷ();
        Object[] objArr = this.ᛲᛲᛸᲈ;
        int i = this.ᛴᛱᛲᛵ;
        Object obj = objArr[i];
        objArr[i] = null;
        this.ᛴᛱᛲᛵ = ᲇᛸᛵᛶ(i);
        this.ᲁᲈᲁᛶ = ᛶᛴᛵᲁ() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("ArrayDeque is empty.");
            return null;
        }
        ᛸᛳᛱᛷ();
        int i = ᲁᲈᲁᛶ(ᛸᲁᛴᛵ.ᛵᛷᛶ(this) + this.ᛴᛱᛲᛵ);
        Object[] objArr = this.ᛲᛲᛸᲈ;
        Object obj = objArr[i];
        objArr[i] = null;
        this.ᲁᲈᲁᛶ = ᛶᛴᛵᲁ() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ᛵᛳᲁᲈ.ᛸᛲᛵᲁ(i, i2, this.ᲁᲈᲁᛶ);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.ᲁᲈᲁᛶ) {
            clear();
            return;
        }
        if (i3 == 1) {
            ᲈᛵᲇᛶ(i);
            return;
        }
        ᛸᛳᛱᛷ();
        int i4 = this.ᲁᲈᲁᛶ - i2;
        int i5 = this.ᛴᛱᛲᛵ;
        if (i < i4) {
            int i6 = ᲁᲈᲁᛶ((i - 1) + i5);
            int i7 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + (i2 - 1));
            while (i > 0) {
                int i8 = i6 + 1;
                int iMin = Math.min(i, Math.min(i8, i7 + 1));
                Object[] objArr = this.ᛲᛲᛸᲈ;
                int i9 = i7 - iMin;
                int i10 = i6 - iMin;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i9 + 1, i10 + 1, i8, objArr, objArr);
                i6 = ᛴᛱᛲᛵ(i10);
                i7 = ᛴᛱᛲᛵ(i9);
                i -= iMin;
            }
            int i11 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i3);
            ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ, i11);
            this.ᛴᛱᛲᛵ = i11;
        } else {
            int i12 = ᲁᲈᲁᛶ(i5 + i2);
            int i13 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i);
            int i14 = this.ᲁᲈᲁᛶ;
            while (true) {
                i14 -= i2;
                if (i14 <= 0) {
                    break;
                }
                Object[] objArr2 = this.ᛲᛲᛸᲈ;
                i2 = Math.min(i14, Math.min(objArr2.length - i12, objArr2.length - i13));
                Object[] objArr3 = this.ᛲᛲᛸᲈ;
                int i15 = i12 + i2;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i13, i12, i15, objArr3, objArr3);
                i12 = ᲁᲈᲁᛶ(i15);
                i13 = ᲁᲈᲁᛶ(i13 + i2);
            }
            int i16 = ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ + this.ᛴᛱᛲᛵ);
            ᛲᛲᛸᲈ(ᛴᛱᛲᛵ(i16 - i3), i16);
        }
        this.ᲁᲈᲁᛶ -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int i;
        Object[] objArr;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.ᛲᛲᛸᲈ.length != 0) {
            int i2 = ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ);
            int i3 = this.ᛴᛱᛲᛵ;
            if (i3 < i2) {
                i = i3;
                while (true) {
                    objArr = this.ᛲᛲᛸᲈ;
                    if (i3 >= i2) {
                        break;
                    }
                    Object obj = objArr[i3];
                    if (collection.contains(obj)) {
                        this.ᛲᛲᛸᲈ[i] = obj;
                        i++;
                    } else {
                        z = true;
                    }
                    i3++;
                }
                Arrays.fill(objArr, i, i2, (Object) null);
            } else {
                int length = this.ᛲᛲᛸᲈ.length;
                boolean z2 = false;
                int i4 = i3;
                while (i3 < length) {
                    Object[] objArr2 = this.ᛲᛲᛸᲈ;
                    Object obj2 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj2)) {
                        this.ᛲᛲᛸᲈ[i4] = obj2;
                        i4++;
                    } else {
                        z2 = true;
                    }
                    i3++;
                }
                i = ᲁᲈᲁᛶ(i4);
                for (int i5 = 0; i5 < i2; i5++) {
                    Object[] objArr3 = this.ᛲᛲᛸᲈ;
                    Object obj3 = objArr3[i5];
                    objArr3[i5] = null;
                    if (collection.contains(obj3)) {
                        this.ᛲᛲᛸᲈ[i] = obj3;
                        i = ᲇᛸᛵᛶ(i);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                ᛸᛳᛱᛷ();
                this.ᲁᲈᲁᛶ = ᛴᛱᛲᛵ(i - this.ᛴᛱᛲᛵ);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = ᛶᛴᛵᲁ();
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        int i3 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i);
        Object[] objArr = this.ᛲᛲᛸᲈ;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.ᲁᲈᲁᛶ;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int i2 = ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ + this.ᛴᛱᛲᛵ);
        int i3 = this.ᛴᛱᛲᛵ;
        if (i3 < i2) {
            ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(i3, i2, 2, this.ᛲᛲᛸᲈ, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, this.ᛴᛱᛲᛵ, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.ᛲᛲᛸᲈ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(objArr3.length - this.ᛴᛱᛲᛵ, 0, i2, objArr3, objArr);
        }
        int i4 = this.ᲁᲈᲁᛶ;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public final void ᛲᛲᛸᲈ(int i, int i2) {
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (i < i2) {
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            Arrays.fill(this.ᛲᛲᛸᲈ, 0, i2, (Object) null);
        }
    }

    public final int ᛴᛱᛲᛵ(int i) {
        return i < 0 ? i + this.ᛲᛲᛸᲈ.length : i;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᛸᛲᛵᲁ(int i) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Deque is too big.");
            return;
        }
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == ᛸᛳᛱᛷ) {
            if (i < 10) {
                i = 10;
            }
            this.ᛲᛲᛸᲈ = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, this.ᛴᛱᛲᛵ, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.ᛲᛲᛸᲈ;
        int length2 = objArr3.length;
        int i3 = this.ᛴᛱᛲᛵ;
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(length2 - i3, 0, i3, objArr3, objArr2);
        this.ᛴᛱᛲᛵ = 0;
        this.ᛲᛲᛸᲈ = objArr2;
    }

    public final void ᛸᛳᛱᛷ() {
        ((AbstractList) this).modCount++;
    }

    public final int ᲁᲈᲁᛶ(int i) {
        Object[] objArr = this.ᛲᛲᛸᲈ;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void ᲇᛲᛲᛳ(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.ᛲᛲᛸᲈ.length;
        while (i < length && it.hasNext()) {
            this.ᛲᛲᛸᲈ[i] = it.next();
            i++;
        }
        int i2 = this.ᛴᛱᛲᛵ;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.ᛲᛲᛸᲈ[i3] = it.next();
        }
        this.ᲁᲈᲁᛶ = collection.size() + this.ᲁᲈᲁᛶ;
    }

    public final int ᲇᛸᛵᛶ(int i) {
        if (i == this.ᛲᛲᛸᲈ.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // yyds.ᛶᛵᛵᛷ
    public final Object ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        if (i == ᛸᲁᛴᛵ.ᛵᛷᛶ(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        ᛸᛳᛱᛷ();
        int i3 = ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ + i);
        Object[] objArr = this.ᛲᛲᛸᲈ;
        Object obj = objArr[i3];
        int i4 = this.ᲁᲈᲁᛶ >> 1;
        int i5 = this.ᛴᛱᛲᛵ;
        if (i < i4) {
            if (i3 >= i5) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5 + 1, i5, i3, objArr, objArr);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(1, 0, i3, objArr, objArr);
                Object[] objArr2 = this.ᛲᛲᛸᲈ;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.ᛴᛱᛲᛵ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i6 + 1, i6, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.ᛲᛲᛸᲈ;
            int i7 = this.ᛴᛱᛲᛵ;
            objArr3[i7] = null;
            this.ᛴᛱᛲᛵ = ᲇᛸᛵᛶ(i7);
        } else {
            int i8 = ᲁᲈᲁᛶ(ᛸᲁᛴᛵ.ᛵᛷᛶ(this) + i5);
            Object[] objArr4 = this.ᛲᛲᛸᲈ;
            int i9 = i3 + 1;
            if (i3 <= i8) {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i9, i8 + 1, objArr4, objArr4);
            } else {
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3, i9, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.ᛲᛲᛸᲈ;
                objArr5[objArr5.length - 1] = objArr5[0];
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(0, 1, i8 + 1, objArr5, objArr5);
            }
            this.ᛲᛲᛸᲈ[i8] = null;
        }
        this.ᲁᲈᲁᛶ--;
        return obj;
    }

    public ᛴᛳᛸᛶ() {
        this.ᛲᛲᛸᲈ = ᛸᛳᛱᛷ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[ᛶᛴᛵᲁ()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ᛸᛳᛱᛷ();
        ᛸᛲᛵᲁ(collection.size() + ᛶᛴᛵᲁ());
        ᲇᛲᛲᛳ(ᲁᲈᲁᛶ(ᛶᛴᛵᲁ() + this.ᛴᛱᛲᛵ), collection);
        return true;
    }
}
