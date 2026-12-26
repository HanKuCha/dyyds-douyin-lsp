package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛴᛷ {
    public byte ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof ᲀᛴᛴᛷ)) {
                return false;
            }
            ᲀᛴᛴᛷ r4 = (ᲀᛴᛴᛷ) obj;
            byte b = this.ᛶᛴᛵᲁ;
            if (b != r4.ᛶᛴᛵᲁ) {
                return false;
            }
            if (b != 8 || Math.abs(this.ᛸᛲᛵᲁ - this.ᲈᛵᲇᛶ) != 1 || this.ᛸᛲᛵᲁ != r4.ᲈᛵᲇᛶ || this.ᲈᛵᲇᛶ != r4.ᛸᛲᛵᲁ) {
                if (this.ᛸᛲᛵᲁ != r4.ᛸᛲᛵᲁ || this.ᲈᛵᲇᛶ != r4.ᲈᛵᲇᛶ) {
                    return false;
                }
                Object obj2 = this.ᲇᛲᛲᛳ;
                Object obj3 = r4.ᲇᛲᛲᛳ;
                if (obj2 != null) {
                    if (!obj2.equals(obj3)) {
                        return false;
                    }
                } else if (obj3 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.ᛶᛴᛵᲁ * 31) + this.ᲈᛵᲇᛶ) * 31) + this.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        byte b = this.ᛶᛴᛵᲁ;
        if (b == 1) {
            str = "add";
        } else if (b == 2) {
            str = "rm";
        } else if (b != 4) {
            str = b != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append("c:");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(",p:");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append("]");
        return sb.toString();
    }
}
