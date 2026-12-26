package yyds;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᛸᛴ {
    public final byte ᛲᛲᛸᲈ;
    public final byte ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛸᲁᛸᛴ(String str, String str2, boolean z, int i, String str3, int i2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = str3;
        this.ᛴᛱᛲᛵ = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        this.ᛲᛲᛸᲈ = ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "INT", false) ? (byte) 3 : (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "CHAR", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "CLOB", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "TEXT", false)) ? (byte) 2 : ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "BLOB", false) ? (byte) 5 : (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "REAL", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "FLOA", false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "DOUB", false)) ? (byte) 4 : (byte) 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ᛸᲁᛸᛴ) {
                boolean z = this.ᛸᛲᛵᲁ > 0;
                ᛸᲁᛸᛴ r9 = (ᛸᲁᛸᛴ) obj;
                byte b = r9.ᛴᛱᛲᛵ;
                if (z == (r9.ᛸᛲᛵᲁ > 0) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r9.ᛶᛴᛵᲁ) && this.ᲇᛲᛲᛳ == r9.ᲇᛲᛲᛳ) {
                    String str = r9.ᲇᛸᛵᛶ;
                    byte b2 = this.ᛴᛱᛲᛵ;
                    String str2 = this.ᲇᛸᛵᛶ;
                    if ((b2 != 1 || b != 2 || str2 == null || ᛱᛶᲀᲁ.ᲀᛵᛵᲁ(str2, str)) && ((b2 != 2 || b != 1 || str == null || ᛱᛶᲀᲁ.ᲀᛵᛵᲁ(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : ᛱᛶᲀᲁ.ᲀᛵᛵᲁ(str2, str))) && this.ᛲᛲᛸᲈ == r9.ᛲᛲᛸᲈ))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.ᛶᛴᛵᲁ.hashCode() * 31) + this.ᛲᛲᛸᲈ) * 31) + (this.ᲇᛲᛲᛳ ? 1231 : 1237)) * 31) + this.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append("',\n            |   type = '");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append("',\n            |   affinity = '");
        sb.append((int) this.ᛲᛲᛸᲈ);
        sb.append("',\n            |   notNull = '");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append("',\n            |   defaultValue = '");
        String str = this.ᲇᛸᛵᛶ;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲀᛳᲈ.ᲀᲈᛳᲁ(sb.toString()));
    }
}
