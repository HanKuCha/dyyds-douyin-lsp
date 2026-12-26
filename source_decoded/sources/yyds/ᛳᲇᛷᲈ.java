package yyds;

import android.view.View;
import android.widget.EditText;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲇᛷᲈ implements View.OnClickListener {
    public final /* synthetic */ EditText ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    static {
        NativeUtil.classesInit0(95);
    }

    public /* synthetic */ ᛳᲇᛷᲈ(EditText editText, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = editText;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);
}
