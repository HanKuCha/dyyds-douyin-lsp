package yyds;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᲈᛴ {
    public final byte ᛶᛴᛵᲁ;
    public final Point ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲀᛶᲈᛴ(int i, int i2, Point point) {
        int i3 = point.x;
        int i4 = point.y;
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = new Point(i3, i4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᲀᛶᲈᛴ)) {
            return false;
        }
        ᲀᛶᲈᛴ r3 = (ᲀᛶᲈᛴ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + (((this.ᛶᛴᛵᲁ * 31) + this.ᲈᛵᲇᛶ) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        byte b = this.ᛶᛴᛵᲁ;
        if (b == 0) {
            str = "TopLeft";
        } else if (b == 1) {
            str = "TopRight";
        } else if (b != 2) {
            str = b != 3 ? "Invalid" : "BottomLeft";
        } else {
            str = "BottomRight";
        }
        sb.append(str);
        sb.append(", radius=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", center=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append('}');
        return sb.toString();
    }
}
