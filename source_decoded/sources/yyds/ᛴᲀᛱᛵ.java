package yyds;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛱᛵ {
    public ᛱᲈᛳᛲ ᛸᛲᛵᲁ;
    public BaseInterpolator ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public long ᲈᛵᲇᛶ = -1;
    public final ᛳᛷᲁᛶ ᛴᛱᛲᛵ = new ᛳᛷᲁᛶ(this);
    public final ArrayList ᛶᛴᛵᲁ = new ArrayList();

    public final void ᛶᛴᛵᲁ() {
        if (this.ᲇᛸᛵᛶ) {
            Iterator it = this.ᛶᛴᛵᲁ.iterator();
            while (it.hasNext()) {
                ((ᲀᲀᛴᛱ) it.next()).ᲈᛵᲇᛶ();
            }
            this.ᲇᛸᛵᛶ = false;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        View view;
        if (this.ᲇᛸᛵᛶ) {
            return;
        }
        for (ᲀᲀᛴᛱ r1 : this.ᛶᛴᛵᲁ) {
            long j = this.ᲈᛵᲇᛶ;
            if (j >= 0) {
                r1.ᲇᛲᛲᛳ(j);
            }
            BaseInterpolator baseInterpolator = this.ᲇᛲᛲᛳ;
            if (baseInterpolator != null && (view = (View) r1.ᛶᛴᛵᲁ.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.ᛸᛲᛵᲁ != null) {
                r1.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ);
            }
            View view2 = (View) r1.ᛶᛴᛵᲁ.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.ᲇᛸᛵᛶ = true;
    }
}
