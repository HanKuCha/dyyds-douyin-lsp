package yyds;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲀᲀᛵᲈ {
    public boolean ᛲᛲᛸᲈ;
    public final Context ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public ᛷᛷᲈᲈ ᛸᛳᛱᛷ;
    public ᛸᛵᲀᛱ ᲀᛵᛵᲁ;
    public ᲇᛸᲁᛷ ᲁᲈᲁᛶ;
    public final boolean ᲇᛲᛲᛳ;
    public View ᲇᛸᛵᛶ;
    public final ᛳᛱᛶᲈ ᲈᛵᲇᛶ;
    public int ᛴᛱᛲᛵ = 8388611;
    public final ᛸᛵᲀᛱ ᛷᲈᛸᲀ = new ᛸᛵᲀᛱ(this);

    public ᲀᲀᛵᲈ(Context context, ᛳᛱᛶᲈ r2, View view, boolean z, int i, int i2) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛸᛵᛶ = view;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = i;
    }

    public final ᛷᛷᲈᲈ ᛶᛴᛵᲁ() {
        ᛷᛷᲈᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            Context context = this.ᛶᛴᛵᲁ;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            ᛶᛷᛸᛷ.ᛶᛴᛵᲁ(defaultDisplay, point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(1711734806);
            Context context2 = this.ᛶᛴᛵᲁ;
            if (iMin >= dimensionPixelSize) {
                r0 = new ᛲᛴᲇᛶ(context2, this.ᲇᛸᛵᛶ, this.ᛸᛲᛵᲁ, this.ᲇᛲᛲᛳ);
            } else {
                r0 = new ᛲᛷᛲᛳ(context2, this.ᲈᛵᲇᛶ, this.ᲇᛸᛵᛶ, this.ᛸᛲᛵᲁ, this.ᲇᛲᛲᛳ);
            }
            r0.ᛷᲈᛸᲀ(this.ᲈᛵᲇᛶ);
            r0.ᛵᛷᛶ(this.ᛷᲈᛸᲀ);
            r0.ᛶᛲᲁᲀ(this.ᲇᛸᛵᛶ);
            r0.ᛸᛲᛵᲁ(this.ᲁᲈᲁᛶ);
            r0.ᲁᛱᲇᛳ(this.ᛲᛲᛸᲈ);
            r0.ᛲᛴᲁᛷ(this.ᛴᛱᛲᛵ);
            this.ᛸᛳᛱᛷ = r0;
        }
        return r0;
    }

    public final void ᛸᛲᛵᲁ(int i, int i2, boolean z, boolean z2) {
        ᛷᛷᲈᲈ r0 = ᛶᛴᛵᲁ();
        r0.ᛸᛳᛶᲁ(z2);
        if (z) {
            int i3 = this.ᛴᛱᛲᛵ;
            View view = this.ᲇᛸᛵᛶ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.ᲇᛸᛵᛶ.getWidth();
            }
            r0.ᲇᲈᛱᛵ(i);
            r0.ᲁᛵᲀᛵ(i2);
            int i4 = (int) ((this.ᛶᛴᛵᲁ.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            r0.ᛴᛱᛲᛵ = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        r0.show();
    }

    public void ᲇᛲᛲᛳ() {
        this.ᛸᛳᛱᛷ = null;
        ᛸᛵᲀᛱ r1 = this.ᲀᛵᛵᲁ;
        if (r1 != null) {
            r1.onDismiss();
        }
    }

    public final boolean ᲈᛵᲇᛶ() {
        ᛷᛷᲈᲈ r0 = this.ᛸᛳᛱᛷ;
        return r0 != null && r0.ᛶᛴᛵᲁ();
    }
}
