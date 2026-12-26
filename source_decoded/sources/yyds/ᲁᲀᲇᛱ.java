package yyds;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᲇᛱ implements TextWatcher {
    public ᲇᛶᛶᲀ ᛲᛲᛸᲈ;
    public final EditText ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ = true;

    public ᲁᲀᲇᛱ(EditText editText) {
        this.ᛴᛱᛲᛵ = editText;
    }

    public static void ᛶᛴᛵᲁ(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            ᛵᲁᛲᛱ r1 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
            if (editableText == null) {
                length = 0;
            } else {
                r1.getClass();
                length = editableText.length();
            }
            r1.ᛴᛱᛲᛵ(0, length, 0, editableText);
            if (selectionStart < 0) {
                if (selectionEnd >= 0) {
                    Selection.setSelection(editableText, selectionEnd);
                }
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else {
                Selection.setSelection(editableText, selectionStart);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.ᛴᛱᛲᛵ;
        if (!editText.isInEditMode() && this.ᲁᲈᲁᛶ && ᛵᲁᛲᛱ.ᲇᛲᛲᛳ() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int i4 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ();
            if (i4 != 0) {
                if (i4 == 1) {
                    ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (i4 != 3) {
                    return;
                }
            }
            ᛵᲁᛲᛱ r3 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
            ᲇᛶᛶᲀ r4 = this.ᛲᛲᛸᲈ;
            if (r4 == null) {
                r4 = new ᲇᛶᛶᲀ(editText);
                this.ᛲᛲᛸᲈ = r4;
            }
            r3.ᛲᛲᛸᲈ(r4);
        }
    }
}
