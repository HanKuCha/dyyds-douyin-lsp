package yyds;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛴᛸ extends ᲇᛴᲈᲈ implements RandomAccess {
    public final int ᛲᛲᛸᲈ;
    public final Object[] ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᛳᛳᛴᛸ(int i, Object[] objArr) {
        this.ᛴᛱᛲᛵ = objArr;
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.ᛲᛲᛸᲈ = objArr.length;
            this.ᛸᛳᛱᛷ = i;
        } else {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("ring buffer filled size: ", i, " cannot be larger than the buffer size: ");
            sb.append(objArr.length);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.ᛸᛳᛱᛷ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return this.ᛴᛱᛲᛵ[(this.ᲁᲈᲁᛶ + i) % this.ᛲᛲᛸᲈ];
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ᲈᛷᛴᛷ(this);
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        int length = objArr.length;
        int i = this.ᛸᛳᛱᛷ;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.ᛸᛳᛱᛷ;
        int i3 = this.ᲁᲈᲁᛶ;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.ᛴᛱᛲᛵ;
            if (i5 >= i2 || i3 >= this.ᛲᛲᛸᲈ) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛸᛳᛱᛷ;
    }

    public final void ᲈᛵᲇᛶ() {
        if (2 > this.ᛸᛳᛱᛷ) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 2, size = " + this.ᛸᛳᛱᛷ).toString());
        }
        int i = this.ᲁᲈᲁᛶ;
        int i2 = this.ᛲᛲᛸᲈ;
        int i3 = (i + 2) % i2;
        Object[] objArr = this.ᛴᛱᛲᛵ;
        if (i > i3) {
            Arrays.fill(objArr, i, i2, (Object) null);
            Arrays.fill(objArr, 0, i3, (Object) null);
        } else {
            Arrays.fill(objArr, i, i3, (Object) null);
        }
        this.ᲁᲈᲁᛶ = i3;
        this.ᛸᛳᛱᛷ -= 2;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[ᛶᛴᛵᲁ()]);
    }
}
