package yyds;

import android.app.Activity;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛸᛸᲀ {
    public static final HashMap ᛶᛴᛵᲁ = new HashMap();

    public static synchronized void ᛶᛴᛵᲁ(Activity activity) {
        if (activity.getRequestedOrientation() == -1) {
            return;
        }
        Integer num = (Integer) ᛶᛴᛵᲁ.get(Integer.valueOf(activity.hashCode()));
        if (num == null) {
            return;
        }
        if (num.intValue() == -1) {
            return;
        }
        activity.setRequestedOrientation(-1);
    }
}
