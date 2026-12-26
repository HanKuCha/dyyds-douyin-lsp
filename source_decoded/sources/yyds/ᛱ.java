package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᛱ extends ᛵᲇᛳᲀ {
    ᲀᲈᲈᲁ getLayoutDirection();

    default ᛸᛳᛸᛷ ᲀᛱᛶ(int i, int i2, Map map, ᲀᛸᲁᛱ r10) {
        return ᲀᛷᛲᲈ(i, i2, map, null, r10);
    }

    ᛸᛳᛸᛷ ᲀᛷᛲᲈ(int i, int i2, Map map, ᲁᛷᛸᲇ r4, ᲀᛸᲁᛱ r5);

    boolean ᲁᛱᲇᛳ();
}
