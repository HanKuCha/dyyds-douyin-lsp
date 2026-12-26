package yyds;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛳᲀ extends ᛸᲀᲁᛴ {
    public ᛶᲇᛸᛵ ᛶᛴᛵᲁ;
    public ᛴᲁᲀᛴ ᛸᛲᛵᲁ;
    public ᛴᲁᲀᛴ ᲇᛲᛲᛳ;
    public final ᲀᛲᛷᲈ ᲈᛵᲇᛶ = new ᲀᛲᛷᲈ(this);

    public static View ᛸᛲᛵᲁ(ᛵᛷᲇᛶ r8, ᛵᛴᛸᛴ r9) {
        int i = r8.ᛸᛴᲈᛳ();
        View view = null;
        if (i == 0) {
            return null;
        }
        int i2 = (r9.ᲁᛱᲇᛳ() / 2) + r9.ᛶᛲᲁᲀ();
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < i; i4++) {
            View view2 = r8.ᛵᲇᛴᲇ(i4);
            int iAbs = Math.abs(((r9.ᲇᛸᛵᛶ(view2) / 2) + r9.ᛲᛲᛸᲈ(view2)) - i2);
            if (iAbs < i3) {
                view = view2;
                i3 = iAbs;
            }
        }
        return view;
    }

    public static int ᲇᛲᛲᛳ(View view, ᛵᛴᛸᛴ r2) {
        return ((r2.ᲇᛸᛵᛶ(view) / 2) + r2.ᛲᛲᛸᲈ(view)) - ((r2.ᲁᛱᲇᛳ() / 2) + r2.ᛶᛲᲁᲀ());
    }

    public final void ᛲᛲᛸᲈ() {
        ᛵᛷᲇᛶ layoutManager;
        View view;
        ᛶᲇᛸᛵ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null || (layoutManager = r0.getLayoutManager()) == null) {
            return;
        }
        if (layoutManager.ᲇᛸᛵᛶ()) {
            view = ᛸᛲᛵᲁ(layoutManager, ᛴᛱᛲᛵ(layoutManager));
        } else {
            view = layoutManager.ᛸᛲᛵᲁ() ? ᛸᛲᛵᲁ(layoutManager, ᲇᛸᛵᛶ(layoutManager)) : null;
        }
        if (view != null) {
            int[] iArr = ᲈᛵᲇᛶ(layoutManager, view);
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.ᛶᛴᛵᲁ.ᛱᲀᛲᲀ(i, iArr[1], null, Integer.MIN_VALUE, false);
        }
    }

    public final ᛵᛴᛸᛴ ᛴᛱᛲᛵ(ᛵᛷᲇᛶ r3) {
        ᛴᲁᲀᛴ r0 = this.ᲇᛲᛲᛳ;
        if (r0 != null && ((ᛵᛷᲇᛶ) r0.ᲈᛵᲇᛶ) == r3) {
            return r0;
        }
        ᛴᲁᲀᛴ r1 = new ᛴᲁᲀᛴ(r3, (byte) 1);
        this.ᲇᛲᛲᛳ = r1;
        return r1;
    }

    public final void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r4) {
        ᛶᲇᛸᛵ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != r4) {
            ᲀᛲᛷᲈ r1 = this.ᲈᛵᲇᛶ;
            if (r0 != null) {
                ArrayList arrayList = r0.ᲈᛵᛷᛶ;
                if (arrayList != null) {
                    arrayList.remove(r1);
                }
                this.ᛶᛴᛵᲁ.setOnFlingListener(null);
            }
            this.ᛶᛴᛵᲁ = r4;
            if (r4 != null) {
                if (r4.getOnFlingListener() != null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("An instance of OnFlingListener already set.");
                    return;
                }
                this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(r1);
                this.ᛶᛴᛵᲁ.setOnFlingListener(this);
                new Scroller(this.ᛶᛴᛵᲁ.getContext(), new DecelerateInterpolator());
                ᛲᛲᛸᲈ();
            }
        }
    }

    public final ᛵᛴᛸᛴ ᲇᛸᛵᛶ(ᛵᛷᲇᛶ r3) {
        ᛴᲁᲀᛴ r0 = this.ᛸᛲᛵᲁ;
        if (r0 != null && ((ᛵᛷᲇᛶ) r0.ᲈᛵᲇᛶ) == r3) {
            return r0;
        }
        ᛴᲁᲀᛴ r1 = new ᛴᲁᲀᛴ(r3, (byte) 0);
        this.ᛸᛲᛵᲁ = r1;
        return r1;
    }

    public final int[] ᲈᛵᲇᛶ(ᛵᛷᲇᛶ r5, View view) {
        int[] iArr = new int[2];
        if (r5.ᛸᛲᛵᲁ()) {
            iArr[0] = ᲇᛲᛲᛳ(view, ᲇᛸᛵᛶ(r5));
        } else {
            iArr[0] = 0;
        }
        if (r5.ᲇᛸᛵᛶ()) {
            iArr[1] = ᲇᛲᛲᛳ(view, ᛴᛱᛲᛵ(r5));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }
}
