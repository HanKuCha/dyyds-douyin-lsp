package yyds;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛵᛸᛷ {
    public static final int[] ᛶᛴᛵᲁ = new int[2];
    public static final Rect ᲈᛵᲇᛶ = new Rect();

    public static final ᲀᛸᛱᲇ ᛶᛴᛵᲁ(View view, ᲈᛲᛵᛷ r6) {
        int[] iArr = ᛶᛴᛵᲁ;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        r6.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        Rect rect = ᲈᛵᲇᛶ;
        view.getFocusedRect(rect);
        float f2 = (i - i3) + rect.left;
        return new ᲀᛸᛱᲇ(f2, rect.top + f, rect.width() + f2, f + rect.top + rect.height());
    }

    public static final ᛸᛱᛲᲀ ᲈᛵᲇᛶ(int i) {
        if (i == 1) {
            return new ᛸᛱᛲᲀ(2);
        }
        if (i == 2) {
            return new ᛸᛱᛲᲀ(1);
        }
        if (i == 17) {
            return new ᛸᛱᛲᲀ(3);
        }
        if (i == 33) {
            return new ᛸᛱᛲᲀ(5);
        }
        if (i == 66) {
            return new ᛸᛱᛲᲀ(4);
        }
        if (i != 130) {
            return null;
        }
        return new ᛸᛱᛲᲀ(6);
    }
}
