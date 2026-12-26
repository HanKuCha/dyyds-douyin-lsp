package yyds;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᲁᲇ {
    public static final ᛱᛵᲁᲇ ᲇᛸᛵᛶ = new ᛱᛵᲁᲇ(0, 0, 0, 0);
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᛵᲁᲇ(int i, int i2, int i3, int i4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
    }

    public static ᛱᛵᲁᲇ ᛶᛴᛵᲁ(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? ᲇᛸᛵᛶ : new ᛱᛵᲁᲇ(i, i2, i3, i4);
    }

    public static ᛱᛵᲁᲇ ᲈᛵᲇᛶ(Insets insets) {
        return ᛶᛴᛵᲁ(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛱᛵᲁᲇ.class != obj.getClass()) {
            return false;
        }
        ᛱᛵᲁᲇ r5 = (ᛱᛵᲁᲇ) obj;
        return this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ && this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return (((((this.ᛶᛴᛵᲁ * 31) + this.ᲈᛵᲇᛶ) * 31) + this.ᲇᛲᛲᛳ) * 31) + this.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", top=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", right=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", bottom=");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, '}');
    }

    public final Insets ᲇᛲᛲᛳ() {
        return Insets.of(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
    }
}
