package yyds;

import android.view.View;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.profile.model.User;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛱᛵᲇᛷ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ User ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(234);
    }

    public /* synthetic */ ᛱᛵᲇᛷ(User user, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = user;
    }

    @Override // android.view.View.OnLongClickListener
    public final native boolean onLongClick(View view);
}
