package yyds;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛴᲈᛶ {
    public static final CopyOnWriteArraySet ᛶᛴᛵᲁ = new CopyOnWriteArraySet();
    public static final Map ᲈᛵᲇᛶ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = ᛷᛳᛱᲁ.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(ᛷᛳᛱᲁ.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(ᛴᛴᲁᛳ.class.getName(), "okhttp.Http2");
        linkedHashMap.put(ᛲᲇᲀᛲ.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᛶᛱᛳᛸ(linkedHashMap);
    }

    public static void ᛶᛴᛵᲁ(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (ᛶᛴᛵᲁ.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(ᲇᛳᛷ.ᛶᛴᛵᲁ);
        }
    }
}
