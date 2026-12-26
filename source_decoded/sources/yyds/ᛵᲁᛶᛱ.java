package yyds;

import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᲁᛶᛱ implements View.OnClickListener {
    public final /* synthetic */ ᲀᛶᲀᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ Message ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(182);
    }

    public /* synthetic */ ᛵᲁᛶᛱ(ᲀᛶᲀᛶ r2, Context context, Message message) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r2;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = message;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᛵᲁᛶᛱ(ᲀᛶᲀᛶ r1, Message message, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = message;
        this.ᛸᛳᛱᛷ = context;
    }
}
