package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛸᲈ extends ᛲᛲᛱᲀ {
    public final Object ᛸᛳᛱᛷ;
    public final /* synthetic */ byte ᲁᲈᲁᛶ = 1;

    public ᛵᲈᛸᲈ(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.ᛸᛳᛱᛷ = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!hasNext()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                Object[] objArr = (Object[]) this.ᛸᛳᛱᛷ;
                int i = this.ᛴᛱᛲᛵ;
                this.ᛴᛱᛲᛵ = i + 1;
                return objArr[i];
            default:
                if (hasNext()) {
                    this.ᛴᛱᛲᛵ++;
                    return this.ᛸᛳᛱᛷ;
                }
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!hasPrevious()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                Object[] objArr = (Object[]) this.ᛸᛳᛱᛷ;
                int i = this.ᛴᛱᛲᛵ - 1;
                this.ᛴᛱᛲᛵ = i;
                return objArr[i];
            default:
                if (hasPrevious()) {
                    this.ᛴᛱᛲᛵ--;
                    return this.ᛸᛳᛱᛷ;
                }
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
        }
    }

    public ᛵᲈᛸᲈ(int i, Object obj) {
        super(i, 1);
        this.ᛸᛳᛱᛷ = obj;
    }
}
