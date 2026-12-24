package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛷᛳᲇ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final Integer ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛲᛷᛳᲇ(String str, String str2, String str3, String str4, String str5, Integer num, ᛷᛲᲁᛶ r9, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327556225568768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327581995372544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327616355110912L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327672189685760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327723729293312L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = str5;
        this.ᛴᛱᛲᛵ = num;
        this.ᛲᛲᛸᲈ = r9;
        this.ᲁᲈᲁᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛷᛳᲇ)) {
            return false;
        }
        ᛲᛷᛳᲇ r3 = (ᛲᛷᛳᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ;
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 961), 31), 31), 29791);
        Integer num = this.ᛴᛱᛲᛵ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 29791;
        ᛷᛲᲁᛶ r3 = this.ᛲᛲᛸᲈ;
        return Boolean.hashCode(this.ᲁᲈᲁᛶ) + ((iHashCode + (r3 != null ? r3.hashCode() : 0)) * 29791);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328024377004032L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -328084506546176L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328131751186432L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328191880728576L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -328260600205312L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -328325024714752L);
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328393744191488L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328471053602816L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328556952948736L));
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328647147261952L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328733046607872L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328823240921088L));
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328883370463232L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328939205038080L));
        sb.append((Object) null);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-328999334580224L));
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲁᲈᲁᛶ, ')');
    }
}
