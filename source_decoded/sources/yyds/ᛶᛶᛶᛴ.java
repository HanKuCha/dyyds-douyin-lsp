package yyds;

import android.view.View;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛶᛶᛴ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ View ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(81);
    }

    public /* synthetic */ ᛶᛶᛶᛴ(View view, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final native boolean onLongClick(View view);
}
