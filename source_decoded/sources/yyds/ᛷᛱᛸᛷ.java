package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛸᛷ {
    public final int ᛶᛴᛵᲁ;
    public final ᲁᲀᛵᲀ ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᛷᛱᛸᛷ(int i, long j, int i2, ᲁᲀᛵᲀ r5) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = r5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛱᛸᛷ)) {
            return false;
        }
        ᛷᛱᛸᛷ r5 = (ᛷᛱᛸᛷ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int i = (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ)) * 31;
        ᲁᲀᛵᲀ r4 = this.ᛸᛲᛵᲁ;
        return i + (r4 == null ? 0 : r4.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ContentCaptureEvent(id=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", timestamp=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", type=");
        int i = this.ᲇᛲᛲᛳ;
        if (i != 1) {
            str = i != 2 ? "null" : "VIEW_DISAPPEAR";
        } else {
            str = "VIEW_APPEAR";
        }
        sb.append(str);
        sb.append(", structureCompat=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }
}
