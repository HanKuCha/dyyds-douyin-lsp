package yyds;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᲈᲇ implements TextWatcher {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᲈᲇᛸ ᛸᛳᛱᛷ;
    public final /* synthetic */ ImageView ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(174);
    }

    public ᛱᛶᲈᲇ(ᛶᲀᛳᛲ r1, ᛶᲀᛳᛲ r2, ImageView imageView, ᛶᲈᲇᛸ r4) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = imageView;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // android.text.TextWatcher
    public final native void afterTextChanged(Editable editable);

    @Override // android.text.TextWatcher
    public final native void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3);

    @Override // android.text.TextWatcher
    public final native void onTextChanged(CharSequence charSequence, int i, int i2, int i3);
}
