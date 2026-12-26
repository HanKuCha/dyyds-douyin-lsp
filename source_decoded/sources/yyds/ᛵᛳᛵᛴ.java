package yyds;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛵᛴ implements ᛸᛱᲀᲇ {
    public final ᲇᛴᛲᲇ ᛶᛴᛵᲁ;
    public Bitmap.Config ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public ᛵᛳᛵᛴ(ᲇᛴᛲᲇ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛵᛳᛵᛴ) {
            ᛵᛳᛵᛴ r4 = (ᛵᛳᛵᛴ) obj;
            if (this.ᲈᛵᲇᛶ == r4.ᲈᛵᲇᛶ && ᲀᛵᛴᛶ.ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ, r4.ᲇᛲᛲᛳ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.ᲈᛵᲇᛶ * 31;
        Bitmap.Config config = this.ᲇᛲᛲᛳ;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return ᛲᛶᛶᲁ.ᲇᛲᛲᛳ(this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛸᛱᲀᲇ
    public final void ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(this);
    }
}
