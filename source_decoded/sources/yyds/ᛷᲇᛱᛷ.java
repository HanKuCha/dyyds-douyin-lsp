package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛱᛷ {
    public final int ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᛷᲇᛱᛷ(int i, long j) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲇᛱᛷ)) {
            return false;
        }
        ᛷᲇᛱᛷ r6 = (ᛷᲇᛱᛷ) obj;
        return this.ᛶᛴᛵᲁ == r6.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r6.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (Integer.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(pid=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -651100406943744L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
