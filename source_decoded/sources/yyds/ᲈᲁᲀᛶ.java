package yyds;

import android.app.AlertDialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᲁᲀᛶ implements View.OnClickListener {
    public final /* synthetic */ AlertDialog ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᲁᲀᛶ(AlertDialog alertDialog, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        AlertDialog alertDialog = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                alertDialog.dismiss();
                break;
            case 1:
                alertDialog.dismiss();
                break;
            case 2:
                alertDialog.dismiss();
                break;
            case 3:
                alertDialog.dismiss();
                break;
            case 4:
                alertDialog.dismiss();
                break;
            case 5:
                alertDialog.dismiss();
                break;
            case 6:
                alertDialog.dismiss();
                break;
            case 7:
                alertDialog.dismiss();
                break;
            case 8:
                alertDialog.dismiss();
                break;
            case 9:
                alertDialog.dismiss();
                break;
            default:
                alertDialog.dismiss();
                break;
        }
    }
}
