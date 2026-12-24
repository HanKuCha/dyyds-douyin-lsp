package yyds;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.inputmethod.BaseInputConnection;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛷᛷᲈ implements TextWatcher {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛷᛷᲈ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    private final void ᛴᛱᛲᛵ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᛶᛴᛵᲁ(Editable editable) {
    }

    private final void ᛸᛲᛵᲁ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲇᛲᛲᛳ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲇᛸᛵᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void ᲈᛵᲇᛶ(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        File file;
        String string;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᲁᛷ r5 = (ᛴᲈᲁᛷ) obj;
                if (!r5.ᛸᛸᛶᲈ) {
                    r5.ᛶᛵᛵᛷ();
                    if (editable == null || BaseInputConnection.getComposingSpanStart(editable) == -1 || BaseInputConnection.getComposingSpanEnd(editable) == -1) {
                        r5.ᛳᛶᲇᛵ = editable == null ? "" : editable.toString();
                        r5.ᲇᛴᲈᲈ();
                        ᛷᲁᛳᛳ r6 = r5.ᛶᛵᛵᛷ;
                        if (r6 != null) {
                            r6.ᛲᛲᛸᲈ = r5.ᲈᛴᛸᲀ();
                        }
                        ᛷᲁᛳᛳ r7 = r5.ᛶᛵᛵᛷ;
                        if (r7 != null) {
                            r7.notifyDataSetChanged();
                        }
                        ᲀᛸᲀᲇ r8 = r5.ᲈᛴᛸᲀ;
                        if (r8 != null) {
                            r8.setSelection(0);
                        }
                        r5.ᛲᛲᛱᲀ();
                    }
                }
                break;
            case 1:
                break;
            default:
                ImageView imageView = (ImageView) ((ᛱᛸᲁᛳ) obj).ᲇᲈᛱᛵ;
                String string2 = (editable == null || (string = editable.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
                if (string2 == null) {
                    string2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-364432814772224L);
                }
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
                    file = null;
                } else {
                    file = new File(string2);
                    if (!file.isFile()) {
                        file = null;
                    }
                }
                imageView.setVisibility(file == null ? 8 : 0);
                if (file != null) {
                    ᛵᛵᛱᲈ r9 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
                    r9.getClass();
                    new ᛱᲁᛸᲇ(r9.ᛴᛱᛲᛵ, r9, Drawable.class, r9.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file).ᛳᲈᲁᛲ(imageView);
                } else {
                    ᛵᛵᛱᲈ r10 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
                    r10.getClass();
                    r10.ᛶᛴᛵᲁ(new ᛲᲈᛶᲇ(imageView));
                    imageView.setImageDrawable(null);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                SearchView searchView = (SearchView) this.ᛲᛲᛸᲈ;
                Editable text = searchView.ᛵᲇᛴᲇ.getText();
                searchView.ᲀᛷᛲᲈ = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.ᲈᛶᛱᛳ(!zIsEmpty);
                int i4 = 8;
                if (searchView.ᛲᲁᛷᛶ && !searchView.ᛸᛲᲁᲀ && zIsEmpty) {
                    searchView.ᛳᲈᲁᛲ.setVisibility(8);
                    i4 = 0;
                }
                searchView.ᲁᛵᛵᛶ.setVisibility(i4);
                searchView.ᲇᲈᛱᛵ();
                searchView.ᲁᛵᲀᛵ();
                charSequence.toString();
                break;
        }
    }
}
