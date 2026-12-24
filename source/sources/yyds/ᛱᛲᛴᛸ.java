package yyds;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛲᛴᛸ {
    public final JSONObject ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᛲᛴᛸ(JSONObject jSONObject, int i, int i2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-608958187835392L);
        this.ᛶᛴᛵᲁ = jSONObject;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛲᛴᛸ)) {
            return false;
        }
        ᛱᛲᛴᛸ r3 = (ᛱᛲᛴᛸ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-609001137508352L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-609074151952384L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -609129986527232L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}
