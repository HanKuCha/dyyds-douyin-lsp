package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛱᲀ {
    public static final ᛷᛵᛱᲀ ᛸᛲᛵᲁ = new ᛷᛵᛱᲀ(ᛷᲁ.ᲇᛲᛲᛳ, 17, 0);
    public final float ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛷᛵᛱᲀ(float f, int i, int i2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛵᛱᲀ)) {
            return false;
        }
        ᛷᛵᛱᲀ r5 = (ᛷᛵᛱᲀ) obj;
        float f = r5.ᛶᛴᛵᲁ;
        float f2 = ᛷᲁ.ᲈᛵᲇᛶ;
        return Float.compare(this.ᛶᛴᛵᲁ, f) == 0 && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        float f = ᛷᲁ.ᲈᛵᲇᛶ;
        return Integer.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        sb.append((Object) ᛷᲁ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ));
        sb.append(", trim=");
        String str2 = "Invalid";
        int i = this.ᲈᛵᲇᛶ;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(",mode=");
        int i2 = this.ᲇᛲᛲᛳ;
        if (i2 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
