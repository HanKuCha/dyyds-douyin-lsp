package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᛶ {
    public final Integer ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public ᛱᛱᛶ(Integer num, Object obj) {
        this.ᛶᛴᛵᲁ = num;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛱᛶ)) {
            return false;
        }
        ᛱᛱᛶ r3 = (ᛱᛱᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.ᛶᛴᛵᲁ.hashCode() * 31;
        Object obj = this.ᲈᛵᲇᛶ;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.ᛶᛴᛵᲁ + ", right=" + this.ᲈᛵᲇᛶ + ')';
    }
}
