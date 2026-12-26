package yyds;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᛵᛲ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛲᲁᛵᲈ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛷᛴᛵᛲ(ᛲᲁᛵᲈ r1, ᛲᲁᛵᲈ r2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r4, Object obj) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        ᛲᲁᛵᲈ r1 = this.ᲇᛲᛲᛳ;
        ᛲᲁᛵᲈ r3 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                r4.ᛸᛲᛵᲁ();
                r4.ᲁᛱᲇᛳ("date");
                r3.ᲇᛲᛲᛳ(r4, localDateTime.toLocalDate());
                r4.ᲁᛱᲇᛳ("time");
                r1.ᲇᛲᛲᛳ(r4, localDateTime.toLocalTime());
                r4.ᲀᛵᛵᲁ();
                break;
            default:
                OffsetTime offsetTime = (OffsetTime) obj;
                r4.ᛸᛲᛵᲁ();
                r4.ᲁᛱᲇᛳ("time");
                r3.ᲇᛲᛲᛳ(r4, offsetTime.toLocalTime());
                r4.ᲁᛱᲇᛳ("offset");
                r1.ᲇᛲᛲᛳ(r4, offsetTime.getOffset());
                r4.ᲀᛵᛵᲁ();
                break;
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r8) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        ᛲᲁᛵᲈ r1 = this.ᲇᛲᛲᛳ;
        ᛲᲁᛵᲈ r7 = this.ᲈᛵᲇᛶ;
        LocalDate localDate = null;
        LocalTime localTime = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r8.ᲇᛲᛲᛳ();
                LocalTime localTime2 = null;
                while (r8.ᛷᲀᛴᛱ() != 4) {
                    String str = r8.ᛱᛸᛷᛸ();
                    if (str.equals("date")) {
                        localDate = (LocalDate) r7.ᲈᛵᲇᛶ(r8);
                    } else if (str.equals("time")) {
                        localTime2 = (LocalTime) r1.ᲈᛵᲇᛶ(r8);
                    } else {
                        r8.ᛴᛸᲁᛷ();
                    }
                }
                r8.ᲀᛵᛵᲁ();
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(localDate, "date", r8);
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(localTime2, "time", r8);
                return LocalDateTime.of(localDate, localTime2);
            default:
                r8.ᲇᛲᛲᛳ();
                ZoneOffset zoneOffset = null;
                while (r8.ᛷᲀᛴᛱ() != 4) {
                    String str2 = r8.ᛱᛸᛷᛸ();
                    if (str2.equals("offset")) {
                        zoneOffset = (ZoneOffset) r1.ᲈᛵᲇᛶ(r8);
                    } else if (str2.equals("time")) {
                        localTime = (LocalTime) r7.ᲈᛵᲇᛶ(r8);
                    } else {
                        r8.ᛴᛸᲁᛷ();
                    }
                }
                r8.ᲀᛵᛵᲁ();
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(localTime, "time", r8);
                ᲈᛶᛳᛲ.ᲈᛵᲇᛶ(zoneOffset, "offset", r8);
                return OffsetTime.of(localTime, zoneOffset);
        }
    }
}
