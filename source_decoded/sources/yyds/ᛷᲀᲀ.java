package yyds;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲀᲀ {
    public static ᲀᲇᲈᲇ ᛶᛴᛵᲁ(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ᲀᲇᲈᲇ r0 = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, rootWindowInsets);
        ᛱᛲᛱᛴ r1 = r0.ᛶᛴᛵᲁ;
        r1.ᲈᛶᛱᛳ(r0);
        View rootView = view.getRootView();
        r1.ᛸᛲᛵᲁ(rootView);
        r1.ᲁᲈᛳᛸ(rootView);
        r1.ᛶᛲᲁᲀ();
        return r0;
    }
}
