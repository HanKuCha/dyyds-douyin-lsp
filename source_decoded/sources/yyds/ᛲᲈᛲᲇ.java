package yyds;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛲᲇ {
    public static ᛲᲈᛲᲇ ᲇᛲᛲᛳ;
    public static final PorterDuff.Mode ᲈᛵᲇᛶ = PorterDuff.Mode.SRC_IN;
    public ᛱᛶᛶᲇ ᛶᛴᛵᲁ;

    public static synchronized ᛲᲈᛲᲇ ᛶᛴᛵᲁ() {
        if (ᲇᛲᛲᛳ == null) {
            ᲇᛲᛲᛳ();
        }
        return ᲇᛲᛲᛳ;
    }

    public static synchronized void ᲇᛲᛲᛳ() {
        if (ᲇᛲᛲᛳ == null) {
            ᛲᲈᛲᲇ r1 = new ᛲᲈᛲᲇ();
            ᲇᛲᛲᛳ = r1;
            r1.ᛶᛴᛵᲁ = ᛱᛶᛶᲇ.ᲇᛲᛲᛳ();
            ᛱᛶᛶᲇ r2 = ᲇᛲᛲᛳ.ᛶᛴᛵᲁ;
            ᲈᲇᛱᲁ r3 = new ᲈᲇᛱᲁ((byte) 0);
            synchronized (r2) {
                r2.ᲇᛸᛵᛶ = r3;
            }
        }
    }

    public final synchronized Drawable ᲈᛵᲇᛶ(Context context, int i) {
        return this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(context, i);
    }
}
