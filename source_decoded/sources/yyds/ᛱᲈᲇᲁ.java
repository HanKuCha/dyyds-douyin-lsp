package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᲇᲁ {
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᲈᲇᲁ(int i, int i2, int i3, int i4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᲈᲇᲁ)) {
            return false;
        }
        ᛱᲈᲇᲁ r5 = (ᛱᲈᲇᲁ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", ");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", ");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", ");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}
