package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᲁᛲᲈ implements View.OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(198);
    }

    public /* synthetic */ ᛷᲁᛲᲈ(Context context, String str, Dialog dialog) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = str;
        this.ᛲᛲᛸᲈ = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᛷᲁᛲᲈ(Dialog dialog, String str, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = context;
    }
}
