package yyds;

import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛲᲇᛶ implements Runnable {
    public final /* synthetic */ EditText ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᛵᛲᲇᛶ(EditText editText, String str, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = editText;
        this.ᲁᲈᲁᛶ = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        String str = this.ᲁᲈᲁᛶ;
        EditText editText = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                editText.setText(str);
                editText.setSelection(str.length());
                editText.requestFocus();
                break;
            default:
                editText.setText(str);
                editText.setSelection(str.length());
                editText.requestFocus();
                break;
        }
    }
}
