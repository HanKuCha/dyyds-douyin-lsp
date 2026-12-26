package yyds;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛶᲀ extends ᲇᲀᛱᲁ {
    public final /* synthetic */ ᛲᛴᲁᛴ ᛸᛳᛱᛷ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛴᛶᲀ(ᛲᛴᲁᛴ r1) {
        super(1);
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲀᲇᲈᲇ ᲀᛵᛵᲁ(ᲀᲇᲈᲇ r6, List list) {
        ᛲᛴᲁᛴ r5 = this.ᛸᛳᛱᛷ;
        if (!r5.ᛸᛳᛶᲁ) {
            View childAt = r5.getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, r5.getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, r5.getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return r6.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ(iMax, iMax2, iMax3, iMax4);
            }
        }
        return r6;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲁᛱᛸᛱ ᲁᲈᛳᛸ(ᛵᛵᛳᲁ r6, ᲁᛱᛸᛱ r7) {
        ᛲᛴᲁᛴ r5 = this.ᛸᛳᛱᛷ;
        if (!r5.ᛸᛳᛶᲁ) {
            View childAt = r5.getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, r5.getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, r5.getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                ᛱᛵᲁᲇ r8 = ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(iMax, iMax2, iMax3, iMax4);
                int i = r8.ᛶᛴᛵᲁ;
                ᛱᛵᲁᲇ r1 = (ᛱᛵᲁᲇ) r7.ᲈᛵᲇᛶ;
                int i2 = r8.ᲈᛵᲇᛶ;
                int i3 = r8.ᲇᛲᛲᛳ;
                int i4 = r8.ᛸᛲᛵᲁ;
                return new ᲁᛱᛸᛱ(ᲀᲇᲈᲇ.ᛶᛴᛵᲁ(r1, i, i2, i3, i4), ᲀᲇᲈᲇ.ᛶᛴᛵᲁ((ᛱᛵᲁᲇ) r7.ᲇᛲᛲᛳ, i, i2, i3, i4));
            }
        }
        return r7;
    }
}
