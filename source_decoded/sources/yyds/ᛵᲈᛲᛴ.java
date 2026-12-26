package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛲᛴ {
    public final String ᛶᛴᛵᲁ;
    public final ᛵᛲᛱᛴ ᲈᛵᲇᛶ;

    public ᛵᲈᛲᛴ(String str, ᛵᛲᛱᛴ r2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲈᛲᛴ)) {
            return false;
        }
        ᛵᲈᛲᛴ r5 = (ᛵᲈᛲᛴ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        String str = this.ᛶᛴᛵᲁ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ᛵᛲᛱᛴ r2 = this.ᲈᛵᲇᛶ;
        return iHashCode + (r2 != null ? r2.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.ᛶᛴᛵᲁ + ", action=" + this.ᲈᛵᲇᛶ + ')';
    }
}
