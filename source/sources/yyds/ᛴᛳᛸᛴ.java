package yyds;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛳᛸᛴ implements DialogInterface.OnDismissListener {
    public final /* synthetic */ ᲇᲇᛱᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛴᛳᛸᛴ(AlertDialog alertDialog, ᲇᲇᛱᛱ r3, MainActivity mainActivity, ᛷᲀᛶᲇ r5) {
        this.ᲁᲈᲁᛶ = alertDialog;
        this.ᛲᛲᛸᲈ = r3;
        this.ᛸᛳᛱᛷ = mainActivity;
        this.ᲀᛵᛵᲁ = r5;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        ᲇᲇᛱᛱ r2 = this.ᛲᛲᛸᲈ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᛴᛱᛲᛵ = true;
                ((ᛷᛷᛳᛸ) obj3).ᛴᛱᛲᛵ++;
                ((ᛷᛷᛳᛸ) obj2).ᛴᛱᛲᛵ++;
                ((Handler) obj).removeCallbacksAndMessages(null);
                break;
            default:
                MainActivity mainActivity = (MainActivity) obj2;
                ᛷᲀᛶᲇ r0 = (ᛷᲀᛶᲇ) obj;
                List list = MainActivity.ᛴᛸᲁᛷ;
                Window window = ((AlertDialog) obj3).getWindow();
                if (window != null) {
                    ᛲᛲᛸᛴ r6 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                    View decorView = window.getDecorView();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416818530881536L);
                    r6.getClass();
                    ᛲᛲᛸᛴ.ᛵᛷᛶ(decorView);
                }
                if (!r2.ᛴᛱᛲᛵ && !mainActivity.ᲁᛵᛵᛶ.ᛶᛴᛵᲁ.equals(r0.ᛶᛴᛵᲁ) && !mainActivity.isDestroyed()) {
                    mainActivity.ᲇᛲᛲᛳ(r0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ᛴᛳᛸᛴ(ᲇᲇᛱᛱ r2, ᛷᛷᛳᛸ r3, ᛷᛷᛳᛸ r4, Handler handler) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = handler;
    }
}
