package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛸᛶ implements ᲁᛸᲁᛸ {
    public final long ᛶᛴᛵᲁ;

    public ᲈᲀᛸᛶ(long j) {
        this.ᛶᛴᛵᲁ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᲀᛸᛶ)) {
            return false;
        }
        long j = ((ᲈᲀᛸᛶ) obj).ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j);
    }

    @Override // yyds.ᲁᛸᲁᛸ
    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᲁᛸᲁᛸ
    public final ᛳᲈᲀᛳ ᛶᛴᛵᲁ(ᛶᛵᲁᛵ r4) {
        return new ᛳᛸᛸᛸ(r4, this.ᛶᛴᛵᲁ);
    }
}
