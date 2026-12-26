package yyds;

import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᛸᛲ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) throws IOException {
        UUID uuid = (UUID) obj;
        r1.ᲇᲀᛴᛸ(uuid == null ? null : uuid.toString());
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r5) throws IOException {
        if (r5.ᛷᲀᛴᛱ() == 9) {
            r5.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r5.ᛵᛸᛵᛴ();
        try {
            return UUID.fromString(str);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Failed parsing '", str, "' as UUID; at path ");
            sb.append(r5.ᛲᛴᲁᛷ(true));
            throw new ᲁᛶᲇᛲ(sb.toString(), e);
        }
    }
}
