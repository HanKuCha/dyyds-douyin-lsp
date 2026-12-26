package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛸᛳ {
    public final ᲁᲇᲀᲀ ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᛳᲁᛸᛳ(ᲁᲇᲀᲀ r1, long j) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲁᛸᛳ)) {
            return false;
        }
        ᛳᲁᛸᛳ r3 = (ᛳᲁᛸᛳ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.ᛶᛴᛵᲁ + ", constraints=" + ((Object) ᛴᲁᛸᛵ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ)) + ')';
    }
}
