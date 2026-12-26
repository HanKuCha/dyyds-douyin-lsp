package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛷᛵ implements ᛸᲈᛳᛴ {
    public final ᛷᛳᲇᲁ ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᛷᛵᛷᛵ(long j, ᛷᛳᲇᲁ r3) {
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛷᛵᛷᛵ)) {
            return false;
        }
        ᛷᛵᛷᛵ r5 = (ᛷᛵᛷᛵ) obj;
        return r5.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    @Override // yyds.ᛸᲈᛳᛴ
    public final ᲁᲈᛱ ᛶᛴᛵᲁ(ᲀᛶᛵᲈ r4) {
        return new ᛴᲇᲈᲇ(this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r4), this.ᲈᛵᲇᛶ);
    }
}
