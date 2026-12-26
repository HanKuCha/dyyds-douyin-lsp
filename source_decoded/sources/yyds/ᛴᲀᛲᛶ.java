package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛲᛶ implements ᲁᛳᲇᛶ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛴᲀᛲᛶ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛴᲀᛲᛶ) && this.ᛶᛴᛵᲁ.equals(((ᛴᲀᛲᛶ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.ᛶᛴᛵᲁ + ')';
    }

    @Override // yyds.ᲁᛳᲇᛶ
    public final Object ᛶᛴᛵᲁ(ᲁᲁᛶ r1) {
        return this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(r1);
    }
}
