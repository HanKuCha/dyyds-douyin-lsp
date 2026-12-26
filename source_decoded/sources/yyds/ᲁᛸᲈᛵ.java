package yyds;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᲈᛵ implements InputFilter {
    public final TextView ᛶᛴᛵᲁ;
    public ᛶᲈᲇᛳ ᲈᛵᲇᛶ;

    public ᲁᛸᲈᛵ(TextView textView) {
        this.ᛶᛴᛵᲁ = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r1 != 3) goto L24;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.ᛶᛴᛵᲁ;
        if (!textView.isInEditMode()) {
            int i5 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ();
            if (i5 != 0) {
                if (i5 == 1) {
                    if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        return ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᛴᛱᛲᛵ(0, charSequence.length(), 0, charSequence);
                    }
                }
            }
            ᛵᲁᛲᛱ r5 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
            ᛶᲈᲇᛳ r6 = this.ᲈᛵᲇᛶ;
            if (r6 == null) {
                r6 = new ᛶᲈᲇᛳ(textView, this);
                this.ᲈᛵᲇᛶ = r6;
            }
            r5.ᛲᛲᛸᲈ(r6);
            return charSequence;
        }
        return charSequence;
    }
}
