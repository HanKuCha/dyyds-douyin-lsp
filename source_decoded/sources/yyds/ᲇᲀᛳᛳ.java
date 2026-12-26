package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛳᛳ {
    public final long ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᲇᲀᛳᛳ(long j, long j2) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲀᛳᛳ)) {
            return false;
        }
        ᲇᲀᛳᛳ r8 = (ᲇᲀᛳᛳ) obj;
        return this.ᛶᛴᛵᲁ == r8.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r8.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemExtent(offset=");
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -1415063419752448L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
