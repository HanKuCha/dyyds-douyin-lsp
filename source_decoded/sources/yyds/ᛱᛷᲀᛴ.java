package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᲀᛴ extends ᛱᲈᛳᛲ {
    public final ᲀᛸᛱᲇ ᛶᛲᲁᲀ;

    public ᛱᛷᲀᛴ(ᲀᛸᛱᲇ r1) {
        this.ᛶᛲᲁᲀ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛱᛷᲀᛴ) {
            return this.ᛶᛲᲁᲀ.equals(((ᛱᛷᲀᛴ) obj).ᛶᛲᲁᲀ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛲᲁᲀ.hashCode();
    }

    @Override // yyds.ᛱᲈᛳᛲ
    public final ᲀᛸᛱᲇ ᛶᛲᲁᲀ() {
        return this.ᛶᛲᲁᲀ;
    }
}
