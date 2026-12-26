package yyds;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛶᲇ implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, ᲇᛸᲁᛷ {
    public ᛶᲇᛳᲀ ᛲᛲᛸᲈ;
    public ᛳᛱᛶᲈ ᛴᛱᛲᛵ;
    public ᲈᛸᛸᛸ ᲁᲈᲁᛶ;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ᛳᛱᛶᲈ r2 = this.ᛴᛱᛲᛵ;
        ᲈᛸᛸᛸ r1 = this.ᲁᲈᲁᛶ;
        ᛸᛷᲇᲈ r0 = r1.ᛷᲈᛸᲀ;
        if (r0 == null) {
            r0 = new ᛸᛷᲇᲈ(r1);
            r1.ᛷᲈᛸᲀ = r0;
        }
        r2.ᛵᛷᛶ(r0.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        ᛳᛱᛶᲈ r0 = this.ᛴᛱᛲᛵ;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.ᛲᛲᛸᲈ.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.ᛲᛲᛸᲈ.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                r0.ᲇᛲᛲᛳ(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return r0.performShortcut(i, keyEvent, 0);
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r1) {
        return false;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1, boolean z) {
        ᛶᲇᛳᲀ r0;
        if ((z || r1 == this.ᛴᛱᛲᛵ) && (r0 = this.ᛲᛲᛸᲈ) != null) {
            r0.dismiss();
        }
    }
}
