package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛷᛱᛳ extends ᛲᲈᛵ {
    public final ᛱᛸᛳᛷ ᛸᛳᛱᛷ;

    public ᛴᛷᛱᛳ(ᛱᛸᛳᛷ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = i + 2;
        Object[] objArr = this.ᛴᛱᛲᛵ;
        return new ᛵᛱᛴ(this.ᛸᛳᛱᛷ, objArr[i], objArr[i + 1]);
    }
}
