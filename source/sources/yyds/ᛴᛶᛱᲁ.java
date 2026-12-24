package yyds;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛴᛶᛱᲁ implements DialogInterface.OnDismissListener {
    public final /* synthetic */ AlertDialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛶᛱᲁ(AlertDialog alertDialog, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = alertDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.ᛴᛱᛲᛵ;
        AlertDialog alertDialog = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Window window = alertDialog.getWindow();
                if (window != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                    ᛲᛲᛸᛴ.ᲁᛵᲀᛵ(window, alertDialog);
                }
                break;
            case 1:
                Window window2 = alertDialog.getWindow();
                if (window2 != null) {
                    ᛲᛲᛸᛴ r3 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                    View decorView = window2.getDecorView();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-306747109019648L);
                    r3.getClass();
                    ᛲᛲᛸᛴ.ᛵᛷᛶ(decorView);
                }
                break;
            case 2:
                Window window3 = alertDialog.getWindow();
                if (window3 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                    ᛲᛲᛸᛴ.ᲁᛵᲀᛵ(window3, alertDialog);
                }
                break;
            default:
                Window window4 = alertDialog.getWindow();
                if (window4 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                    ᛲᛲᛸᛴ.ᲁᛵᲀᛵ(window4, alertDialog);
                }
                break;
        }
    }
}
