package yyds;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᛴᛱ {
    public final WeakReference ᛶᛴᛵᲁ;

    public ᲀᲀᛴᛱ(View view) {
        this.ᛶᛴᛵᲁ = new WeakReference(view);
    }

    public final void ᛶᛴᛵᲁ(float f) {
        View view = (View) this.ᛶᛴᛵᲁ.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void ᛸᛲᛵᲁ(ᛴᛸᛵᛶ r3) {
        View view = (View) this.ᛶᛴᛵᲁ.get();
        if (view != null) {
            if (r3 != null) {
                view.animate().setListener(new ᲁᛲᲈᛶ(r3, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void ᲇᛲᛲᛳ(long j) {
        View view = (View) this.ᛶᛴᛵᲁ.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void ᲇᛸᛵᛶ(float f) {
        View view = (View) this.ᛶᛴᛵᲁ.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    public final void ᲈᛵᲇᛶ() {
        View view = (View) this.ᛶᛴᛵᲁ.get();
        if (view != null) {
            view.animate().cancel();
        }
    }
}
