package yyds;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛴᛳ implements RandomAccess {
    public ᛳᛶᛸᲀ ᛲᛲᛸᲈ;
    public Object[] ᛴᛱᛲᛵ;
    public int ᲁᲈᲁᛶ = 0;

    public ᛵᲈᛴᛳ(Object[] objArr) {
        this.ᛴᛱᛲᛵ = objArr;
    }

    public final void ᛲᛲᛸᲈ() {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.ᲁᲈᲁᛶ = 0;
    }

    public final List ᛴᛱᛲᛵ() {
        ᛳᛶᛸᲀ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0;
        }
        ᛳᛶᛸᲀ r1 = new ᛳᛶᛸᲀ(this);
        this.ᛲᛲᛸᲈ = r1;
        return r1;
    }

    public final void ᛶᛲᲁᲀ(int i) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length << 1)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.ᛴᛱᛲᛵ = objArr2;
    }

    public final void ᛶᛴᛵᲁ(int i, Object obj) {
        int i2 = this.ᲁᲈᲁᛶ + 1;
        if (this.ᛴᛱᛲᛵ.length < i2) {
            ᛶᛲᲁᲀ(i2);
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i3 = this.ᲁᲈᲁᛶ;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.ᲁᲈᲁᛶ++;
    }

    public final Object ᛷᲈᛸᲀ(int i) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object obj = objArr[i];
        int i2 = this.ᲁᲈᲁᛶ;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.ᲁᲈᲁᛶ - 1;
        this.ᲁᲈᲁᛶ = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void ᛸᛲᛵᲁ(int i, ᛵᲈᛴᛳ r6) {
        int i2 = r6.ᲁᲈᲁᛶ;
        if (i2 == 0) {
            return;
        }
        int i3 = this.ᲁᲈᲁᛶ + i2;
        if (this.ᛴᛱᛲᛵ.length < i3) {
            ᛶᛲᲁᲀ(i3);
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i4 = this.ᲁᲈᲁᛶ;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(r6.ᛴᛱᛲᛵ, 0, objArr, i, i2);
        this.ᲁᲈᲁᛶ += i2;
    }

    public final int ᛸᛳᛱᛷ(Object obj) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean ᲀᛵᛵᲁ(Object obj) {
        int i = ᛸᛳᛱᛷ(obj);
        if (i < 0) {
            return false;
        }
        ᛷᲈᛸᲀ(i);
        return true;
    }

    public final void ᲁᲈᛳᛸ(int i, int i2) {
        if (i2 > i) {
            int i3 = this.ᲁᲈᲁᛶ;
            if (i2 < i3) {
                Object[] objArr = this.ᛴᛱᛲᛵ;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.ᲁᲈᲁᛶ;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.ᛴᛱᛲᛵ[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.ᲁᲈᲁᛶ = i5;
        }
    }

    public final boolean ᲁᲈᲁᛶ(Object obj) {
        int i = this.ᲁᲈᲁᛶ - 1;
        if (i >= 0) {
            for (int i2 = 0; !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void ᲇᛲᛲᛳ(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.ᲁᲈᲁᛶ + size;
        if (this.ᛴᛱᛲᛵ.length < i2) {
            ᛶᛲᲁᲀ(i2);
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i3 = this.ᲁᲈᲁᛶ;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.ᲁᲈᲁᛶ += size;
    }

    public final boolean ᲇᛸᛵᛶ(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.ᲁᲈᲁᛶ + size;
        if (this.ᛴᛱᛲᛵ.length < i3) {
            ᛶᛲᲁᲀ(i3);
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i4 = this.ᲁᲈᲁᛶ;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.ᲁᲈᲁᛶ += size;
        return true;
    }

    public final void ᲈᛵᲇᛶ(Object obj) {
        int i = this.ᲁᲈᲁᛶ + 1;
        if (this.ᛴᛱᛲᛵ.length < i) {
            ᛶᛲᲁᲀ(i);
        }
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int i2 = this.ᲁᲈᲁᛶ;
        objArr[i2] = obj;
        this.ᲁᲈᲁᛶ = i2 + 1;
    }
}
