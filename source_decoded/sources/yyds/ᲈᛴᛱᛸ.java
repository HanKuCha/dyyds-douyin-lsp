package yyds;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛱᛸ implements ᛱᲁᛱᛱ {
    public final Bitmap ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᲈᛴᛱᛸ) && this.ᛶᛴᛵᲁ.equals(((ᲈᛴᛱᛸ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "Static(bitmap=" + this.ᛶᛴᛵᲁ + ')';
    }

    public ᲈᛴᛱᛸ(Bitmap bitmap) {
        this.ᛶᛴᛵᲁ = bitmap;
    }
}
