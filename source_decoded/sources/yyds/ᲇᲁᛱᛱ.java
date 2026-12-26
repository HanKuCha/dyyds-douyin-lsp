package yyds;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᛱᛱ {
    public final JSONObject ᛶᛴᛵᲁ;
    public final JSONObject ᲈᛵᲇᛶ;

    public ᲇᲁᛱᛱ(JSONObject jSONObject, JSONObject jSONObject2) {
        this.ᛶᛴᛵᲁ = jSONObject;
        this.ᲈᛵᲇᛶ = jSONObject2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲁᛱᛱ)) {
            return false;
        }
        ᲇᲁᛱᛱ r5 = (ᲇᲁᛱᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.ᛶᛴᛵᲁ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.ᲈᛵᲇᛶ;
        return iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        return "BackupContent(configData=" + this.ᛶᛴᛵᲁ + ", wardData=" + this.ᲈᛵᲇᛶ + ')';
    }
}
