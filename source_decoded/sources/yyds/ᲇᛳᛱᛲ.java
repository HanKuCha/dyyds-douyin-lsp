package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᛱᛲ {
    public long ᛶᛴᛵᲁ;
    public float ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛳᛱᛲ)) {
            return false;
        }
        ᲇᛳᛱᛲ r8 = (ᲇᛳᛱᛲ) obj;
        return this.ᛶᛴᛵᲁ == r8.ᛶᛴᛵᲁ && Float.compare(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", dataPoint=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
