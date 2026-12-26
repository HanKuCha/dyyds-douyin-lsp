package yyds;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛴ implements TextWatcher {
    public final /* synthetic */ LinkedHashSet ᛲᛲᛸᲈ;
    public final /* synthetic */ TextView ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛶᛲᲁᲀ;
    public final /* synthetic */ CustomRecyclerView ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᲀᛵᛵᲁ;
    public final /* synthetic */ EditText ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;

    public ᛲᲀᛴ(ᛶᲀᛳᛲ r1, LinkedHashSet linkedHashSet, ᛶᲀᛳᛲ r3, ᛳᲇᲁᛱ r4, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, ᲇᲇᛱᛱ r8, EditText editText, TextView textView3, TextView textView4) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = linkedHashSet;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = customRecyclerView;
        this.ᲁᲈᛳᛸ = textView2;
        this.ᛶᛲᲁᲀ = r8;
        this.ᲁᛱᲇᛳ = editText;
        this.ᛲᛴᲁᛷ = textView3;
        this.ᲇᲈᛱᛵ = textView4;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ᛴᛵᲈᛷ.ᛸᛳᛶᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, null, (6144 & 4096) == 0);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
