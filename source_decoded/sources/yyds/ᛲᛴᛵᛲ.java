package yyds;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛵᛲ {
    public final InetAddress ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᛲᛴᛵᛲ(String str, InetAddress inetAddress) {
        this.ᛶᛴᛵᲁ = inetAddress;
        String str2 = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(str);
        if (str2 != null) {
            this.ᲈᛵᲇᛶ = str2;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("unexpected hostname: ".concat(str));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛲᛴᛵᛲ)) {
            return false;
        }
        ᛲᛴᛵᛲ r3 = (ᛲᛴᛵᛲ) obj;
        return r3.ᲈᛵᲇᛶ.equals(this.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode() + (this.ᲈᛵᲇᛶ.hashCode() * 31);
    }

    public final String toString() {
        return this.ᲈᛵᲇᛶ + '/' + this.ᛶᛴᛵᲁ.getHostAddress();
    }
}
