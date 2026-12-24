package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛶᛳᛱ {
    public final String ᛶᛴᛵᲁ;
    public final File ᲈᛵᲇᛶ;

    public ᛱᛶᛳᛱ(File file, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702975021944832L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703017971617792L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛶᛳᛱ)) {
            return false;
        }
        ᛱᛶᛳᛱ r3 = (ᛱᛶᛳᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703164000505856L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -703301439459328L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}
