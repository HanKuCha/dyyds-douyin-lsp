package yyds;

import org.json.JSONException;
import org.json.JSONObject;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛶᛱ {
    public final long ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛷᲈᛸᲀ;
    public final String ᛸᛲᛵᲁ;
    public final String ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public final String ᲁᲈᛳᛸ;
    public final long ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲁᛶᛱ)) {
            return false;
        }
        ᛲᲁᛶᛱ r8 = (ᛲᲁᛶᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r8.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r8.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r8.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r8.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r8.ᲁᲈᲁᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r8.ᛸᛳᛱᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r8.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r8.ᛷᲈᛸᲀ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ, r8.ᲁᲈᛳᛸ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛴᛱᛲᛵ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.ᛲᛲᛸᲈ), 31, this.ᲁᲈᲁᛶ);
        String str = this.ᛸᛳᛱᛷ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ᲀᛵᛵᲁ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ᛷᲈᛸᲀ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ᲁᲈᛳᛸ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WardItem(id=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -423381240909824L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -423432780517376L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -423475730190336L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -423522974830592L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -423553039601664L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -423587399340032L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛲᛲᛸᲈ, -423647528882176L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲁᲈᲁᛶ, -423699068489728L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛳᛱᛷ, -423759198031872L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲀᛵᛵᲁ, -423827917508608L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛷᲈᛸᲀ, -423883752083456L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲁᲈᛳᛸ, ')');
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    public final JSONObject ᛶᛴᛵᲁ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Name.MARK, this.ᛶᛴᛵᲁ);
        jSONObject.put("category", this.ᲈᛵᲇᛶ);
        jSONObject.put("remark", this.ᲇᛲᛲᛳ);
        String str = this.ᛸᛲᛵᲁ;
        jSONObject.put("awemeId", str);
        String str2 = this.ᲇᛸᛵᛶ;
        jSONObject.put("cid", str2);
        jSONObject.put("text", this.ᛴᛱᛲᛵ);
        jSONObject.put("createTime", this.ᛲᛲᛸᲈ);
        jSONObject.put("saveTime", this.ᲁᲈᲁᛶ);
        String str3 = this.ᛸᛳᛱᛷ;
        if (str3 != null) {
            jSONObject.put("authorName", str3);
        }
        String str4 = this.ᲀᛵᛵᲁ;
        if (str4 != null) {
            jSONObject.put("authorAvatar", str4);
        }
        String str5 = this.ᛷᲈᛸᲀ;
        if (str5 != null) {
            jSONObject.put("authorUid", str5);
        }
        String str6 = this.ᲁᲈᛳᛸ;
        if (str6 != null) {
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "-1")) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "-1")) {
                        str6 = "video";
                    } else {
                        str6 = "comment";
                    }
                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "-1")) {
                    str6 = "video";
                } else {
                    str6 = "comment";
                }
            }
        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "-1") && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "-1")) {
            str6 = "user";
        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, "-1")) {
            str6 = "video";
        } else {
            str6 = "comment";
        }
        jSONObject.put("type", str6);
        return jSONObject;
    }

    public ᛲᲁᛶᛱ(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, String str7, String str8, String str9, String str10) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = str5;
        this.ᛴᛱᛲᛵ = str6;
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = j2;
        this.ᛸᛳᛱᛷ = str7;
        this.ᲀᛵᛵᲁ = str8;
        this.ᛷᲈᛸᲀ = str9;
        this.ᲁᲈᛳᛸ = str10;
    }
}
