package yyds;

import android.content.DialogInterface;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲁᛶᛲ implements DialogInterface.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Serializable ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛵᲈᛸᛸ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲁᛶᛲ(ᲈᛶᛶᛱ r2, ᛶᲀᛳᛲ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛵᲈᛸᛸ r8) {
        this.ᛶᛲᲁᲀ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = r7;
        this.ᲁᲈᛳᛸ = r8;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String[] strArr = (String[]) obj;
                String str = null;
                if (i != 0) {
                    if (i == 1) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336511232380928L);
                    } else if (i == 2) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336524117282816L);
                    }
                }
                ᛶᲀᛳᛲ r3 = this.ᛲᛲᛸᲈ;
                r3.ᛴᛱᛲᛵ = str;
                ᛵᲈᛸᛸ r6 = this.ᲁᲈᛳᛸ;
                r6.ᲀᛵᛵᲁ.setText(strArr[i]);
                ᛳᛷᲁᲈ.ᲈᛵᲇᛶ(this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, r3, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, r6);
                break;
            default:
                ᛵᛷᛳᛵ.ᛲᛲᛸᲈ((ᲈᛶᛶᛱ) obj);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336365203492864L));
                ᛳᛷᲁᲈ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ᛲᲁᛶᛲ(ᛶᲀᛳᛲ r2, ᛵᲈᛸᛸ r3, String[] strArr, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᛳᛸ = r3;
        this.ᛶᛲᲁᲀ = strArr;
        this.ᲁᲈᲁᛶ = r5;
        this.ᛸᛳᛱᛷ = r6;
        this.ᲀᛵᛵᲁ = r7;
        this.ᛷᲈᛸᲀ = r8;
    }
}
