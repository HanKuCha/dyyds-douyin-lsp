package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᛶᲁᛵᛸ {
    Object ᛶᛴᛵᲁ(Object obj, ᛶᲀᲇᲁ r2);

    default ᛶᲁᛵᛸ ᲇᛲᛲᛳ(ᛶᲁᛵᛸ r2) {
        return r2 == ᲇᛲᲁᛸ.ᛶᛴᛵᲁ ? this : new ᛶᛸᲈᲇ(this, r2);
    }

    boolean ᲈᛵᲇᛶ(ᲀᛸᲁᛱ r1);
}
