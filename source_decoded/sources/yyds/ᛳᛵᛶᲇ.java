package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛵᛶᲇ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public final ᛲᲈᛵ[] ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ = true;

    public ᛳᛵᛶᲇ(ᛳᲀᛳᲀ r4, ᛲᲈᛵ[] r5) {
        this.ᛴᛱᛲᛵ = r5;
        r5[0].ᛶᛴᛵᲁ(r4.ᛸᛲᛵᲁ, Integer.bitCount(r4.ᛶᛴᛵᲁ) << 1, 0);
        this.ᛲᛲᛸᲈ = 0;
        ᛶᛴᛵᲁ();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.ᲁᲈᲁᛶ) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        Object next = this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ].next();
        ᛶᛴᛵᲁ();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void ᛶᛴᛵᲁ() {
        int i = this.ᛲᛲᛸᲈ;
        ᛲᲈᛵ[] r1 = this.ᛴᛱᛲᛵ;
        ᛲᲈᛵ r2 = r1[i];
        if (r2.ᲁᲈᲁᛶ < r2.ᛲᛲᛸᲈ) {
            return;
        }
        while (-1 < i) {
            int i2 = ᲈᛵᲇᛶ(i);
            if (i2 == -1) {
                ᛲᲈᛵ r5 = r1[i];
                int i3 = r5.ᲁᲈᲁᛶ;
                Object[] objArr = r5.ᛴᛱᛲᛵ;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    r5.ᲁᲈᲁᛶ = i3 + 1;
                    i2 = ᲈᛵᲇᛶ(i);
                }
            }
            if (i2 != -1) {
                this.ᛲᛲᛸᲈ = i2;
                return;
            }
            if (i > 0) {
                ᛲᲈᛵ r3 = r1[i - 1];
                int i4 = r3.ᲁᲈᲁᛶ;
                int length2 = r3.ᛴᛱᛲᛵ.length;
                r3.ᲁᲈᲁᛶ = i4 + 1;
            }
            r1[i].ᛶᛴᛵᲁ(ᛳᲀᛳᲀ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ, 0, 0);
            i--;
        }
        this.ᲁᲈᲁᛶ = false;
    }

    public final int ᲈᛵᲇᛶ(int i) {
        ᛲᲈᛵ[] r0 = this.ᛴᛱᛲᛵ;
        ᛲᲈᛵ r1 = r0[i];
        int i2 = r1.ᲁᲈᲁᛶ;
        if (i2 < r1.ᛲᛲᛸᲈ) {
            return i;
        }
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        ᛳᲀᛳᲀ r2 = (ᛳᲀᛳᲀ) objArr[i2];
        if (i == 6) {
            ᛲᲈᛵ r3 = r0[i + 1];
            Object[] objArr2 = r2.ᛸᛲᛵᲁ;
            r3.ᛶᛴᛵᲁ(objArr2, objArr2.length, 0);
        } else {
            r0[i + 1].ᛶᛴᛵᲁ(r2.ᛸᛲᛵᲁ, Integer.bitCount(r2.ᛶᛴᛵᲁ) << 1, 0);
        }
        return ᲈᛵᲇᛶ(i + 1);
    }
}
