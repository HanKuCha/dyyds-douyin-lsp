package yyds;

import android.view.View;
import android.widget.PopupWindow;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᲈᛶᲀ implements View.OnClickListener {
    public final /* synthetic */ PopupWindow ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(97);
    }

    public /* synthetic */ ᲇᲈᛶᲀ(PopupWindow popupWindow, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = popupWindow;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);
}
