package yyds;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛴᛶ {
    public static final ᛸᛶᛴᛶ ᛶᛴᛵᲁ = new ᛸᛶᛴᛶ();

    public static boolean ᛴᛱᛲᛵ(Context context) {
        if (ᲇᛲᛲᛳ(context).length() > 0 && ᛸᛲᛵᲁ(context).length() > 0 && ᛶᛴᛵᲁ(context).length() > 0) {
            return true;
        }
        return false;
    }

    public static String ᛶᛴᛵᲁ(Context context) {
        String string = ᲈᛵᲇᛶ(context).getString("password", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static String ᛸᛲᛵᲁ(Context context) {
        String string = ᲈᛵᲇᛶ(context).getString("username", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static String ᲇᛲᛲᛳ(Context context) {
        String string = ᲈᛵᲇᛶ(context).getString("server_url", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static boolean ᲇᛸᛵᛶ(Context context) {
        return ᲈᛵᲇᛶ(context).getBoolean("auto_backup", false);
    }

    public static SharedPreferences ᲈᛵᲇᛶ(Context context) {
        return context.getSharedPreferences("webdav_config", 0);
    }
}
