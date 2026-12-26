package yyds;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛲᲁᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ View ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(163);
    }

    public /* synthetic */ ᲁᛲᲁᲀ(int i, ᛷᛷᛳᛸ r3, ᛷᛷᛳᛸ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, Context context, LinearLayout linearLayout, ᛶᛸᲁᛴ r10) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᲁᲈᛳᛸ = r6;
        this.ᛶᛲᲁᲀ = r7;
        this.ᛷᲈᛸᲀ = context;
        this.ᲁᛱᲇᛳ = linearLayout;
        this.ᛲᛴᲁᛷ = r10;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    public /* synthetic */ ᲁᛲᲁᲀ(int i, ᛷᛷᛳᛸ r3, ᛶᲀᛳᛲ r4, TextView textView, TextView textView2, TextView textView3, TextView textView4, ᛷᛷᛳᛸ r9, Context context) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᲁᲈᛳᛸ = textView;
        this.ᛶᛲᲁᲀ = textView2;
        this.ᲁᛱᲇᛳ = textView3;
        this.ᛲᛴᲁᛷ = textView4;
        this.ᛸᛳᛱᛷ = r9;
        this.ᛷᲈᛸᲀ = context;
    }
}
