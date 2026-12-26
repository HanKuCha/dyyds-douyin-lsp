package yyds;

import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᲇᛲ extends ᲁᛷᛶᲁ {
    public final /* synthetic */ byte ᲈᛵᲇᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛸᲇᛲ(Class cls, byte b) {
        super(cls);
        this.ᲈᛵᲇᛶ = b;
    }

    @Override // yyds.ᲁᛷᛶᲁ
    public final Date ᛶᛴᛵᲁ(Date date) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
