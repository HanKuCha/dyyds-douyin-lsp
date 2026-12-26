package yyds;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛱ extends ᛲᲁᛵᲈ {
    public static final ᛸᛱᛸᲀ ᲇᛲᛲᛳ = new ᛸᛱᛸᲀ(1);
    public final ᛷᛷᛶᛶ ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛵᛳᛱ(ᛷᛷᛶᛶ r1, int i) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = i;
    }

    public final Serializable ᛸᛲᛵᲁ(int i, ᛳᛷᛳᛱ r4) throws IOException {
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 5) {
            return r4.ᛵᛸᛵᛴ();
        }
        if (i2 == 6) {
            return ᲁᛲᲀᛸ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r4);
        }
        if (i2 == 7) {
            return Boolean.valueOf(r4.ᛸᛴᲈᛳ());
        }
        if (i2 == 8) {
            r4.ᲀᲈᛳᲁ();
            return null;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unexpected token: ".concat(ᲁᛴᛸᛱ.ᛳᲈᲁᛲ(i)));
        return null;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r2, Object obj) throws IOException {
        if (obj == null) {
            r2.ᲇᲈᛱᛵ();
            return;
        }
        ᛲᲁᛵᲈ r1 = this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(obj.getClass());
        if (!(r1 instanceof ᛵᛳᛱ)) {
            r1.ᲇᛲᛲᛳ(r2, obj);
        } else {
            r2.ᛸᛲᛵᲁ();
            r2.ᲀᛵᛵᲁ();
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r10) throws IOException {
        Object arrayList;
        Serializable arrayList2;
        boolean z;
        int i = r10.ᛷᲀᛴᛱ();
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 0) {
            r10.ᲈᛵᲇᛶ();
            arrayList = new ArrayList();
        } else if (i2 != 2) {
            arrayList = null;
        } else {
            r10.ᲇᛲᛲᛳ();
            arrayList = new ᛱᛳᛱᛶ(true);
        }
        if (arrayList == null) {
            return ᛸᛲᛵᲁ(i, r10);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (r10.ᲇᲈᛱᛵ()) {
                String str = arrayList instanceof Map ? r10.ᛱᛸᛷᛸ() : null;
                int i3 = r10.ᛷᲀᛴᛱ();
                int i4 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i3);
                if (i4 == 0) {
                    r10.ᲈᛵᲇᛶ();
                    arrayList2 = new ArrayList();
                } else if (i4 != 2) {
                    arrayList2 = null;
                } else {
                    r10.ᲇᛲᛲᛳ();
                    arrayList2 = new ᛱᛳᛱᛶ(true);
                }
                if (arrayList2 != null) {
                    z = true;
                } else {
                    arrayList2 = ᛸᛲᛵᲁ(i3, r10);
                    z = false;
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(str, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    r10.ᛴᛱᛲᛵ();
                } else {
                    r10.ᲀᛵᛵᲁ();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }
}
