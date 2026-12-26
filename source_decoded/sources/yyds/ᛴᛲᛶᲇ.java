package yyds;

import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛶᲇ extends ᛲᲁᛵᲈ {
    public static final ᛶᛴᛵᲁ ᲈᛵᲇᛶ = new ᛶᛴᛵᲁ();
    public final SimpleDateFormat ᛶᛴᛵᲁ;

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public class ᛶᛴᛵᲁ implements ᛴᛴᲇᲈ {
        @Override // yyds.ᛴᛴᲇᲈ
        public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r1, ᛳᛶᲀᛲ r2) {
            if (r2.ᛶᛴᛵᲁ == Time.class) {
                return new ᛴᛲᛶᲇ(0);
            }
            return null;
        }
    }

    private ᛴᛲᛶᲇ() {
        this.ᛶᛴᛵᲁ = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r2, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            r2.ᲇᲈᛱᛵ();
            return;
        }
        synchronized (this) {
            str = this.ᛶᛴᛵᲁ.format((Date) time);
        }
        r2.ᲇᲀᛴᛸ(str);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r8) throws IOException {
        Time time;
        if (r8.ᛷᲀᛴᛱ() == 9) {
            r8.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r8.ᛵᛸᛵᛴ();
        synchronized (this) {
            TimeZone timeZone = this.ᛶᛴᛵᲁ.getTimeZone();
            try {
                try {
                    time = new Time(this.ᛶᛴᛵᲁ.parse(str).getTime());
                    this.ᛶᛴᛵᲁ.setTimeZone(timeZone);
                } catch (ParseException e) {
                    throw new ᲁᛶᲇᛲ("Failed parsing '" + str + "' as SQL Time; at path " + r8.ᛲᛴᲁᛷ(true), e);
                }
            } catch (Throwable th) {
                this.ᛶᛴᛵᲁ.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    public /* synthetic */ ᛴᛲᛶᲇ(int i) {
        this();
    }
}
