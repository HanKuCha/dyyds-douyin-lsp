package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛷᲇᛱ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲁᛳᲇ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᛷᲇᛱ(ᲁᛳᲇ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲁᛳᲇ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AlertDialog alertDialog = (AlertDialog) r6.ᛸᛲᛵᲁ;
                ᛶᲇᲇᲇ r7 = (ᛶᲇᲇᲇ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350852128182272L);
                ᛳᛳᲁᛸ r2 = (ᛳᛳᲁᛸ) r6.ᛸᛳᛱᛷ;
                if (r2 != null) {
                    r2.ᛴᛱᛲᛵ(r7, alertDialog);
                }
                r6.ᛲᛲᛸᲈ();
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                break;
            default:
                ᛶᲇᲇᲇ r8 = (ᛶᲇᲇᲇ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350873603018752L);
                AlertDialog.Builder title = new AlertDialog.Builder((Context) r6.ᲇᛲᛲᛳ).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350577250275328L));
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350598725111808L));
                ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, r8.ᛸᛲᛵᲁ, -350684624457728L);
                String str = r8.ᲈᛵᲇᛶ;
                sb.append(ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(30, str));
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(str.length() > 30 ? -350710394261504L : -350727574130688L));
                title.setMessage(sb.toString()).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350731869097984L), new ᲈᛵᲁᲀ(r8, r6, (byte) 1)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350744753999872L), (DialogInterface.OnClickListener) null).show();
                break;
        }
        return r1;
    }
}
