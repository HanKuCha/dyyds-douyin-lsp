package yyds;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᲇᛸ {
    public final ᲈᲇᛱᲈ ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final ᲈᲇᛱᲈ ᲈᛵᲇᛶ;
    public static final ᲈᲇᛱᲈ ᛸᛲᛵᲁ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":");
    public static final ᲈᲇᛱᲈ ᲇᛸᛵᛶ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":status");
    public static final ᲈᲇᛱᲈ ᛴᛱᛲᛵ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":method");
    public static final ᲈᲇᛱᲈ ᛲᛲᛸᲈ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":path");
    public static final ᲈᲇᛱᲈ ᲁᲈᲁᛶ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":scheme");
    public static final ᲈᲇᛱᲈ ᛸᛳᛱᛷ = ᛱᲈᛳᛲ.ᛷᲈᛸᲀ(":authority");

    public ᲇᛷᲇᛸ(String str, String str2) {
        Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ(str.getBytes(charset));
        r0.ᲁᲈᲁᛶ = str;
        ᲈᲇᛱᲈ r4 = new ᲈᲇᛱᲈ(str2.getBytes(charset));
        r4.ᲁᲈᲁᛶ = str2;
        this(r0, r4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛷᲇᛸ)) {
            return false;
        }
        ᲇᛷᲇᛸ r5 = (ᲇᛷᲇᛸ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.ᛷᲈᛸᲀ() + ": " + this.ᲈᛵᲇᛶ.ᛷᲈᛸᲀ();
    }

    public ᲇᛷᲇᛸ(ᲈᲇᛱᲈ r1, ᲈᲇᛱᲈ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r2.ᲈᛵᲇᛶ() + r1.ᲈᛵᲇᛶ() + 32;
    }

    public ᲇᛷᲇᛸ(String str, ᲈᲇᛱᲈ r4) {
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ(str.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r0.ᲁᲈᲁᛶ = str;
        this(r4, r0);
    }
}
