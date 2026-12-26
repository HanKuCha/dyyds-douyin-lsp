package yyds;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛶᛷᲀ {
    public static OnBackInvokedDispatcher ᛶᛴᛵᲁ(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    public static void ᛸᛲᛵᲁ(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }

    public static void ᲇᛲᛲᛳ(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    public static OnBackInvokedCallback ᲈᛵᲇᛶ(Runnable runnable) {
        return new ᛳᲈᛱᛴ(runnable, (byte) 2);
    }
}
