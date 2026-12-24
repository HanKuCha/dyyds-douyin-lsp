package yyds;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛴᛸᛶ {
    public static final ᛸᛴᛸᛶ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-619128670392320L);
        ᛶᛴᛵᲁ = new ᛸᛴᛸᛶ();
        Integer.parseInt(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-619141555294208L));
    }

    public static String ᛶᛴᛵᲁ(int i) {
        int i2 = i / 1000;
        int i3 = i2 / 60;
        return ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(i3), Integer.valueOf(i2 % 60)}, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-618939691831296L), -618982641504256L);
    }

    public static String ᲈᛵᲇᛶ(Long l, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-618806547845120L);
        if (l == null) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-618840907583488L);
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        return l.toString().length() == 13 ? simpleDateFormat.format(new Date(l.longValue())) : simpleDateFormat.format(new Date(l.longValue() * 1000));
    }
}
