package yyds;

import android.app.Activity;
import android.content.DialogInterface;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᲀᛷ implements DialogInterface.OnShowListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛴᛵᲁ;
    public final /* synthetic */ Activity ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(216);
    }

    public /* synthetic */ ᲇᲀᛷ(ᛶᲀᛳᛲ r1, Activity activity) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = activity;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final native void onShow(DialogInterface dialogInterface);
}
