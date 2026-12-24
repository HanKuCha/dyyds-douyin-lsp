package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛸᲇᲇ implements DialogInterface.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᛸᲇᲇ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        Object obj3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Object obj4 = ((List) obj2).get(i);
                ((ᛶᲀᛳᛲ) obj3).ᛴᛱᛲᛵ = obj4;
                ((TextView) ((ᲈᲇᛱᲁ) obj).ᲁᲈᛳᛸ).setText(((ᲀᛷᛶᛳ) obj4).ᲁᲈᛳᛸ());
                break;
            case 1:
                ᛵᛷᛳᛵ.ᛲᛲᛸᲈ((ᲈᛶᛶᛱ) obj3);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-403645866184704L));
                ((AlertDialog) obj2).dismiss();
                ((ᛷᛲᲁᛶ) obj).ᲈᛵᲇᛶ();
                break;
            case 2:
                ᲀᛷᛶᛳ r4 = (ᲀᛷᛶᛳ) obj3;
                Context context = (Context) obj2;
                ᛱᛷᛲᛴ r0 = (ᛱᛷᛲᛴ) obj;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲀᛵᛵᲁ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336949319045120L))) {
                    ᛷᛷᛶᛶ r5 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
                    ᛵᛷᛳᛵ.ᛶᛴᛵᲁ(r4.ᲀᛵᛵᲁ());
                    ᛵᛶᛴᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛵᛶᛴᛱ.ᲈᛵᲇᛶ(context);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336983678783488L));
                    r0.ᲈᛵᲇᛶ();
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337000858652672L));
                }
                break;
            case 3:
                ᛶᛱᛴᛶ r6 = (ᛶᛱᛴᛶ) obj3;
                ᛲᲁᛴᛸ r7 = ᛶᛱᛴᛶ.ᲇᛸᛵᛶ;
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r6.ᛸᛲᛵᲁ, new ᛱᲀᛷᛴ((Uri) obj2, null, (ᛴᛳᲁᛱ) obj, r6));
                break;
            default:
                ᛶᲀᛳᛲ r8 = (ᛶᲀᛳᛲ) obj3;
                r8.ᛴᛱᛲᛵ = ((String[]) obj2)[i];
                ᛸᲁᛵᛸ.ᛶᛴᛵᲁ(r8, (ᛱᛸᲁᛳ) obj);
                break;
        }
    }
}
