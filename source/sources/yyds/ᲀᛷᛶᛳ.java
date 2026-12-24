package yyds;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛷᛶᛳ implements Serializable {
    public static final ᲀᛷᛶᛳ ᛸᛴᲈᛳ = new ᲀᛷᛶᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391982265503744L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1392016625242112L), Collections.singletonList(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1392038100078592L)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1392068164849664L), ᲀᛴᛶᛴ.ᲁᲈᲁᛶ, 65024);

    @ᛲᛱᲀᛲ("name")
    private final String ᛲᛲᛸᲈ;

    @ᛲᛱᲀᛲ("scheduledSendEnabled")
    private final Boolean ᛲᛴᲁᛷ;

    @ᛲᛱᲀᛲ(Name.MARK)
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("startTime")
    private final String ᛵᛷᛶ;

    @ᛲᛱᲀᛲ("imageMessages")
    private final List<ᛷᲇᲁᲇ> ᛵᲇᛴᲇ;

    @ᛲᛱᲀᛲ("hitokotoTemplate")
    private final String ᛶᛲᲁᲀ;

    @ᛲᛱᲀᛲ("useHitokoto")
    private final Boolean ᛷᲈᛸᲀ;

    @ᛲᛱᲀᛲ("delayEnd")
    private final long ᛸᛳᛱᛷ;

    @ᛲᛱᲀᛲ("endTime")
    private final String ᛸᛳᛶᲁ;

    @ᛲᛱᲀᛲ("randomMessages")
    private final List<String> ᲀᛵᛵᲁ;

    @ᛲᛱᲀᛲ("hitokotoFailStrategy")
    private final ᲀᛴᛶᛴ ᲁᛱᲇᛳ;

    @ᛲᛱᲀᛲ("contentMode")
    private final String ᲁᛵᲀᛵ;

    @ᛲᛱᲀᛲ("hitokotoCategories")
    private final List<String> ᲁᲈᛳᛸ;

    @ᛲᛱᲀᛲ("delayStart")
    private final long ᲁᲈᲁᛶ;

    @ᛲᛱᲀᛲ("scheduledSendTime")
    private final String ᲇᲈᛱᛵ;

    @ᛲᛱᲀᛲ("emojiMessages")
    private final List<ᛳᛵᛳ> ᲈᛶᛱᛳ;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ᲀᛷᛶᛳ(String str, String str2, List list, String str3, ᲀᛴᛶᛴ r24, int i) {
        Boolean bool = Boolean.FALSE;
        String str4 = (i & 1) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390753904857088L) : str;
        String str5 = (i & 2) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390758199824384L) : str2;
        int i2 = i & 16;
        ᛶᛳᛲᲇ r9 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        this(str4, str5, 2000L, 4000L, i2 != 0 ? r9 : list, bool, r9, (i & 128) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390762494791680L) : str3, (i & 256) != 0 ? ᲀᛴᛶᛴ.ᲁᲈᲁᛶ : r24, bool, null, null, null, null, null, null);
    }

    public static ᲀᛷᛶᛳ ᛶᛴᛵᲁ(ᲀᛷᛶᛳ r19, String str, long j, long j2, ArrayList arrayList, Boolean bool, List list, String str2, ᲀᛴᛶᛴ r29, Boolean bool2, String str3, String str4, String str5, String str6, List list2, List list3) {
        String str7 = r19.ᛴᛱᛲᛵ;
        r19.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390809739431936L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390822624333824L);
        return new ᲀᛷᛶᛳ(str7, str, j, j2, arrayList, bool, list, str2, r29, bool2, str3, str4, str5, str6, list2, list3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛷᛶᛳ)) {
            return false;
        }
        ᲀᛷᛶᛳ r8 = (ᲀᛷᛶᛳ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r8.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r8.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r8.ᛸᛳᛱᛷ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r8.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r8.ᛷᲈᛸᲀ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ, r8.ᲁᲈᛳᛸ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, r8.ᛶᛲᲁᲀ) && this.ᲁᛱᲇᛳ == r8.ᲁᛱᲇᛳ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛴᲁᛷ, r8.ᛲᛴᲁᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᲈᛱᛵ, r8.ᲇᲈᛱᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛵᛷᛶ, r8.ᛵᛷᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛶᲁ, r8.ᛸᛳᛶᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᛵᲀᛵ, r8.ᲁᛵᲀᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛶᛱᛳ, r8.ᲈᛶᛱᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛵᲇᛴᲇ, r8.ᛵᲇᛴᲇ);
    }

    public final int hashCode() {
        return ((((((((((((((((((((((ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᛴᛱᛲᛵ.hashCode() * 31, 31), 31, this.ᲁᲈᲁᛶ), 31, this.ᛸᛳᛱᛷ) + (this.ᲀᛵᛵᲁ == null ? 0 : this.ᲀᛵᛵᲁ.hashCode())) * 31) + (this.ᛷᲈᛸᲀ == null ? 0 : this.ᛷᲈᛸᲀ.hashCode())) * 31) + (this.ᲁᲈᛳᛸ == null ? 0 : this.ᲁᲈᛳᛸ.hashCode())) * 31) + (this.ᛶᛲᲁᲀ == null ? 0 : this.ᛶᛲᲁᲀ.hashCode())) * 31) + (this.ᲁᛱᲇᛳ == null ? 0 : this.ᲁᛱᲇᛳ.hashCode())) * 31) + (this.ᛲᛴᲁᛷ == null ? 0 : this.ᛲᛴᲁᛷ.hashCode())) * 31) + (this.ᲇᲈᛱᛵ == null ? 0 : this.ᲇᲈᛱᛵ.hashCode())) * 31) + (this.ᛵᛷᛶ == null ? 0 : this.ᛵᛷᛶ.hashCode())) * 31) + (this.ᛸᛳᛶᲁ == null ? 0 : this.ᛸᛳᛶᲁ.hashCode())) * 31) + (this.ᲁᛵᲀᛵ == null ? 0 : this.ᲁᛵᲀᛵ.hashCode())) * 31) + (this.ᲈᛶᛱᛳ == null ? 0 : this.ᲈᛶᛱᛳ.hashCode())) * 31) + (this.ᛵᲇᛴᲇ != null ? this.ᛵᲇᛴᲇ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390844099170304L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -1390904228712448L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛲᛲᛸᲈ, -1390938588450816L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲁᲈᲁᛶ, -1390998717992960L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛸᛳᛱᛷ, -1391050257600512L);
        sb.append(this.ᲀᛵᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391127567011840L));
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391191991521280L));
        sb.append(this.ᲁᲈᛳᛸ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391286480801792L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛲᲁᲀ, -1391372380147712L);
        sb.append(this.ᲁᛱᲇᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391475459362816L));
        sb.append(this.ᛲᛴᲁᛷ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391578538577920L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᲈᛱᛵ, -1391668732891136L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛵᛷᛶ, -1391724567465984L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛳᛶᲁ, -1391771812106240L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲁᛵᲀᛵ, -1391836236615680L);
        sb.append(this.ᲈᛶᛱᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1391909251059712L));
        sb.append(this.ᛵᲇᛴᲇ);
        sb.append(')');
        return sb.toString();
    }

    public final List ᛲᛲᛸᲈ() {
        return this.ᲁᲈᛳᛸ;
    }

    public final String ᛲᛴᲁᛷ() {
        return this.ᲇᲈᛱᛵ;
    }

    public final String ᛴᛱᛲᛵ() {
        return this.ᛸᛳᛶᲁ;
    }

    public final Boolean ᛵᛷᛶ() {
        return this.ᛷᲈᛸᲀ;
    }

    public final List ᛶᛲᲁᲀ() {
        return this.ᲀᛵᛵᲁ;
    }

    public final List ᛷᲈᛸᲀ() {
        return this.ᛵᲇᛴᲇ;
    }

    public final long ᛸᛲᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final String ᛸᛳᛱᛷ() {
        return this.ᛶᛲᲁᲀ;
    }

    public final String ᲀᛵᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final Boolean ᲁᛱᲇᛳ() {
        return this.ᛲᛴᲁᛷ;
    }

    public final String ᲁᲈᛳᛸ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final ᲀᛴᛶᛴ ᲁᲈᲁᛶ() {
        return this.ᲁᛱᲇᛳ;
    }

    public final long ᲇᛲᛲᛳ() {
        return this.ᛸᛳᛱᛷ;
    }

    public final List ᲇᛸᛵᛶ() {
        return this.ᲈᛶᛱᛳ;
    }

    public final String ᲇᲈᛱᛵ() {
        return this.ᛵᛷᛶ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᲁᛵᲀᛵ;
    }

    public ᲀᛷᛶᛳ(String str, String str2, long j, long j2, List list, Boolean bool, List list2, String str3, ᲀᛴᛶᛴ r13, Boolean bool2, String str4, String str5, String str6, String str7, List list3, List list4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390719545118720L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390732430020608L);
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = j2;
        this.ᲀᛵᛵᲁ = list;
        this.ᛷᲈᛸᲀ = bool;
        this.ᲁᲈᛳᛸ = list2;
        this.ᛶᛲᲁᲀ = str3;
        this.ᲁᛱᲇᛳ = r13;
        this.ᛲᛴᲁᛷ = bool2;
        this.ᲇᲈᛱᛵ = str4;
        this.ᛵᛷᛶ = str5;
        this.ᛸᛳᛶᲁ = str6;
        this.ᲁᛵᲀᛵ = str7;
        this.ᲈᛶᛱᛳ = list3;
        this.ᛵᲇᛴᲇ = list4;
    }

    public ᲀᛷᛶᛳ() {
        this(null, null, null, null, null, 65535);
    }
}
