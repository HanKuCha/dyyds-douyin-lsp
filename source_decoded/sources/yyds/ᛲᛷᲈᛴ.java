package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲈᛴ {
    public final int ᛴᛱᛲᛵ;
    public final ᛵᛶᛲᛵ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final double ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ᛵᛶᛲᛵ ᲈᛵᲇᛶ;

    public ᛲᛷᲈᛴ(ᛵᛶᛲᛵ r3, ᛵᛶᛲᛵ r4, double d, int i, boolean z, int i2, int i3) {
        z = (i3 & 16) != 0 ? true : z;
        i2 = (i3 & 32) != 0 ? 1 : i2;
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = d;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛷᲈᛴ)) {
            return false;
        }
        ᛲᛷᲈᛴ r5 = (ᛲᛷᲈᛴ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && Double.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ;
    }

    public final int hashCode() {
        return ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛴᛱᛲᛵ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᛸᛲᛵᲁ) + ((Double.hashCode(this.ᲇᛲᛲᛳ) + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.ᲇᛸᛵᛶ);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ToneDeltaPair(roleA=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", roleB=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", delta=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", polarity=");
        String str2 = "NEARER";
        switch (this.ᛸᛲᛵᲁ) {
            case 1:
                str = "DARKER";
                break;
            case 2:
                str = "LIGHTER";
                break;
            case 3:
                str = "RELATIVE_DARKER";
                break;
            case 4:
                str = "RELATIVE_LIGHTER";
                break;
            case 5:
                str = "NEARER";
                break;
            case 6:
                str = "FARTHER";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", stayTogether=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", deltaConstraint=");
        int i = this.ᛴᛱᛲᛵ;
        if (i == 1) {
            str2 = "EXACT";
        } else if (i != 2) {
            str2 = i != 3 ? "null" : "FARTHER";
        }
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
