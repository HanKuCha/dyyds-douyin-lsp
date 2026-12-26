package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛵᲀᛷᲈ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ViewStubCompat extends View {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public LayoutInflater ᛸᛳᛱᛷ;
    public WeakReference ᲁᲈᲁᛶ;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.ᛴᛱᛲᛵ = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛲᲀᛳᛶ, 0, 0);
        this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.ᛲᛲᛸᲈ;
    }

    public LayoutInflater getLayoutInflater() {
        return this.ᛸᛳᛱᛷ;
    }

    public int getLayoutResource() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i) {
        this.ᛲᛲᛸᲈ = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.ᛸᛳᛱᛷ = layoutInflater;
    }

    public void setLayoutResource(int i) {
        this.ᛴᛱᛲᛵ = i;
    }

    public void setOnInflateListener(ᛵᲀᛷᲈ r1) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference weakReference = this.ᲁᲈᲁᛶ;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            } else {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("setVisibility called on un-referenced view");
                return;
            }
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            ᛶᛴᛵᲁ();
        }
    }

    public final View ᛶᛴᛵᲁ() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ViewStub must have a non-null ViewGroup viewParent");
            return null;
        }
        if (this.ᛴᛱᛲᛵ == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("ViewStub must have a valid layoutResource");
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.ᛸᛳᛱᛷ;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.ᛴᛱᛲᛵ, viewGroup, false);
        int i = this.ᛲᛲᛸᲈ;
        if (i != -1) {
            viewInflate.setId(i);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.ᲁᲈᲁᛶ = new WeakReference(viewInflate);
        return viewInflate;
    }
}
