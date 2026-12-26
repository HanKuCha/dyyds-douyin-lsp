package yyds;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛱᛵ implements KeyListener {
    public final KeyListener ᛶᛴᛵᲁ;

    public ᲇᲇᛱᛵ(KeyListener keyListener) {
        this.ᛶᛴᛵᲁ = keyListener;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.ᛶᛴᛵᲁ.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.ᛶᛴᛵᲁ.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean z;
        if (i != 67) {
            z = i != 112 ? false : ᛸᲀᲈᛷ.ᲁᛱᲇᛳ(editable, keyEvent, true);
        } else {
            z = ᛸᲀᲈᛷ.ᲁᛱᲇᛳ(editable, keyEvent, false);
        }
        if (!z) {
            return this.ᛶᛴᛵᲁ.onKeyDown(view, editable, i, keyEvent);
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.ᛶᛴᛵᲁ.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.ᛶᛴᛵᲁ.onKeyUp(view, editable, i, keyEvent);
    }
}
