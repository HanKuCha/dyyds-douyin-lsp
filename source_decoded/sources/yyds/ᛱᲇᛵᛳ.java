package yyds;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᲇᛵᛳ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
        r3.ᛶᛱᛳᛸ(((AtomicInteger) obj).get());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r1) {
        try {
            return new AtomicInteger(r1.ᛳᲈᲁᛲ());
        } catch (NumberFormatException e) {
            throw new ᲁᛶᲇᛲ(e);
        }
    }
}
