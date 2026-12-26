package yyds;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛶᛲᛴ {
    public static OnBackInvokedDispatcher ᛶᛴᛵᲁ(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static void ᲇᛲᛲᛳ(Object obj, Object obj2) {
        ᛴᛴᛷᛸ.ᲀᛵᛵᲁ(obj).unregisterOnBackInvokedCallback(ᛴᛴᛷᛸ.ᲁᲈᲁᛶ(obj2));
    }

    public static OnBackInvokedCallback ᲈᛵᲇᛶ(Object obj, ᲇᛷᲀᛳ r3) {
        ᛳᲈᛱᛴ r0 = new ᛳᲈᛱᛴ(r3, (byte) 0);
        ᛴᛴᛷᛸ.ᲀᛵᛵᲁ(obj).registerOnBackInvokedCallback(1000000, r0);
        return r0;
    }
}
