package yyds;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛸᛳᛵ implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ AlertDialog ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛸᛳᛵ(AlertDialog alertDialog, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = alertDialog;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.ᛶᛴᛵᲁ;
        AlertDialog alertDialog = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Window window = alertDialog.getWindow();
                if (window != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window, alertDialog);
                }
                break;
            case 1:
                Window window2 = alertDialog.getWindow();
                if (window2 != null) {
                    ᛲᛲᛸᛴ r3 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                    View decorView = window2.getDecorView();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-306669799608320L);
                    r3.ᲁᲈᛳᛸ(decorView);
                }
                break;
            case 2:
                Window window3 = alertDialog.getWindow();
                if (window3 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window3, alertDialog);
                }
                break;
            case 3:
                List list = MainActivity.ᛴᛸᲁᛷ;
                Window window4 = alertDialog.getWindow();
                if (window4 != null) {
                    window4.addFlags(8192);
                }
                Window window5 = alertDialog.getWindow();
                if (window5 != null) {
                    ᛲᛲᛸᛴ r4 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                    View decorView2 = window5.getDecorView();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-416741221470208L);
                    r4.ᲁᲈᛳᛸ(decorView2);
                }
                break;
            default:
                Window window6 = alertDialog.getWindow();
                if (window6 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window6, alertDialog);
                }
                break;
        }
    }
}
