package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲁᲁᲈ {
    public final int ᛶᛴᛵᲁ;
    public final byte ᛸᛲᛵᲁ;
    public final byte[] ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲁᲁᲁᲈ(int i, int i2, int i3, byte[] bArr) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1426015586357248L);
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = bArr;
        this.ᛸᛲᛵᲁ = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᲁᲁᲈ)) {
            return false;
        }
        ᲁᲁᲁᲈ r3 = (ᲁᲁᲁᲈ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛸᛲᛵᲁ) + ((Arrays.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1426084305833984L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1426161615245312L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -1426204564918272L);
        sb.append(Arrays.toString(this.ᲇᛲᛲᛳ));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1426251809558528L));
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}
