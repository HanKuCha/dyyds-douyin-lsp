package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᲁᛶ {
    public final Class ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;
    public boolean ᲇᛲᛲᛳ = false;
    public int ᛸᛲᛵᲁ = 1;

    public ᛷᛵᲁᛶ(Object obj, Class cls) {
        this.ᛶᛴᛵᲁ = cls;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛵᲁᛶ)) {
            return false;
        }
        ᛷᛵᲁᛶ r3 = (ᛷᛵᲁᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        Object obj = this.ᲈᛵᲇᛶ;
        return ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛸᛲᛵᲁ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 961, 31, this.ᲇᛲᛲᛳ);
    }

    public final String toString() {
        String str;
        boolean z = this.ᲇᛲᛲᛳ;
        int i = this.ᛸᛲᛵᲁ;
        StringBuilder sb = new StringBuilder("Configuration(declaringClass=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", memberInstance=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", processorResolver=null, superclass=");
        sb.append(z);
        sb.append(", optional=");
        if (i == 1) {
            str = "NO";
        } else if (i != 2) {
            str = i != 3 ? "null" : "SILENT";
        } else {
            str = "NOTICE";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
