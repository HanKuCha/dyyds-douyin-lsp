package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛷᛶ {
    public final boolean ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛷᛸᛷᛶ(int i, boolean z, boolean z2) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛸᛷᛶ)) {
            return false;
        }
        ᛷᛸᛷᛶ r3 = (ᛷᛸᛷᛶ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.ᲈᛵᲇᛶ) + ((ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(38161, 31, this.ᛶᛴᛵᲁ)) * 31)) * 31) + 1231) * 31) + 2) * 31;
    }
}
