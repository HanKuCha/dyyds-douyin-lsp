package yyds;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᲇᛱᲁ implements View.OnClickListener {
    public final /* synthetic */ Comment ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ String ᲀᛵᛵᲁ;
    public final /* synthetic */ Integer ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᲇᛱᲁ(Context context, String str, Comment comment, Integer num) {
        this.ᛸᛳᛱᛷ = context;
        this.ᲀᛵᛵᲁ = str;
        this.ᛲᛲᛸᲈ = comment;
        this.ᲁᲈᲁᛶ = num;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛵᲇᛶᲇ(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, (ᛲᛲᛷ) null));
                break;
            default:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛵᲇᛶᲇ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, (ᛲᛲᛷ) null));
                break;
        }
    }

    public /* synthetic */ ᛷᲇᛱᲁ(Comment comment, Integer num, Context context, String str) {
        this.ᛲᛲᛸᲈ = comment;
        this.ᲁᲈᲁᛶ = num;
        this.ᛸᛳᛱᛷ = context;
        this.ᲀᛵᛵᲁ = str;
    }
}
