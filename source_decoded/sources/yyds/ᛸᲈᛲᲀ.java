package yyds;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲈᛲᲀ {
    public static ᲀᲇᲈᲇ ᛶᛴᛵᲁ(View view, ᲀᲇᲈᲇ r2, Rect rect) {
        WindowInsets windowInsets = r2.ᲈᛵᲇᛶ();
        if (windowInsets != null) {
            return ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(view, view.computeSystemWindowInsets(windowInsets, rect));
        }
        rect.setEmpty();
        return r2;
    }

    public static void ᲈᛵᲇᛶ(View view, ᛵᛴᛴᛷ r2) {
        ᲈᛸᛸᛷ r0 = r2 != null ? new ᲈᛸᛸᛷ(view, r2) : null;
        if (view.getTag(1711867083) != null) {
            return;
        }
        if (r0 != null) {
            view.setOnApplyWindowInsetsListener(r0);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(1711867093));
        }
    }
}
