package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᛵᲈᛵ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᛸᛲᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(130);
    }

    public /* synthetic */ ᲀᛵᲈᛵ(Dialog dialog, Context context, ᛶᲀᛳᛲ r4) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲈᛵᲇᛶ = dialog;
        this.ᛸᛲᛵᲁ = context;
        this.ᲇᛲᛲᛳ = r4;
    }

    @Override // android.view.View.OnLongClickListener
    public final native boolean onLongClick(View view);

    public /* synthetic */ ᲀᛵᲈᛵ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
        this.ᛸᛲᛵᲁ = obj3;
    }
}
