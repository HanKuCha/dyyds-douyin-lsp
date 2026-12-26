package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛴᛵ {
    public final short ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛸᛴᛵ(int i, String str, String str2, String str3, boolean z) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲈᛸᛴᛵ)) {
            return false;
        }
        ᲈᛸᛴᛵ r3 = (ᲈᛸᛴᛵ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return (this.ᛸᛲᛵᲁ.hashCode() * this.ᲇᛲᛲᛳ.hashCode() * this.ᲈᛵᲇᛶ.hashCode()) + this.ᛶᛴᛵᲁ + (this.ᲇᛸᛵᛶ ? (short) 64 : (short) 0);
    }

    public final String toString() {
        return this.ᲈᛵᲇᛶ + "." + this.ᲇᛲᛲᛳ + this.ᛸᛲᛵᲁ + " (" + ((int) this.ᛶᛴᛵᲁ) + (this.ᲇᛸᛵᛶ ? " itf" : "") + ")";
    }
}
