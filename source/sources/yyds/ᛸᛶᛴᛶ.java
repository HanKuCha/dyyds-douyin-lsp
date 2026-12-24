package yyds;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛶᛴᛶ {
    public static final ᛸᛶᛴᛶ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704950706900992L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705010836443136L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705058081083392L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705096735789056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705135390494720L);
        ᛶᛴᛵᲁ = new ᛸᛶᛴᛶ();
    }

    public static boolean ᛴᛱᛲᛵ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704916347162624L);
        return ᲇᛲᛲᛳ(context).length() > 0 && ᛸᛲᛵᲁ(context).length() > 0 && ᛶᛴᛵᲁ(context).length() > 0;
    }

    public static String ᛶᛴᛵᲁ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704602814550016L);
        String string = ᲈᛵᲇᛶ(context).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704637174288384L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704675828994048L));
        return string == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704680123961344L) : string;
    }

    public static String ᛸᛲᛵᲁ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704521210171392L);
        String string = ᲈᛵᲇᛶ(context).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704555569909760L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704594224615424L));
        return string == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704598519582720L) : string;
    }

    public static String ᲇᛲᛲᛳ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704431015858176L);
        String string = ᲈᛵᲇᛶ(context).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704465375596544L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704512620236800L));
        return string == null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704516915204096L) : string;
    }

    public static boolean ᲇᛸᛵᛶ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704684418928640L);
        return ᲈᛵᲇᛶ(context).getBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-704718778667008L), false);
    }

    public static SharedPreferences ᲈᛵᲇᛶ(Context context) {
        return context.getSharedPreferences(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703967159390208L), 0);
    }
}
