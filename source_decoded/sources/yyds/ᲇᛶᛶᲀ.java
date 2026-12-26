package yyds;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛶᲀ extends ᛱᛴᛵᛷ implements Runnable {
    public final WeakReference ᛴᛱᛲᛵ;

    public ᲇᛶᛶᲀ(EditText editText) {
        this.ᛴᛱᛲᛵ = new WeakReference(editText);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᲁᲀᲇᛱ.ᛶᛴᛵᲁ((EditText) this.ᛴᛱᛲᛵ.get(), 1);
    }

    @Override // yyds.ᛱᛴᛵᛷ
    public final void ᲈᛵᲇᛶ() {
        Handler handler;
        EditText editText = (EditText) this.ᛴᛱᛲᛵ.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
