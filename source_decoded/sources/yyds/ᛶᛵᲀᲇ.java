package yyds;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲀᲇ {
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public final long ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;
    public static final Pattern ᛷᲈᛸᲀ = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern ᲁᲈᛳᛸ = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern ᛶᛲᲁᲀ = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern ᲁᛱᲇᛳ = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public ᛶᛵᲀᲇ(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, String str5) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = j;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = str4;
        this.ᛴᛱᛲᛵ = z;
        this.ᛲᛲᛸᲈ = z2;
        this.ᲁᲈᲁᛶ = z3;
        this.ᛸᛳᛱᛷ = z4;
        this.ᲀᛵᛵᲁ = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᛵᲀᲇ)) {
            return false;
        }
        ᛶᛵᲀᲇ r5 = (ᛶᛵᲀᲇ) obj;
        return r5.ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ) && r5.ᲈᛵᲇᛶ.equals(this.ᲈᛵᲇᛶ) && r5.ᲇᛲᛲᛳ == this.ᲇᛲᛲᛳ && r5.ᛸᛲᛵᲁ.equals(this.ᛸᛲᛵᲁ) && r5.ᲇᛸᛵᛶ.equals(this.ᲇᛸᛵᛶ) && r5.ᛴᛱᛲᛵ == this.ᛴᛱᛲᛵ && r5.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && r5.ᲁᲈᲁᛶ == this.ᲁᲈᲁᛶ && r5.ᛸᛳᛱᛷ == this.ᛸᛳᛱᛷ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲀᛵᛵᲁ, this.ᲀᛵᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛶᛴᛵᲁ, 527, 31), 31), 31, this.ᲇᛲᛲᛳ), 31), 31), 31, this.ᛴᛱᛲᛵ), 31, this.ᛲᛲᛸᲈ), 31, this.ᲁᲈᲁᛶ), 31, this.ᛸᛳᛱᛷ);
        String str = this.ᲀᛵᛵᲁ;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.ᛶᛴᛵᲁ);
        sb.append('=');
        sb.append(this.ᲈᛵᲇᛶ);
        if (this.ᲁᲈᲁᛶ) {
            long j = this.ᲇᛲᛲᛳ;
            if (j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(((DateFormat) ᛴᛴᛳᲇ.ᛶᛴᛵᲁ.get()).format(new Date(j)));
            }
        }
        if (!this.ᛸᛳᛱᛷ) {
            sb.append("; domain=");
            sb.append(this.ᛸᛲᛵᲁ);
        }
        sb.append("; path=");
        sb.append(this.ᲇᛸᛵᛶ);
        if (this.ᛴᛱᛲᛵ) {
            sb.append("; secure");
        }
        if (this.ᛲᛲᛸᲈ) {
            sb.append("; httponly");
        }
        String str = this.ᲀᛵᛵᲁ;
        if (str != null) {
            sb.append("; samesite=");
            sb.append(str);
        }
        return sb.toString();
    }
}
