package yyds;

import android.content.ContextWrapper;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᲁᛷ implements ᛳᛵᛷᛵ {
    public static final ᲇᲇᲁᛷ ᛴᛱᛲᛵ = new ᲇᲇᲁᛷ();

    @Override // yyds.ᛳᛵᛷᛵ
    public final ᛱᛵᛱᛸ ᛷᲈᛸᲀ(ContextWrapper contextWrapper) {
        WindowManager windowManager = contextWrapper.isUiContext() ? (WindowManager) contextWrapper.getSystemService(WindowManager.class) : (WindowManager) contextWrapper.getApplicationContext().getSystemService(WindowManager.class);
        return new ᛱᛵᛱᛸ(windowManager.getCurrentWindowMetrics().getBounds(), windowManager.getCurrentWindowMetrics().getDensity());
    }
}
