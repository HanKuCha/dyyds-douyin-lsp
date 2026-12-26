package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.View$OnClickListener;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: loaded from: classes_strings_decoded.dex (restored from inlined class) */
public final /* synthetic */ class ᲈᛸᛸᛳ implements View$OnClickListener {
    public final /* synthetic */ Dialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Integer ᛷᲈᛸᲀ;
    public final /* synthetic */ String ᛸᛳᛱᛷ;
    public final /* synthetic */ Aweme ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(169);
    }

    public /* synthetic */ ᲈᛸᛸᛳ(Dialog dialog, Context context, String str, Aweme aweme, Integer num, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = str;
        this.ᲀᛵᛵᲁ = aweme;
        this.ᛷᲈᛸᲀ = num;
    }

    @Override // android.view.View$OnClickListener
    public final native void onClick(View view);
}
