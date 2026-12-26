package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᲁᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Comment ᛶᛲᲁᲀ;
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(283);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛲᲁᛸ(Context context, String str, Comment comment, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = context;
        this.ᲁᲈᛳᛸ = str;
        this.ᛶᛲᲁᲀ = comment;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);
}
