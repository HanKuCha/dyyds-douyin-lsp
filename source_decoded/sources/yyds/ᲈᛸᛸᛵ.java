package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛸᛵ implements ᛷᛳᲇᲁ {
    public final short ᛶᛴᛵᲁ;
    public final ᛲᛸᛸᛸ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛸᛸᛵ(int i, ᛲᛸᛸᛸ r2) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲈᛸᛸᛵ)) {
            return false;
        }
        ᲈᛸᛸᛵ r3 = (ᲈᛸᛸᛵ) obj;
        return r3.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲈᛵᲇᛶ, this.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ * 31)) * 31;
    }

    @Override // yyds.ᛸᲈᛳᛴ
    public final ᲁᲈᛱ ᛶᛴᛵᲁ(ᲀᛶᛵᲈ r2) {
        return new ᛴᲀᛶᲈ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ);
    }
}
