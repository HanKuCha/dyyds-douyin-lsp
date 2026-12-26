package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᲈᲁᛸ implements View.OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Message ᛸᛳᛱᛷ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(69);
    }

    public /* synthetic */ ᲇᲈᲁᛸ(Dialog dialog, Context context, Message message) {
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = message;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᲇᲈᲁᛸ(Dialog dialog, Message message, Context context) {
        this.ᛲᛲᛸᲈ = dialog;
        this.ᛸᛳᛱᛷ = message;
        this.ᲁᲈᲁᛶ = context;
    }
}
