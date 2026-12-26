package yyds;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛱᛸ extends ᛲᲁᛵᲈ {
    public static final ᛲᛸᲀᛲ ᲇᛲᛲᛳ = new ᛲᛸᲀᛲ();
    public final ᲁᛷᛶᲁ ᛶᛴᛵᲁ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᛵᛶᛱᛸ(ᲁᛷᛶᲁ r2, int i) {
        ArrayList arrayList = new ArrayList();
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᛶᛴᛵᲁ = r2;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (ᲁᛶᛱᛸ.ᛶᛴᛵᲁ >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.ᲈᛵᲇᛶ.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r3, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            r3.ᲇᲈᛱᛵ();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.ᲈᛵᲇᛶ.get(0);
        synchronized (this.ᲈᛵᲇᛶ) {
            str = dateFormat.format(date);
        }
        r3.ᲇᲀᛴᛸ(str);
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r6) throws IOException {
        Date date;
        if (r6.ᛷᲀᛴᛱ() == 9) {
            r6.ᲀᲈᛳᲁ();
            return null;
        }
        String str = r6.ᛵᛸᛵᛴ();
        synchronized (this.ᲈᛵᲇᛶ) {
            for (DateFormat dateFormat : this.ᲈᛵᲇᛶ) {
                TimeZone timeZone = dateFormat.getTimeZone();
                try {
                    date = dateFormat.parse(str);
                    dateFormat.setTimeZone(timeZone);
                } catch (ParseException unused) {
                    dateFormat.setTimeZone(timeZone);
                } catch (Throwable th) {
                    dateFormat.setTimeZone(timeZone);
                    throw th;
                }
            }
            try {
                date = ᛵᛳᛴᛸ.ᲈᛵᲇᛶ(str, new ParsePosition(0));
            } catch (ParseException e) {
                StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("Failed parsing '", str, "' as Date; at path ");
                sb.append(r6.ᛲᛴᲁᛷ(true));
                throw new ᲁᛶᲇᛲ(sb.toString(), e);
            }
        }
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(date);
    }
}
