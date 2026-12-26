package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᲈᛶ {
    public final long ᛶᛴᛵᲁ;

    public static final boolean ᛶᛴᛵᲁ(long j, long j2) {
        return j == j2;
    }

    public static final long ᲇᛲᛲᛳ(long j, long j2) {
        return (((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final long ᲈᛵᲇᛶ(long j, long j2) {
        return (((long) (((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛷᲀᲈᛶ) {
            return this.ᛶᛴᛵᲁ == ((ᛷᲀᲈᛶ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.ᛶᛴᛵᲁ;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, (int) (j & 4294967295L), ')');
    }
}
