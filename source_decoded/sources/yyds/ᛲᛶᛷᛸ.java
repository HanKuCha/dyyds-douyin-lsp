package yyds;

import android.transition.Transition;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛶᛷᛸ {
    public static void ᛶᛴᛵᲁ(PopupWindow popupWindow, Transition transition) {
        popupWindow.setEnterTransition(transition);
    }

    public static void ᲈᛵᲇᛶ(PopupWindow popupWindow, Transition transition) {
        popupWindow.setExitTransition(transition);
    }
}
