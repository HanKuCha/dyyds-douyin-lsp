package yyds;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛵᛳᲀ implements View.OnClickListener {
    public final /* synthetic */ Comment ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Dialog ᛸᛳᛱᛷ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(247);
    }

    public /* synthetic */ ᲈᛵᛳᲀ(Context context, Comment comment, Dialog dialog) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = comment;
        this.ᛸᛳᛱᛷ = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final native void onClick(View view);

    public /* synthetic */ ᲈᛵᛳᲀ(Comment comment, Context context, Dialog dialog, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = comment;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = dialog;
    }
}
