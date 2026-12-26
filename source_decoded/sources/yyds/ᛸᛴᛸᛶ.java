package yyds;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛸᛶ {
    public static final ᛸᛴᛸᛶ ᛶᛴᛵᲁ = new ᛸᛴᛸᛶ();

    public static String ᛶᛴᛵᲁ(int i) {
        int i2 = i / 1000;
        return ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60)}, 2, "%02d:%02d", -618982641504256L);
    }

    static {
        Integer.parseInt("10");
    }

    public static String ᲈᛵᲇᛶ(Long l, String str) {
        if (l == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        if (l.toString().length() == 13) {
            return simpleDateFormat.format(new Date(l.longValue()));
        }
        return simpleDateFormat.format(new Date(l.longValue() * 1000));
    }
}
