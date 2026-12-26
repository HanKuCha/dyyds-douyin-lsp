package yyds;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛴᲈᛳ implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Dialog ᲈᛵᲇᛶ;

    public /* synthetic */ ᛸᛴᲈᛳ(Dialog dialog, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = dialog;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.ᛶᛴᛵᲁ;
        Dialog dialog = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Window window = dialog.getWindow();
                if (window != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window, dialog);
                }
                break;
            case 1:
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window2, dialog);
                }
                break;
            case 2:
                Window window3 = dialog.getWindow();
                if (window3 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window3, dialog);
                }
                break;
            case 3:
                Window window4 = dialog.getWindow();
                if (window4 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window4, dialog);
                }
                break;
            case 4:
                Window window5 = dialog.getWindow();
                if (window5 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window5, dialog);
                }
                break;
            case 5:
                Window window6 = dialog.getWindow();
                if (window6 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window6, dialog);
                }
                break;
            case 6:
                Window window7 = dialog.getWindow();
                if (window7 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window7, dialog);
                }
                break;
            default:
                Window window8 = dialog.getWindow();
                if (window8 != null) {
                    ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window8, dialog);
                }
                break;
        }
    }
}
