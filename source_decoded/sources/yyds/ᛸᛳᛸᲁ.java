package yyds;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛸᲁ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ;
    public List ᛷᲈᛸᲀ;
    public int ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(View view) {
        int i;
        int size = this.ᛷᲈᛸᲀ.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((ᛳᛵᲁᲈ) this.ᛷᲈᛸᲀ.get(i3)).ᛶᛴᛵᲁ;
            ᲈᲁᲀᲀ r5 = (ᲈᲁᲀᲀ) view3.getLayoutParams();
            if (view3 != view && !r5.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() && (i = (r5.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ() - this.ᛸᛲᛵᲁ) * this.ᲇᛸᛵᛶ) >= 0 && i < i2) {
                view2 = view3;
                if (i == 0) {
                    break;
                } else {
                    i2 = i;
                }
            }
        }
        if (view2 == null) {
            this.ᛸᛲᛵᲁ = -1;
        } else {
            this.ᛸᛲᛵᲁ = ((ᲈᲁᲀᲀ) view2.getLayoutParams()).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
        }
    }

    public final View ᲈᛵᲇᛶ(ᛴᲁᛲᛱ r5) {
        List list = this.ᛷᲈᛸᲀ;
        if (list == null) {
            View view = r5.ᛷᲈᛸᲀ(this.ᛸᛲᛵᲁ, Long.MAX_VALUE).ᛶᛴᛵᲁ;
            this.ᛸᛲᛵᲁ += this.ᲇᛸᛵᛶ;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((ᛳᛵᲁᲈ) this.ᛷᲈᛸᲀ.get(i)).ᛶᛴᛵᲁ;
            ᲈᲁᲀᲀ r2 = (ᲈᲁᲀᲀ) view2.getLayoutParams();
            if (!r2.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() && this.ᛸᛲᛵᲁ == r2.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ()) {
                ᛶᛴᛵᲁ(view2);
                return view2;
            }
        }
        return null;
    }
}
