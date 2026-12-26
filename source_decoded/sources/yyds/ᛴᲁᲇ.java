package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᲇ {
    public static final /* synthetic */ int ᲇᛲᛲᛳ = 0;
    public static final long ᲈᛵᲇᛶ = ᛶᛱᛱᛸ.ᲇᛲᛲᛳ(0, 0);
    public final long ᛶᛴᛵᲁ;

    public /* synthetic */ ᛴᲁᲇ(long j) {
        this.ᛶᛴᛵᲁ = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛴᲁᲇ) {
            return this.ᛶᛴᛵᲁ == ((ᛴᲁᲇ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextRange(");
        long j = this.ᛶᛴᛵᲁ;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, (int) (j & 4294967295L), ')');
    }
}
