package yyds;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᲇᛸ {
    public static final ᲇᛱᲇᛸ ᛶᛴᛵᲁ = new ᲇᛱᲇᛸ();

    public final OnBackInvokedCallback ᛶᛴᛵᲁ(ᛷᛲᲁᛶ r2) {
        return new ᛳᲈᛱᛴ(r2, (byte) 1);
    }

    public final void ᲇᛲᛲᛳ(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }

    public final void ᲈᛵᲇᛶ(Object obj, int i, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }
}
