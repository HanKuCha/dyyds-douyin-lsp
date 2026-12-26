package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛶᲁᛲ implements ᛸᛵᲈᲇ {
    public final ᛸᛵᲈᲇ ᛶᛴᛵᲁ;
    public final ᛸᛵᲈᲇ ᲈᛵᲇᛶ;

    public ᛶᛶᲁᛲ(ᛸᛵᲈᲇ r1, ᛸᛵᲈᲇ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛶᲁᛲ)) {
            return false;
        }
        ᛶᛶᲁᛲ r5 = (ᛶᛶᲁᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲈᛵᲇᛶ, this.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return (this.ᲈᛵᲇᛶ.hashCode() * 31) + this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "(" + this.ᛶᛴᛵᲁ + " ∪ " + this.ᲈᛵᲇᛶ + ')';
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛶᛴᛵᲁ(ᛵᲇᛳᲀ r2, ᲀᲈᲈᲁ r3) {
        return Math.max(this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r2, r3), this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r2, r3));
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛸᛲᛵᲁ(ᛵᲇᛳᲀ r2) {
        return Math.max(this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r2), this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(r2));
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲇᛲᛲᛳ(ᛵᲇᛳᲀ r2, ᲀᲈᲈᲁ r3) {
        return Math.max(this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r2, r3), this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(r2, r3));
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲈᛵᲇᛶ(ᛵᲇᛳᲀ r2) {
        return Math.max(this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2), this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r2));
    }
}
