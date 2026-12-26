package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲀᲈ implements ᲁᛳᲇᛶ {
    public final Object ᛶᛴᛵᲁ;

    public ᛲᛷᲀᲈ(Object obj) {
        this.ᛶᛴᛵᲁ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᛲᛷᲀᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, ((ᛲᛷᲀᲈ) obj).ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        Object obj = this.ᛶᛴᛵᲁ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.ᛶᛴᛵᲁ + ')';
    }

    @Override // yyds.ᲁᛳᲇᛶ
    public final Object ᛶᛴᛵᲁ(ᲁᲁᛶ r1) {
        return this.ᛶᛴᛵᲁ;
    }
}
