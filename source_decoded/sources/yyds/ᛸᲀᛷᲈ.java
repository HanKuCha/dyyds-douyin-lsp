package yyds;

import android.app.Dialog;
import android.content.DialogInterface;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲀᛷᲈ implements DialogInterface.OnShowListener {
    public final /* synthetic */ Dialog ᛶᛴᛵᲁ;
    public final /* synthetic */ String ᛸᛲᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛷᛲᛴᛵ ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(36);
    }

    public /* synthetic */ ᛸᲀᛷᲈ(Dialog dialog, ᛷᛲᛴᛵ r2, Object obj, String str) {
        this.ᛶᛴᛵᲁ = dialog;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = obj;
        this.ᛸᛲᛵᲁ = str;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final native void onShow(DialogInterface dialogInterface);
}
