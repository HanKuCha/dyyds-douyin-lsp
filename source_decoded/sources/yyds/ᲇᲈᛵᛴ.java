package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᛵᛴ {
    public final ᛴᲀᛶᛷ ᛶᛴᛵᲁ;

    public static final Object ᛶᛴᛵᲁ(ᛴᲀᛶᛷ r5) {
        Object obj = r5.ᛲᛲᛸᲈ(null);
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof ᛸᛱᛴᛸ)) {
            r5.ᲀᛵᛵᲁ(null);
            return obj;
        }
        ᛸᛱᛴᛸ r1 = (ᛸᛱᛴᛸ) obj;
        if (r1.ᲁᲈᲁᛶ()) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("List is empty.");
            return null;
        }
        int i = r1.ᲈᛵᲇᛶ - 1;
        Object obj2 = r1.ᛴᛱᛲᛵ(i);
        r1.ᛷᲈᛸᲀ(i);
        if (r1.ᲁᲈᲁᛶ()) {
            r5.ᲀᛵᛵᲁ(null);
        }
        if (r1.ᲈᛵᲇᛶ == 1) {
            r5.ᲁᲈᛳᛸ(null, r1.ᲇᛸᛵᛶ());
        }
        return obj2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲇᲈᛵᛴ) {
            return this.ᛶᛴᛵᲁ.equals(((ᲇᲈᛵᛴ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.ᛶᛴᛵᲁ + ')';
    }
}
