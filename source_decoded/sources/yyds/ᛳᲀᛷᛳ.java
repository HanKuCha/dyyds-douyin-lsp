package yyds;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲀᛷᛳ implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛸᛴᲇ ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᲇᛴᲇ;
    public final /* synthetic */ ᛶᛸᲁᛴ ᛶᛱᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛷᲈᛸᲀ;
    public final /* synthetic */ TextView ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛴᲈᛳ;
    public final /* synthetic */ ᛷᛲᲈᛸ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛳᛲᛸᛳ ᲁᲈᲁᛶ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;
    public final /* synthetic */ LinearLayout ᲈᛴᛱᲇ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(80);
    }

    public /* synthetic */ ᛳᲀᛷᛳ(Context context, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ᛸᛴᲇ r8, ᛶᛸᲁᛴ r9, ᛷᛲᲈᛸ r10, ᛷᛷᛳᛸ r11, ᛷᛷᛳᛸ r12, ᛷᛷᛳᛸ r13, ᛶᲀᛳᛲ r14, ᛶᲀᛳᛲ r15, ᛶᲀᛳᛲ r16, ᛶᲀᛳᛲ r17, ᛶᲀᛳᛲ r18, ᛳᛲᛸᛳ r19) {
        this.ᛴᛱᛲᛵ = r8;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r19;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = r10;
        this.ᛷᲈᛸᲀ = r11;
        this.ᲁᲈᛳᛸ = r14;
        this.ᛶᛲᲁᲀ = r15;
        this.ᲁᛱᲇᛳ = r12;
        this.ᛲᛴᲁᛷ = r16;
        this.ᲇᲈᛱᛵ = textView2;
        this.ᛵᛷᛶ = textView3;
        this.ᛸᛳᛶᲁ = textView4;
        this.ᲁᛵᲀᛵ = textView5;
        this.ᲈᛶᛱᛳ = r13;
        this.ᛵᲇᛴᲇ = r17;
        this.ᛸᛴᲈᛳ = r18;
        this.ᲈᛴᛱᲇ = linearLayout;
        this.ᛶᛱᛳᛸ = r9;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final native void onClick(DialogInterface dialogInterface, int i);
}
