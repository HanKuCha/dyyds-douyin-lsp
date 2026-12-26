package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛸᛳ {
    public final View ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᲇᛸᛳ)) {
            return false;
        }
        ᲀᲇᛸᛳ r3 = (ᲀᲇᛸᛳ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31, this.ᲇᛲᛲᛳ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchRow(view=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", originalVisibility=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -361160049692672L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲇᛲᛲᛳ, -361215884267520L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛸᛲᛵᲁ, ')');
    }

    public ᲀᲇᛸᛳ(View view, int i, boolean z, String str) {
        this.ᛶᛴᛵᲁ = view;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = str;
    }
}
