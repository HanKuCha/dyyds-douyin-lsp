package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛳᛵ {
    public final Object ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛵᛸᛳᛵ(Object obj, int i, int i2, String str) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = str;
        if (i <= i2) {
            return;
        }
        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Reversed range is not supported");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛸᛳᛵ)) {
            return false;
        }
        ᛵᛸᛳᛵ r5 = (ᛵᛸᛳᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        Object obj = this.ᛶᛴᛵᲁ;
        return this.ᛸᛲᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", start=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", end=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", tag=");
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛸᛲᛵᲁ, ')');
    }

    public ᛵᛸᛳᛵ(int i, int i2, Object obj) {
        this(obj, i, i2, "");
    }
}
