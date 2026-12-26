package yyds;

import android.view.KeyEvent;
import android.widget.TextView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᲈᛴᛲ implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ TextView ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(166);
    }

    public /* synthetic */ ᲀᲈᛴᛲ(TextView textView, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = textView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final native boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent);
}
