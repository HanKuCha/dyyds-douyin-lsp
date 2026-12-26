package yyds;

import android.content.DialogInterface;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲈᛶᛸ implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(64);
    }

    public /* synthetic */ ᲁᲈᛶᛸ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final native void onDismiss(DialogInterface dialogInterface);
}
