package yyds;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛷᛶ extends ᲀᲀᛵᲈ {
    public final /* synthetic */ ᛱᛳᲀᛳ ᛶᛲᲁᲀ;
    public final /* synthetic */ byte ᲁᲈᛳᛸ = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛳᛷᛶ(ᛱᛳᲀᛳ r9, Context context, ᲀᛲᲁᛲ r11, View view) {
        super(context, r11, view, false, 1711538210, 0);
        this.ᛶᛲᲁᲀ = r9;
        if ((r11.ᲀᲈᛳᲁ.ᲇᲀᛴᛸ & 32) != 32) {
            View view2 = r9.ᲁᛱᲇᛳ;
            this.ᲇᛸᛵᛶ = view2 == null ? (View) r9.ᛶᛲᲁᲀ : view2;
        }
        ᛶᲀᛸᛱ r8 = r9.ᲁᛵᛵᛶ;
        this.ᲁᲈᲁᛶ = r8;
        ᛷᛷᲈᲈ r10 = this.ᛸᛳᛱᛷ;
        if (r10 != null) {
            r10.ᛸᛲᛵᲁ(r8);
        }
    }

    @Override // yyds.ᲀᲀᛵᲈ
    public final void ᲇᛲᛲᛳ() {
        byte b = this.ᲁᲈᛳᛸ;
        ᛱᛳᲀᛳ r2 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᲇᲈᛷᲈ = null;
                super.ᲇᛲᛲᛳ();
                break;
            default:
                ᛳᛱᛶᲈ r0 = r2.ᲁᲈᲁᛶ;
                if (r0 != null) {
                    r0.ᲇᛲᛲᛳ(true);
                }
                r2.ᛶᛱᛳᛸ = null;
                super.ᲇᛲᛲᛳ();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛳᛷᛶ(ᛱᛳᲀᛳ r9, Context context, ᛳᛱᛶᲈ r11, View view) {
        super(context, r11, view, true, 1711538210, 0);
        this.ᛶᛲᲁᲀ = r9;
        this.ᛴᛱᛲᛵ = 8388613;
        ᛶᲀᛸᛱ r8 = r9.ᲁᛵᛵᛶ;
        this.ᲁᲈᲁᛶ = r8;
        ᛷᛷᲈᲈ r10 = this.ᛸᛳᛱᛷ;
        if (r10 != null) {
            r10.ᛸᛲᛵᲁ(r8);
        }
    }
}
