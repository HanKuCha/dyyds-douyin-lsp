package yyds;

import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᛶᲀ extends ᛲᲁᛵᲈ {
    public static final ᛶᛴᛵᲁ ᲈᛵᲇᛶ = new ᛶᛴᛵᲁ();
    public final SimpleDateFormat ᛶᛴᛵᲁ;

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public class ᛶᛴᛵᲁ implements ᛴᛴᲇᲈ {
        @Override // yyds.ᛴᛴᲇᲈ
        public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r1, ᛳᛶᲀᛲ r2) {
            if (r2.ᛶᛴᛵᲁ == Date.class) {
                return new ᲁᲈᛶᲀ(0);
            }
            return null;
        }
    }

    private ᲁᲈᛶᲀ() {
        this.ᛶᛴᛵᲁ = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r2, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            r2.ᲇᲈᛱᛵ();
            return;
        }
        synchronized (this) {
            str = this.ᛶᛴᛵᲁ.format((java.util.Date) date);
        }
        r2.ᲇᲀᛴᛸ(str);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r8) throws IOException {
        Date date;
        if (r8.ᛷᲀᛴᛱ() == 9) {
            r8.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r8.ᛵᛸᛵᛴ();
        synchronized (this) {
            TimeZone timeZone = this.ᛶᛴᛵᲁ.getTimeZone();
            try {
                try {
                    date = new Date(this.ᛶᛴᛵᲁ.parse(str).getTime());
                    this.ᛶᛴᛵᲁ.setTimeZone(timeZone);
                } catch (ParseException e) {
                    throw new ᲁᛶᲇᛲ("Failed parsing '" + str + "' as SQL Date; at path " + r8.ᛲᛴᲁᛷ(true), e);
                }
            } catch (Throwable th) {
                this.ᛶᛴᛵᲁ.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    public /* synthetic */ ᲁᲈᛶᲀ(int i) {
        this();
    }
}
