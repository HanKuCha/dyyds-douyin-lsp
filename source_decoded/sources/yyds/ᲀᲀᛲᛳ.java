package yyds;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᲀᛲᛳ {
    public static WindowInsets ᛶᛴᛵᲁ(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static CharSequence ᲈᛵᲇᛶ(View view) {
        return view.getStateDescription();
    }
}
