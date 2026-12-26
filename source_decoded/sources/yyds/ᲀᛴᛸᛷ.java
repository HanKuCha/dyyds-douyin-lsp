package yyds;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛸᛷ extends ᲈᛳᛷᛷ {
    public final ᛶᲈᛳᲇ ᛸᛳᛱᛷ;

    public ᲀᛴᛸᛷ(TextView textView) {
        this.ᛸᛳᛱᛷ = new ᛶᲈᛳᲇ(textView);
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final InputFilter[] ᛵᲇᛴᲇ(InputFilter[] inputFilterArr) {
        return !ᛵᲁᛲᛱ.ᲇᛲᛲᛳ() ? inputFilterArr : this.ᛸᛳᛱᛷ.ᛵᲇᛴᲇ(inputFilterArr);
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᲀᲈᛳᲁ(boolean z) {
        boolean z2 = ᛵᲁᛲᛱ.ᲇᛲᛲᛳ();
        ᛶᲈᛳᲇ r1 = this.ᛸᛳᛱᛷ;
        if (z2) {
            r1.ᲀᲈᛳᲁ(z);
        } else {
            r1.ᛷᲈᛸᲀ = z;
        }
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᲇᛵᲀᛷ(boolean z) {
        if (ᛵᲁᛲᛱ.ᲇᛲᛲᛳ()) {
            this.ᛸᛳᛱᛷ.ᲇᛵᲀᛷ(z);
        }
    }
}
