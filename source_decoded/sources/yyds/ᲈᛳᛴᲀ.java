package yyds;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛴᲀ extends ᛲᲁᛵᲈ {
    public final List ᛶᛴᛵᲁ;
    public final /* synthetic */ byte ᲈᛵᲇᛶ;

    public ᲈᛳᛴᲀ(String[] strArr, byte b) {
        this.ᲈᛵᲇᛶ = b;
        this.ᛶᛴᛵᲁ = Arrays.asList(strArr);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r22, Object obj) throws IOException {
        int i;
        long[] jArr;
        long[] jArr2;
        if (obj == null) {
            r22.ᲇᲈᛱᛵ();
            return;
        }
        r22.ᛸᛲᛵᲁ();
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                i = 0;
                jArr = new long[]{((Year) obj).getValue()};
                jArr2 = jArr;
                break;
            case 1:
                i = 0;
                YearMonth yearMonth = (YearMonth) obj;
                jArr2 = new long[]{yearMonth.getYear(), yearMonth.getMonthValue()};
                break;
            case 2:
                i = 0;
                Duration duration = (Duration) obj;
                jArr2 = new long[]{duration.getSeconds(), duration.getNano()};
                break;
            case 3:
                i = 0;
                Instant instant = (Instant) obj;
                jArr2 = new long[]{instant.getEpochSecond(), instant.getNano()};
                break;
            case 4:
                i = 0;
                LocalDate localDate = (LocalDate) obj;
                jArr = new long[]{localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()};
                jArr2 = jArr;
                break;
            case 5:
                i = 0;
                LocalTime localTime = (LocalTime) obj;
                jArr2 = new long[]{localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNano()};
                break;
            case 6:
                i = 0;
                MonthDay monthDay = (MonthDay) obj;
                jArr2 = new long[]{monthDay.getMonthValue(), monthDay.getDayOfMonth()};
                break;
            case 7:
                i = 0;
                Period period = (Period) obj;
                jArr = new long[]{period.getYears(), period.getMonths(), period.getDays()};
                jArr2 = jArr;
                break;
            default:
                Calendar calendar = (Calendar) obj;
                i = 0;
                jArr2 = new long[]{calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13)};
                break;
        }
        int i2 = i;
        while (true) {
            List list = this.ᛶᛴᛵᲁ;
            if (i2 >= list.size()) {
                r22.ᲀᛵᛵᲁ();
                return;
            } else {
                r22.ᲁᛱᲇᛳ((String) list.get(i2));
                r22.ᛶᛱᛳᛸ(jArr2[i2]);
                i2++;
            }
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r13) throws IOException {
        if (r13.ᛷᲀᛴᛱ() == 9) {
            r13.ᲀᲈᛳᲁ();
            return null;
        }
        r13.ᲇᛲᛲᛳ();
        List list = this.ᛶᛴᛵᲁ;
        long[] jArr = new long[list.size()];
        while (r13.ᛷᲀᛴᛱ() != 4) {
            int iIndexOf = list.indexOf(r13.ᛱᛸᛷᛸ());
            if (iIndexOf >= 0) {
                jArr[iIndexOf] = r13.ᲇᲀᛴᛸ();
            } else {
                r13.ᛴᛸᲁᛷ();
            }
        }
        r13.ᲀᛵᛵᲁ();
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Year.of(Math.toIntExact(jArr[0]));
            case 1:
                return YearMonth.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 2:
                return Duration.ofSeconds(jArr[0], jArr[1]);
            case 3:
                return Instant.ofEpochSecond(jArr[0], jArr[1]);
            case 4:
                return LocalDate.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            case 5:
                return LocalTime.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]), Math.toIntExact(jArr[3]));
            case 6:
                return MonthDay.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 7:
                return Period.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            default:
                return new GregorianCalendar(ᲀᛷ.ᲈᛵᲇᛶ(jArr[0]), ᲀᛷ.ᲈᛵᲇᛶ(jArr[1]), ᲀᛷ.ᲈᛵᲇᛶ(jArr[2]), ᲀᛷ.ᲈᛵᲇᛶ(jArr[3]), ᲀᛷ.ᲈᛵᲇᛶ(jArr[4]), ᲀᛷ.ᲈᛵᲇᛶ(jArr[5]));
        }
    }
}
