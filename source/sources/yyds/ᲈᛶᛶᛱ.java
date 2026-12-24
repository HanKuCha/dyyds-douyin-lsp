package yyds;

import java.io.Serializable;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛶᛶᛱ implements Serializable {

    @ᛲᛱᲀᛲ("avatar")
    private final String ᛲᛲᛸᲈ;

    @ᛲᛱᲀᛲ("loginUserId")
    private String ᛲᛴᲁᛷ;

    @ᛲᛱᲀᛲ(Name.MARK)
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("type")
    private final ᛵᛲᲈᲀ ᛶᛲᲁᲀ;

    @ᛲᛱᲀᛲ("continuousDays")
    private final int ᛷᲈᛸᲀ;

    @ᛲᛱᲀᛲ("uid")
    private final String ᛸᛳᛱᛷ;

    @ᛲᛱᲀᛲ("addTime")
    private final long ᲀᛵᛵᲁ;

    @ᛲᛱᲀᛲ("groupId")
    private final String ᲁᛱᲇᛳ;

    @ᛲᛱᲀᛲ("lastFireTime")
    private final long ᲁᲈᛳᛸ;

    @ᛲᛱᲀᛲ("nickname")
    private final String ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛶᛶᛱ(String str, String str2, String str3, String str4, long j, ᛵᛲᲈᲀ r22, String str5, int i) {
        this((i & 1) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394013785034752L) : str, (i & 2) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394018080002048L) : str2, (i & 4) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394022374969344L) : str3, (i & 8) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394026669936640L) : str4, (i & 16) != 0 ? 0L : j, 0, 0L, (i & 128) != 0 ? ᛵᛲᲈᲀ.ᲁᲈᲁᛶ : r22, (i & 256) != 0 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394030964903936L) : str5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394065324642304L));
    }

    public static ᲈᛶᛶᛱ ᛶᛴᛵᲁ(ᲈᛶᛶᛱ r16, int i, long j, String str, int i2) {
        String str2 = r16.ᛴᛱᛲᛵ;
        String str3 = r16.ᛲᛲᛸᲈ;
        String str4 = r16.ᲁᲈᲁᛶ;
        String str5 = r16.ᛸᛳᛱᛷ;
        long j2 = r16.ᲀᛵᛵᲁ;
        int i3 = (i2 & 32) != 0 ? r16.ᛷᲈᛸᲀ : i;
        long j3 = (i2 & 64) != 0 ? r16.ᲁᲈᛳᛸ : j;
        ᛵᛲᲈᲀ r11 = r16.ᛶᛲᲁᲀ;
        String str6 = (i2 & 256) != 0 ? r16.ᲁᛱᲇᛳ : str;
        String str7 = r16.ᛲᛴᲁᛷ;
        r16.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394069619609600L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394082504511488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394112569282560L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394151223988224L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394168403857408L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394189878693888L);
        return new ᲈᛶᛶᛱ(str2, str3, str4, str5, j2, i3, j3, r11, str6, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᛶᛶᛱ)) {
            return false;
        }
        ᲈᛶᛶᛱ r8 = (ᲈᛶᛶᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r8.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r8.ᲁᲈᲁᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r8.ᛸᛳᛱᛷ) && this.ᲀᛵᛵᲁ == r8.ᲀᛵᛵᲁ && this.ᛷᲈᛸᲀ == r8.ᛷᲈᛸᲀ && this.ᲁᲈᛳᛸ == r8.ᲁᲈᛳᛸ && this.ᛶᛲᲁᲀ == r8.ᛶᛲᲁᲀ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᛱᲇᛳ, r8.ᲁᛱᲇᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛴᲁᛷ, r8.ᛲᛴᲁᛷ);
    }

    public final int hashCode() {
        return ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᛱᲇᛳ, (this.ᛶᛲᲁᲀ.hashCode() + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛷᲈᛸᲀ, ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛳᛱᛷ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᛴᛱᛲᛵ.hashCode() * 31, 31), 31), 31), 31, this.ᲀᛵᛵᲁ), 31), 31, this.ᲁᲈᛳᛸ)) * 31, 31) + (this.ᛲᛴᲁᛷ == null ? 0 : this.ᛲᛴᲁᛷ.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394224238432256L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -1394280073007104L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛲᛲᛸᲈ, -1394323022680064L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲁᲈᲁᛶ, -1394374562287616L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛳᛱᛷ, -1394404627058688L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲀᛵᛵᲁ, -1394451871698944L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛷᲈᛸᲀ, -1394529181110272L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲁᲈᛳᛸ, -1394597900587008L);
        sb.append(this.ᛶᛲᲁᲀ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394632260325376L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲁᛱᲇᛳ, -1394679504965632L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛲᛴᲁᛷ, ')');
    }

    public final long ᛲᛲᛸᲈ() {
        return this.ᲁᲈᛳᛸ;
    }

    public final String ᛴᛱᛲᛵ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final String ᛷᲈᛸᲀ() {
        return this.ᛸᛳᛱᛷ;
    }

    public final int ᛸᛲᛵᲁ() {
        return this.ᛷᲈᛸᲀ;
    }

    public final String ᛸᛳᛱᛷ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final ᛵᛲᲈᲀ ᲀᛵᛵᲁ() {
        return this.ᛶᛲᲁᲀ;
    }

    public final void ᲁᲈᛳᛸ(String str) {
        this.ᛲᛴᲁᛷ = str;
    }

    public final String ᲁᲈᲁᛶ() {
        return this.ᛲᛴᲁᛷ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final String ᲇᛸᛵᛶ() {
        return this.ᲁᛱᲇᛳ;
    }

    public final long ᲈᛵᲇᛶ() {
        return this.ᲀᛵᛵᲁ;
    }

    public ᲈᛶᛶᛱ(String str, String str2, String str3, String str4, long j, int i, long j2, ᛵᛲᲈᲀ r12, String str5, String str6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393859166212096L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393872051113984L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393902115885056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393940770590720L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393957950459904L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393979425296384L);
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
        this.ᲁᲈᲁᛶ = str3;
        this.ᛸᛳᛱᛷ = str4;
        this.ᲀᛵᛵᲁ = j;
        this.ᛷᲈᛸᲀ = i;
        this.ᲁᲈᛳᛸ = j2;
        this.ᛶᛲᲁᲀ = r12;
        this.ᲁᛱᲇᛳ = str5;
        this.ᛲᛴᲁᛷ = str6;
    }

    public ᲈᛶᛶᛱ() {
        this(null, null, null, null, 0L, null, null, 1023);
    }
}
