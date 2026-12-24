package yyds;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲇᛱᛱ implements TextWatcher {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛵᛷᛶ;
    public final /* synthetic */ View ᛵᲇᛴᲇ;
    public final /* synthetic */ TextView ᛶᛱᛳᛸ;
    public final /* synthetic */ Context ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛵᲀᛵ;
    public final /* synthetic */ TextView ᲁᲈᛳᛸ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲇᲈᛷᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲈᛴᛱᲇ;
    public final /* synthetic */ ᛶᲇᛸᛵ ᲈᛶᛱᛳ;

    public ᛵᲇᛱᛱ(ᛶᲀᛳᛲ r1, ᛶᲀᛳᛲ r2, TextView textView, TextView textView2, ᲇᲇᛱᛱ r5, ᛶᲀᛳᛲ r6, TextView textView3, Context context, ᛶᲀᛳᛲ r9, ᛶᲀᛳᛲ r10, ᲇᲇᛱᛱ r11, ᲇᲇᛱᛱ r12, ᛶᲀᛳᛲ r13, ᛶᲀᛳᛲ r14, ᛶᲇᛸᛵ r15, View view, TextView textView4, ᛶᲀᛳᛲ r18, TextView textView5, TextView textView6) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = textView;
        this.ᛸᛳᛱᛷ = textView2;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = textView3;
        this.ᛶᛲᲁᲀ = context;
        this.ᲁᛱᲇᛳ = r9;
        this.ᛲᛴᲁᛷ = r10;
        this.ᲇᲈᛱᛵ = r11;
        this.ᛵᛷᛶ = r12;
        this.ᛸᛳᛶᲁ = r13;
        this.ᲁᛵᲀᛵ = r14;
        this.ᲈᛶᛱᛳ = r15;
        this.ᛵᲇᛴᲇ = view;
        this.ᛸᛴᲈᛳ = textView4;
        this.ᲈᛴᛱᲇ = r18;
        this.ᛶᛱᛳᛸ = textView5;
        this.ᲇᲈᛷᲈ = textView6;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String string2 = (editable == null || (string = editable.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
        if (string2 == null) {
            string2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-124361322795008L);
        }
        ᛶᲀᛳᛲ r2 = this.ᛴᛱᛲᛵ;
        r2.ᛴᛱᛲᛵ = string2;
        ᛴᛳᛳᛵ.ᲇᛳᛸᛱ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, r2, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, true);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
