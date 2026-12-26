package yyds;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲀᛶ extends InputConnectionWrapper {
    public final TextView ᛶᛴᛵᲁ;
    public final ᛴᛶᛲᲀ ᲈᛵᲇᛶ;

    public ᲇᲈᲀᛶ(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        ᛴᛶᛲᲀ r0 = new ᛴᛶᛲᲀ((byte) 28);
        super(inputConnection, false);
        this.ᛶᛴᛵᲁ = textView;
        this.ᲈᛵᲇᛶ = r0;
        if (ᛵᲁᛲᛱ.ᲇᛲᛲᛳ()) {
            ᛵᲁᛲᛱ r2 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
            if (r2.ᲈᛵᲇᛶ() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            ᛷᛳᲀᛲ r3 = r2.ᲇᛸᛵᛶ;
            r3.getClass();
            Bundle bundle = editorInfo.extras;
            ᛸᛳᛸᲀ r4 = (ᛸᛳᛸᲀ) ((ᛶᛴᛲᲀ) r3.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ;
            int i = r4.ᛶᛴᛵᲁ(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i != 0 ? ((ByteBuffer) r4.ᛸᛳᛱᛷ).getInt(i + r4.ᛴᛱᛲᛵ) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.ᛶᛴᛵᲁ.getEditableText();
        this.ᲈᛵᲇᛶ.getClass();
        return ᛸᲀᲈᛷ.ᲈᛴᛱᲇ(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.ᛶᛴᛵᲁ.getEditableText();
        this.ᲈᛵᲇᛶ.getClass();
        return ᛸᲀᲈᛷ.ᲈᛴᛱᲇ(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
