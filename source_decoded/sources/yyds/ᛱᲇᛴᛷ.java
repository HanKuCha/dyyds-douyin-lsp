package yyds;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛴᛷ implements ᛴᛴᲇᲈ {
    public final /* synthetic */ ᛲᲁᛵᲈ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᲇᛴᛷ(ᛲᲁᛵᲈ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((ᲈᛳᛴᲀ) this.ᛲᛲᛸᲈ) + "]";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r2, ᛳᛶᲀᛲ r3) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᲁᛵᲈ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r3.ᛶᛴᛵᲁ == Number.class) {
                    return (ᛵᛷᛳᛸ) r1;
                }
                return null;
            default:
                Class cls = r3.ᛶᛴᛵᲁ;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (ᲈᛳᛴᲀ) r1;
                }
                return null;
        }
    }
}
