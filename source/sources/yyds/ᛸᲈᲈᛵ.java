package yyds;

import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲈᲈᛵ {

    @ᛲᛱᲀᛲ("creator_uid")
    private final Integer ᛲᛲᛸᲈ;

    @ᛲᛱᲀᛲ("creator")
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("uuid")
    private final String ᛶᛴᛵᲁ;

    @ᛲᛱᲀᛲ(Name.LENGTH)
    private final Integer ᛷᲈᛸᲀ;

    @ᛲᛱᲀᛲ("from")
    private final String ᛸᛲᛵᲁ;

    @ᛲᛱᲀᛲ("commit_from")
    private final String ᛸᛳᛱᛷ;

    @ᛲᛱᲀᛲ("created_at")
    private final String ᲀᛵᛵᲁ;

    @ᛲᛱᲀᛲ("reviewer")
    private final Integer ᲁᲈᲁᛶ;

    @ᛲᛱᲀᛲ("type")
    private final String ᲇᛲᛲᛳ;

    @ᛲᛱᲀᛲ("from_who")
    private final String ᲇᛸᛵᛶ;

    @ᛲᛱᲀᛲ("hitokoto")
    private final String ᲈᛵᲇᛶ;

    public ᛸᲈᲈᛵ() {
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654386056925184L);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654390351892480L);
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654394646859776L);
        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654398941827072L);
        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654403236794368L);
        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654407531761664L);
        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654411826728960L);
        String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654416121696256L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = str5;
        this.ᛴᛱᛲᛵ = str6;
        this.ᛲᛲᛸᲈ = 0;
        this.ᲁᲈᲁᛶ = 0;
        this.ᛸᛳᛱᛷ = str7;
        this.ᲀᛵᛵᲁ = str8;
        this.ᛷᲈᛸᲀ = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᲈᲈᛵ)) {
            return false;
        }
        ᛸᲈᲈᛵ r5 = (ᛸᲈᲈᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r5.ᛸᛳᛱᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r5.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r5.ᛷᲈᛸᲀ);
    }

    public final int hashCode() {
        return ((((((((((((((((((((this.ᛶᛴᛵᲁ == null ? 0 : this.ᛶᛴᛵᲁ.hashCode()) * 31) + (this.ᲈᛵᲇᛶ == null ? 0 : this.ᲈᛵᲇᛶ.hashCode())) * 31) + (this.ᲇᛲᛲᛳ == null ? 0 : this.ᲇᛲᛲᛳ.hashCode())) * 31) + (this.ᛸᛲᛵᲁ == null ? 0 : this.ᛸᛲᛵᲁ.hashCode())) * 31) + (this.ᲇᛸᛵᛶ == null ? 0 : this.ᲇᛸᛵᛶ.hashCode())) * 31) + (this.ᛴᛱᛲᛵ == null ? 0 : this.ᛴᛱᛲᛵ.hashCode())) * 31) + (this.ᛲᛲᛸᲈ == null ? 0 : this.ᛲᛲᛸᲈ.hashCode())) * 31) + (this.ᲁᲈᲁᛶ == null ? 0 : this.ᲁᲈᲁᛶ.hashCode())) * 31) + (this.ᛸᛳᛱᛷ == null ? 0 : this.ᛸᛳᛱᛷ.hashCode())) * 31) + (this.ᲀᛵᛵᲁ == null ? 0 : this.ᲀᛵᛵᲁ.hashCode())) * 31) + (this.ᛷᲈᛸᲀ != null ? this.ᛷᲈᛸᲀ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654420416663552L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -654519200911360L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -654570740518912L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -654605100257280L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -654639459995648L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -654686704635904L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -654733949276160L);
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654794078818304L));
        sb.append(this.ᲁᲈᲁᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654845618425856L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛳᛱᛷ, -654905747968000L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲀᛵᛵᲁ, -654961582542848L);
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(')');
        return sb.toString();
    }

    public final String ᛴᛱᛲᛵ() {
        return this.ᛶᛴᛵᲁ;
    }

    public final String ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final String ᛸᛲᛵᲁ() {
        return this.ᲈᛵᲇᛶ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᲇᛸᛵᛶ;
    }

    public final String ᲇᛸᛵᛶ() {
        return this.ᲇᛲᛲᛳ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᛸᛲᛵᲁ;
    }
}
