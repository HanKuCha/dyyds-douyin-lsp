package yyds;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᛲᛳ extends ᛷᛷᲈᲈ implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context ᛲᛲᛸᲈ;
    public View ᛵᛷᛶ;
    public boolean ᛵᲇᛴᲇ;
    public final ᛷᲈᲈᲀ ᛶᛲᲁᲀ;
    public final int ᛷᲈᛸᲀ;
    public final ᛱᛶᲈᛲ ᛸᛳᛱᛷ;
    public View ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public final boolean ᲀᛵᛵᲁ;
    public ᲇᛸᲁᛷ ᲁᛵᲀᛵ;
    public final int ᲁᲈᛳᛸ;
    public final ᛳᛱᛶᲈ ᲁᲈᲁᛶ;
    public ᛸᛵᲀᛱ ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;
    public ViewTreeObserver ᲈᛶᛱᛳ;
    public final ᛱᲈᛶ ᲁᛱᲇᛳ = new ᛱᲈᛶ(this, 4);
    public final ᛴᛸᛳᛸ ᛲᛴᲁᛷ = new ᛴᛸᛳᛸ(this, 3);
    public int ᛶᛱᛳᛸ = 0;

    public ᛲᛷᛲᛳ(Context context, ᛳᛱᛶᲈ r5, View view, int i, boolean z) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r5;
        this.ᲀᛵᛵᲁ = z;
        this.ᛸᛳᛱᛷ = new ᛱᛶᲈᛲ(r5, LayoutInflater.from(context), z, 1712062483);
        this.ᲁᲈᛳᛸ = i;
        Resources resources = context.getResources();
        this.ᛷᲈᛸᲀ = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(1711734807));
        this.ᛵᛷᛶ = view;
        this.ᛶᛲᲁᲀ = new ᛷᲈᲈᲀ(context, null, i);
        r5.ᲈᛵᲇᛶ(this, context);
    }

    @Override // yyds.ᛱᲇᲈ
    public final void dismiss() {
        if (ᛶᛴᛵᲁ()) {
            this.ᛶᛲᲁᲀ.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.ᛵᲇᛴᲇ = true;
        this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(true);
        ViewTreeObserver viewTreeObserver = this.ᲈᛶᛱᛳ;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.ᲈᛶᛱᛳ = this.ᛸᛳᛶᲁ.getViewTreeObserver();
            }
            this.ᲈᛶᛱᛳ.removeGlobalOnLayoutListener(this.ᲁᛱᲇᛳ);
            this.ᲈᛶᛱᛳ = null;
        }
        this.ᛸᛳᛶᲁ.removeOnAttachStateChangeListener(this.ᛲᛴᲁᛷ);
        ᛸᛵᲀᛱ r2 = this.ᲇᲈᛱᛵ;
        if (r2 != null) {
            r2.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // yyds.ᛱᲇᲈ
    public final void show() {
        View view;
        if (ᛶᛴᛵᲁ()) {
            return;
        }
        if (this.ᛵᲇᛴᲇ || (view = this.ᛵᛷᛶ) == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.ᛸᛳᛶᲁ = view;
        ᛷᲈᲈᲀ r0 = this.ᛶᛲᲁᲀ;
        ᛱᲀᛵᛵ r1 = r0.ᛱᛸᛷᛸ;
        ᛱᲀᛵᛵ r2 = r0.ᛱᛸᛷᛸ;
        r1.setOnDismissListener(this);
        r0.ᛵᲇᛴᲇ = this;
        r0.ᲇᲀᛴᛸ = true;
        r2.setFocusable(true);
        View view2 = this.ᛸᛳᛶᲁ;
        boolean z = this.ᲈᛶᛱᛳ == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.ᲈᛶᛱᛳ = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.ᲁᛱᲇᛳ);
        }
        view2.addOnAttachStateChangeListener(this.ᛲᛴᲁᛷ);
        r0.ᲈᛶᛱᛳ = view2;
        r0.ᛵᛷᛶ = this.ᛶᛱᛳᛸ;
        boolean z2 = this.ᛸᛴᲈᛳ;
        Context context = this.ᛲᛲᛸᲈ;
        ᛱᛶᲈᛲ r6 = this.ᛸᛳᛱᛷ;
        if (!z2) {
            this.ᲈᛴᛱᲇ = ᛷᛷᲈᲈ.ᲁᲈᛳᛸ(r6, context, this.ᛷᲈᛸᲀ);
            this.ᛸᛴᲈᛳ = true;
        }
        r0.ᛵᛷᛶ(this.ᲈᛴᛱᲇ);
        r2.setInputMethodMode(2);
        Rect rect = this.ᛴᛱᛲᛵ;
        r0.ᲁᛵᛵᛶ = rect != null ? new Rect(rect) : null;
        r0.show();
        ᲀᛳᛴᛷ r3 = r0.ᲁᲈᲁᛶ;
        r3.setOnKeyListener(this);
        if (this.ᲇᲈᛷᲈ) {
            ᛳᛱᛶᲈ r7 = this.ᲁᲈᲁᛶ;
            if (r7.ᛸᛳᛶᲁ != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(1712062482, (ViewGroup) r3, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(r7.ᛸᛳᛶᲁ);
                }
                frameLayout.setEnabled(false);
                r3.addHeaderView(frameLayout, null, false);
            }
        }
        r0.ᛶᛲᲁᲀ(r6);
        r0.show();
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛲᛲᛸᲈ(ᲀᛲᲁᛲ r10) {
        boolean z;
        if (r10.hasVisibleItems()) {
            ᲀᲀᛵᲈ r2 = new ᲀᲀᛵᲈ(this.ᛲᛲᛸᲈ, r10, this.ᛸᛳᛶᲁ, this.ᲀᛵᛵᲁ, this.ᲁᲈᛳᛸ, 0);
            ᲇᛸᲁᛷ r11 = this.ᲁᛵᲀᛵ;
            r2.ᲁᲈᲁᛶ = r11;
            ᛷᛷᲈᲈ r0 = r2.ᛸᛳᛱᛷ;
            if (r0 != null) {
                r0.ᛸᛲᛵᲁ(r11);
            }
            int size = r10.ᛷᲈᛸᲀ.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = r10.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            r2.ᛲᛲᛸᲈ = z;
            ᛷᛷᲈᲈ r1 = r2.ᛸᛳᛱᛷ;
            if (r1 != null) {
                r1.ᲁᛱᲇᛳ(z);
            }
            r2.ᲀᛵᛵᲁ = this.ᲇᲈᛱᛵ;
            this.ᲇᲈᛱᛵ = null;
            this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(false);
            ᛷᲈᲈᲀ r12 = this.ᛶᛲᲁᲀ;
            int width = r12.ᛷᲈᛸᲀ;
            int i2 = r12.ᛷᲈᛸᲀ();
            int i3 = this.ᛶᛱᛳᛸ;
            View view = this.ᛵᛷᛶ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                width += this.ᛵᛷᛶ.getWidth();
            }
            if (!r2.ᲈᛵᲇᛶ()) {
                if (r2.ᲇᛸᛵᛶ != null) {
                    r2.ᛸᛲᛵᲁ(width, i2, true, true);
                }
            }
            ᲇᛸᲁᛷ r9 = this.ᲁᛵᲀᛵ;
            if (r9 != null) {
                r9.ᲇᛸᛵᛶ(r10);
            }
            return true;
        }
        return false;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛲᛴᲁᛷ(int i) {
        this.ᛶᛱᛳᛸ = i;
    }

    @Override // yyds.ᛱᲇᲈ
    public final ᲀᛳᛴᛷ ᛴᛱᛲᛵ() {
        return this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛵᛷᛶ(PopupWindow.OnDismissListener onDismissListener) {
        this.ᲇᲈᛱᛵ = (ᛸᛵᲀᛱ) onDismissListener;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛶᛲᲁᲀ(View view) {
        this.ᛵᛷᛶ = view;
    }

    @Override // yyds.ᛱᲇᲈ
    public final boolean ᛶᛴᛵᲁ() {
        return !this.ᛵᲇᛴᲇ && this.ᛶᛲᲁᲀ.ᛱᛸᛷᛸ.isShowing();
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᛸᛲᛵᲁ(ᲇᛸᲁᛷ r1) {
        this.ᲁᛵᲀᛵ = r1;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛸᛳᛶᲁ(boolean z) {
        this.ᲇᲈᛷᲈ = z;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲁᛱᲇᛳ(boolean z) {
        this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ = z;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲁᛵᲀᛵ(int i) {
        this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ(i);
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛸᛵᛶ() {
        this.ᛸᛴᲈᛳ = false;
        ᛱᛶᲈᛲ r1 = this.ᛸᛳᛱᛷ;
        if (r1 != null) {
            r1.notifyDataSetChanged();
        }
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲇᲈᛱᛵ(int i) {
        this.ᛶᛲᲁᲀ.ᛷᲈᛸᲀ = i;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r2, boolean z) {
        if (r2 == this.ᲁᲈᲁᛶ) {
            dismiss();
            ᲇᛸᲁᛷ r1 = this.ᲁᛵᲀᛵ;
            if (r1 != null) {
                r1.ᲈᛵᲇᛶ(r2, z);
            }
        }
    }
}
