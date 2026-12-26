package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛴᲀᛳ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Dialog ᛸᛳᛱᛷ;
    public final /* synthetic */ Aweme ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(250);
    }

    public /* synthetic */ ᛳᛴᲀᛳ(Context context, Aweme aweme, Dialog dialog) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = aweme;
        this.ᛸᛳᛱᛷ = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᛳᛴᲀᛳ(Dialog dialog, Context context, Aweme aweme, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛸᛳᛱᛷ = dialog;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = aweme;
    }
}
