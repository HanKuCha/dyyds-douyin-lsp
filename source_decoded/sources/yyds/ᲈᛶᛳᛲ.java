package yyds;

import java.io.IOException;
import java.io.Serializable;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛳᛲ implements ᛱᲈᛱᛲ {
    public static final ᲈᛳᛴᲀ ᛶᛴᛵᲁ = new ᲈᛳᛴᲀ(new String[]{"seconds", "nanos"}, (byte) 2);
    public static final ᲈᛳᛴᲀ ᲈᛵᲇᛶ = new ᲈᛳᛴᲀ(new String[]{"seconds", "nanos"}, (byte) 3);
    public static final ᲈᛳᛴᲀ ᲇᛲᛲᛳ = new ᲈᛳᛴᲀ(new String[]{"year", "month", "day"}, (byte) 4);
    public static final ᲈᛳᛴᲀ ᛸᛲᛵᲁ = new ᲈᛳᛴᲀ(new String[]{"hour", "minute", "second", "nano"}, (byte) 5);
    public static final ᲈᛳᛴᲀ ᲇᛸᛵᛶ = new ᲈᛳᛴᲀ(new String[]{"month", "day"}, (byte) 6);
    public static final ᲈᛳᛴᲀ ᛴᛱᛲᛵ = new ᲈᛳᛴᲀ(new String[]{"years", "months", "days"}, (byte) 7);
    public static final ᲈᛳᛴᲀ ᛲᛲᛸᲈ = new ᲈᛳᛴᲀ(new String[]{"year"}, (byte) 0);
    public static final ᲈᛳᛴᲀ ᲁᲈᲁᛶ = new ᲈᛳᛴᲀ(new String[]{"year", "month"}, (byte) 1);
    public static final ᛳᲈᛱᛷ ᛸᛳᛱᛷ = new ᛶᛴᛵᲁ().ᛶᛴᛵᲁ();
    public static final ᲈᛵᲇᛶ ᲀᛵᛵᲁ = new ᲈᛵᲇᛶ();

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public class ᛶᛴᛵᲁ extends ᛲᲁᛵᲈ {
        @Override // yyds.ᛲᲁᛵᲈ
        public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
            ZoneId zoneId = (ZoneId) obj;
            if (zoneId instanceof ZoneOffset) {
                r3.ᛸᛲᛵᲁ();
                r3.ᲁᛱᲇᛳ("totalSeconds");
                r3.ᛶᛱᛳᛸ(((ZoneOffset) zoneId).getTotalSeconds());
                r3.ᲀᛵᛵᲁ();
                return;
            }
            r3.ᛸᛲᛵᲁ();
            r3.ᲁᛱᲇᛳ(Name.MARK);
            r3.ᲇᲀᛴᛸ(zoneId.getId());
            r3.ᲀᛵᛵᲁ();
        }

        @Override // yyds.ᛲᲁᛵᲈ
        public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
            r4.ᲇᛲᛲᛳ();
            String str = null;
            Integer numValueOf = null;
            while (r4.ᛷᲀᛴᛱ() != 4) {
                String str2 = r4.ᛱᛸᛷᛸ();
                if (str2.equals("totalSeconds")) {
                    numValueOf = Integer.valueOf(r4.ᛳᲈᲁᛲ());
                } else if (str2.equals(Name.MARK)) {
                    str = r4.ᛵᛸᛵᛴ();
                } else {
                    r4.ᛴᛸᲁᛷ();
                }
            }
            r4.ᲀᛵᛵᲁ();
            if (str != null) {
                return ZoneId.of(str);
            }
            if (numValueOf != null) {
                return ZoneOffset.ofTotalSeconds(numValueOf.intValue());
            }
            throw new ᲁᛶᲇᛲ("Missing id or totalSeconds field; at path ".concat(r4.ᛲᛴᲁᛷ(true)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public class ᲈᛵᲇᛶ implements ᛴᛴᲇᲈ {
        @Override // yyds.ᛴᛴᲇᲈ
        public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r4, ᛳᛶᲀᛲ r5) {
            Class cls = r5.ᛶᛴᛵᲁ;
            if (!cls.getName().startsWith("java.time.")) {
                return null;
            }
            if (cls == Duration.class) {
                return ᲈᛶᛳᛲ.ᛶᛴᛵᲁ;
            }
            if (cls == Instant.class) {
                return ᲈᛶᛳᛲ.ᲈᛵᲇᛶ;
            }
            if (cls == LocalDate.class) {
                return ᲈᛶᛳᛲ.ᲇᛲᛲᛳ;
            }
            if (cls == LocalTime.class) {
                return ᲈᛶᛳᛲ.ᛸᛲᛵᲁ;
            }
            if (cls == LocalDateTime.class) {
                return ᲈᛶᛳᛲ.ᛶᛴᛵᲁ(r4);
            }
            if (cls == MonthDay.class) {
                return ᲈᛶᛳᛲ.ᲇᛸᛵᛶ;
            }
            if (cls == OffsetDateTime.class) {
                return new ᛳᲇᛴᛷ(ᲈᛶᛳᛲ.ᛶᛴᛵᲁ(r4), r4.ᛸᛲᛵᲁ(ZoneOffset.class), (byte) 1).ᛶᛴᛵᲁ();
            }
            if (cls == OffsetTime.class) {
                ᲈᛳᛴᲀ r3 = ᲈᛶᛳᛲ.ᛶᛴᛵᲁ;
                return new ᛷᛴᛵᛲ(r4.ᛸᛲᛵᲁ(LocalTime.class), r4.ᛸᛲᛵᲁ(ZoneOffset.class), (byte) 1).ᛶᛴᛵᲁ();
            }
            if (cls == Period.class) {
                return ᲈᛶᛳᛲ.ᛴᛱᛲᛵ;
            }
            if (cls == Year.class) {
                return ᲈᛶᛳᛲ.ᛲᛲᛸᲈ;
            }
            if (cls == YearMonth.class) {
                return ᲈᛶᛳᛲ.ᲁᲈᲁᛶ;
            }
            if (cls == ZoneId.class || cls == ZoneOffset.class) {
                return ᲈᛶᛳᛲ.ᛸᛳᛱᛷ;
            }
            if (cls == ZonedDateTime.class) {
                return new ᛲᲀᛱᛵ(ᲈᛶᛳᛲ.ᛶᛴᛵᲁ(r4), r4.ᛸᛲᛵᲁ(ZoneOffset.class), r4.ᛸᛲᛵᲁ(ZoneId.class), (byte) 0).ᛶᛴᛵᲁ();
            }
            return null;
        }
    }

    public static ᛳᲈᛱᛷ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r3) {
        return new ᛷᛴᛵᛲ(r3.ᛸᛲᛵᲁ(LocalDate.class), r3.ᛸᛲᛵᲁ(LocalTime.class), (byte) 0).ᛶᛴᛵᲁ();
    }

    public static void ᲈᛵᲇᛶ(Serializable serializable, String str, ᛳᛷᛳᛱ r4) {
        if (serializable != null) {
            return;
        }
        StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Missing ", str, " field; at path ");
        sb.append(r4.ᛲᛴᲁᛷ(true));
        throw new ᲁᛶᲇᛲ(sb.toString());
    }
}
