package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛴᲈ implements ᲇᛱᛷᛵ {
    public final ᛱᲇᛸᛶ ᛶᛴᛵᲁ;
    public final ᛵᲇᛳᲀ ᲈᛵᲇᛶ;

    public ᛵᛴᛴᲈ(ᛱᲇᛸᛶ r1, ᛵᲇᛳᲀ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛴᛴᲈ)) {
            return false;
        }
        ᛵᛴᛴᲈ r3 = (ᛵᛴᛴᲈ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.ᛶᛴᛵᲁ + ", density=" + this.ᲈᛵᲇᛶ + ')';
    }

    public final float ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.ᛷᲀᛸᛶ(this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ().ᛸᛲᛵᲁ);
    }

    public final float ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ.ᛷᲀᛸᛶ(this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ().ᲈᛵᲇᛶ);
    }
}
