package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛷᲁ {
    public final File ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᛷᲁ)) {
            return false;
        }
        ᛵᛶᛷᲁ r3 = (ᛵᛶᛷᲁ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileItem(file=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", isDirectory=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛵᛶᛷᲁ(File file, boolean z) {
        this.ᛶᛴᛵᲁ = file;
        this.ᲈᛵᲇᛶ = z;
    }
}
