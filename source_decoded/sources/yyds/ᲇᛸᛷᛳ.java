package yyds;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛷᛳ implements ᲀᛱᲀᲀ {
    public final Object ᲈᛵᲇᛶ;

    public ᲇᛸᛷᛳ(Object obj) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(obj, "Argument must not be null");
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᲇᛸᛷᛳ) {
            return this.ᲈᛵᲇᛶ.equals(((ᲇᛸᛷᛳ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.ᲈᛵᲇᛶ + '}';
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        messageDigest.update(this.ᲈᛵᲇᛶ.toString().getBytes(ᲀᛱᲀᲀ.ᛶᛴᛵᲁ));
    }
}
