package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛲᲈ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;
    public final ᛷᛳᲇᲁ ᲈᛵᲇᛶ;

    public ᛴᛳᛲᲈ(ᲀᛸᲁᛱ r1, ᛷᛳᲇᲁ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛳᛲᲈ)) {
            return false;
        }
        ᛴᛳᛲᲈ r3 = (ᛴᛳᛲᲈ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.ᛶᛴᛵᲁ + ", animationSpec=" + this.ᲈᛵᲇᛶ + ')';
    }
}
