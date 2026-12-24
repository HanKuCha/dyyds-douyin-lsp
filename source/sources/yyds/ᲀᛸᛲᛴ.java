package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛸᛲᛴ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛸᲁᛳ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛸᛲᛴ(Context context, ᛶᲀᛳᛲ r2, ᛱᛸᲁᛳ r3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛱᛸᲁᛳ r0 = this.ᛸᛳᛱᛷ;
        ᛶᲀᛳᛲ r1 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111326097051648L);
                ᛱᛴᛱᛱ r6 = (ᛱᛴᛱᛱ) r1.ᛴᛱᛲᛵ;
                Context context = this.ᛲᛲᛸᲈ;
                ᛴᛳᛳᛵ.ᛲᛲᛱᲀ(context, str, r6, null, new ᛳᲈᲁᛲ(r1, (ᛷᛵᲇᛴ) r0, context, (byte) 10), 8);
                break;
            case 1:
                String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111467830972416L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111480715874304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111515075612672L)};
                new AlertDialog.Builder(this.ᛲᛲᛸᲈ).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111527960514560L)).setItems(strArr, new ᛲᛸᲇᲇ(r1, strArr, r0, (byte) 4)).show();
                break;
            default:
                Object obj = r1.ᛴᛱᛲᛵ;
                ᛳᛷᲁᲈ.ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ, obj != null ? Collections.singletonList(obj) : ᛶᛳᛲᲇ.ᛴᛱᛲᛵ, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111648219598848L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-111686874304512L), new ᛲᛳᛱ(r1, r0, (byte) 7));
                break;
        }
    }
}
