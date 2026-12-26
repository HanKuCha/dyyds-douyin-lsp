package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᲁᛲᛵ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ int ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(195);
    }

    public /* synthetic */ ᛱᲁᛲᛵ(Dialog dialog, Comment comment, int i, Context context, Integer num) {
        this.ᲀᛵᛵᲁ = dialog;
        this.ᲁᲈᲁᛶ = comment;
        this.ᛸᛳᛱᛷ = i;
        this.ᛲᛲᛸᲈ = context;
        this.ᛷᲈᛸᲀ = num;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᛱᲁᛲᛵ(Context context, ᲁᛸᲀᲈ r3, Comment comment, ArrayList arrayList, int i) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲀᛵᛵᲁ = r3;
        this.ᲁᲈᲁᛶ = comment;
        this.ᛷᲈᛸᲀ = arrayList;
        this.ᛸᛳᛱᛷ = i;
    }

    public /* synthetic */ ᛱᲁᛲᛵ(EditText editText, int i, Context context, View view, ᲈᲀᛸᛱ r6) {
        this.ᲀᛵᛵᲁ = editText;
        this.ᛸᛳᛱᛷ = i;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = view;
        this.ᛷᲈᛸᲀ = r6;
    }

    public /* synthetic */ ᛱᲁᛲᛵ(ᛶᲀᛳᛲ r2, ᲈᲁᛴᛳ r3, ᛶᲀᛳᛲ r4, Context context, int i) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛷᲈᛸᲀ = r4;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = i;
    }
}
