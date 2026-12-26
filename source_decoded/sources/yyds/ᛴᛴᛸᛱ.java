package yyds;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛸᛱ extends ᛸᛲᛷᲈ {
    public final /* synthetic */ ᲇᛶᛳᲀ ᛵᛷᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᛴᛸᛱ(ᲇᛶᛳᲀ r1, Context context) {
        super(context);
        this.ᛵᛷᛶ = r1;
    }

    @Override // yyds.ᛸᛲᛷᲈ
    public final void ᛴᛱᛲᛵ(View view, ᲇᛸᛸᲇ r8) {
        ᲇᛶᛳᲀ r0 = this.ᛵᛷᛶ;
        int[] iArr = r0.ᲈᛵᲇᛶ(r0.ᛶᛴᛵᲁ.getLayoutManager(), view);
        int i = iArr[0];
        int i2 = iArr[1];
        int iCeil = (int) Math.ceil(((double) ᲇᛲᛲᛳ(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
        if (iCeil > 0) {
            r8.ᛶᛴᛵᲁ = i;
            r8.ᲈᛵᲇᛶ = i2;
            r8.ᲇᛲᛲᛳ = iCeil;
            r8.ᲇᛸᛵᛶ = this.ᲀᛵᛵᲁ;
            r8.ᛴᛱᛲᛵ = true;
        }
    }

    @Override // yyds.ᛸᛲᛷᲈ
    public final int ᲇᛲᛲᛳ(int i) {
        return Math.min(100, super.ᲇᛲᛲᛳ(i));
    }

    @Override // yyds.ᛸᛲᛷᲈ
    public final float ᲈᛵᲇᛶ(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
