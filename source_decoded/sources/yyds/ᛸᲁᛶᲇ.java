package yyds;

import java.time.OffsetDateTime;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᛶᲇ extends ᛸᛶᲁᛲ {
    public final OffsetDateTime ᛴᛱᛲᛵ;

    public ᛸᲁᛶᲇ(String str) {
        this.ᛴᛱᛲᛵ = OffsetDateTime.parse(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ᛸᲁᛶᲇ) || (obj instanceof ᛵᛳᲇᛸ)) {
            return this.ᛴᛱᛲᛵ.compareTo(((ᛸᛶᲁᛲ) obj).ᲇᛸᛵᛶ().ᛴᛱᛲᛵ) == 0;
        }
        return false;
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return ᛸᲁᛶᲇ.class;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛵᛳᲇᛸ ᲁᲈᲁᛶ() {
        return new ᛵᛳᲇᛸ(this.ᛴᛱᛲᛵ.toString(), false);
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛸᲁᛶᲇ ᲇᛸᛵᛶ() {
        return this;
    }
}
