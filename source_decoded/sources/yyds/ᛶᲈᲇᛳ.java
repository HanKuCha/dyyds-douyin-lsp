package yyds;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᲇᛳ extends ᛱᛴᛵᛷ implements Runnable {
    public final WeakReference ᛲᛲᛸᲈ;
    public final WeakReference ᛴᛱᛲᛵ;

    public ᛶᲈᲇᛳ(TextView textView, ᲁᛸᲈᛵ r3) {
        this.ᛴᛱᛲᛵ = new WeakReference(textView);
        this.ᛲᛲᛸᲈ = new WeakReference(r3);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.ᛴᛱᛲᛵ.get();
        InputFilter inputFilter = (InputFilter) this.ᛲᛲᛸᲈ.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    ᛵᲁᛲᛱ r1 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
                    if (text == null) {
                        length = 0;
                    } else {
                        r1.getClass();
                        length = text.length();
                    }
                    CharSequence charSequence = r1.ᛴᛱᛲᛵ(0, length, 0, text);
                    if (text != charSequence) {
                        int selectionStart = Selection.getSelectionStart(charSequence);
                        int selectionEnd = Selection.getSelectionEnd(charSequence);
                        textView.setText(charSequence);
                        if (charSequence instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequence;
                            if (selectionStart < 0) {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // yyds.ᛱᛴᛵᛷ
    public final void ᲈᛵᲇᛶ() {
        Handler handler;
        TextView textView = (TextView) this.ᛴᛱᛲᛵ.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
