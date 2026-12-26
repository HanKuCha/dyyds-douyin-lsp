package yyds;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲈᲇ {
    public final Uri ᛶᛴᛵᲁ;
    public final ᛲᲇᛸᛱ ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᲇᲈᲇ)) {
            return false;
        }
        ᲁᲇᲈᲇ r3 = (ᲁᲇᲈᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "OpenedFileDocument(uri=" + this.ᛶᛴᛵᲁ + ", mapping=" + this.ᲈᛵᲇᛶ + ')';
    }

    public ᲁᲇᲈᲇ(Uri uri, ᛲᲇᛸᛱ r4) {
        this.ᛶᛴᛵᲁ = uri;
        this.ᲈᛵᲇᛶ = r4;
    }
}
