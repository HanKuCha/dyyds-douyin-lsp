package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛱᛲᛷ implements ᛱᲇᲈ {
    public final ᛱᲀᛵᛵ ᛱᛸᛷᛸ;
    public ListAdapter ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public final Handler ᛳᲈᲁᛲ;
    public final Context ᛴᛱᛲᛵ;
    public AdapterView.OnItemClickListener ᛵᲇᛴᲇ;
    public int ᛷᲈᛸᲀ;
    public final ᛷᛸᛱᛱ ᛸᛴᲈᛳ;
    public boolean ᲁᛱᲇᛳ;
    public Rect ᲁᛵᛵᛶ;
    public ᲈᲇᛳᛶ ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public ᲀᛳᛴᛷ ᲁᲈᲁᛶ;
    public boolean ᲇᲀᛴᛸ;
    public boolean ᲇᲈᛱᛵ;
    public final ᛱᲈᛱᲁ ᲈᛴᛱᲇ;
    public View ᲈᛶᛱᛳ;
    public final int ᛸᛳᛱᛷ = -2;
    public int ᲀᛵᛵᲁ = -2;
    public final short ᛶᛲᲁᲀ = 1002;
    public int ᛵᛷᛶ = 0;
    public final int ᛸᛳᛶᲁ = Integer.MAX_VALUE;
    public final ᲈᲇᛳᲀ ᛶᛱᛳᛸ = new ᲈᲇᛳᲀ(this);
    public final ᛷᛸᛱᛱ ᲇᲈᛷᲈ = new ᛷᛸᛱᛱ(this, 0);
    public final Rect ᛲᲀᛳᛶ = new Rect();

    public ᛴᛱᛲᛷ(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        byte b = 1;
        this.ᛸᛴᲈᛳ = new ᛷᛸᛱᛱ(this, b);
        this.ᲈᛴᛱᲇ = new ᛱᲈᛱᲁ(this, b);
        this.ᛴᛱᛲᛵ = context;
        this.ᛳᲈᲁᛲ = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛲᛴᲁᛷ, i, 0);
        this.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.ᲁᲈᛳᛸ = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.ᲁᛱᲇᛳ = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        ᛱᲀᛵᛵ r1 = new ᛱᲀᛵᛵ(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲁᛵᲀᛵ, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            r1.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        r1.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : ᛶᛵᲈ.ᲁᛱᲇᛳ(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.ᛱᛸᛷᛸ = r1;
        r1.setInputMethodMode(1);
    }

    @Override // yyds.ᛱᲇᲈ
    public final void dismiss() {
        ᛱᲀᛵᛵ r0 = this.ᛱᛸᛷᛸ;
        r0.dismiss();
        r0.setContentView(null);
        this.ᲁᲈᲁᛶ = null;
        this.ᛳᲈᲁᛲ.removeCallbacks(this.ᛸᛴᲈᛳ);
    }

    @Override // yyds.ᛱᲇᲈ
    public final void show() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        ᲀᛳᛴᛷ r0;
        ᲀᛳᛴᛷ r1 = this.ᲁᲈᲁᛶ;
        Context context = this.ᛴᛱᛲᛵ;
        ᛱᲀᛵᛵ r3 = this.ᛱᛸᛷᛸ;
        if (r1 == null) {
            ᲀᛳᛴᛷ r2 = ᲁᛱᲇᛳ(context, !this.ᲇᲀᛴᛸ);
            this.ᲁᲈᲁᛶ = r2;
            r2.setAdapter(this.ᛲᛲᛸᲈ);
            this.ᲁᲈᲁᛶ.setOnItemClickListener(this.ᛵᲇᛴᲇ);
            this.ᲁᲈᲁᛶ.setFocusable(true);
            this.ᲁᲈᲁᛶ.setFocusableInTouchMode(true);
            this.ᲁᲈᲁᛶ.setOnItemSelectedListener(new ᛱᛶᛲᲇ(this, (byte) 0));
            this.ᲁᲈᲁᛶ.setOnScrollListener(this.ᛶᛱᛳᛸ);
            r3.setContentView(this.ᲁᲈᲁᛶ);
        }
        Drawable background = r3.getBackground();
        Rect rect = this.ᛲᲀᛳᛶ;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.ᲁᛱᲇᛳ) {
                this.ᲁᲈᛳᛸ = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int i3 = ᛴᛳᛵᛶ.ᛶᛴᛵᲁ(r3, this.ᲈᛶᛱᛳ, this.ᲁᲈᛳᛸ, r3.getInputMethodMode() == 2);
        int i4 = this.ᛸᛳᛱᛷ;
        if (i4 == -1) {
            paddingBottom = i3 + i;
        } else {
            int i5 = this.ᲀᛵᛵᲁ;
            if (i5 != -2) {
                iMakeMeasureSpec = i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int i6 = this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(iMakeMeasureSpec, i3);
            paddingBottom = i6 + (i6 > 0 ? this.ᲁᲈᲁᛶ.getPaddingBottom() + this.ᲁᲈᲁᛶ.getPaddingTop() + i : 0);
        }
        boolean z = r3.getInputMethodMode() == 2;
        r3.setWindowLayoutType(this.ᛶᛲᲁᲀ);
        if (!r3.isShowing()) {
            int width = this.ᲀᛵᛵᲁ;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.ᲈᛶᛱᛳ.getWidth();
            }
            if (i4 == -1) {
                i4 = -1;
            } else if (i4 == -2) {
                i4 = paddingBottom;
            }
            r3.setWidth(width);
            r3.setHeight(i4);
            ᲈᛷᛵᛳ.ᲈᛵᲇᛶ(r3, true);
            r3.setOutsideTouchable(true);
            r3.setTouchInterceptor(this.ᲈᛴᛱᲇ);
            if (this.ᲇᲈᛱᛵ) {
                r3.setOverlapAnchor(this.ᛲᛴᲁᛷ);
            }
            ᲈᛷᛵᛳ.ᛶᛴᛵᲁ(r3, this.ᲁᛵᛵᛶ);
            r3.showAsDropDown(this.ᲈᛶᛱᛳ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛵᛷᛶ);
            this.ᲁᲈᲁᛶ.setSelection(-1);
            if ((!this.ᲇᲀᛴᛸ || this.ᲁᲈᲁᛶ.isInTouchMode()) && (r0 = this.ᲁᲈᲁᛶ) != null) {
                r0.setListSelectionHidden(true);
                r0.requestLayout();
            }
            if (this.ᲇᲀᛴᛸ) {
                return;
            }
            this.ᛳᲈᲁᛲ.post(this.ᲇᲈᛷᲈ);
            return;
        }
        View view = this.ᲈᛶᛱᛳ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        if (view.isAttachedToWindow()) {
            int width2 = this.ᲀᛵᛵᲁ;
            if (width2 == -1) {
                width2 = -1;
            } else if (width2 == -2) {
                width2 = this.ᲈᛶᛱᛳ.getWidth();
            }
            if (i4 == -1) {
                i4 = z ? paddingBottom : -1;
                int i7 = this.ᲀᛵᛵᲁ;
                if (z) {
                    r3.setWidth(i7 == -1 ? -1 : 0);
                    r3.setHeight(0);
                } else {
                    r3.setWidth(i7 == -1 ? -1 : 0);
                    r3.setHeight(-1);
                }
            } else if (i4 == -2) {
                i4 = paddingBottom;
            }
            r3.setOutsideTouchable(true);
            View view2 = this.ᲈᛶᛱᛳ;
            int i8 = width2;
            int i9 = this.ᛷᲈᛸᲀ;
            int i10 = this.ᲁᲈᛳᛸ;
            int i11 = i8 < 0 ? -1 : i8;
            if (i4 < 0) {
                i4 = -1;
            }
            r3.update(view2, i9, i10, i11, i4);
        }
    }

    public final void ᛲᛲᛸᲈ(int i) {
        this.ᲁᲈᛳᛸ = i;
        this.ᲁᛱᲇᛳ = true;
    }

    @Override // yyds.ᛱᲇᲈ
    public final ᲀᛳᛴᛷ ᛴᛱᛲᛵ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᛵᛷᛶ(int i) {
        Drawable background = this.ᛱᛸᛷᛸ.getBackground();
        if (background == null) {
            this.ᲀᛵᛵᲁ = i;
            return;
        }
        Rect rect = this.ᛲᲀᛳᛶ;
        background.getPadding(rect);
        this.ᲀᛵᛵᲁ = rect.left + rect.right + i;
    }

    public void ᛶᛲᲁᲀ(ListAdapter listAdapter) {
        ᲈᲇᛳᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            this.ᲁᛵᲀᛵ = new ᲈᲇᛳᛶ(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.ᛲᛲᛸᲈ;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(r0);
            }
        }
        this.ᛲᛲᛸᲈ = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.ᲁᛵᲀᛵ);
        }
        ᲀᛳᛴᛷ r3 = this.ᲁᲈᲁᛶ;
        if (r3 != null) {
            r3.setAdapter(this.ᛲᛲᛸᲈ);
        }
    }

    @Override // yyds.ᛱᲇᲈ
    public final boolean ᛶᛴᛵᲁ() {
        return this.ᛱᛸᛷᛸ.isShowing();
    }

    public final int ᛷᲈᛸᲀ() {
        if (this.ᲁᛱᲇᛳ) {
            return this.ᲁᲈᛳᛸ;
        }
        return 0;
    }

    public final void ᛸᛳᛱᛷ(int i) {
        this.ᛷᲈᛸᲀ = i;
    }

    public ᲀᛳᛴᛷ ᲁᛱᲇᛳ(Context context, boolean z) {
        return new ᲀᛳᛴᛷ(context, z);
    }

    public final Drawable ᲇᛲᛲᛳ() {
        return this.ᛱᛸᛷᛸ.getBackground();
    }

    public final void ᲇᛸᛵᛶ(Drawable drawable) {
        this.ᛱᛸᛷᛸ.setBackgroundDrawable(drawable);
    }

    public final int ᲈᛵᲇᛶ() {
        return this.ᛷᲈᛸᲀ;
    }
}
