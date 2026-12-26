package yyds;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᛱᛸᛱ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 1;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲁᛱᛸᛱ(WindowInsetsAnimation.Bounds bounds) {
        this.ᲈᛵᲇᛶ = ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(bounds.getLowerBound());
        this.ᲇᛲᛲᛳ = ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(bounds.getUpperBound());
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return "Bounds{lower=" + ((ᛱᛵᲁᲇ) this.ᲈᛵᲇᛶ) + " upper=" + ((ᛱᛵᲁᲇ) this.ᲇᛲᛲᛳ) + "}";
            default:
                return super.toString();
        }
    }

    public void ᛶᛴᛵᲁ(boolean z) {
        Window window = (Window) this.ᲇᛲᛲᛳ;
        if (window != null) {
            if (!z) {
                ᛸᛲᛵᲁ(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = (WindowInsetsController) this.ᲈᛵᲇᛶ;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    public final void ᛸᛲᛵᲁ(int i) {
        View decorView = ((Window) this.ᲇᛲᛲᛳ).getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }

    public void ᲇᛲᛲᛳ() {
        Window window = (Window) this.ᲇᛲᛲᛳ;
        if (window == null) {
            ((WindowInsetsController) this.ᲈᛵᲇᛶ).setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        ᛸᛲᛵᲁ(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    public void ᲈᛵᲇᛶ(boolean z) {
        Window window = (Window) this.ᲇᛲᛲᛳ;
        if (window != null) {
            if (!z) {
                ᛸᛲᛵᲁ(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = (WindowInsetsController) this.ᲈᛵᲇᛶ;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    public ᲁᛱᛸᛱ(ᛱᛵᲁᲇ r2, ᛱᛵᲁᲇ r3) {
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    public ᲁᛱᛸᛱ(Window window, ᛸᛴᲀᲈ r2) {
        this.ᲈᛵᲇᛶ = window.getInsetsController();
        this.ᲇᛲᛲᛳ = window;
    }
}
