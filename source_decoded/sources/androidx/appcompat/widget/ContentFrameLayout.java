package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import yyds.ᛱᛳᛷᛶ;
import yyds.ᛱᛳᲀᛳ;
import yyds.ᛱᲀᲀᛱ;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛴᛲᲁ;
import yyds.ᛸᲁᲀᛲ;
import yyds.ᲀᲀᛴᛱ;
import yyds.ᲇᛷᲀᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue ᛲᛲᛸᲈ;
    public TypedValue ᛴᛱᛲᛵ;
    public ᛱᲀᲀᛱ ᛶᛲᲁᲀ;
    public TypedValue ᛷᲈᛸᲀ;
    public TypedValue ᛸᛳᛱᛷ;
    public TypedValue ᲀᛵᛵᲁ;
    public final Rect ᲁᲈᛳᛸ;
    public TypedValue ᲁᲈᲁᛶ;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.ᲁᲈᛳᛸ = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        TypedValue typedValue = this.ᲀᛵᛵᲁ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᲀᛵᛵᲁ = typedValue2;
        return typedValue2;
    }

    public TypedValue getFixedHeightMinor() {
        TypedValue typedValue = this.ᛷᲈᛸᲀ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᛷᲈᛸᲀ = typedValue2;
        return typedValue2;
    }

    public TypedValue getFixedWidthMajor() {
        TypedValue typedValue = this.ᲁᲈᲁᛶ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᲁᲈᲁᛶ = typedValue2;
        return typedValue2;
    }

    public TypedValue getFixedWidthMinor() {
        TypedValue typedValue = this.ᛸᛳᛱᛷ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᛸᛳᛱᛷ = typedValue2;
        return typedValue2;
    }

    public TypedValue getMinWidthMajor() {
        TypedValue typedValue = this.ᛴᛱᛲᛵ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᛴᛱᛲᛵ = typedValue2;
        return typedValue2;
    }

    public TypedValue getMinWidthMinor() {
        TypedValue typedValue = this.ᛲᛲᛸᲈ;
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        this.ᛲᛲᛸᲈ = typedValue2;
        return typedValue2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ᛱᲀᲀᛱ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            r0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ᛱᛳᲀᛳ r0;
        super.onDetachedFromWindow();
        ᛱᲀᲀᛱ r2 = this.ᛶᛲᲁᲀ;
        if (r2 != null) {
            ᲇᛷᲀᛳ r3 = ((ᛴᛲᲁ) r2).ᛴᛱᛲᛵ;
            ActionBarOverlayLayout actionBarOverlayLayout = r3.ᛸᛴᲈᛳ;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.ᛷᲈᛸᲀ();
                ActionMenuView actionMenuView = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                if (actionMenuView != null && (r0 = actionMenuView.ᲇᲈᛷᲈ) != null) {
                    r0.ᛴᛱᛲᛵ();
                    ᛱᛳᛷᛶ r1 = r0.ᲇᲈᛷᲈ;
                    if (r1 != null && r1.ᲈᛵᲇᛶ()) {
                        r1.ᛸᛳᛱᛷ.dismiss();
                    }
                }
            }
            if (r3.ᛲᲀᛳᛶ != null) {
                r3.ᛵᛷᛶ.getDecorView().removeCallbacks(r3.ᲁᛵᛵᛶ);
                if (r3.ᛲᲀᛳᛶ.isShowing()) {
                    try {
                        r3.ᛲᲀᛳᛶ.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                r3.ᛲᲀᛳᛶ = null;
            }
            ᲀᲀᛴᛱ r4 = r3.ᲇᲀᛴᛸ;
            if (r4 != null) {
                r4.ᲈᛵᲇᛶ();
            }
            ᛳᛱᛶᲈ r5 = r3.ᛵᲇᛴᲇ(0).ᲁᲈᲁᛶ;
            if (r5 != null) {
                r5.ᲇᛲᛲᛳ(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        boolean z;
        int iMakeMeasureSpec2;
        int i3;
        int i4;
        float fraction;
        int i5;
        int i6;
        float fraction2;
        int i7;
        int i8;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z2 = true;
        boolean z3 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        Rect rect = this.ᲁᲈᛳᛸ;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i;
            z = false;
        } else {
            TypedValue typedValue = z3 ? this.ᛸᛳᛱᛷ : this.ᲁᲈᲁᛶ;
            if (typedValue == null || (i7 = typedValue.type) == 0) {
                iMakeMeasureSpec = i;
                z = false;
            } else {
                if (i7 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i9 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i9, i9);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                        z = true;
                    } else {
                        iMakeMeasureSpec = i;
                        z = false;
                    }
                }
                i8 = (int) fraction3;
                if (i8 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                    z = true;
                } else {
                    iMakeMeasureSpec = i;
                    z = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i2;
        } else {
            TypedValue typedValue2 = z3 ? this.ᲀᛵᛵᲁ : this.ᛷᲈᛸᲀ;
            if (typedValue2 == null || (i5 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i2;
            } else {
                if (i5 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i5 == 6) {
                        int i10 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i10, i10);
                    } else {
                        i6 = 0;
                    }
                    if (i6 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i2;
                    }
                }
                i6 = (int) fraction2;
                if (i6 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i6 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i2)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i2;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z || mode != Integer.MIN_VALUE) {
            z2 = false;
        } else {
            TypedValue typedValue3 = z3 ? this.ᛲᛲᛸᲈ : this.ᛴᛱᛲᛵ;
            if (typedValue3 == null || (i3 = typedValue3.type) == 0) {
                z2 = false;
            } else {
                if (i3 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i3 == 6) {
                        int i11 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i11, i11);
                    } else {
                        i4 = 0;
                    }
                    if (i4 > 0) {
                        i4 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i4) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                    } else {
                        z2 = false;
                    }
                }
                i4 = (int) fraction;
                if (i4 > 0) {
                    i4 -= rect.left + rect.right;
                }
                if (measuredWidth < i4) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                } else {
                    z2 = false;
                }
            }
        }
        if (z2) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(ᛱᲀᲀᛱ r1) {
        this.ᛶᛲᲁᲀ = r1;
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }
}
