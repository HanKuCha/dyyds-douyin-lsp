package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛸ {
    public final long ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛴᛸ)) {
            return false;
        }
        ᛳᛴᛸ r5 = (ᛳᛴᛸ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ.equals(r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SourceInfo(durationMs=");
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -426834394615808L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛳᛴᛸ(long j, String str) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = str;
    }
}
