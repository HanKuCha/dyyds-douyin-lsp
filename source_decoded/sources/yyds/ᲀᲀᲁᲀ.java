package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᲀᲀᲁᲀ {
    ᛱᲁᛴᲁ ᛶᛴᛵᲁ(ᛱᛲᛸᲁ r1, ᲁᛷᛸᛲ r2);

    default ᛱᲁᛴᲁ ᛸᛲᛵᲁ(Class cls, ᲁᛷᛸᛲ r2) {
        return ᲈᛵᲇᛶ(cls);
    }

    default ᛱᲁᛴᲁ ᲈᛵᲇᛶ(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
