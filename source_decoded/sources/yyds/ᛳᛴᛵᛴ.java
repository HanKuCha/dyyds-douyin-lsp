package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛵᛴ {
    public final File ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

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
        StringBuilder sb = new StringBuilder("TranscodeResult(file=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", durationMs=");
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛳᛴᛵᛴ(File file, long j) {
        this.ᛶᛴᛵᲁ = file;
        this.ᲈᛵᲇᛶ = j;
    }
}
