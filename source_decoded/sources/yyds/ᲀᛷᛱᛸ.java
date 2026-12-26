package yyds;

import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛱᛸ extends ᛸᛶᲁᛲ {
    public static final ᲀᛷᛱᛸ ᛲᛲᛸᲈ = new ᲀᛷᛱᛸ((BigDecimal) null);
    public final BigDecimal ᛴᛱᛲᛵ;

    public ᲀᛷᛱᛸ(CharSequence charSequence) {
        this.ᛴᛱᛲᛵ = new BigDecimal(charSequence.toString());
    }

    public final boolean equals(Object obj) {
        ᲀᛷᛱᛸ r4;
        if (this == obj) {
            return true;
        }
        return ((obj instanceof ᲀᛷᛱᛸ) || (obj instanceof ᛵᛳᲇᛸ)) && (r4 = ((ᛸᛶᲁᛲ) obj).ᛸᛲᛵᲁ()) != ᛲᛲᛸᲈ && this.ᛴᛱᛲᛵ.compareTo(r4.ᛴᛱᛲᛵ) == 0;
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᲀᛷᛱᛸ ᛸᛲᛵᲁ() {
        return this;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return Number.class;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛵᛳᲇᛸ ᲁᲈᲁᛶ() {
        return new ᛵᛳᲇᛸ(this.ᛴᛱᛲᛵ.toString(), false);
    }

    public ᲀᛷᛱᛸ(BigDecimal bigDecimal) {
        this.ᛴᛱᛲᛵ = bigDecimal;
    }
}
