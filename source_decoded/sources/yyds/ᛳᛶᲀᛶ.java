package yyds;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲀᛶ {
    public final JSONObject ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛶᲀᛶ)) {
            return false;
        }
        ᛳᛶᲀᛶ r3 = (ᛳᛶᲀᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedJson(json=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", byteCount=");
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛳᛶᲀᛶ(JSONObject jSONObject, long j) {
        this.ᛶᛴᛵᲁ = jSONObject;
        this.ᲈᛵᲇᛶ = j;
    }
}
