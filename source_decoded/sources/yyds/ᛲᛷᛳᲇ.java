package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛳᲇ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final Integer ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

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
        StringBuilder sb = new StringBuilder("Config(title=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -328084506546176L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", customView=");
        sb.append((Object) null);
        sb.append(", positiveText=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -328260600205312L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -328325024714752L);
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", titleTextColor=");
        sb.append((Object) null);
        sb.append(", messageTextColor=");
        sb.append((Object) null);
        sb.append(", positiveTextColor=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", neutralTextColor=");
        sb.append((Object) null);
        sb.append(", negativeTextColor=");
        sb.append((Object) null);
        sb.append(", onPositive=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(", onNeutral=");
        sb.append((Object) null);
        sb.append(", onNegative=");
        sb.append((Object) null);
        sb.append(", cancelable=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲁᲈᲁᛶ, ')');
    }

    public ᛲᛷᛳᲇ(String str, String str2, String str3, String str4, String str5, Integer num, ᛷᛲᲁᛶ r9, boolean z) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = str5;
        this.ᛴᛱᛲᛵ = num;
        this.ᛲᛲᛸᲈ = r9;
        this.ᲁᲈᲁᛶ = z;
    }
}
