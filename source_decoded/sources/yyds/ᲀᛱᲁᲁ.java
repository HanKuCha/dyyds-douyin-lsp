package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᲁᲁ implements ᲁᛳᲇᛶ {
    public final ᛳᛷᲀᛴ ᛶᛴᛵᲁ;

    public ᲀᛱᲁᲁ(ᛳᛷᲀᛴ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᲀᛱᲁᲁ) && this.ᛶᛴᛵᲁ == ((ᲀᛱᲁᲁ) obj).ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.ᛶᛴᛵᲁ + ')';
    }

    @Override // yyds.ᲁᛳᲇᛶ
    public final Object ᛶᛴᛵᲁ(ᲁᲁᛶ r1) {
        return this.ᛶᛴᛵᲁ.getValue();
    }
}
