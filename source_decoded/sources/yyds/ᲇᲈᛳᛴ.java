package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᛳᛴ extends ᛲᲈᛵ {
    public final /* synthetic */ byte ᛸᛳᛱᛷ;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int i = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i + 2;
                Object[] objArr = this.ᛴᛱᛲᛵ;
                return new ᛸᲇᛱ(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i2 + 2;
                return this.ᛴᛱᛲᛵ[i2];
            default:
                int i3 = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i3 + 2;
                return this.ᛴᛱᛲᛵ[i3 + 1];
        }
    }
}
