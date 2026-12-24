package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛸᛶᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ CustomRecyclerView ᛸᛳᛱᛷ;
    public final /* synthetic */ LinearLayout ᲀᛵᛵᲁ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛸᛶᛳ(byte b, Context context, LinearLayout linearLayout, TextView textView, CustomRecyclerView customRecyclerView) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = textView;
        this.ᛸᛳᛱᛷ = customRecyclerView;
        this.ᲀᛵᛵᲁ = linearLayout;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲀᛷᛶᛳ r11 = (ᲀᛷᛶᛳ) obj;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336863419699200L);
                Context context = this.ᛲᛲᛸᲈ;
                ᛳᛷᲁᲈ.ᲇᛲᛲᛳ(context, r11, new ᛱᛷᛲᛴ((byte) 1, context, this.ᲀᛵᛵᲁ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ));
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336889189502976L);
                Context context2 = this.ᛲᛲᛸᲈ;
                ᛱᛷᛲᛴ r4 = new ᛱᛷᛲᛴ((byte) 2, context2, this.ᲀᛵᛵᲁ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ);
                new AlertDialog.Builder(context2).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335385950949376L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335407425785856L) + r11.ᲁᲈᛳᛸ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335446080491520L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335527684870144L), new ᛲᛸᲇᲇ(r11, context2, r4, (byte) 2)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-335540569772032L), (DialogInterface.OnClickListener) null).show();
                break;
        }
        return r1;
    }
}
