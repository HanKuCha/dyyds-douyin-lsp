package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᲈᛶ {
    public final Context ᛶᛴᛵᲁ;
    public final ᛸᲈᛲᛶ ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final ᛵᲇᛳᲀ ᲈᛵᲇᛶ;

    public ᲀᛱᲈᛶ(Context context, ᛵᲇᛳᲀ r2, long j, ᛸᲈᛲᛶ r5) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = j;
        this.ᛸᛲᛵᲁ = r5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ᲀᛱᲈᛶ.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ᲀᛱᲈᛶ r5 = (ᲀᛱᲈᛶ) obj;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ)) {
            return false;
        }
        long j = r5.ᲇᛲᛲᛳ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, j) && this.ᛸᛲᛵᲁ.equals(r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return this.ᛸᛲᛵᲁ.hashCode() + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(iHashCode, 31, this.ᲇᛲᛲᛳ);
    }
}
