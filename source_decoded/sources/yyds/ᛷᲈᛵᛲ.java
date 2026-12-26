package yyds;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsetsController;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᛵᛲ {
    public int ᛲᛲᛸᲈ;
    public ᛶᲈᲈᛶ ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ;
    public ᛱᛴᲀᲁ ᛸᛲᛵᲁ;
    public ᛸᛷᲈᛳ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;
    public ᛷᛲᛴᛵ ᲇᛲᛲᛳ;
    public ᲀᛸᛳ ᲇᛸᛵᛶ;
    public DialogXBaseRelativeLayout ᲈᛵᲇᛶ;

    public final boolean ᛴᛱᛲᛵ() {
        ᛱᛴᲀᲁ r1 = this.ᛸᛲᛵᲁ;
        Activity activity = r1 == null ? ᛱᛴᲀᲁ.ᛵᲇᛴᲇ() : r1.ᛵᛷᛶ();
        if (activity != null) {
            return ((activity.getWindow().getAttributes().flags & 1024) == 0 && (activity.getWindow().getDecorView().getSystemUiVisibility() & 4) == 0) ? false : true;
        }
        return false;
    }

    public final void ᛶᛴᛵᲁ(ᛶᲈᲈᛶ r8) {
        ᛷᛲᛴᛵ r0 = this.ᲇᛲᛲᛳ;
        if (r0 == null) {
            return;
        }
        r8.ᛶᛴᛵᲁ = r0.ᲇᲈᛷᲈ(1) + r8.ᛶᛴᛵᲁ;
        r8.ᲈᛵᲇᛶ = this.ᲇᛲᛲᛳ.ᲇᲈᛷᲈ(2) + r8.ᲈᛵᲇᛶ;
        r8.ᲇᛲᛲᛳ = this.ᲇᛲᛲᛳ.ᲇᲈᛷᲈ(3) + r8.ᲇᛲᛲᛳ;
        int i = this.ᲇᛲᛲᛳ.ᲇᲈᛷᲈ(4) + r8.ᛸᛲᛵᲁ;
        r8.ᛸᛲᛵᲁ = i;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        if (dialogXBaseRelativeLayout == null) {
            int i2 = r8.ᛶᛴᛵᲁ;
            int i3 = r8.ᲈᛵᲇᛶ;
            int i4 = r8.ᲇᛲᛲᛳ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            dialogXBaseRelativeLayout.setPaddingRelative(i2, i3, i4, i);
        }
        int i5 = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
        ᛷᛲᛴᛵ r1 = this.ᲇᛲᛲᛳ;
        int i6 = r8.ᛶᛴᛵᲁ;
        int i7 = r8.ᲈᛵᲇᛶ;
        int i8 = r8.ᲇᛲᛲᛳ;
        int i9 = r8.ᛸᛲᛵᲁ + (this.ᲁᲈᲁᛶ ? this.ᛲᛲᛸᲈ : 0);
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = (DialogXBaseRelativeLayout) r1.ᛲᛲᛸᲈ;
        if (dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ == null) {
            dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ = new Rect();
        }
        ᛱᛵᲁᲇ r5 = null;
        if (dialogXBaseRelativeLayout2.getRootWindowInsets() != null) {
            ᛱᛲᛱᛴ r2 = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, dialogXBaseRelativeLayout2.getRootWindowInsets()).ᛶᛴᛵᲁ;
            boolean z = r2.ᛵᛷᛶ(2);
            if (!r2.ᛵᛷᛶ(8) && z) {
                ᛱᛵᲁᲇ r3 = r2.ᲁᲈᲁᛶ(519);
                if (r3.ᛸᛲᛵᲁ != i9 || r3.ᲈᛵᲇᛶ != i7 || r3.ᛶᛴᛵᲁ != i6 || r3.ᲇᛲᛲᛳ != i8) {
                    r5 = r3;
                }
            }
        }
        Rect rect = dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ;
        if (r5 != null) {
            rect.left = Math.max(r5.ᛶᛴᛵᲁ, i6);
            dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ.top = Math.max(r5.ᲈᛵᲇᛶ, i7);
            dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ.right = Math.max(r5.ᲇᛲᛲᛳ, i8);
            dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ.bottom = Math.max(r5.ᛸᛲᛵᲁ, i9);
        } else {
            rect.left = i6;
            rect.top = i7;
            rect.right = i8;
            rect.bottom = i9;
        }
        Rect rect2 = dialogXBaseRelativeLayout2.ᛵᲇᛴᲇ;
        dialogXBaseRelativeLayout2.ᛴᛱᛲᛵ(rect2.left, rect2.top, rect2.right, rect2.bottom);
    }

    public final int ᛸᛲᛵᲁ() {
        if (!ᛴᛱᛲᛵ() && ᲇᛲᛲᛳ() != null) {
            WindowInsetsController windowInsetsController = ᲇᛲᛲᛳ().getWindowInsetsController();
            if (windowInsetsController != null && (windowInsetsController.getSystemBarsBehavior() & 16) == 0) {
                int i = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
                return 0;
            }
            DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
            Resources system = (dialogXBaseRelativeLayout == null || dialogXBaseRelativeLayout.getContext() == null) ? Resources.getSystem() : this.ᲈᛵᲇᛶ.getContext().getResources();
            int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                return system.getDimensionPixelSize(identifier);
            }
        }
        return 0;
    }

    public final View ᲇᛲᛲᛳ() {
        ᛱᛴᲀᲁ r0 = this.ᛸᛲᛵᲁ;
        Activity activity = r0 == null ? ᛱᛴᲀᲁ.ᛵᲇᛴᲇ() : r0.ᛵᛷᛶ();
        if (activity == null) {
            return null;
        }
        return activity.getWindow().getDecorView();
    }

    public final int ᲇᛸᛵᛶ() {
        if (ᛴᛱᛲᛵ() || ᲇᛲᛲᛳ() == null) {
            return 0;
        }
        WindowInsetsController windowInsetsController = ᲇᛲᛲᛳ().getWindowInsetsController();
        if (windowInsetsController != null && (windowInsetsController.getSystemBarsBehavior() & 8192) == 0) {
            return 0;
        }
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        Resources system = (dialogXBaseRelativeLayout == null || dialogXBaseRelativeLayout.getContext() == null) ? Resources.getSystem() : this.ᲈᛵᲇᛶ.getContext().getResources();
        int identifier = system.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void ᲈᛵᲇᛶ(ᲀᲇᲈᲇ r14, ᛶᲈᲈᛶ r15) {
        int safeInsetRight;
        int safeInsetTop;
        int safeInsetLeft;
        int safeInsetRight2;
        int rotation;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲈᛵᲇᛶ;
        if (dialogXBaseRelativeLayout != null) {
            ᛱᛲᛱᛴ r16 = r14.ᛶᛴᛵᲁ;
            dialogXBaseRelativeLayout.ᲀᛵᛵᲁ = r16.ᛵᛷᛶ(8) && r16.ᲁᲈᲁᛶ(8).ᛸᛲᛵᲁ > 0;
            this.ᛴᛱᛲᛵ = r15;
            ᛵᲇᲀᲇ r0 = r16.ᛲᛲᛸᲈ();
            if (r0 != null) {
                DisplayCutout displayCutout = r0.ᛶᛴᛵᲁ;
                safeInsetTop = displayCutout.getSafeInsetTop();
                safeInsetLeft = displayCutout.getSafeInsetLeft();
                safeInsetRight2 = displayCutout.getSafeInsetRight();
                safeInsetRight = displayCutout.getSafeInsetRight();
            } else {
                safeInsetRight = 0;
                safeInsetTop = 0;
                safeInsetLeft = 0;
                safeInsetRight2 = 0;
            }
            ᛱᛵᲁᲇ r7 = r16.ᲁᲈᲁᛶ(527);
            int i = r7.ᛶᛴᛵᲁ;
            int i2 = r7.ᲈᛵᲇᛶ;
            int i3 = r7.ᛸᛲᛵᲁ;
            int i4 = r7.ᲇᛲᛲᛳ;
            this.ᲈᛵᲇᛶ.getRootView().getWindowSystemUiVisibility();
            int i5 = (r16.ᛵᛷᛶ(8) || r16.ᛵᛷᛶ(2)) ? i3 : 0;
            int i6 = r16.ᛵᛷᛶ(1) ? i2 : 0;
            if (i2 == 0 && i3 == 0 && r7.ᛶᛴᛵᲁ == 0 && i4 == 0) {
                int i7 = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
                ᛱᛴᲀᲁ r17 = this.ᛸᛲᛵᲁ;
                Activity activity = r17 == null ? ᛱᛴᲀᲁ.ᛵᲇᛴᲇ() : r17.ᛵᛷᛶ();
                if (activity == null || activity.getResources().getConfiguration().orientation != 2 || (rotation = activity.getWindowManager().getDefaultDisplay().getRotation()) == 1 || rotation != 3) {
                    r15.ᲈᛵᲇᛶ = ᲇᛸᛵᛶ();
                    r15.ᛸᛲᛵᲁ = ᛸᛲᛵᲁ();
                } else {
                    r15.ᲇᛲᛲᛳ = ᲇᛸᛵᛶ();
                    r15.ᛶᛴᛵᲁ = ᛸᛲᛵᲁ();
                }
                this.ᲁᲈᲁᛶ = true;
                View view = ᲇᛲᛲᛳ();
                if (view != null) {
                    if (this.ᛸᛳᛱᛷ != null) {
                        view.getViewTreeObserver().removeOnGlobalLayoutListener(this.ᛸᛳᛱᛷ);
                    }
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    ᛸᛷᲈᛳ r1 = new ᛸᛷᲈᛳ(this, view);
                    this.ᛸᛳᛱᛷ = r1;
                    viewTreeObserver.addOnGlobalLayoutListener(r1);
                }
            } else {
                this.ᲁᲈᲁᛶ = false;
                this.ᲇᛲᛲᛳ.getClass();
                r15.ᲈᛵᲇᛶ = Math.max(i6, safeInsetTop) + r15.ᲈᛵᲇᛶ;
                this.ᲇᛲᛲᛳ.getClass();
                r15.ᛸᛲᛵᲁ = Math.max(i5, safeInsetRight) + r15.ᛸᛲᛵᲁ;
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = this.ᲈᛵᲇᛶ;
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                boolean z = dialogXBaseRelativeLayout2.getLayoutDirection() == 1;
                this.ᲇᛲᛲᛳ.getClass();
                int i8 = r15.ᛶᛴᛵᲁ;
                if (z) {
                    r15.ᛶᛴᛵᲁ = Math.max(i4, safeInsetRight2) + i8;
                } else {
                    r15.ᛶᛴᛵᲁ = Math.max(i, safeInsetLeft) + i8;
                }
                this.ᲇᛲᛲᛳ.getClass();
                int i9 = r15.ᲇᛲᛲᛳ;
                if (z) {
                    r15.ᲇᛲᛲᛳ = Math.max(i, safeInsetLeft) + i9;
                } else {
                    r15.ᲇᛲᛲᛳ = Math.max(i4, safeInsetRight2) + i9;
                }
            }
            ᛶᛴᛵᲁ(r15);
        }
    }
}
