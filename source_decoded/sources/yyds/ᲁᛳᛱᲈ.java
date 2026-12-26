package yyds;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛱᲈ {
    public String ᛶᛴᛵᲁ;
    public List ᲇᛲᛲᛳ;
    public String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛳᛱᲈ)) {
            return false;
        }
        ᲁᛳᛱᲈ r5 = (ᲁᛳᛱᲈ) obj;
        return Objects.equals(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && Objects.equals(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && Objects.equals(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return Objects.hash(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ);
    }
}
