package yyds;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛶᲀᲁ implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ View ᲈᛵᲇᛶ;

    public /* synthetic */ ᛶᛶᲀᲁ(View view, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.ᛶᛴᛵᲁ;
        View view = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                EditText editText = (EditText) view;
                if (i != 6) {
                    return false;
                }
                editText.clearFocus();
                return true;
            case 1:
                EditText editText2 = (EditText) view;
                if (i != 3) {
                    return false;
                }
                editText2.clearFocus();
                Object systemService = editText2.getContext().getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                }
                return true;
            default:
                if (i != 6) {
                    return false;
                }
                ᛴᛷᲇᲈ.ᛶᛴᛵᲁ(view, textView.getText().toString());
                return true;
        }
    }
}
