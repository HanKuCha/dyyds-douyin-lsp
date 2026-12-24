package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲇᲁᲇ implements Serializable {

    @ᛲᛱᲀᛲ("path")
    private final String ᛲᛲᛸᲈ;

    @ᛲᛱᲀᛲ("key")
    private final String ᛴᛱᛲᛵ;

    @ᛲᛱᲀᛲ("sizeBytes")
    private final long ᛷᲈᛸᲀ;

    @ᛲᛱᲀᛲ("height")
    private final int ᛸᛳᛱᛷ;

    @ᛲᛱᲀᛲ("mime")
    private final String ᲀᛵᛵᲁ;

    @ᛲᛱᲀᛲ("addTime")
    private final long ᲁᲈᛳᛸ;

    @ᛲᛱᲀᛲ("width")
    private final int ᲁᲈᲁᛶ;

    public ᛷᲇᲁᲇ(String str, String str2, int i, int i2, String str3, long j, long j2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393335180201984L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393352360071168L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393373834907648L);
        this.ᛴᛱᛲᛵ = str;
        this.ᛲᛲᛸᲈ = str2;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = i2;
        this.ᲀᛵᛵᲁ = str3;
        this.ᛷᲈᛸᲀ = j;
        this.ᲁᲈᛳᛸ = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲇᲁᲇ)) {
            return false;
        }
        ᛷᲇᲁᲇ r8 = (ᛷᲇᲁᲇ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r8.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r8.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r8.ᛸᛳᛱᛷ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r8.ᲀᛵᛵᲁ) && this.ᛷᲈᛸᲀ == r8.ᛷᲈᛸᲀ && this.ᲁᲈᛳᛸ == r8.ᲁᲈᛳᛸ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲁᲈᛳᛸ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲀᛵᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛳᛱᛷ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, this.ᛴᛱᛲᛵ.hashCode() * 31, 31), 31), 31), 31), 31, this.ᛷᲈᛸᲀ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393511273861120L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -1393605763141632L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛲᛲᛸᲈ, -1393640122880000L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲁᲈᲁᛶ, -1393678777585664L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛳᛱᛷ, -1393721727258624L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲀᛵᛵᲁ, -1393756086996992L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛷᲈᛸᲀ, -1393811921571840L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲁᲈᛳᛸ, ')');
    }

    public final int ᛶᛴᛵᲁ() {
        return this.ᛸᛳᛱᛷ;
    }

    public final long ᛸᛲᛵᲁ() {
        return this.ᛷᲈᛸᲀ;
    }

    public final String ᲇᛲᛲᛳ() {
        return this.ᛲᛲᛸᲈ;
    }

    public final int ᲇᛸᛵᛶ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final String ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ;
    }

    public ᛷᲇᲁᲇ() {
        this(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393395309744128L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393399604711424L), 0, 0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1393403899678720L), 0L, 0L);
    }
}
