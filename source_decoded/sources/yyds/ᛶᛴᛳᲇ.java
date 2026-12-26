package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛳᲇ {
    public final boolean ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public ᛶᛴᛳᲇ(Object obj, boolean z) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛴᛳᲇ)) {
            return false;
        }
        ᛶᛴᛳᲇ r3 = (ᛶᛴᛳᲇ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Object obj = this.ᲈᛵᲇᛶ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InvocationResult(invoked=");
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -653617257779200L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ ᛶᛴᛳᲇ() {
        this(null, false);
    }
}
