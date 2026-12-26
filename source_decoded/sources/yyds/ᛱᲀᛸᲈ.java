package yyds;

import android.app.NotificationManager;
import android.content.Context;
import android.widget.TextView;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛸᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public /* synthetic */ Object ᛶᛲᲁᲀ;
    public Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public Object ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;

    static {
        NativeUtil.classesInit0(260);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲀᛸᲈ(ᛲᛴᲈᛴ r2, NotificationManager notificationManager, Context context, File file, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 4;
        this.ᛶᛲᲁᲀ = r2;
        this.ᛲᛴᲁᛷ = notificationManager;
        this.ᲁᛱᲇᛳ = context;
        this.ᛷᲈᛸᲀ = file;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final native Object ᛲᛴᲁᛷ(Object obj);

    @Override // yyds.ᛶᲀᲇᲁ
    public final native Object ᛴᛱᛲᛵ(Object obj, Object obj2);

    @Override // yyds.ᛲᛲᛷᛲ
    public final native ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᲀᛸᲈ(Object obj, Object obj2, Object obj3, Object obj4, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᛱᲇᛳ = obj;
        this.ᛶᛲᲁᲀ = obj2;
        this.ᛲᛴᲁᛷ = obj3;
        this.ᛷᲈᛸᲀ = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᲀᛸᲈ(Object obj, Object obj2, Object obj3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = obj;
        this.ᛲᛴᲁᛷ = obj2;
        this.ᛷᲈᛸᲀ = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲀᛸᲈ(Context context, String str, Aweme aweme, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = (byte) 10;
        this.ᲁᛱᲇᛳ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᛲᛴᲁᛷ = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲀᛸᲈ(ᛶᲀᛳᛲ r2, TextView textView, String str, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = (byte) 1;
        this.ᲁᛱᲇᛳ = r2;
        this.ᛲᛴᲁᛷ = textView;
        this.ᛶᛲᲁᲀ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲀᛸᲈ(ᛶᲀᛳᛲ r2, ᲁᲁᲀᛶ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = (byte) 3;
        this.ᛲᛴᲁᛷ = r2;
        this.ᛷᲈᛸᲀ = r3;
    }
}
