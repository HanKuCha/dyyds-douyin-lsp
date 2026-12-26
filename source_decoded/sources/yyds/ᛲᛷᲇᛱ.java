package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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
                AlertDialog.Builder title = new AlertDialog.Builder((Context) r6.ᲇᛲᛲᛳ).setTitle("确认删除");
                StringBuilder sb = new StringBuilder("确定要删除这条历史记录吗？\n\n音色: ");
                ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, r8.ᛸᛲᛵᲁ, -350684624457728L);
                String str = r8.ᲈᛵᲇᛶ;
                sb.append(ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(30, str));
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(str.length() > 30 ? -350710394261504L : -350727574130688L));
                title.setMessage(sb.toString()).setPositiveButton("删除", new ᲈᛵᲁᲀ(r8, r6, (byte) 1)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
        }
        return r1;
    }
}
