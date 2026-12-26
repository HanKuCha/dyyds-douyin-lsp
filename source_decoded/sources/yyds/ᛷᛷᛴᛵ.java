package yyds;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛴᛵ {
    public static final WeakHashMap ᛸᛴᲈᛳ = new WeakHashMap();
    public final ᛱᲇᛸᛶ ᛲᛲᛸᲈ;
    public final ᲁᲈᛶᛴ ᛲᛴᲁᛷ;
    public final ᛱᲇᛸᛶ ᛴᛱᛲᛵ;
    public final ᲁᲈᛶᛴ ᛵᛷᛶ;
    public final ᲀᛴᛲᛲ ᛵᲇᛴᲇ;
    public final ᲁᲈᛶᛴ ᛶᛲᲁᲀ;
    public final ᛱᲇᛸᛶ ᛶᛴᛵᲁ;
    public final ᛳᛷᲀᛴ ᛷᲈᛸᲀ;
    public final ᛱᲇᛸᛶ ᛸᛲᛵᲁ;
    public final ᛱᲇᛸᛶ ᛸᛳᛱᛷ;
    public final ᲁᲈᛶᛴ ᛸᛳᛶᲁ;
    public final ᲁᲈᛶᛴ ᲀᛵᛵᲁ;
    public final ᲁᲈᛶᛴ ᲁᛱᲇᛳ;
    public final boolean ᲁᛵᲀᛵ;
    public final ᲁᲈᛶᛴ ᲁᲈᛳᛸ;
    public final ᛱᲇᛸᛶ ᲁᲈᲁᛶ;
    public final ᛱᲇᛸᛶ ᲇᛲᛲᛳ;
    public final ᛱᲇᛸᛶ ᲇᛸᛵᛶ;
    public final ᲁᲈᛶᛴ ᲇᲈᛱᛵ;
    public final ᛱᲇᛸᛶ ᲈᛵᲇᛶ;
    public int ᲈᛶᛱᛳ;

    public ᛷᛷᛴᛵ(View view) {
        ᛱᲇᛸᛶ r1 = new ᛱᲇᛸᛶ(4, "captionBar");
        this.ᛶᛴᛵᲁ = r1;
        ᛱᲇᛸᛶ r3 = new ᛱᲇᛸᛶ(128, "displayCutout");
        this.ᲈᛵᲇᛶ = r3;
        ᛱᲇᛸᛶ r5 = new ᛱᲇᛸᛶ(8, "ime");
        this.ᲇᛲᛲᛳ = r5;
        ᛱᲇᛸᛶ r7 = new ᛱᲇᛸᛶ(32, "mandatorySystemGestures");
        this.ᛸᛲᛵᲁ = r7;
        ᛱᲇᛸᛶ r9 = new ᛱᲇᛸᛶ(2, "navigationBars");
        this.ᲇᛸᛵᛶ = r9;
        ᛱᲇᛸᛶ r11 = new ᛱᲇᛸᛶ(1, "statusBars");
        this.ᛴᛱᛲᛵ = r11;
        ᛱᲇᛸᛶ r13 = new ᛱᲇᛸᛶ(519, "systemBars");
        this.ᛲᛲᛸᲈ = r13;
        ᛱᲇᛸᛶ r15 = new ᛱᲇᛸᛶ(16, "systemGestures");
        this.ᲁᲈᲁᛶ = r15;
        ᛱᲇᛸᛶ r6 = new ᛱᲇᛸᛶ(64, "tappableElement");
        this.ᛸᛳᛱᛷ = r6;
        ᲁᲈᛶᛴ r4 = new ᲁᲈᛶᛴ(new ᛵᲀᛶᛸ(0, 0, 0, 0), "waterfall");
        this.ᲀᛵᛵᲁ = r4;
        this.ᛷᲈᛸᲀ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
        new ᛶᛶᲁᛲ(new ᛶᛶᲁᛲ(new ᛶᛶᲁᛲ(r13, r5), r3), new ᛶᛶᲁᛲ(new ᛶᛶᲁᛲ(new ᛶᛶᲁᛲ(r6, r7), r15), r4));
        this.ᲁᲈᛳᛸ = ᛶᛸᛵᛶ.ᛶᛲᲈᲈ(4, "captionBarIgnoringVisibility");
        this.ᛶᛲᲁᲀ = ᛶᛸᛵᛶ.ᛶᛲᲈᲈ(2, "navigationBarsIgnoringVisibility");
        this.ᲁᛱᲇᛳ = ᛶᛸᛵᛶ.ᛶᛲᲈᲈ(1, "statusBarsIgnoringVisibility");
        this.ᛲᛴᲁᛷ = ᛶᛸᛵᛶ.ᛶᛲᲈᲈ(519, "systemBarsIgnoringVisibility");
        this.ᲇᲈᛱᛵ = ᛶᛸᛵᛶ.ᛶᛲᲈᲈ(64, "tappableElementIgnoringVisibility");
        this.ᛵᛷᛶ = new ᲁᲈᛶᛴ(new ᛵᲀᛶᛸ(0, 0, 0, 0), "imeAnimationTarget");
        this.ᛸᛳᛶᲁ = new ᲁᲈᛶᛴ(new ᛵᲀᛶᛸ(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(1711866249) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.ᲁᛵᲀᛵ = bool != null ? bool.booleanValue() : false;
        this.ᛵᲇᛴᲇ = new ᲀᛴᛲᛲ(this);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᲀᲇᲈᲇ r0 = ᛷᲀᲀ.ᛶᛴᛵᲁ(view);
        if (r0 != null) {
            ᛱᛲᛱᛴ r2 = r0.ᛶᛴᛵᲁ;
            r1.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(4));
            r3.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(128));
            r5.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(8));
            r7.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(32));
            r9.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(2));
            r11.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(1));
            r13.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(519));
            r15.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(16));
            r6.ᛴᛱᛲᛵ(r2.ᛵᛷᛶ(64));
        }
    }

    public static void ᲈᛵᲇᛶ(ᛷᛷᛴᛵ r5, ᲀᲇᲈᲇ r6) {
        boolean z = false;
        r5.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r6, 0);
        r5.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(4)));
        r5.ᛶᛲᲁᲀ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(2)));
        r5.ᲁᛱᲇᛳ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(1)));
        r5.ᛲᛴᲁᛷ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(519)));
        r5.ᲇᲈᛱᛵ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(64)));
        ᛵᲇᲀᲇ r7 = r6.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
        r5.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r7 != null ? ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(r7.ᛶᛴᛵᲁ.getWaterfallInsets()) : ᛱᛵᲁᲇ.ᲇᛸᛵᛶ));
        ᲀᛱᛳᛷ r0 = null;
        if (r7 != null) {
            Path path = Build.VERSION.SDK_INT >= 31 ? ᲇᲇᛲᛱ.ᲈᛵᲇᛶ(r7.ᛶᛴᛵᲁ) : null;
            if (path != null) {
                r0 = new ᲀᛱᛳᛷ(path);
            }
        }
        r5.ᛷᲈᛸᲀ.setValue(r0);
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛷᛲᛱᲇ r8 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
            if (r8 != null && r8.ᲁᲈᲁᛶ()) {
                z = true;
            }
        }
        if (z) {
            ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
        }
    }

    public final void ᛶᛴᛵᲁ(View view) {
        if (this.ᲈᛶᛱᛳ == 0) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            ᲀᛴᛲᛲ r0 = this.ᛵᲇᛴᲇ;
            ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(view, r0);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(r0);
            ᛸᛴᲀᲈ.ᲁᲈᛳᛸ(view, r0);
        }
        this.ᲈᛶᛱᛳ++;
    }
}
