package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛲᲀᛶ implements View.OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ boolean ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(19);
    }

    public /* synthetic */ ᲈᛲᲀᛶ(Dialog dialog, Context context, Object obj, boolean z, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = context;
        this.ᲀᛵᛵᲁ = obj;
        this.ᛸᛳᛱᛷ = z;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);
}
