package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᛴᛱ {
    public static final ᲈᲁᛴᛱ ᛸᛲᛵᲁ = new ᲈᲁᛴᛱ(ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4278190080L), 0, 0.0f);
    public final long ᛶᛴᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᲈᲁᛴᛱ(long j, long j2, float f) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᲁᛴᛱ)) {
            return false;
        }
        ᲈᲁᛴᛱ r5 = (ᲈᲁᛴᛱ) obj;
        long j = r5.ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return Float.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        sb.append((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛶᛴᛵᲁ));
        sb.append(", offset=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲈᛵᲇᛶ));
        sb.append(", blurRadius=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}
