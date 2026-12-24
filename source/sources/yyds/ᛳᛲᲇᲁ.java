package yyds;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛳᛲᲇᲁ implements View.OnClickListener {
    public final /* synthetic */ ᲇᲈᲁᲈ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛲᲇᲁ(ᲇᲈᲁᲈ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲈᲁᲈ r3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296082705223680L));
                } else {
                    Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296117064962048L));
                    intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296271683784704L));
                    intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296413417705472L));
                    intent.addFlags(1);
                    try {
                        ᛷᛷᛵᛶ r1 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                        ᛷᛷᛵᛶ.ᲇᛲᛲᛳ(r3);
                        topActivity.startActivityForResult(intent, r3.ᛲᛲᛸᲈ);
                    } catch (Exception e) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296447777443840L));
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296490727116800L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
                        return;
                    }
                }
                break;
            default:
                ᛷᛷᛵᛶ r4 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                boolean z = ᛷᛷᛵᛶ.ᛸᛲᛵᲁ(r3);
                String str2 = r3.ᛴᛱᛲᛵ;
                if (!z) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str2.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296598101299200L)));
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str2.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296572331495424L)));
                }
                break;
        }
    }
}
