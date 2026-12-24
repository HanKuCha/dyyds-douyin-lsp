package yyds;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛵᛵᛶ implements TextWatcher {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public ᲁᛵᛵᛶ(View view, ᲈᲀᛸᛱ r2, Context context) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = view;
        this.ᲁᲈᲁᛶ = context;
    }

    private final void ᛲᛲᛸᲈ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᛴᛱᛲᛵ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᛶᛴᛵᲁ(Editable editable) {
    }

    private final void ᛸᛲᛵᲁ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲁᲈᲁᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲇᛲᛲᛳ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲇᛸᛵᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲈᛵᲇᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String string2;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                if (!((ᲇᲇᛱᛱ) obj).ᛴᛱᛲᛵ) {
                    View view = (View) obj2;
                    if (editable != null && (string = editable.toString()) != null) {
                        ᛴᛷᲇᲈ.ᛶᛴᛵᲁ(view, string);
                        break;
                    }
                }
                break;
            case 2:
                if (editable == null || (string2 = editable.toString()) == null) {
                    string2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270889957560320L);
                }
                ᛴᛵᛵᛶ.ᲀᛵᛵᲁ((View) obj, (View) obj2, string2);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-14972800733184L);
                ᛷᛸᛵᛴ.ᛲᲈᛳᲀ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[78], string2);
                break;
            default:
                ᲈᲀᛸᛱ.ᛷᲈᛸᲀ((Context) obj2, (View) obj, ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(String.valueOf(editable)).toString());
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ᛸᛳᛱᛷ r0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲇᛱᲁ r2 = (ᲈᲇᛱᲁ) this.ᛲᛲᛸᲈ;
                ((TextView) r2.ᲀᛵᛵᲁ).setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
                Object obj = ((ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ).ᛴᛱᛲᛵ;
                if (obj == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401094655610880L);
                    r0 = null;
                } else {
                    r0 = (ᛸᛳᛱᛷ) obj;
                }
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r2, r0);
                break;
        }
    }

    public /* synthetic */ ᲁᛵᛵᛶ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public ᲁᛵᛵᛶ(View view, View view2, ᛴᛵᛵᛶ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = view;
        this.ᲁᲈᲁᛶ = view2;
    }
}
