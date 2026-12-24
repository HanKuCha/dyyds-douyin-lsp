package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲀᲇᛶ extends Dialog {
    public static final /* synthetic */ int ᲁᲈᛳᛸ = 0;
    public final ᛳᛴᲁᛶ ᛲᛲᛸᲈ;
    public final ᛷᛵᲇᛴ ᛴᛱᛲᛵ;
    public final FrameLayout ᛷᲈᛸᲀ;
    public View ᛸᛳᛱᛷ;
    public ᛷᲈᲈᛸ ᲀᛵᛵᲁ;
    public final View ᲁᲈᲁᛶ;

    public ᲇᲀᲇᛶ(Context context, ᛷᛵᲇᛴ r4, ᛳᛴᲁᛶ r5) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.ᛴᛱᛲᛵ = r4;
        this.ᛲᛲᛸᲈ = r5;
        View root = r4.getRoot();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308117203587072L);
        this.ᲁᲈᲁᛶ = root;
        FrameLayout frameLayout = new FrameLayout(context);
        View root2 = r4.getRoot();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308117203587072L);
        frameLayout.addView(root2, new FrameLayout.LayoutParams(-1, -1));
        this.ᛷᲈᛸᲀ = frameLayout;
        setContentView(frameLayout);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ᛶᛴᛵᲁ();
    }

    @Override // android.app.Dialog
    public final void onStart() {
        View view;
        super.onStart();
        ᛶᛴᛵᲁ();
        View view2 = this.ᛸᛳᛱᛷ;
        FrameLayout frameLayout = this.ᛷᲈᛸᲀ;
        if (view2 == null && (view = this.ᲁᲈᲁᛶ) != null) {
            ᛷᲈᲈᛸ r2 = new ᛷᲈᲈᛸ(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
            this.ᛸᛳᛱᛷ = view;
            this.ᲀᛵᛵᲁ = r2;
            ᲀᛱᲀ r3 = new ᲀᛱᲀ(view, r2, (byte) 1);
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(frameLayout, r3);
        }
        Window window = getWindow();
        if (window != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window, this);
        }
        WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        frameLayout.requestApplyInsets();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        Window window = getWindow();
        if (window != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᲁᛵᲀᛵ(window, this);
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(this.ᛷᲈᛸᲀ, null);
        View view = this.ᛸᛳᛱᛷ;
        ᛷᲈᲈᛸ r2 = this.ᲀᛵᛵᲁ;
        if (view != null && r2 != null) {
            view.setPaddingRelative(r2.ᛶᛴᛵᲁ, r2.ᲈᛵᲇᛶ, r2.ᲇᛲᛲᛳ, r2.ᛸᛲᛵᲁ);
        }
        this.ᛸᛳᛱᛷ = null;
        this.ᲀᛵᛵᲁ = null;
        super.onStop();
    }

    public final void ᛶᛴᛵᲁ() {
        float f = getContext().getResources().getDisplayMetrics().heightPixels;
        this.ᛲᛲᛸᲈ.getClass();
        int i = (int) (f * 0.85f);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setWindowAnimations(R.style.Animation.InputMethod);
            window.setSoftInputMode(16);
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = i;
            attributes.gravity = 80;
            attributes.dimAmount = 0.32f;
            window.setAttributes(attributes);
            window.setLayout(-1, i);
        }
    }
}
