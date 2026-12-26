package yyds;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᛲᛳ extends ᛲᛲᛱᲀ {
    public int ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public ᛸᛲᛴᛸ ᲀᛵᛵᲁ;
    public final ᲁᛳᲈᛱ ᲁᲈᲁᛶ;

    public ᛶᛸᛲᛳ(ᲁᛳᲈᛱ r2, int i) {
        super(i, r2.ᛶᛲᲁᲀ);
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r2.ᲇᛸᛵᛶ();
        this.ᛷᲈᛸᲀ = -1;
        ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛲᛲᛱᲀ, java.util.ListIterator
    public final void add(Object obj) {
        ᛶᛴᛵᲁ();
        int i = this.ᛴᛱᛲᛵ;
        ᲁᛳᲈᛱ r1 = this.ᲁᲈᲁᛶ;
        r1.add(i, obj);
        this.ᛴᛱᛲᛵ++;
        this.ᛲᛲᛸᲈ = r1.ᛶᛴᛵᲁ();
        this.ᛸᛳᛱᛷ = r1.ᲇᛸᛵᛶ();
        this.ᛷᲈᛸᲀ = -1;
        ᲈᛵᲇᛶ();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ᛶᛴᛵᲁ();
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        int i = this.ᛴᛱᛲᛵ;
        this.ᛷᲈᛸᲀ = i;
        ᛸᛲᛴᛸ r1 = this.ᲀᛵᛵᲁ;
        ᲁᛳᲈᛱ r2 = this.ᲁᲈᲁᛶ;
        if (r1 == null) {
            Object[] objArr = r2.ᲁᲈᛳᛸ;
            this.ᛴᛱᛲᛵ = i + 1;
            return objArr[i];
        }
        if (r1.hasNext()) {
            this.ᛴᛱᛲᛵ++;
            return r1.next();
        }
        Object[] objArr2 = r2.ᲁᲈᛳᛸ;
        int i2 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i2 + 1;
        return objArr2[i2 - r1.ᛲᛲᛸᲈ];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ᛶᛴᛵᲁ();
        if (!hasPrevious()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        int i = this.ᛴᛱᛲᛵ;
        this.ᛷᲈᛸᲀ = i - 1;
        ᛸᛲᛴᛸ r1 = this.ᲀᛵᛵᲁ;
        ᲁᛳᲈᛱ r2 = this.ᲁᲈᲁᛶ;
        if (r1 == null) {
            Object[] objArr = r2.ᲁᲈᛳᛸ;
            int i2 = i - 1;
            this.ᛴᛱᛲᛵ = i2;
            return objArr[i2];
        }
        int i3 = r1.ᛲᛲᛸᲈ;
        if (i <= i3) {
            this.ᛴᛱᛲᛵ = i - 1;
            return r1.previous();
        }
        Object[] objArr2 = r2.ᲁᲈᛳᛸ;
        int i4 = i - 1;
        this.ᛴᛱᛲᛵ = i4;
        return objArr2[i4 - i3];
    }

    @Override // yyds.ᛲᛲᛱᲀ, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        ᛶᛴᛵᲁ();
        int i = this.ᛷᲈᛸᲀ;
        if (i == -1) {
            throw new IllegalStateException();
        }
        ᲁᛳᲈᛱ r2 = this.ᲁᲈᲁᛶ;
        r2.ᲈᛵᲇᛶ(i);
        int i2 = this.ᛷᲈᛸᲀ;
        if (i2 < this.ᛴᛱᛲᛵ) {
            this.ᛴᛱᛲᛵ = i2;
        }
        this.ᛲᛲᛸᲈ = r2.ᛶᛴᛵᲁ();
        this.ᛸᛳᛱᛷ = r2.ᲇᛸᛵᛶ();
        this.ᛷᲈᛸᲀ = -1;
        ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛲᛲᛱᲀ, java.util.ListIterator
    public final void set(Object obj) {
        ᛶᛴᛵᲁ();
        int i = this.ᛷᲈᛸᲀ;
        if (i == -1) {
            throw new IllegalStateException();
        }
        ᲁᛳᲈᛱ r1 = this.ᲁᲈᲁᛶ;
        r1.set(i, obj);
        this.ᛸᛳᛱᛷ = r1.ᲇᛸᛵᛶ();
        ᲈᛵᲇᛶ();
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛸᛳᛱᛷ != this.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ()) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void ᲈᛵᲇᛶ() {
        ᲁᛳᲈᛱ r0 = this.ᲁᲈᲁᛶ;
        Object[] objArr = r0.ᛷᲈᛸᲀ;
        if (objArr == null) {
            this.ᲀᛵᛵᲁ = null;
            return;
        }
        int i = (r0.ᛶᛲᲁᲀ - 1) & (-32);
        int i2 = this.ᛴᛱᛲᛵ;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (r0.ᛸᛳᛱᛷ / 5) + 1;
        ᛸᛲᛴᛸ r5 = this.ᲀᛵᛵᲁ;
        if (r5 == null) {
            this.ᲀᛵᛵᲁ = new ᛸᛲᛴᛸ(objArr, i2, i, i3);
            return;
        }
        r5.ᛴᛱᛲᛵ = i2;
        r5.ᛲᛲᛸᲈ = i;
        r5.ᲁᲈᲁᛶ = i3;
        Object[] objArr2 = r5.ᛸᛳᛱᛷ;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            r5.ᛸᛳᛱᛷ = objArr2;
        }
        objArr2[0] = objArr;
        ?? r1 = i2 == i ? 1 : 0;
        r5.ᲀᛵᛵᲁ = r1;
        r5.ᲈᛵᲇᛶ(i2 - r1, 1);
    }
}
