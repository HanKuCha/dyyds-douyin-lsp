package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᲈᛶ implements Serializable {
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;

    public ᲈᛵᲈᛶ(String str, String str2, String str3) {
        if (str2 == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Local part not allowed to be null");
            throw null;
        }
        this.ᛴᛱᛲᛵ = str == null ? "" : str;
        this.ᛲᛲᛸᲈ = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ᲈᛵᲈᛶ)) {
            return false;
        }
        ᲈᛵᲈᛶ r4 = (ᲈᛵᲈᛶ) obj;
        return this.ᛲᛲᛸᲈ.equals(r4.ᛲᛲᛸᲈ) && this.ᛴᛱᛲᛵ.equals(r4.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() ^ this.ᛲᛲᛸᲈ.hashCode();
    }

    public final String toString() {
        String str = this.ᛴᛱᛲᛵ;
        boolean zEquals = str.equals("");
        String str2 = this.ᛲᛲᛸᲈ;
        if (zEquals) {
            return str2;
        }
        StringBuffer stringBuffer = new StringBuffer("{");
        stringBuffer.append(str);
        stringBuffer.append("}");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }
}
