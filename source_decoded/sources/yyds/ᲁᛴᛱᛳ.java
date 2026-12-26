package yyds;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛱᛳ implements ᛷᲇᲀᲀ {
    public final String ᛲᛲᛸᲈ;
    public final ᛳᛷᲈᛵ ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public final ᛷᛷᛴᲈ ᲁᲈᲁᛶ;

    public ᲁᛴᛱᛳ(ᛳᛷᲈᛵ r2, Object obj, ᛷᛷᛴᲈ r4) {
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = obj.toString();
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r2.ᛶᛴᛵᲁ(obj, obj, r4).ᲇᛲᛲᛳ(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ᲁᛴᛱᛳ.class == obj.getClass()) {
            ᲁᛴᛱᛳ r5 = (ᲁᛴᛱᛳ) obj;
            if (this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ.equals(r5.ᛲᛲᛸᲈ) && Objects.equals(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ)) {
                return true;
            }
        }
        return false;
    }
}
