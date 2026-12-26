package yyds;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛸᛵ implements ᲈᛲᲀᛱ {
    public final ᛶᛸᲀᲀ ᛶᛴᛵᲁ;

    public ᛴᛵᛸᛵ(ᛶᛸᲀᲀ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᲈᛲᲀᛱ
    public final Class ᛶᛴᛵᲁ() {
        return InputStream.class;
    }

    @Override // yyds.ᲈᛲᲀᛱ
    public final ᛷᛵᛳᲀ ᲈᛵᲇᛶ(Object obj) {
        return new ᛷᛲᛴᛵ((InputStream) obj, this.ᛶᛴᛵᲁ);
    }
}
