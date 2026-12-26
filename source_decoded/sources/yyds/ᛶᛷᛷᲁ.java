package yyds;

import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛷᲁ extends ᛲᲁᛵᲈ {
    public static final ᛶᛴᛲᛶ ᲈᛵᲇᛶ = new ᛶᛴᛲᛶ();
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ;

    public ᛶᛷᛷᲁ(ᛲᲁᛵᲈ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) {
        this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r1, (Timestamp) obj);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r3) {
        Date date = (Date) this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r3);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }
}
