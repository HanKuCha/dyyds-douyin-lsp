package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛷᛳᛲ implements View.OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(257);
    }

    public /* synthetic */ ᛵᛷᛳᛲ(Dialog dialog, Context context, ᛶᲀᛳᛲ r4) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛲᛲᛸᲈ = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᛵᛷᛳᛲ(Dialog dialog, Context context, ᛶᲀᛳᛲ r3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = r3;
    }

    public /* synthetic */ ᛵᛷᛳᛲ(Dialog dialog, ᛶᲀᛳᛲ r2, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = context;
    }
}
