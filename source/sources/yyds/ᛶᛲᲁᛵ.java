package yyds;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛲᲁᛵ implements TextWatcher {
    public final /* synthetic */ ᲁᛸᛲᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᛲᲁᛵ(ᲁᛸᛲᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    private final void ᛶᛴᛵᲁ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᛸᛲᛵᲁ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲇᛲᛲᛳ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲈᛵᲇᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String string2;
        byte b = this.ᛴᛱᛲᛵ;
        ᲁᛸᛲᛶ r4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (editable == null || (string2 = editable.toString()) == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string2).toString()) == null) {
                    string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295249481568256L);
                }
                ImageView imageView = r4.ᲁᲈᛳᛸ;
                if (imageView != null) {
                    imageView.setVisibility(string.length() <= 0 ? 8 : 0);
                }
                ᛲᛶᛵᛴ r0 = r4.ᛷᲀᛴᛱ;
                ᛲᛲᛷ r1 = null;
                if (r0 != null) {
                    r0.ᲇᛲᛲᛳ(null);
                }
                r4.ᛷᲀᛴᛱ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r4.ᛵᛸᛵᛴ, new ᛵᛱᛲᛴ(r4, string, r1, (byte) 2));
                break;
            default:
                TextView textView = r4.ᲈᛶᛱᛳ;
                StringBuilder sb = new StringBuilder();
                sb.append(editable != null ? editable.length() : 0);
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-323828193955840L));
                textView.setText(sb.toString());
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.ᛴᛱᛲᛵ;
    }
}
