package yyds;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᛸᲁ implements ᲀᛱᲀᲀ {
    public final ᲀᛱᲀᲀ ᲇᛲᛲᛳ;
    public final ᲀᛱᲀᲀ ᲈᛵᲇᛶ;

    public ᛵᲇᛸᲁ(ᲀᛱᲀᲀ r1, ᲀᛱᲀᲀ r2) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᛵᲇᛸᲁ) {
            ᛵᲇᛸᲁ r4 = (ᛵᲇᛸᲁ) obj;
            if (this.ᲈᛵᲇᛶ.equals(r4.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r4.ᲇᛲᛲᛳ)) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + (this.ᲈᛵᲇᛶ.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.ᲈᛵᲇᛶ + ", signature=" + this.ᲇᛲᛲᛳ + '}';
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(messageDigest);
        this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(messageDigest);
    }
}
