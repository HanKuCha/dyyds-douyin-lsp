package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᛸᛲᛵ implements View.OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(230);
    }

    public /* synthetic */ ᛴᛸᛲᛵ(Dialog dialog, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = context;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);
}
