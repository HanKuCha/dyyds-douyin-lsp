package yyds;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᲈᲇ {
    public static final ᲀᲇᲈᲇ ᲈᛵᲇᛶ;
    public final ᛱᛲᛱᛴ ᛶᛴᛵᲁ;

    static {
        if (Build.VERSION.SDK_INT >= 34) {
            ᲈᛵᲇᛶ = ᛳᲇᲀᛵ.ᲀᛵᛵᲁ;
        } else {
            ᲈᛵᲇᛶ = ᛳᛵᛶ.ᛸᛳᛱᛷ;
        }
    }

    public ᲀᲇᲈᲇ(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.ᛶᛴᛵᲁ = new ᛵᛷᛴᲈ(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.ᛶᛴᛵᲁ = new ᛳᲇᲀᛵ(this, windowInsets);
        } else if (i >= 31) {
            this.ᛶᛴᛵᲁ = new ᛶᲇᛵᛴ(this, windowInsets);
        } else {
            this.ᛶᛴᛵᲁ = new ᛳᛵᛶ(this, windowInsets);
        }
    }

    public static ᛱᛵᲁᲇ ᛶᛴᛵᲁ(ᛱᛵᲁᲇ r5, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, r5.ᛶᛴᛵᲁ - i);
        int iMax2 = Math.max(0, r5.ᲈᛵᲇᛶ - i2);
        int iMax3 = Math.max(0, r5.ᲇᛲᛲᛳ - i3);
        int iMax4 = Math.max(0, r5.ᛸᛲᛵᲁ - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? r5 : ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(iMax, iMax2, iMax3, iMax4);
    }

    public static ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        ᲀᲇᲈᲇ r0 = new ᲀᲇᲈᲇ(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            ᲀᲇᲈᲇ r3 = ᛷᲀᲀ.ᛶᛴᛵᲁ(view);
            ᛱᛲᛱᛴ r1 = r0.ᛶᛴᛵᲁ;
            r1.ᲈᛶᛱᛳ(r3);
            View rootView = view.getRootView();
            r1.ᛸᛲᛵᲁ(rootView);
            r1.ᲁᲈᛳᛸ(rootView);
            r1.ᛶᛲᲁᲀ();
            r1.ᛵᲇᛴᲇ(view.getWindowSystemUiVisibility());
        }
        return r0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲀᲇᲈᲇ) {
            return Objects.equals(this.ᛶᛴᛵᲁ, ((ᲀᲇᲈᲇ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        ᛱᛲᛱᛴ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null) {
            return 0;
        }
        return r0.hashCode();
    }

    public final WindowInsets ᲈᛵᲇᛶ() {
        ᛱᛲᛱᛴ r1 = this.ᛶᛴᛵᲁ;
        if (r1 instanceof ᛴᛱᛷ) {
            return ((ᛴᛱᛷ) r1).ᲇᛲᛲᛳ;
        }
        return null;
    }

    public ᲀᲇᲈᲇ() {
        this.ᛶᛴᛵᲁ = new ᛱᛲᛱᛴ(this);
    }
}
