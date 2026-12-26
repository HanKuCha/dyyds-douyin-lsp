package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛳᛶᛲ implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᲀᛲᲇ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛳᛶᛲ(Context context, ᲇᲀᛲᲇ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲀᛲᲇ r1 = this.ᲁᲈᲁᛶ;
        Context context = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r1, null, (byte) 5));
                break;
            case 1:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r1, null, (byte) 4));
                break;
            default:
                new AlertDialog.Builder(context).setTitle("确认恢复").setMessage("恢复插眼数据会删除所有现有的插眼数据和分类\n\n此操作不可撤销，是否继续？").setPositiveButton("确定恢复", new ᲁᛳᛶᛲ(context, r1, (byte) 0)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
        }
    }
}
