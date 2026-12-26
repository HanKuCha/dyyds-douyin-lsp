package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛴᛸ extends ᛲᛲᛱᲀ {
    public Object[] ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public ᛸᛲᛴᛸ(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.ᲁᲈᲁᛶ = i3;
        Object[] objArr2 = new Object[i3];
        this.ᛸᛳᛱᛷ = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.ᲀᛵᛵᲁ = r5;
        objArr2[0] = objArr;
        ᲈᛵᲇᛶ(i - r5, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        Object obj = ᛶᛴᛵᲁ();
        int i = this.ᛴᛱᛲᛵ + 1;
        this.ᛴᛱᛲᛵ = i;
        if (i == this.ᛲᛲᛸᲈ) {
            this.ᲀᛵᛵᲁ = true;
            return obj;
        }
        ᲇᛲᛲᛳ(0);
        return obj;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        this.ᛴᛱᛲᛵ--;
        if (this.ᲀᛵᛵᲁ) {
            this.ᲀᛵᛵᲁ = false;
            return ᛶᛴᛵᲁ();
        }
        ᲇᛲᛲᛳ(31);
        return ᛶᛴᛵᲁ();
    }

    public final Object ᛶᛴᛵᲁ() {
        return ((Object[]) this.ᛸᛳᛱᛷ[this.ᲁᲈᲁᛶ - 1])[this.ᛴᛱᛲᛵ & 31];
    }

    public final void ᲇᛲᛲᛳ(int i) {
        int i2 = 0;
        while (ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(this.ᛴᛱᛲᛵ, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, ((this.ᲁᲈᲁᛶ - 1) - (i2 / 5)) + 1);
        }
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        int i3 = (this.ᲁᲈᲁᛶ - i2) * 5;
        while (i2 < this.ᲁᲈᲁᛶ) {
            Object[] objArr = this.ᛸᛳᛱᛷ;
            objArr[i2] = ((Object[]) objArr[i2 - 1])[ᲁᛱᛶᛷ.ᛵᲇᛴᲇ(i, i3)];
            i3 -= 5;
            i2++;
        }
    }
}
