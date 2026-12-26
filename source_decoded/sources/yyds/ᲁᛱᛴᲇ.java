package yyds;

import android.content.Context;
import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᛴᲇ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᲀᛶᲀᛶ ᲇᛲᛲᛳ;
    public final /* synthetic */ Context ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(128);
    }

    public /* synthetic */ ᲁᛱᛴᲇ(Context context, ᲀᛶᲀᛶ r2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = context;
        this.ᲇᛲᛲᛳ = r2;
    }

    @Override // android.view.View.OnLongClickListener
    public final native boolean onLongClick(View view);
}
