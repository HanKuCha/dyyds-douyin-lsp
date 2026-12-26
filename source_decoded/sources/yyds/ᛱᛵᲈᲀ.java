package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᲈᲀ {
    public final float ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final ᛱᲁᛲᛱ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᛵᲈᲀ(ᛱᲁᛲᛱ r1, int i, int i2, int i3, int i4, float f, float f2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = i3;
        this.ᲇᛸᛵᛶ = i4;
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛱᛵᲈᲀ) {
            ᛱᛵᲈᲀ r4 = (ᛱᛵᲈᲀ) obj;
            if (this.ᛶᛴᛵᲁ == r4.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r4.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r4.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r4.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r4.ᲇᛸᛵᛶ && Float.compare(this.ᛴᛱᛲᛵ, r4.ᛴᛱᛲᛵ) == 0 && Float.compare(this.ᛲᛲᛸᲈ, r4.ᛲᛲᛸᲈ) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛲᛲᛸᲈ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", startIndex=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", endIndex=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", startLineIndex=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", endLineIndex=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", top=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", bottom=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᛲᛲᛸᲈ, ')');
    }

    public final int ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = this.ᲈᛵᲇᛶ;
        return ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, i3, i2) - i3;
    }
}
