package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛳᛵ {
    public final boolean ᛶᛴᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛳᲀᛳᛵ(boolean z, boolean z2, boolean z3) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
        this.ᲇᛲᛲᛳ = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲀᛳᛵ)) {
            return false;
        }
        ᛳᲀᛳᛵ r5 = (ᛳᲀᛳᛵ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(hideHistory=");
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -733568073994240L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲈᛵᲇᛶ, -733623908569088L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲇᛲᛲᛳ, ')');
    }

    public final boolean ᛶᛴᛵᲁ() {
        return (this.ᛶᛴᛵᲁ || this.ᲈᛵᲇᛶ || this.ᲇᛲᛲᛳ) ? false : true;
    }
}
