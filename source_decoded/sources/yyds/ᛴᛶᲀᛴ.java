package yyds;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᲀᛴ extends ᛵᛵᛴ {
    public static final ᛴᛶᲀᛴ ᛲᛲᛸᲈ = new ᛴᛶᲀᛴ(new Object[0]);
    public final Object[] ᛴᛱᛲᛵ;

    public ᛴᛶᲀᛴ(Object[] objArr) {
        this.ᛴᛱᛲᛵ = objArr;
        int length = objArr.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        return this.ᛴᛱᛲᛵ[i];
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final int indexOf(Object obj) {
        return ᲁᲇᲁᲈ.ᛷᲇᛲᛷ(obj, this.ᛴᛱᛲᛵ);
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        if (obj != null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (!obj.equals(objArr[length])) {
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    } else {
                        return length;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (objArr[length2] == null) {
                        return length2;
                    }
                    if (i2 >= 0) {
                        length2 = i2;
                    }
                }
            }
        }
        return -1;
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, objArr.length);
        return new ᛵᲈᛸᲈ(objArr, i, objArr.length);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᛲᛲᛸᲈ(int i) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, objArr.length);
        if (objArr.length == 1) {
            return ᛲᛲᛸᲈ;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new ᛴᛶᲀᛴ(objArrCopyOf);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᛴᛱᛲᛵ(ᛱᲀᛲᲀ r10) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) r10.ᲁᲈᲁᛶ(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? ᛲᛲᛸᲈ : new ᛴᛶᲀᛴ(ᲁᲇᲁᲈ.ᛸᛲᲁᲀ(objArrCopyOf, 0, length));
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.length;
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᛸᛲᛵᲁ(Collection collection) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        if (collection.size() + objArr.length > 32) {
            ᲁᛳᲈᛱ r3 = ᲇᛸᛵᛶ();
            r3.addAll(collection);
            return r3.ᲇᛲᛲᛳ();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new ᛴᛶᲀᛴ(objArrCopyOf);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲁᲈᲁᛶ(int i, Object obj) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, ᛶᛴᛵᲁ());
        Object[] objArr = this.ᛴᛱᛲᛵ;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new ᛴᛶᲀᛴ(objArrCopyOf);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲇᛲᛲᛳ(Object obj) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new ᛴᛶᲀᛴ(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new ᛷᛲᲁᛲ(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᲁᛳᲈᛱ ᲇᛸᛵᛶ() {
        return new ᲁᛳᲈᛱ(this, null, this.ᛴᛱᛲᛵ, 0);
    }

    @Override // yyds.ᛵᛵᛴ
    public final ᛵᛵᛴ ᲈᛵᲇᛶ(int i, Object obj) {
        Object[] objArr = this.ᛴᛱᛲᛵ;
        ᲁᛱᛶᛷ.ᛲᛲᛸᲈ(i, objArr.length);
        if (i == objArr.length) {
            return ᲇᛲᛲᛳ(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, objArr2);
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new ᛴᛶᲀᛴ(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new ᛷᛲᲁᛲ(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }
}
