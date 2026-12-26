package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛸᲈ extends ᛲᛲᛱᲀ {
    public final ᛸᛲᛴᛸ ᛸᛳᛱᛷ;
    public final Object[] ᲁᲈᲁᛶ;

    public ᛳᛳᛸᲈ(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.ᲁᲈᲁᛶ = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.ᛸᛳᛱᛷ = new ᛸᛲᛴᛸ(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        ᛸᛲᛴᛸ r0 = this.ᛸᛳᛱᛷ;
        if (r0.hasNext()) {
            this.ᛴᛱᛲᛵ++;
            return r0.next();
        }
        int i = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i + 1;
        return this.ᲁᲈᲁᛶ[i - r0.ᛲᛲᛸᲈ];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        int i = this.ᛴᛱᛲᛵ;
        ᛸᛲᛴᛸ r1 = this.ᛸᛳᛱᛷ;
        int i2 = r1.ᛲᛲᛸᲈ;
        if (i <= i2) {
            this.ᛴᛱᛲᛵ = i - 1;
            return r1.previous();
        }
        int i3 = i - 1;
        this.ᛴᛱᛲᛵ = i3;
        return this.ᲁᲈᲁᛶ[i3 - i2];
    }
}
