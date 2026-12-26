package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᛷᲈ {
    public final long ᛶᛴᛵᲁ;
    public final byte[] ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᲁᛲᛷᲈ(long j, long j2, byte[] bArr) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛲᛷᲈ)) {
            return false;
        }
        ᲁᛲᛷᲈ r8 = (ᲁᛲᛷᲈ) obj;
        return this.ᛶᛴᛵᲁ == r8.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r8.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ);
        byte[] bArr = this.ᲇᛲᛲᛳ;
        return i + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JpegXmp(insertAt=");
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -732885174194176L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲈᛵᲇᛶ, -732949598703616L);
        sb.append(Arrays.toString(this.ᲇᛲᛲᛳ));
        sb.append(')');
        return sb.toString();
    }
}
