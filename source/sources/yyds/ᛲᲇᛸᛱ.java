package yyds;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᲇᛸᛱ {
    public final Uri ᛶᛴᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᛲᲇᛸᛱ(Uri uri, String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914785629114368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914819988852736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914858643558400L);
        this.ᛶᛴᛵᲁ = uri;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲇᛸᛱ)) {
            return false;
        }
        ᛲᲇᛸᛱ r3 = (ᛲᲇᛸᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915043327152128L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-915150701334528L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -915202240942080L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}
