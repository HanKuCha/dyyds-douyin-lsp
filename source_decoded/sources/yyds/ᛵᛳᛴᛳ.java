package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛴᛳ {
    public ᛷᛲᛸᛳ ᛴᛱᛲᛵ;
    public final ᲀᛳᛱᲈ ᛶᛴᛵᲁ;
    public final ᛴᲇᛴᲇ ᛸᛲᛵᲁ;
    public final ᛱᛳᛸᲈ ᲇᛲᛲᛳ;
    public final ᛴᛳᛳᛵ ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛵᛳᛴᛳ(ᛲᛷᛷᲈ r2) {
        ᲀᛳᛱᲈ r0 = (ᲀᛳᛱᲈ) r2.ᛲᛲᛸᲈ;
        if (r0 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("url == null");
            throw null;
        }
        this.ᛶᛴᛵᲁ = r0;
        this.ᲈᛵᲇᛶ = (String) r2.ᲁᲈᲁᛶ;
        ᲇᛳᛵᛶ r1 = (ᲇᛳᛵᛶ) r2.ᛸᛳᛱᛷ;
        r1.getClass();
        this.ᲇᛲᛲᛳ = ᛸᲁᛴᛵ.ᛴᛱᛲᛵ(r1);
        this.ᛸᛲᛵᲁ = (ᛴᲇᛴᲇ) r2.ᲀᛵᛵᲁ;
        this.ᲇᛸᛵᛶ = (ᛴᛳᛳᛵ) r2.ᛷᲈᛸᲀ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", url=");
        sb.append(this.ᛶᛴᛵᲁ);
        ᛱᛳᛸᲈ r1 = this.ᲇᛲᛲᛳ;
        if (r1.size() != 0) {
            sb.append(", headers=[");
            Iterator it = r1.iterator();
            int i = 0;
            while (true) {
                ᲈᛴᛸᲀ r3 = (ᲈᛴᛸᲀ) it;
                if (!r3.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = r3.next();
                int i2 = i + 1;
                if (i < 0) {
                    ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                    throw null;
                }
                ᲇᲀᛶᛲ r4 = (ᲇᲀᛶᛲ) next;
                String str = (String) r4.ᛴᛱᛲᛵ;
                String str2 = (String) r4.ᛲᛲᛸᲈ;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (ᛷᲇᛱᛳ.ᲀᛵᛵᲁ(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
        }
        ᛴᛳᛳᛵ r2 = ᛴᛳᛳᛵ.ᛷᲈᛸᲀ;
        ᛴᛳᛳᛵ r6 = this.ᲇᛸᛵᛶ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6, r2)) {
            sb.append(", tags=");
            sb.append(r6);
        }
        sb.append('}');
        return sb.toString();
    }

    public final ᛲᛷᛷᲈ ᛶᛴᛵᲁ() {
        ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ(false);
        r0.ᛲᛲᛸᲈ = this.ᛶᛴᛵᲁ;
        r0.ᲁᲈᲁᛶ = this.ᲈᛵᲇᛶ;
        r0.ᲀᛵᛵᲁ = this.ᛸᛲᛵᲁ;
        r0.ᛷᲈᛸᲀ = this.ᲇᛸᛵᛶ;
        r0.ᛸᛳᛱᛷ = ᛸᲁᛴᛵ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ);
        return r0;
    }
}
