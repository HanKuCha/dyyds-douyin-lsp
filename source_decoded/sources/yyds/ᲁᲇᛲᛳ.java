package yyds;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᛲᛳ extends ᛶᛳᲀᲁ implements ᛶᲀᛲᛶ {
    public ᛷᛷᛴᛵ ᛶᛱᛳᛸ;
    public ᛸᛵᲈᲇ ᛸᛴᲈᛳ;
    public ᲀᛸᲁᛱ ᲈᛴᛱᲇ;

    @Override // yyds.ᛶᛳᲀᲁ
    public final void ᛲᛸᛱᛷ() {
        super.ᛲᛸᛱᛷ();
        ᛶᛵᲈ.ᛸᛳᛶᲁ(this);
    }

    @Override // yyds.ᛶᛳᲀᲁ, yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        View view = ᛳᲁᛲᲁ.ᲇᲈᛷᲈ(this);
        ᛷᛷᛴᛵ r1 = this.ᛶᛱᛳᛸ;
        if (r1 != null) {
            int i = r1.ᲈᛶᛱᛳ - 1;
            r1.ᲈᛶᛱᛳ = i;
            if (i == 0) {
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(view, null);
                view.setWindowInsetsAnimationCallback(null);
                view.removeOnAttachStateChangeListener(r1.ᛵᲇᛴᲇ);
            }
        }
        super.ᛳᛵᲀᛶ();
    }

    @Override // yyds.ᛶᛳᲀᲁ, yyds.ᲁᛱᛵᲁ
    public final void ᛶᛵᛵᛷ() {
        View view = ᛳᲁᛲᲁ.ᲇᲈᛷᲈ(this);
        WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
        ᛷᛷᛴᛵ r1 = ᛶᛸᛵᛶ.ᲁᛵᲀᛵ(view);
        r1.ᛶᛴᛵᲁ(view);
        ᛸᛵᲈᲇ r0 = (ᛸᛵᲈᲇ) this.ᲈᛴᛱᲇ.ᲁᲈᲁᛶ(r1);
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, this.ᛸᛴᲈᛳ)) {
            this.ᛸᛴᲈᛳ = r0;
            ᛲᛸᛱᛷ();
        }
        this.ᛶᛱᛳᛸ = r1;
        super.ᛶᛵᛵᛷ();
    }

    @Override // yyds.ᛶᛳᲀᲁ
    public final ᛸᛵᲈᲇ ᛸᛸᛶᲈ(ᛸᛵᲈᲇ r2) {
        return new ᛶᛶᲁᛲ(r2, this.ᛸᛴᲈᛳ);
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r7, ᛲᲈᲀᲇ r8, long j) {
        int i = this.ᛵᲇᛴᲇ.ᛶᛴᛵᲁ(r7, r7.getLayoutDirection()) - this.ᲈᛶᛱᛳ.ᛶᛴᛵᲁ(r7, r7.getLayoutDirection());
        int i2 = this.ᛵᲇᛴᲇ.ᲈᛵᲇᛶ(r7) - this.ᲈᛶᛱᛳ.ᲈᛵᲇᛶ(r7);
        int i3 = (this.ᛵᲇᛴᲇ.ᲇᛲᛲᛳ(r7, r7.getLayoutDirection()) - this.ᲈᛶᛱᛳ.ᲇᛲᛲᛳ(r7, r7.getLayoutDirection())) + i;
        int i4 = (this.ᛵᲇᛴᲇ.ᛸᛲᛵᲁ(r7) - this.ᲈᛶᛱᛳ.ᛸᛲᛵᲁ(r7)) + i2;
        ᛳᛱ r6 = r8.ᲇᛸᛵᛶ(ᛴᛸᛶᛶ.ᲁᲈᲁᛶ(-i3, -i4, j));
        return r7.ᲀᛱᛶ(ᛴᛸᛶᛶ.ᛴᛱᛲᛵ(r6.ᛴᛱᛲᛵ + i3, j), ᛴᛸᛶᛶ.ᲇᛸᛵᛶ(r6.ᛲᛲᛸᲈ + i4, j), ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᲈᲁᛳ(r6, i, i2, (byte) 0));
    }
}
