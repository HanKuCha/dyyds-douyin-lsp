package yyds;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛶᛴᛵ {
    public final String ᛶᛴᛵᲁ;
    public final Bitmap ᲈᛵᲇᛶ;

    public ᛳᛶᛴᛵ(Bitmap bitmap, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828297872674816L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛶᛴᛵ)) {
            return false;
        }
        ᛳᛶᛴᛵ r5 = (ᛳᛶᛴᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        Bitmap bitmap = this.ᲈᛵᲇᛶ;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828375182086144L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -828465376399360L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}
