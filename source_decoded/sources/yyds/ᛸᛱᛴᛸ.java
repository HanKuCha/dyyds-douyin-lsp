package yyds;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᛴᛸ {
    public Object[] ᛶᛴᛵᲁ;
    public int ᲈᛵᲇᛶ;

    public ᛸᛱᛴᛸ(int i) {
        this.ᛶᛴᛵᲁ = i == 0 ? ᛵᛱᲁᛲ.ᛶᛴᛵᲁ : new Object[i];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛸᛱᛴᛸ) {
            ᛸᛱᛴᛸ r6 = (ᛸᛱᛴᛸ) obj;
            int i = r6.ᲈᛵᲇᛶ;
            int i2 = this.ᲈᛵᲇᛶ;
            if (i == i2) {
                Object[] objArr = this.ᛶᛴᛵᲁ;
                Object[] objArr2 = r6.ᛶᛴᛵᲁ;
                ᲁᛴᛲᲇ r0 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i2);
                int i3 = r0.ᛴᛱᛲᛵ;
                int i4 = r0.ᛲᛲᛸᲈ;
                if (i3 > i4) {
                    return true;
                }
                while (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.ᛶᛴᛵᲁ;
        int i = this.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public final int ᛲᛲᛸᲈ(Object obj) {
        Object[] objArr = this.ᛶᛴᛵᲁ;
        int i = 0;
        if (obj == null) {
            int i2 = this.ᲈᛵᲇᛶ;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this.ᲈᛵᲇᛶ;
        while (i < i3) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void ᛲᛴᲁᛷ(int i) {
        StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Index ", i, " must be in 0..");
        sb.append(this.ᲈᛵᲇᛶ - 1);
        ᲀᛵᛴᛶ.ᛶᲈᛸ(sb.toString());
        throw null;
    }

    public final Object ᛴᛱᛲᛵ(int i) {
        if (i >= 0 && i < this.ᲈᛵᲇᛶ) {
            return this.ᛶᛴᛵᲁ[i];
        }
        ᛲᛴᲁᛷ(i);
        throw null;
    }

    public final void ᛶᛲᲁᲀ(int i, Object[] objArr) {
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.ᛶᛴᛵᲁ = objArr2;
    }

    public final void ᛶᛴᛵᲁ(Object obj) {
        int i = this.ᲈᛵᲇᛶ + 1;
        Object[] objArr = this.ᛶᛴᛵᲁ;
        if (objArr.length < i) {
            ᛶᛲᲁᲀ(i, objArr);
        }
        Object[] objArr2 = this.ᛶᛴᛵᲁ;
        int i2 = this.ᲈᛵᲇᛶ;
        objArr2[i2] = obj;
        this.ᲈᛵᲇᛶ = i2 + 1;
    }

    public final Object ᛷᲈᛸᲀ(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ᲈᛵᲇᛶ)) {
            ᛲᛴᲁᛷ(i);
            throw null;
        }
        Object[] objArr = this.ᛶᛴᛵᲁ;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.ᲈᛵᲇᛶ - 1;
        this.ᲈᛵᲇᛶ = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void ᛸᛲᛵᲁ() {
        Arrays.fill(this.ᛶᛴᛵᲁ, 0, this.ᲈᛵᲇᛶ, (Object) null);
        this.ᲈᛵᲇᛶ = 0;
    }

    public final boolean ᛸᛳᛱᛷ() {
        return this.ᲈᛵᲇᛶ != 0;
    }

    public final boolean ᲀᛵᛵᲁ(Object obj) {
        int i = ᛲᛲᛸᲈ(obj);
        if (i < 0) {
            return false;
        }
        ᛷᲈᛸᲀ(i);
        return true;
    }

    public final Object ᲁᛱᲇᛳ(int i, Object obj) {
        if (i < 0 || i >= this.ᲈᛵᲇᛶ) {
            ᛲᛴᲁᛷ(i);
            throw null;
        }
        Object[] objArr = this.ᛶᛴᛵᲁ;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void ᲁᲈᛳᛸ(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.ᲈᛵᲇᛶ) || i2 < 0 || i2 > i3) {
            ᲀᛵᛴᛶ.ᛶᲈᛸ("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.ᲈᛵᲇᛶ);
            throw null;
        }
        if (i2 < i) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Start (" + i + ") is more than end (" + i2 + ')');
            throw null;
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.ᛶᛴᛵᲁ;
                ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i2, i3, objArr, objArr);
            }
            int i4 = this.ᲈᛵᲇᛶ;
            int i5 = i4 - (i2 - i);
            Arrays.fill(this.ᛶᛴᛵᲁ, i5, i4, (Object) null);
            this.ᲈᛵᲇᛶ = i5;
        }
    }

    public final boolean ᲁᲈᲁᛶ() {
        return this.ᲈᛵᲇᛶ == 0;
    }

    public final void ᲇᛲᛲᛳ(ᛸᛱᛴᛸ r6) {
        if (r6.ᲁᲈᲁᛶ()) {
            return;
        }
        int i = this.ᲈᛵᲇᛶ + r6.ᲈᛵᲇᛶ;
        Object[] objArr = this.ᛶᛴᛵᲁ;
        if (objArr.length < i) {
            ᛶᛲᲁᲀ(i, objArr);
        }
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(this.ᲈᛵᲇᛶ, 0, r6.ᲈᛵᲇᛶ, r6.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ);
        this.ᲈᛵᲇᛶ += r6.ᲈᛵᲇᛶ;
    }

    public final Object ᲇᛸᛵᛶ() {
        if (!ᲁᲈᲁᛶ()) {
            return this.ᛶᛴᛵᲁ[0];
        }
        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("ObjectList is empty.");
        return null;
    }

    public final void ᲈᛵᲇᛶ(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i = this.ᲈᛵᲇᛶ;
        int size = list.size() + i;
        Object[] objArr = this.ᛶᛴᛵᲁ;
        if (objArr.length < size) {
            ᛶᛲᲁᲀ(size, objArr);
        }
        Object[] objArr2 = this.ᛶᛴᛵᲁ;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.ᲈᛵᲇᛶ = list.size() + this.ᲈᛵᲇᛶ;
    }

    public /* synthetic */ ᛸᛱᛴᛸ() {
        this(16);
    }
}
