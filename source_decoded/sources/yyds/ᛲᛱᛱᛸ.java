package yyds;

import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛱᛱᛸ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Context ᲇᛲᛲᛳ;
    public final /* synthetic */ Comment ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(54);
    }

    public /* synthetic */ ᛲᛱᛱᛸ(Comment comment, Context context, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = comment;
        this.ᲇᛲᛲᛳ = context;
    }

    @Override // android.view.View.OnLongClickListener
    public final native boolean onLongClick(View view);
}
