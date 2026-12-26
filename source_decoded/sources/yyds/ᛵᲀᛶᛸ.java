package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᛶᛸ {
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛵᲀᛶᛸ(int i, int i2, int i3, int i4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲀᛶᛸ)) {
            return false;
        }
        ᛵᲀᛶᛸ r5 = (ᛵᲀᛶᛸ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        return (((((this.ᛶᛴᛵᲁ * 31) + this.ᲈᛵᲇᛶ) * 31) + this.ᲇᛲᛲᛳ) * 31) + this.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", top=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", right=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", bottom=");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}
