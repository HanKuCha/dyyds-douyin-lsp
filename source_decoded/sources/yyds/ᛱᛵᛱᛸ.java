package yyds;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛱᛸ {
    public final ᲈᲁᲈᲁ ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᛱᛵᛱᛸ(Rect rect, float f) {
        this.ᛶᛴᛵᲁ = new ᲈᲁᲈᲁ(rect.left, rect.top, rect.right, rect.bottom);
        this.ᲈᛵᲇᛶ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ᛱᛵᛱᛸ.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ᛱᛵᛱᛸ r3 = (ᛱᛵᛱᛸ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics(_bounds=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", density=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final Rect ᛶᛴᛵᲁ() {
        ᲈᲁᲈᲁ r4 = this.ᛶᛴᛵᲁ;
        return new Rect(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, r4.ᲇᛲᛲᛳ, r4.ᛸᛲᛵᲁ);
    }
}
