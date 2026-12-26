package yyds;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲇᛶᲁ implements View.OnClickListener {
    public final /* synthetic */ ᛷᛷᛳᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ LinearLayout ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ CustomRecyclerView ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛸᛴᲇ ᛷᲈᛸᲀ;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᲀᛵᛵᲁ;
    public final /* synthetic */ CustomRecyclerView ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᲈᛳᛸ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(13);
    }

    public /* synthetic */ ᛸᲇᛶᲁ(ᛷᛷᛳᛸ r1, TextView textView, Context context, TextView textView2, ᛸᛴᲇ r5, TextView textView3, CustomRecyclerView customRecyclerView, CustomRecyclerView customRecyclerView2, LinearLayout linearLayout, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = textView;
        this.ᛸᛳᛱᛷ = context;
        this.ᲀᛵᛵᲁ = textView2;
        this.ᛷᲈᛸᲀ = r5;
        this.ᲁᲈᛳᛸ = textView3;
        this.ᛶᛲᲁᲀ = customRecyclerView;
        this.ᲁᛱᲇᛳ = customRecyclerView2;
        this.ᛲᛴᲁᛷ = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);
}
