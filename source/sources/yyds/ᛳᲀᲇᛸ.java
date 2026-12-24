package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲀᲇᛸ implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public boolean ᛲᛲᛸᲈ;
    public ViewTreeObserver ᛴᛱᛲᛵ;
    public View ᛸᛳᛱᛷ;
    public final /* synthetic */ ViewGroup ᲀᛵᛵᲁ;
    public View ᲁᲈᲁᛶ;

    public ᛳᲀᲇᛸ(ViewGroup viewGroup) {
        this.ᲀᛵᛵᲁ = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ᲀᛵᲁᛸ r0 = ᛴᲀᛷᛱ.ᛸᛲᛵᲁ;
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-951159707144192L);
        ᛸᛶᛷᲀ r1 = r0.ᛸᛲᛵᲁ;
        ViewGroup viewGroup = this.ᲀᛵᛵᲁ;
        if (r1 != null && r0.ᲈᛵᲇᛶ.get() == viewGroup) {
            r0.ᛸᛲᛵᲁ = null;
            if (((Boolean) r1.ᲁᲈᲁᛶ(viewGroup)).booleanValue()) {
                r0.ᛶᛴᛵᲁ(false);
            }
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-951181181980672L);
        boolean z = r0.ᲇᛸᛵᛶ || r0.ᲈᛵᲇᛶ.get() != viewGroup;
        ᛷᛸᛵᛴ r2 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        r2.getClass();
        int iIntValue = z ? ((Number) ᛷᛸᛵᛴ.ᲇᲀᛴᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[26])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛶᲈᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[30])).intValue();
        r2.getClass();
        float f = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ(iIntValue, z);
        View view = this.ᲁᲈᲁᛶ;
        if (view == null || !view.isAttachedToWindow()) {
            int i = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
            view = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675001899945984L));
            this.ᲁᲈᲁᛶ = view;
        } else {
            View view2 = this.ᛸᛳᛱᛷ;
            if ((view2 != null ? view2.getParent() : null) != viewGroup) {
                int i2 = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                view = ᛴᛵᛲᲈ.ᛴᛱᛲᛵ(viewGroup, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675001899945984L));
                this.ᲁᲈᲁᛶ = view;
            }
        }
        View view3 = view;
        while (view3 != null && view3.getParent() != viewGroup) {
            Object parent = view3.getParent();
            view3 = parent instanceof View ? (View) parent : null;
        }
        if (this.ᛲᛲᛸᲈ && view3 != this.ᛸᛳᛱᛷ && view3 != null && view3 != view) {
            ᛴᛵᛲᲈ.ᛶᛴᛵᲁ(view3, 1.0f);
        }
        this.ᛸᛳᛱᛷ = view3;
        ᲁᛴᛲᲇ r3 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, viewGroup.getChildCount());
        int i3 = r3.ᛴᛱᛲᛵ;
        int i4 = r3.ᛲᛲᛸᲈ;
        if (i3 <= i4) {
            while (true) {
                View childAt = viewGroup.getChildAt(i3);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675225238245376L);
                if (childAt != view3 && !(childAt instanceof ViewStub)) {
                    ᛴᛵᛲᲈ.ᛶᛴᛵᲁ(childAt, f);
                }
                if (i3 == i4) {
                    break;
                }
                i3++;
            }
        }
        this.ᛲᛲᛸᲈ = true;
        if (view != null && view3 != null) {
            ViewGroup viewGroup2 = ᛴᛵᛲᲈ.ᛷᲈᛸᲀ(view);
            if (viewGroup2 != null) {
                ViewGroup viewGroup3 = viewGroup2 != viewGroup ? viewGroup2 : null;
                if (viewGroup3 != null) {
                    view = viewGroup3;
                }
            }
            ᛸᲀᲈᛷ r12 = ᲀᛸᛷ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-924281801805824L);
            ᛷᛸᛵᛴ r13 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
            r13.getClass();
            int iIntValue2 = z ? ((Number) ᛷᛸᛵᛴ.ᛱᛸᛷᛸ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[27])).intValue() : ((Number) ᛷᛸᛵᛴ.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[31])).intValue();
            r13.getClass();
            ᛴᛵᛲᲈ.ᛶᛴᛵᲁ(view, ᛷᛸᛵᛴ.ᲈᛵᲇᛶ(iIntValue2, z));
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-674984720076800L);
        ViewTreeObserver viewTreeObserver = this.ᲀᛵᛵᲁ.getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(this);
        this.ᛴᛱᛲᛵ = viewTreeObserver;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-674993310011392L);
        ViewTreeObserver viewTreeObserver = this.ᛴᛱᛲᛵ;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
        }
        this.ᛴᛱᛲᛵ = null;
        this.ᲁᲈᲁᛶ = null;
        this.ᛸᛳᛱᛷ = null;
    }
}
