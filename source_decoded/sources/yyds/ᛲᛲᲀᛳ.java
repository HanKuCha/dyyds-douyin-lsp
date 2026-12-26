package yyds;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᲀᛳ extends ᛴᛱᛲᛷ implements ᲈᛳᛲᛲ {
    public int ᛵᛸᛵᛴ;
    public final Rect ᛶᲈᛸ;
    public ᛶᛲᲁᛲ ᲀᲈᛳᲁ;
    public final /* synthetic */ ᛱᛵᲈᛵ ᲁᛱᲀᲈ;
    public CharSequence ᲇᛵᲀᛷ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛲᲀᛳ(ᛱᛵᲈᛵ r2, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538829);
        this.ᲁᛱᲀᲈ = r2;
        this.ᛶᲈᛸ = new Rect();
        this.ᲈᛶᛱᛳ = r2;
        this.ᲇᲀᛴᛸ = true;
        this.ᛱᛸᛷᛸ.setFocusable(true);
        this.ᛵᲇᛴᲇ = new ᛶᛱᲁ(this, (byte) 2);
    }

    @Override // yyds.ᛴᛱᛲᛷ, yyds.ᲈᛳᛲᛲ
    public final void ᛶᛲᲁᲀ(ListAdapter listAdapter) {
        super.ᛶᛲᲁᲀ(listAdapter);
        this.ᲀᲈᛳᲁ = (ᛶᛲᲁᛲ) listAdapter;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᛸᛲᛵᲁ(CharSequence charSequence) {
        this.ᲇᛵᲀᛷ = charSequence;
    }

    public final void ᛸᛳᛶᲁ() {
        int i;
        ᛱᲀᛵᛵ r0 = this.ᛱᛸᛷᛸ;
        Drawable background = r0.getBackground();
        ᛱᛵᲈᛵ r2 = this.ᲁᛱᲀᲈ;
        Rect rect = r2.ᛶᛲᲁᲀ;
        if (background != null) {
            background.getPadding(rect);
            i = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(r2) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = r2.getPaddingLeft();
        int paddingRight = r2.getPaddingRight();
        int width = r2.getWidth();
        int i2 = r2.ᲁᲈᛳᛸ;
        if (i2 == -2) {
            int i3 = r2.ᛶᛴᛵᲁ(this.ᲀᲈᛳᲁ, r0.getBackground());
            int i4 = (r2.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (i3 > i4) {
                i3 = i4;
            }
            ᛵᛷᛶ(Math.max(i3, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            ᛵᛷᛶ((width - paddingLeft) - paddingRight);
        } else {
            ᛵᛷᛶ(i2);
        }
        this.ᛷᲈᛸᲀ = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(r2) ? (((width - paddingRight) - this.ᲀᛵᛵᲁ) - this.ᛵᛸᛵᛴ) + i : paddingLeft + this.ᛵᛸᛵᛴ + i;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᲀᛵᛵᲁ(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        ᛱᲀᛵᛵ r0 = this.ᛱᛸᛷᛸ;
        boolean zIsShowing = r0.isShowing();
        ᛸᛳᛶᲁ();
        r0.setInputMethodMode(2);
        show();
        ᲀᛳᛴᛷ r2 = this.ᲁᲈᲁᛶ;
        r2.setChoiceMode(1);
        ᛷᛳᛵᛳ.ᛸᛲᛵᲁ(r2, i);
        ᛷᛳᛵᛳ.ᲇᛲᛲᛳ(r2, i2);
        ᛱᛵᲈᛵ r6 = this.ᲁᛱᲀᲈ;
        int selectedItemPosition = r6.getSelectedItemPosition();
        ᲀᛳᛴᛷ r3 = this.ᲁᲈᲁᛶ;
        if (r0.isShowing() && r3 != null) {
            r3.setListSelectionHidden(false);
            r3.setSelection(selectedItemPosition);
            if (r3.getChoiceMode() != 0) {
                r3.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = r6.getViewTreeObserver()) == null) {
            return;
        }
        ᛱᲈᛶ r7 = new ᛱᲈᛶ(this, (byte) 1);
        viewTreeObserver.addOnGlobalLayoutListener(r7);
        r0.setOnDismissListener(new ᛷᛳᛷᛲ(this, r7));
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final CharSequence ᲁᲈᛳᛸ() {
        return this.ᲇᛵᲀᛷ;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᲁᲈᲁᛶ(int i) {
        this.ᛵᛸᛵᛴ = i;
    }
}
