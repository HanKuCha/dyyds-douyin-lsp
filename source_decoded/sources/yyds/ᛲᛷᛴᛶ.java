package yyds;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛴᛶ implements ᲀᛱᲀᲀ {
    public final ᛸᲁᛳᲇ ᲈᛵᲇᛶ = new ᛸᲁᛳᲇ(0);

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᛷᛴᛶ) {
            return this.ᲈᛵᲇᛶ.equals(((ᛲᛷᛴᛶ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.ᲈᛵᲇᛶ + '}';
    }

    public final Object ᲇᛲᛲᛳ(ᛸᲈᛴᛸ r2) {
        ᛸᲁᛳᲇ r1 = this.ᲈᛵᲇᛶ;
        return r1.containsKey(r2) ? r1.get(r2) : r2.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            ᛸᲁᛳᲇ r1 = this.ᲈᛵᲇᛶ;
            if (i >= r1.ᲁᲈᲁᛶ) {
                return;
            }
            ᛸᲈᛴᛸ r2 = (ᛸᲈᛴᛸ) r1.ᛴᛱᛲᛵ(i);
            Object obj = this.ᲈᛵᲇᛶ.ᲀᛵᛵᲁ(i);
            ᛲᛳᲁᛱ r3 = r2.ᲈᛵᲇᛶ;
            if (r2.ᛸᛲᛵᲁ == null) {
                r2.ᛸᛲᛵᲁ = r2.ᲇᛲᛲᛳ.getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ);
            }
            r3.ᲇᛲᛲᛳ(r2.ᛸᛲᛵᲁ, obj, messageDigest);
            i++;
        }
    }
}
