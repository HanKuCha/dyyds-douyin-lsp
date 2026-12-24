package yyds;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛳᛴᛴ extends TextView {
    public int ᛲᛲᛸᲈ;
    public final ᲁᛴᛱᛵ ᛴᛱᛲᛵ;
    public final ᲁᛷᲀ ᛸᛳᛱᛷ;
    public ViewTreeObserver ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v3, types: [yyds.ᲁᛷᲀ] */
    public ᛶᛳᛴᛴ(Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295253776535552L);
        this.ᛴᛱᛲᛵ = new ᲁᛴᛱᛵ(new ᛳᛱᲈᛴ((byte) 21), new ᛳᛱᲈᛴ((byte) 22));
        this.ᛲᛲᛸᲈ = 100;
        this.ᛸᛳᛱᛷ = new ViewTreeObserver.OnPreDrawListener() { // from class: yyds.ᲁᛷᲀ
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
                return true;
            }
        };
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = this.ᲁᲈᲁᛶ;
        ᲁᛷᲀ r1 = this.ᛸᛳᛱᛷ;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(r1);
            }
        }
        this.ᲁᲈᲁᛶ = null;
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        viewTreeObserver2.addOnPreDrawListener(r1);
        this.ᲁᲈᲁᛶ = viewTreeObserver2;
        ᲈᛵᲇᛶ();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.ᲁᲈᲁᛶ;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this.ᛸᛳᛱᛷ);
            }
        }
        this.ᲁᲈᲁᛶ = null;
        super.onDetachedFromWindow();
    }

    public final void ᛶᛴᛵᲁ(ViewGroup viewGroup) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295288136273920L);
        ᲁᛴᛱᛵ r0 = this.ᛴᛱᛲᛵ;
        if (((WeakReference) r0.ᲁᲈᲁᛶ).get() != viewGroup) {
            r0.ᲁᲈᲁᛶ = new WeakReference(viewGroup);
        }
        ᲈᛵᲇᛶ();
    }

    public final void ᲈᛵᲇᛶ() {
        int i = this.ᛲᛲᛸᲈ;
        ViewParent parent = getParent();
        ᲁᛴᛱᛵ r2 = this.ᛴᛱᛲᛵ;
        Object obj = ((WeakReference) r2.ᲁᲈᲁᛶ).get();
        float f = 1.0f;
        if (obj != null && parent != null && ((ᛳᛱᲈᛴ) r2.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ(obj) == parent) {
            Object obj2 = ((ᛳᛱᲈᛴ) r2.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(obj);
            if (Math.abs(((Number) obj2).floatValue()) > Float.MAX_VALUE) {
                obj2 = null;
            }
            Float f2 = (Float) obj2;
            if (f2 != null) {
                f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f2.floatValue(), 0.0f, 1.0f);
            }
        }
        float f3 = (ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, 100) / 100.0f) * f;
        if (getAlpha() == f3) {
            return;
        }
        setAlpha(f3);
    }
}
