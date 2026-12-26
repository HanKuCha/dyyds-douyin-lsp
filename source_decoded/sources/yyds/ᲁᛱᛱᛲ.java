package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᛱᛲ {
    public final /* synthetic */ ᛶᲇᛸᛵ ᛶᛴᛵᲁ;

    public /* synthetic */ ᲁᛱᛱᛲ(ᛶᲇᛸᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public final void ᛶᛴᛵᲁ(ᛳᛵᲁᲈ r8, ᛸᛸᛳᛶ r9, ᛸᛸᛳᛶ r10) {
        boolean z;
        r8.ᛲᛴᲁᛷ(false);
        ᛶᲇᛸᛵ r7 = this.ᛶᛴᛵᲁ;
        ᛸᲇᲀᛲ r1 = (ᛸᲇᲀᛲ) r7.ᛶᛱᛸᛲ;
        if (r9 != null) {
            r1.getClass();
            int i = r9.ᛶᛴᛵᲁ;
            int i2 = r10.ᛶᛴᛵᲁ;
            if (i == i2 && r9.ᲈᛵᲇᛶ == r10.ᲈᛵᲇᛶ) {
                r1.ᲁᲈᛳᛸ(r8);
                r8.ᛶᛴᛵᲁ.setAlpha(0.0f);
                r1.ᛸᛳᛱᛷ.add(r8);
                z = true;
            } else {
                z = r1.ᛲᛲᛸᲈ(r8, i, r9.ᲈᛵᲇᛶ, i2, r10.ᲈᛵᲇᛶ);
            }
        } else {
            r1.ᲁᲈᛳᛸ(r8);
            r8.ᛶᛴᛵᲁ.setAlpha(0.0f);
            r1.ᛸᛳᛱᛷ.add(r8);
            z = true;
        }
        if (z) {
            r7.ᛷᲀᛸᛶ();
        }
    }

    public final void ᲇᛲᛲᛳ(int i) {
        ᛶᲇᛸᛵ r1 = this.ᛶᛴᛵᲁ;
        View childAt = r1.getChildAt(i);
        if (childAt != null) {
            r1.ᛵᛷᛶ(childAt);
            childAt.clearAnimation();
        }
        r1.removeViewAt(i);
    }

    public final void ᲈᛵᲇᛶ(ᛳᛵᲁᲈ r8, ᛸᛸᛳᛶ r9, ᛸᛸᛳᛶ r10) {
        int top;
        int left;
        boolean z;
        ᛶᲇᛸᛵ r7 = this.ᛶᛴᛵᲁ;
        r7.ᲁᲈᲁᛶ.ᲁᲈᛳᛸ(r8);
        r7.ᛲᛲᛸᲈ(r8);
        r8.ᛲᛴᲁᛷ(false);
        ᛸᲇᲀᛲ r1 = (ᛸᲇᲀᛲ) r7.ᛶᛱᛸᛲ;
        r1.getClass();
        int i = r9.ᛶᛴᛵᲁ;
        int i2 = r9.ᲈᛵᲇᛶ;
        View view = r8.ᛶᛴᛵᲁ;
        if (r10 == null) {
            left = view.getLeft();
            top = view.getTop();
        } else {
            int i3 = r10.ᛶᛴᛵᲁ;
            top = r10.ᲈᛵᲇᛶ;
            left = i3;
        }
        if (r8.ᛸᛳᛱᛷ() || (i == left && i2 == top)) {
            r1.ᲁᲈᛳᛸ(r8);
            r1.ᲁᲈᲁᛶ.add(r8);
            z = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z = r1.ᛲᛲᛸᲈ(r8, i, i2, left, top);
        }
        if (z) {
            r7.ᛷᲀᛸᛶ();
        }
    }
}
