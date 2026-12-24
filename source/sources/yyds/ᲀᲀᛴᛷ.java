package yyds;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᲀᛴᛷ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲁᲀᛵᲇ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᲀᛴᛷ(Context context, ᛶᲀᛳᛲ r3, ᲁᲀᛵᲇ r4) {
        this.ᛸᛳᛱᛷ = context;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Context context = this.ᛸᛳᛱᛷ;
                ᛶᲀᛳᛲ r8 = this.ᛲᛲᛸᲈ;
                ᛳᛷᲁᲈ.ᛸᛳᛱᛷ(context, ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r8), null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336171929964544L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336201994735616L), new ᲁᛱᲀᲈ((Object) r8, (Object) this.ᲁᲈᲁᛶ, (byte) 20));
                break;
            case 1:
                ᛶᲀᛳᛲ r9 = this.ᛲᛲᛸᲈ;
                ᲁᲀᛵᲇ r1 = this.ᲁᲈᲁᛶ;
                Context context2 = this.ᛸᛳᛱᛷ;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337855557144576L));
                } else {
                    ᛳᛷᲁᲈ.ᲈᛵᲇᛶ = new ᛳᲈᲁᛲ(r9, (ᛷᛵᲇᛴ) r1, context2, (byte) 6);
                    Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-337915686686720L));
                    intent.addCategory(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338070305509376L));
                    intent.setType(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338212039430144L));
                    intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338246399168512L), true);
                    try {
                        topActivity.startActivityForResult(intent, 6614);
                    } catch (Exception e) {
                        ᛳᛷᲁᲈ.ᲈᛵᲇᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338401017991168L));
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338431082762240L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
                        return;
                    }
                }
                break;
            default:
                ᛶᲀᛳᛲ r10 = this.ᛲᛲᛸᲈ;
                Context context3 = this.ᛸᛳᛱᛷ;
                ᲁᲀᛵᲇ r7 = this.ᲁᲈᲁᛶ;
                String[] strArr = {ᲀᛴᛶᛴ.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ, ᲀᛴᛶᛴ.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ};
                int iOrdinal = ((ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ).ordinal();
                byte b = 0;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    } else {
                        i = 0;
                    }
                }
                new AlertDialog.Builder(context3).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-338770385178624L)).setSingleChoiceItems(strArr, i, new ᲈᛵᲁᲀ(r10, r7, b)).show();
                break;
        }
    }

    public /* synthetic */ ᲀᲀᛴᛷ(ᛶᲀᛳᛲ r2, Context context, ᲁᲀᛵᲇ r4) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = r4;
    }

    public /* synthetic */ ᲀᲀᛴᛷ(ᛶᲀᛳᛲ r2, ᲁᲀᛵᲇ r3, Context context) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = context;
    }
}
