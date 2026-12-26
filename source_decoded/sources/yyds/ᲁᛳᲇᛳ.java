package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᲇᛳ extends ᛳᲇᲇᛶ {
    @Override // yyds.ᛳᲇᲇᛶ, yyds.ᛱᛴᲀᲁ
    public final String ᛲᛲᛸᲈ() {
        return ᲁᛳᲇᛳ.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final boolean ᛴᛸᲁᛷ() {
        int i = this.ᛳᛱᲈᛳ;
        if (i != 0) {
            return i == 1;
        }
        return this.ᲁᛱᲇᛳ;
    }

    @Override // yyds.ᛳᲇᲇᛶ, yyds.ᛱᛴᲀᲁ
    public final void ᲀᲈᛳᲁ() {
        int i;
        EditText editText;
        if (ᛲᛴᲁᛷ() != null) {
            ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(ᛲᛴᲁᛷ());
            this.ᛲᛴᲁᛷ = false;
        }
        RelativeLayout relativeLayout = this.dialogImpl.ᛲᛲᛸᲈ;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        int i2 = 1712062607;
        if (ᛶᛲᲁᲀ(ᛲᲀᛳᛶ()) != 0) {
            i = ᛶᛲᲁᲀ(ᛲᲀᛳᛶ());
        } else {
            boolean z = ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            i = z ? 1712062606 : 1712062607;
        }
        if (i != 0) {
            i2 = i;
        } else if (ᛲᲀᛳᛶ()) {
            i2 = 1712062606;
        }
        ᲇᲇᛶᲀ r0 = this.dialogImpl;
        String string = (r0 == null || (editText = r0.ᲁᲈᲁᛶ) == null) ? this.ᲁᛳᛵᲀ : editText.getText().toString();
        this.ᛸᛳᛶᲁ = 0L;
        View view = ᛸᛲᛵᲁ(i2);
        this.dialogImpl = new ᲇᲇᛶᲀ(this, view);
        if (view != null) {
            view.setTag(this.ᲇᛵᲀᛷ);
        }
        ᛱᛴᲀᲁ.ᛵᛱᛲᛴ(view);
        this.ᲁᛳᛵᲀ = string;
        ᛶᛱᛸᛲ();
    }
}
