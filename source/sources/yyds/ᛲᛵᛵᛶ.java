package yyds;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛵᛵᛶ implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᛵᛵᛶ(Context context, Aweme aweme, Comment comment, User user) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = aweme;
        this.ᛸᛳᛱᛷ = comment;
        this.ᲀᛵᛵᲁ = user;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        String str2;
        byte b = this.ᛴᛱᛲᛵ;
        Context context = this.ᛲᛲᛸᲈ;
        Object obj = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Aweme aweme = (Aweme) obj3;
                Comment comment = (Comment) obj2;
                User user = (User) obj;
                ᛸᛴᲇ r5 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
                if (aweme != null) {
                    str = aweme.aid;
                } else if (comment != null) {
                    str = comment.awemeId;
                } else if (user != null) {
                    str = user.uid;
                    if (str == null) {
                        str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625760099897344L);
                    }
                } else {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625772984799232L);
                }
                String str3 = str;
                if (aweme != null) {
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625777279766528L);
                } else if (comment != null) {
                    str2 = comment.cid;
                } else {
                    str2 = user != null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625790164668416L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625803049570304L);
                }
                String str4 = str2;
                ᛱᲇᲇᲀ r8 = new ᛱᲇᲇᲀ((byte) 8);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332256450285568L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332290810023936L);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r5.ᲁᲈᲁᛶ, new ᛲᛱᲁᲈ(r5, str3, str4, r8, null, (byte) 7));
                dialogInterface.dismiss();
                break;
            case 1:
                ᛶᲀᛳᛲ r11 = (ᛶᲀᛳᛲ) obj3;
                TextView textView = ((ᲁᲀᛵᲇ) obj2).ᛳᲈᲁᛲ;
                Map map = (Map) obj;
                if (((Collection) r11.ᛴᛱᛲᛵ).isEmpty()) {
                    textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338684485832704L));
                    textView.setTextColor(context.getResources().getColor(1711669426, null));
                } else {
                    Iterable iterable = (Iterable) r11.ᛴᛱᛲᛵ;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        String str5 = (String) map.get((String) it.next());
                        if (str5 != null) {
                            arrayList.add(str5);
                        }
                    }
                    textView.setText(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338671600930816L), null, null, null, 62));
                    textView.setTextColor(context.getResources().getColor(1711669369, null));
                }
                break;
            case 2:
                ᲀᛷᛶᛳ r12 = (ᲀᛷᛶᛳ) obj3;
                Dialog dialog = (Dialog) obj2;
                ᛷᛲᲁᛶ r2 = (ᛷᛲᲁᛶ) obj;
                if (r12 != null) {
                    ᛷᛷᛶᛶ r13 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
                    ᛵᛷᛳᛵ.ᛶᛴᛵᲁ(r12.ᲀᛵᛵᲁ());
                    ᛵᛶᛴᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛵᛶᛴᛱ.ᲈᛵᲇᛶ(context);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338800449949696L));
                    dialog.dismiss();
                    r2.ᲈᛵᲇᛶ();
                }
                break;
            default:
                ᛶᲀᛳᛲ r14 = (ᛶᲀᛳᛲ) obj3;
                ᛷᲇᲁᲇ r3 = (ᛷᲇᲁᲇ) obj2;
                ᲁᲀᛵᲇ r4 = (ᲁᲀᛵᲇ) obj;
                Iterable iterable2 = (Iterable) r14.ᛴᛱᛲᛵ;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : iterable2) {
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛷᲇᲁᲇ) obj4).ᲈᛵᲇᛶ(), r3.ᲈᛵᲇᛶ())) {
                        arrayList2.add(obj4);
                    }
                }
                r14.ᛴᛱᛲᛵ = new ArrayList(arrayList2);
                ᛳᛷᲁᲈ.ᲁᲈᲁᛶ(r4, r14);
                ᛳᛷᲁᲈ.ᲇᛸᛵᛶ(context, r14, r4);
                break;
        }
    }

    public /* synthetic */ ᛲᛵᛵᛶ(Context context, ᲁᲀᛵᲇ r3, ᛷᲇᲁᲇ r4, ᛶᲀᛳᛲ r5) {
        this.ᲁᲈᲁᛶ = r5;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r3;
        this.ᛲᛲᛸᲈ = context;
    }

    public /* synthetic */ ᛲᛵᛵᛶ(ᲀᛷᛶᛳ r2, Context context, Dialog dialog, ᛷᛲᲁᛶ r5) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = dialog;
        this.ᲀᛵᛵᲁ = r5;
    }

    public /* synthetic */ ᛲᛵᛵᛶ(ᛶᲀᛳᛲ r2, ᲁᲀᛵᲇ r3, Context context, Map map) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᛲᛲᛸᲈ = context;
        this.ᲀᛵᛵᲁ = map;
    }
}
