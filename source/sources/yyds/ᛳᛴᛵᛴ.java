package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛴᛵᛴ {
    public final File ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᛳᛴᛵᛴ(File file, long j) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-670625328271360L);
        this.ᛶᛴᛵᲁ = file;
        this.ᲈᛵᲇᛶ = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛴᛵᛴ)) {
            return false;
        }
        ᛳᛴᛵᛴ r3 = (ᛳᛴᛵᛴ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-670668277944320L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-670762767224832L));
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
