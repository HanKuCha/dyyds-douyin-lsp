package yyds;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᛶᛱ extends ᛷᛶᛲᛴ {
    public boolean ᛶᛲᲁᲀ;
    public final View ᛷᲈᛸᲀ;
    public ᛷᛲᲁᛶ ᛸᛳᛱᛷ;
    public ᛷᛸᛷᛶ ᲀᛵᛵᲁ;
    public final ᛲᛴᲁᛴ ᲁᲈᛳᛸ;

    public ᛳᲈᛶᛱ(ᛷᛲᲁᛶ r6, ᛷᛸᛷᛶ r7, View view, ᲀᲈᲈᲁ r9, ᛵᲇᛳᲀ r10, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), 1712259270), 0);
        this.ᛸᛳᛱᛷ = r6;
        this.ᲀᛵᛵᲁ = r7;
        this.ᛷᲈᛸᲀ = view;
        Window window = getWindow();
        if (window == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Dialog has no window");
            throw null;
        }
        ᛷᛸᛷᛶ r0 = this.ᲀᛵᛵᲁ;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            r0.getClass();
            attributes.type = 2;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        this.ᲀᛵᛵᲁ.getClass();
        ᲈᲀᛳᛷ.ᛶᛱᛳᛸ(window, true);
        window.setGravity(17);
        this.ᲀᛵᛵᲁ.getClass();
        ᛲᛴᲁᛴ r2 = new ᛲᛴᲁᛴ(getContext(), window);
        this.ᲀᛵᛵᲁ.getClass();
        setTitle("");
        r2.setTag(1711866245, "Dialog:" + uuid);
        r2.setClipChildren(false);
        r2.setElevation(r10.ᲁᛵᲀᛵ(8.0f));
        r2.setOutlineProvider(new ᲀᲇᲇᛳ((byte) 0));
        this.ᲁᲈᛳᛸ = r2;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            ᛴᛱᛲᛵ(viewGroup);
        }
        setContentView(r2);
        r2.setTag(1711867431, ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(view));
        r2.setTag(1711867435, ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(view));
        r2.setTag(1711867434, ᲈᛳᛷᛷ.ᛸᛳᛶᲁ(view));
        ᛲᛲᛸᲈ(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, r9);
        this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(this, new ᛳᲇᛷᛸ(new ᛲᛴᲇᲇ(this, (byte) 1)));
    }

    public static final void ᛴᛱᛲᛵ(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof ᛲᛴᲁᛴ) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                ᛴᛱᛲᛵ(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.ᲀᛵᛵᲁ.getClass();
        if (!keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int i;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.ᛶᛲᲁᲀ = false;
            return zOnTouchEvent;
        }
        ᛲᛴᲁᛴ r1 = this.ᲁᲈᛳᛸ;
        r1.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = r1.getChildAt(0)) != null) {
            int left = childAt.getLeft() + r1.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + r1.getTop();
            int height = childAt.getHeight() + top;
            int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ(motionEvent.getX());
            if (left <= i2 && i2 <= width && top <= (i = ᛶᛵᲈ.ᲇᛵᲀᛷ(motionEvent.getY())) && i <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.ᛶᛲᲁᲀ = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.ᛶᛲᲁᲀ = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.ᛶᛲᲁᲀ = false;
                return zOnTouchEvent;
            }
        } else if (this.ᛶᛲᲁᲀ) {
            this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
            this.ᛶᛲᲁᲀ = false;
            return true;
        }
        return zOnTouchEvent;
    }

    public final void ᛲᛲᛸᲈ(ᛷᛲᲁᛶ r6, ᛷᛸᛷᛶ r7, ᲀᲈᲈᲁ r8) {
        int i;
        this.ᛸᛳᛱᛷ = r6;
        this.ᲀᛵᛵᲁ = r7;
        r7.getClass();
        int i2 = ᛸᲈᛸᲁ.ᛶᛴᛵᲁ;
        ViewGroup.LayoutParams layoutParams = this.ᛷᲈᛸᲀ.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        int i3 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
        if (i3 != 0) {
            if (i3 == 1) {
                z = true;
            } else {
                if (i3 != 2) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                }
                z = false;
            }
        }
        getWindow().setFlags(z ? 8192 : -8193, 8192);
        int iOrdinal = r8.ordinal();
        if (iOrdinal == 0) {
            i = 0;
        } else {
            if (iOrdinal != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            i = 1;
        }
        ᛲᛴᲁᛴ r9 = this.ᲁᲈᛳᛸ;
        r9.setLayoutDirection(i);
        boolean z2 = r7.ᲈᛵᲇᛶ;
        Window window = r9.ᛲᛴᲁᛷ;
        boolean z3 = (r9.ᲁᛵᲀᛵ && z2 == r9.ᛵᛷᛶ && true == r9.ᛸᛳᛶᲁ) ? false : true;
        r9.ᛵᛷᛶ = z2;
        r9.ᛸᛳᛶᲁ = true;
        if (z3) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i4 = z2 ? -2 : -1;
            if (i4 != attributes.width || !r9.ᲁᛵᲀᛵ) {
                window.setLayout(i4, -2);
                r9.ᲁᛵᲀᛵ = true;
            }
        }
        setCanceledOnTouchOutside(r7.ᛶᛴᛵᲁ);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(0);
        }
    }
}
