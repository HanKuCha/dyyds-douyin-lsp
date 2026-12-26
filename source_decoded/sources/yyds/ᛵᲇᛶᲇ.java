package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᛶᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Integer ᛲᛴᲁᛷ;
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public final /* synthetic */ Comment ᲁᛱᲇᛳ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(161);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲇᛶᲇ(Context context, Comment comment, Integer num, String str, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᲈᛳᛸ = context;
        this.ᲁᛱᲇᛳ = comment;
        this.ᛲᛴᲁᛷ = num;
        this.ᛶᛲᲁᲀ = str;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲇᛶᲇ(Context context, String str, Comment comment, Integer num, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = comment;
        this.ᛲᛴᲁᛷ = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᲇᛶᲇ(Comment comment, Integer num, Context context, String str, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᛱᲇᛳ = comment;
        this.ᛲᛴᲁᛷ = num;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = str;
    }
}
