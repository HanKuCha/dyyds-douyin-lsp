package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛷᲇᛶ {
    public boolean ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public boolean ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public ᛷᛴᛸ ᛶᛴᛵᲁ;
    public boolean ᛷᲈᛸᲀ;
    public final ᲇᛱᛳᛶ ᛸᛲᛵᲁ;
    public final boolean ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final ᲇᛱᛳᛶ ᲇᛲᛲᛳ;
    public ᛸᛲᛷᲈ ᲇᛸᛵᛶ;
    public ᛶᲇᛸᛵ ᲈᛵᲇᛶ;

    public ᛵᛷᲇᛶ() {
        ᲁᲀᛵᲀ r0 = new ᲁᲀᛵᲀ(this, false);
        ᛸᛴᲀᲈ r1 = new ᛸᛴᲀᲈ((Object) this, (byte) 2);
        this.ᲇᛲᛲᛳ = new ᲇᛱᛳᛶ(r0);
        this.ᛸᛲᛵᲁ = new ᲇᛱᛳᛶ(r1);
        this.ᛴᛱᛲᛵ = false;
        this.ᛲᛲᛸᲈ = false;
        this.ᲁᲈᲁᛶ = true;
        this.ᛸᛳᛱᛷ = true;
    }

    public static int ᛲᛲᛸᲈ(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    public static int ᛲᲀᛳᛶ(View view) {
        Rect rect = ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int ᛳᲈᲁᛲ(View view) {
        return view.getLeft() - ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ.left;
    }

    public static void ᛴᛸᲁᛷ(View view, int i, int i2, int i3, int i4) {
        ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        Rect rect = r0.ᲈᛵᲇᛶ;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) r0).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) r0).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) r0).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
    }

    public static boolean ᛶᛵ(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static ᛱᛴᲇᛷ ᛷᲀᛴᛱ(Context context, AttributeSet attributeSet, int i, int i2) {
        ᛱᛴᲇᛷ r0 = new ᛱᛴᲇᛷ();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛸᛳᛳᲇ.ᛶᛴᛵᲁ, i, i2);
        r0.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getInt(0, 1);
        r0.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getInt(10, 1);
        r0.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getBoolean(9, false);
        r0.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return r0;
    }

    public static int ᲁᛱᲀᲈ(View view) {
        return ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
    }

    public static int ᲁᛵᛵᛶ(View view) {
        return view.getRight() + ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ.right;
    }

    public static int ᲇᲀᛴᛸ(View view) {
        return view.getTop() - ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ.top;
    }

    public static int ᲇᲈᛷᲈ(View view) {
        return view.getBottom() + ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ.bottom;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    public static int ᲈᛴᛱᲇ(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public final int ᛱᛸᛷᛸ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        ᛱᛶᛴᛷ adapter = r0 != null ? r0.getAdapter() : null;
        if (adapter != null) {
            return adapter.ᛶᛴᛵᲁ();
        }
        return 0;
    }

    public void ᛱᛸᛷᲁ(ᛶᲇᛸᛵ r2, int i) {
        ᛸᛲᛷᲈ r0 = new ᛸᛲᛷᲈ(r2.getContext());
        r0.ᛶᛴᛵᲁ = i;
        ᛲᲈᛳᲀ(r0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087 A[PHI: r0
  0x0087: PHI (r0v8 int) = (r0v5 int), (r0v14 int) binds: [B:23:0x007a, B:16:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean ᛱᲀᛲᲀ(int i, Bundle bundle) {
        int i2;
        int i3;
        float f;
        ᛴᲁᛲᛱ r0 = this.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ;
        int iHeight = this.ᛲᛴᲁᛷ;
        int iWidth = this.ᲁᛱᲇᛳ;
        Rect rect = new Rect();
        if (this.ᲈᛵᲇᛶ.getMatrix().isIdentity() && this.ᲈᛵᲇᛶ.getGlobalVisibleRect(rect)) {
            iHeight = rect.height();
            iWidth = rect.width();
        }
        if (i == 4096) {
            i2 = this.ᲈᛵᲇᛶ.canScrollVertically(1) ? (iHeight - ᛵᛸᛵᛴ()) - ᲇᛵᲀᛷ() : 0;
            if (this.ᲈᛵᲇᛶ.canScrollHorizontally(1)) {
                i3 = (iWidth - ᲀᲈᛳᲁ()) - ᛶᲈᛸ();
            } else {
                i3 = 0;
            }
        } else if (i != 8192) {
            i2 = 0;
            i3 = 0;
        } else {
            i2 = this.ᲈᛵᲇᛶ.canScrollVertically(-1) ? -((iHeight - ᛵᛸᛵᛴ()) - ᲇᛵᲀᛷ()) : 0;
            if (this.ᲈᛵᲇᛶ.canScrollHorizontally(-1)) {
                i3 = -((iWidth - ᲀᲈᛳᲁ()) - ᛶᲈᛸ());
            } else {
                i3 = 0;
            }
        }
        if (i2 != 0 || i3 != 0) {
            if (bundle != null) {
                f = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                if (f < 0.0f) {
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        throw new IllegalArgumentException("attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value (" + f + ")");
                    }
                }
            } else {
                f = 1.0f;
            }
            if (Float.compare(f, Float.POSITIVE_INFINITY) != 0) {
                if (Float.compare(1.0f, f) != 0 && Float.compare(0.0f, f) != 0) {
                    i3 = (int) (i3 * f);
                    i2 = (int) (i2 * f);
                }
                this.ᲈᛵᲇᛶ.ᛱᲀᛲᲀ(i3, i2, null, Integer.MIN_VALUE, true);
                return true;
            }
            ᛶᲇᛸᛵ r11 = this.ᲈᛵᲇᛶ;
            ᛱᛶᛴᛷ r13 = r11.ᛸᛳᛶᲁ;
            if (r13 != null) {
                if (i == 4096) {
                    r11.ᛵᛵᛴ(r13.ᛶᛴᛵᲁ() - 1);
                    return true;
                }
                if (i != 8192) {
                    return true;
                }
                r11.ᛵᛵᛴ(0);
                return true;
            }
        }
        return false;
    }

    public abstract void ᛲᛲᛱᲀ(Parcelable parcelable);

    public abstract int ᛲᛴᲁᛷ(ᲈᛱᲁᛵ r1);

    public final boolean ᛲᛵᛱᛲ(View view, int i, int i2, ᲈᲁᲀᲀ r5) {
        return (!view.isLayoutRequested() && this.ᲁᲈᲁᛶ && ᛶᛵ(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) r5).width) && ᛶᛵ(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) r5).height)) ? false : true;
    }

    public abstract void ᛲᛶᲀᲀ(int i);

    public abstract int ᛲᛸᛱᛷ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3);

    public void ᛲᲁᛷᛶ(int i, int i2) {
    }

    public final void ᛲᲈᛳᲀ(ᛸᛲᛷᲈ r4) {
        ᛸᛲᛷᲈ r0 = this.ᲇᛸᛵᛶ;
        if (r0 != null && r4 != r0 && r0.ᲇᛸᛵᛶ) {
            r0.ᛲᛲᛸᲈ();
        }
        this.ᲇᛸᛵᛶ = r4;
        ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
        ᛷᲇᛷᛵ r2 = r1.ᛲᛲᛱᲀ;
        r2.ᲁᲈᛳᛸ.removeCallbacks(r2);
        r2.ᲁᲈᲁᛶ.abortAnimation();
        if (r4.ᲁᲈᲁᛶ) {
            Log.w("RecyclerView", "An instance of " + r4.getClass().getSimpleName() + " was started more than once. Each instance of" + r4.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        r4.ᲈᛵᲇᛶ = r1;
        r4.ᲇᛲᛲᛳ = this;
        int i = r4.ᛶᛴᛵᲁ;
        if (i == -1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Invalid target position");
            return;
        }
        r1.ᛱᲀᛲᲀ.ᛶᛴᛵᲁ = i;
        r4.ᲇᛸᛵᛶ = true;
        r4.ᛸᛲᛵᲁ = true;
        r4.ᛴᛱᛲᛵ = r1.ᲁᛵᲀᛵ.ᛵᛷᛶ(i);
        r4.ᲈᛵᲇᛶ.ᛲᛲᛱᲀ.ᲈᛵᲇᛶ();
        r4.ᲁᲈᲁᛶ = true;
    }

    public void ᛳᛱᲈᛳ(AccessibilityEvent accessibilityEvent) {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        ᛴᲁᛲᛱ r1 = r0.ᲁᲈᲁᛶ;
        if (accessibilityEvent != null) {
            boolean z = true;
            if (!r0.canScrollVertically(1) && !this.ᲈᛵᲇᛶ.canScrollVertically(-1) && !this.ᲈᛵᲇᛶ.canScrollHorizontally(-1) && !this.ᲈᛵᲇᛶ.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            ᛱᛶᛴᛷ r3 = this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ;
            if (r3 != null) {
                accessibilityEvent.setItemCount(r3.ᛶᛴᛵᲁ());
            }
        }
    }

    public void ᛳᛵᲀᛶ(int i) {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    public final boolean ᛳᛶᲇᛵ(ᛶᲇᛸᛵ r9, View view, Rect rect, boolean z, boolean z2) {
        int i = ᲀᲈᛳᲁ();
        int i2 = ᛵᛸᛵᛴ();
        int i3 = this.ᲁᛱᲇᛳ - ᛶᲈᛸ();
        int i4 = this.ᛲᛴᲁᛷ - ᲇᛵᲀᛷ();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i5 = left - i;
        int iMin = Math.min(0, i5);
        int i6 = top - i2;
        int iMin2 = Math.min(0, i6);
        int i7 = iWidth - i3;
        int iMax = Math.max(0, i7);
        int iMax2 = Math.max(0, iHeight - i4);
        if (this.ᲈᛵᲇᛶ.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i5, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i7);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i6, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i8 = iArr[0];
        int i9 = iArr[1];
        if (z2) {
            View focusedChild = r9.getFocusedChild();
            if (focusedChild != null) {
                int i10 = ᲀᲈᛳᲁ();
                int i11 = ᛵᛸᛵᛴ();
                int i12 = this.ᲁᛱᲇᛳ - ᛶᲈᛸ();
                int i13 = this.ᛲᛴᲁᛷ - ᲇᛵᲀᛷ();
                Rect rect2 = this.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ;
                ᛶᲇᛸᛵ.ᲇᛱᲈᛵ(rect2, focusedChild);
                if (rect2.left - i8 < i12 && rect2.right - i8 > i10 && rect2.top - i9 < i13 && rect2.bottom - i9 > i11) {
                    if (i8 == 0) {
                    }
                    if (z) {
                        r9.scrollBy(i8, i9);
                        return true;
                    }
                    r9.ᛱᲀᛲᲀ(i8, i9, null, Integer.MIN_VALUE, false);
                    return true;
                }
            }
        } else if (i8 == 0 || i9 != 0) {
            if (z) {
                r9.scrollBy(i8, i9);
                return true;
            }
            r9.ᛱᲀᛲᲀ(i8, i9, null, Integer.MIN_VALUE, false);
            return true;
        }
        return false;
    }

    public boolean ᛳᛷᲀᛵ() {
        return false;
    }

    public void ᛳᲁᲇ(int i) {
        ᛶᲇᛸᛵ r3 = this.ᲈᛵᲇᛶ;
        if (r3 != null) {
            int i2 = r3.ᛷᲈᛸᲀ.ᲇᛸᛵᛶ();
            for (int i3 = 0; i3 < i2; i3++) {
                r3.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(i3).offsetLeftAndRight(i);
            }
        }
    }

    public boolean ᛴᛱᛲᛵ(ᲈᲁᲀᲀ r1) {
        return true;
    }

    public int ᛵᛱᛲᛴ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2) {
        ᛶᲇᛸᛵ r3 = this.ᲈᛵᲇᛶ;
        if (r3 == null || r3.ᛸᛳᛶᲁ == null || !ᲇᛸᛵᛶ()) {
            return 1;
        }
        return this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
    }

    public abstract boolean ᛵᛳᛲᛴ();

    public final void ᛵᛵᛴ(ᛴᲁᛲᛱ r3) {
        for (int i = ᛸᛴᲈᛳ() - 1; i >= 0; i--) {
            if (!ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(ᛵᲇᛴᲇ(i)).ᲇᲈᛱᛵ()) {
                View view = ᛵᲇᛴᲇ(i);
                ᛸᛷᛶᛳ(i);
                r3.ᲁᲈᲁᛶ(view);
            }
        }
    }

    public View ᛵᛷᛶ(int i) {
        int i2 = ᛸᛴᲈᛳ();
        for (int i3 = 0; i3 < i2; i3++) {
            View view = ᛵᲇᛴᲇ(i3);
            ᛳᛵᲁᲈ r3 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
            if (r3 != null && r3.ᛸᛲᛵᲁ() == i && !r3.ᲇᲈᛱᛵ() && (this.ᲈᛵᲇᛶ.ᛱᲀᛲᲀ.ᛲᛲᛸᲈ || !r3.ᛸᛳᛱᛷ())) {
                return view;
            }
        }
        return null;
    }

    public final int ᛵᛸᛵᛴ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            return r0.getPaddingTop();
        }
        return 0;
    }

    public final View ᛵᲇᛴᲇ(int i) {
        ᛷᛴᛸ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0.ᛸᛲᛵᲁ(i);
        }
        return null;
    }

    public final void ᛵᲈᛲᛴ(int i, int i2) {
        int i3 = ᛸᛴᲈᛳ();
        if (i3 == 0) {
            this.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(i, i2);
            return;
        }
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < i3; i8++) {
            View view = ᛵᲇᛴᲇ(i8);
            Rect rect = this.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ;
            ᛶᲇᛸᛵ.ᲇᛱᲈᛵ(rect, view);
            int i9 = rect.left;
            if (i9 < i7) {
                i7 = i9;
            }
            int i10 = rect.right;
            if (i10 > i4) {
                i4 = i10;
            }
            int i11 = rect.top;
            if (i11 < i5) {
                i5 = i11;
            }
            int i12 = rect.bottom;
            if (i12 > i6) {
                i6 = i12;
            }
        }
        this.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ.set(i7, i5, i4, i6);
        ᲈᛸᲇᛴ(this.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ, i, i2);
    }

    public int ᛶᛱᛳᛸ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2) {
        ᛶᲇᛸᛵ r3 = this.ᲈᛵᲇᛶ;
        if (r3 == null || r3.ᛸᛳᛶᲁ == null || !ᛸᛲᛵᲁ()) {
            return 1;
        }
        return this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
    }

    public void ᛶᛱᛸᛲ(int i) {
        ᛶᲇᛸᛵ r3 = this.ᲈᛵᲇᛶ;
        if (r3 != null) {
            int i2 = r3.ᛷᲈᛸᲀ.ᲇᛸᛵᛶ();
            for (int i3 = 0; i3 < i2; i3++) {
                r3.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(i3).offsetTopAndBottom(i);
            }
        }
    }

    public final void ᛶᛱᲇᛶ(View view, ᛴᲁᛲᛱ r7) {
        ᛷᛴᛸ r5 = this.ᛶᛴᛵᲁ;
        ᲁᛱᛱᛲ r0 = r5.ᛶᛴᛵᲁ;
        byte b = r5.ᛸᛲᛵᲁ;
        if (b == 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (b == 2) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            r5.ᛸᛲᛵᲁ = (byte) 1;
            r5.ᲇᛸᛵᛶ = view;
            int iIndexOfChild = r0.ᛶᛴᛵᲁ.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (r5.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(iIndexOfChild)) {
                    r5.ᲀᛵᛵᲁ(view);
                }
                r0.ᲇᛲᛲᛳ(iIndexOfChild);
            }
            r5.ᛸᛲᛵᲁ = (byte) 0;
            r5.ᲇᛸᛵᛶ = null;
            r7.ᲁᲈᲁᛶ(view);
        } catch (Throwable th) {
            r5.ᛸᛲᛵᲁ = (byte) 0;
            r5.ᲇᛸᛵᛶ = null;
            throw th;
        }
    }

    public abstract int ᛶᛲᲁᲀ(ᲈᛱᲁᛵ r1);

    public final void ᛶᛲᲈᲈ(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲈᛵᲇᛶ;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.ᲈᛵᲇᛶ != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.ᲈᛵᲇᛶ.ᛵᛷᛶ;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract Parcelable ᛶᛵᛵᛷ();

    public void ᛶᛷᛷᛶ(ᛶᲇᛸᛵ r1) {
    }

    public final int ᛶᲈᛸ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            return r0.getPaddingRight();
        }
        return 0;
    }

    public final void ᛷᛵᲈᛱ(ᛶᲇᛸᛵ r3) {
        ᲈᲇᛱᲀ(View.MeasureSpec.makeMeasureSpec(r3.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r3.getHeight(), 1073741824));
    }

    public void ᛷᲀᛸᛶ(ᛴᲁᛲᛱ r9, ᲈᛱᲁᛵ r10, ᛴᛲᲈᲇ r11) {
        AccessibilityNodeInfo accessibilityNodeInfo = r11.ᛶᛴᛵᲁ;
        if (this.ᲈᛵᲇᛶ.canScrollVertically(-1) || this.ᲈᛵᲇᛶ.canScrollHorizontally(-1)) {
            r11.ᛶᛴᛵᲁ(8192);
            accessibilityNodeInfo.setScrollable(true);
            Bundle extras = accessibilityNodeInfo.getExtras();
            if (extras != null) {
                extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-67108865)) | 67108864);
            }
        }
        if (this.ᲈᛵᲇᛶ.canScrollVertically(1) || this.ᲈᛵᲇᛶ.canScrollHorizontally(1)) {
            r11.ᛶᛴᛵᲁ(4096);
            accessibilityNodeInfo.setScrollable(true);
            Bundle extras2 = accessibilityNodeInfo.getExtras();
            if (extras2 != null) {
                extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-67108865)) | 67108864);
            }
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ᛵᛱᛲᛴ(r9, r10), ᛶᛱᛳᛸ(r9, r10), false, 0));
    }

    public void ᛷᲇᛲᛷ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2, View view, ᛴᛲᲈᲇ r4) {
        r4.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(false, ᲇᛸᛵᛶ() ? ᲁᛱᲀᲈ(view) : 0, 1, ᛸᛲᛵᲁ() ? ᲁᛱᲀᲈ(view) : 0, 1));
    }

    public abstract int ᛷᲈᛸᲀ(ᲈᛱᲁᛵ r1);

    public void ᛸᛲᛱᲀ(int i, int i2) {
    }

    public abstract boolean ᛸᛲᛵᲁ();

    public void ᛸᛲᲁᲀ() {
    }

    public void ᛸᛳᛱᛷ(int i, ᲇᛱᲀᲇ r2) {
    }

    public ᲈᲁᲀᲀ ᛸᛳᛶᲁ() {
        return new ᲈᲁᲀᲀ(-2, -2);
    }

    public final int ᛸᛴᲈᛳ() {
        ᛷᛴᛸ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0.ᲇᛸᛵᛶ();
        }
        return 0;
    }

    public final void ᛸᛷᛶᛳ(int i) {
        if (ᛵᲇᛴᲇ(i) != null) {
            ᛷᛴᛸ r5 = this.ᛶᛴᛵᲁ;
            ᲁᛱᛱᛲ r0 = r5.ᛶᛴᛵᲁ;
            byte b = r5.ᛸᛲᛵᲁ;
            if (b == 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeView(At) within removeView(At)");
                return;
            }
            if (b == 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeView(At) within removeViewIfHidden");
                return;
            }
            try {
                int i2 = r5.ᛴᛱᛲᛵ(i);
                View childAt = r0.ᛶᛴᛵᲁ.getChildAt(i2);
                if (childAt != null) {
                    r5.ᛸᛲᛵᲁ = (byte) 1;
                    r5.ᲇᛸᛵᛶ = childAt;
                    if (r5.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(i2)) {
                        r5.ᲀᛵᛵᲁ(childAt);
                    }
                    r0.ᲇᛲᛲᛳ(i2);
                }
            } finally {
                r5.ᛸᛲᛵᲁ = (byte) 0;
                r5.ᲇᛸᛵᛶ = null;
            }
        }
    }

    public final void ᛸᛸᛶᲈ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            r0.requestLayout();
        }
    }

    public abstract void ᛸᲀᲇᛲ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2);

    public void ᛸᲁᲈᲀ(int i, int i2) {
    }

    public abstract View ᲀᛱᛶ(View view, int i, ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4);

    public abstract int ᲀᛵᛵᲁ(ᲈᛱᲁᛵ r1);

    public void ᲀᛷᛲᲈ() {
    }

    public final int ᲀᲈᛳᲁ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            return r0.getPaddingLeft();
        }
        return 0;
    }

    public abstract int ᲁᛱᲇᛳ(ᲈᛱᲁᛵ r1);

    public abstract boolean ᲁᛳᛵᲀ();

    public ᲈᲁᲀᲀ ᲁᛵᲀᛵ(Context context, AttributeSet attributeSet) {
        return new ᲈᲁᲀᲀ(context, attributeSet);
    }

    public abstract int ᲁᲈᛳᛸ(ᲈᛱᲁᛵ r1);

    public abstract void ᲁᲈᲁᛶ(int i, int i2, ᲈᛱᲁᛵ r3, ᲇᛱᲀᲇ r4);

    public boolean ᲇᛱᲈᛵ() {
        return true;
    }

    public abstract void ᲇᛲᛲᛳ(String str);

    public final void ᲇᛳᛸᛱ(View view, ᛴᛲᲈᲇ r4) {
        ᛳᛵᲁᲈ r0 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        if (r0 == null || r0.ᛸᛳᛱᛷ()) {
            return;
        }
        ᛷᛴᛸ r1 = this.ᛶᛴᛵᲁ;
        if (r1.ᲇᛲᛲᛳ.contains(r0.ᛶᛴᛵᲁ)) {
            return;
        }
        ᛶᲇᛸᛵ r2 = this.ᲈᛵᲇᛶ;
        ᛷᲇᛲᛷ(r2.ᲁᲈᲁᛶ, r2.ᛱᲀᛲᲀ, view, r4);
    }

    public abstract void ᲇᛴᲈᲈ(ᲈᛱᲁᛵ r1);

    public final int ᲇᛵᲀᛷ() {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            return r0.getPaddingBottom();
        }
        return 0;
    }

    public abstract boolean ᲇᛸᛵᛶ();

    public abstract int ᲇᲀᛵᛴ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3);

    public final void ᲇᲈᛱᛵ(ᛴᲁᛲᛱ r5) {
        for (int i = ᛸᛴᲈᛳ() - 1; i >= 0; i--) {
            View view = ᛵᲇᛴᲇ(i);
            ᛳᛵᲁᲈ r2 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
            if (r2.ᲇᲈᛱᛵ()) {
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "ignoring view " + r2);
                }
            } else if (!r2.ᛲᛲᛸᲈ() || r2.ᛸᛳᛱᛷ()) {
                ᛵᲇᛴᲇ(i);
                this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(i);
                r5.ᲀᛵᛵᲁ(view);
                this.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ.ᛸᛲᲁᲀ(r2);
            } else {
                this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ.getClass();
                ᛸᛷᛶᛳ(i);
                r5.ᛸᛳᛱᛷ(r2);
            }
        }
    }

    public final void ᲈᛲᛵᛶ(ᛶᲇᛸᛵ r2) {
        if (r2 == null) {
            this.ᲈᛵᲇᛶ = null;
            this.ᛶᛴᛵᲁ = null;
            this.ᲁᛱᲇᛳ = 0;
            this.ᛲᛴᲁᛷ = 0;
        } else {
            this.ᲈᛵᲇᛶ = r2;
            this.ᛶᛴᛵᲁ = r2.ᛷᲈᛸᲀ;
            this.ᲁᛱᲇᛳ = r2.getWidth();
            this.ᛲᛴᲁᛷ = r2.getHeight();
        }
        this.ᲁᲈᛳᛸ = 1073741824;
        this.ᛶᛲᲁᲀ = 1073741824;
    }

    public void ᲈᛴᛸᲀ(int i, int i2) {
    }

    public final void ᲈᛵᛷᛶ(ᛴᲁᛲᛱ r7) {
        ArrayList arrayList;
        int size = r7.ᛶᛴᛵᲁ.size();
        int i = size - 1;
        while (true) {
            arrayList = r7.ᛶᛴᛵᲁ;
            if (i < 0) {
                break;
            }
            View view = ((ᛳᛵᲁᲈ) arrayList.get(i)).ᛶᛴᛵᲁ;
            ᛳᛵᲁᲈ r3 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
            if (!r3.ᲇᲈᛱᛵ()) {
                r3.ᛲᛴᲁᛷ(false);
                if (r3.ᛷᲈᛸᲀ()) {
                    this.ᲈᛵᲇᛶ.removeDetachedView(view, false);
                }
                ᛸᛲᛸᲈ r5 = this.ᲈᛵᲇᛶ.ᛶᛱᛸᛲ;
                if (r5 != null) {
                    r5.ᛸᛲᛵᲁ(r3);
                }
                r3.ᛲᛴᲁᛷ(true);
                ᛳᛵᲁᲈ r2 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
                r2.ᛶᛲᲁᲀ = null;
                r2.ᲁᛱᲇᛳ = false;
                r2.ᛸᛳᛱᛷ &= -33;
                r7.ᛸᛳᛱᛷ(r2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = r7.ᲈᛵᲇᛶ;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.ᲈᛵᲇᛶ.invalidate();
        }
    }

    public final void ᲈᛵᲇᛶ(View view, int i, boolean z) {
        ᛳᛵᲁᲈ r0 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        if (z || r0.ᛸᛳᛱᛷ()) {
            ᛶᲀᲈᛳ r11 = (ᛶᲀᲈᛳ) this.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ;
            ᛷᛱᲀᛷ r2 = (ᛷᛱᲀᛷ) r11.get(r0);
            if (r2 == null) {
                r2 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
                r11.put(r0, r2);
            }
            r2.ᛶᛴᛵᲁ |= 1;
        } else {
            this.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ.ᛸᛲᲁᲀ(r0);
        }
        ᲈᲁᲀᲀ r12 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        if (r0.ᛵᛷᛶ() || r0.ᲀᛵᛵᲁ()) {
            if (r0.ᲀᛵᛵᲁ()) {
                r0.ᛶᛲᲁᲀ.ᲁᲈᛳᛸ(r0);
            } else {
                r0.ᛸᛳᛱᛷ &= -33;
            }
            this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            ᛶᲇᛸᛵ r5 = this.ᲈᛵᲇᛶ;
            ᛷᛴᛸ r6 = this.ᛶᛴᛵᲁ;
            if (parent == r5) {
                ᛱᛴᛳᛴ r3 = r6.ᲈᛵᲇᛶ;
                int iIndexOfChild = r6.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view);
                int i2 = (iIndexOfChild == -1 || r3.ᛸᛲᛵᲁ(iIndexOfChild)) ? -1 : iIndexOfChild - r3.ᲈᛵᲇᛶ(iIndexOfChild);
                if (i == -1) {
                    i = this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ();
                }
                if (i2 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.ᲈᛵᲇᛶ.indexOfChild(view) + this.ᲈᛵᲇᛶ.ᲁᛵᛵᛶ());
                }
                if (i2 != i) {
                    ᛵᛷᲇᛶ r8 = this.ᲈᛵᲇᛶ.ᲁᛵᲀᛵ;
                    View view2 = r8.ᛵᲇᛴᲇ(i2);
                    if (view2 == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + r8.ᲈᛵᲇᛶ.toString());
                    }
                    r8.ᛵᲇᛴᲇ(i2);
                    r8.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(i2);
                    ᲈᲁᲀᲀ r4 = (ᲈᲁᲀᲀ) view2.getLayoutParams();
                    ᛳᛵᲁᲈ r7 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view2);
                    boolean z2 = r7.ᛸᛳᛱᛷ();
                    ᛶᲇᛸᛵ r9 = r8.ᲈᛵᲇᛶ;
                    if (z2) {
                        ᛶᲀᲈᛳ r10 = (ᛶᲀᲈᛳ) r9.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ;
                        ᛷᛱᲀᛷ r13 = (ᛷᛱᲀᛷ) r10.get(r7);
                        if (r13 == null) {
                            r13 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
                            r10.put(r7, r13);
                        }
                        r13.ᛶᛴᛵᲁ |= 1;
                    } else {
                        r9.ᲁᲈᛳᛸ.ᛸᛲᲁᲀ(r7);
                    }
                    r8.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(view2, i, r4, r7.ᛸᛳᛱᛷ());
                }
            } else {
                r6.ᛶᛴᛵᲁ(view, i, false);
                r12.ᲇᛲᛲᛳ = true;
                ᛸᛲᛷᲈ r14 = this.ᲇᛸᛵᛶ;
                if (r14 != null && r14.ᲇᛸᛵᛶ) {
                    r14.ᲈᛵᲇᛶ.getClass();
                    ᛳᛵᲁᲈ r15 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
                    if ((r15 != null ? r15.ᛸᛲᛵᲁ() : -1) == r14.ᛶᛴᛵᲁ) {
                        r14.ᛴᛱᛲᛵ = view;
                        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                            Log.d("RecyclerView", "smooth scroll target view has been attached");
                        }
                    }
                }
            }
        }
        if (r12.ᛸᛲᛵᲁ) {
            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + r12.ᛶᛴᛵᲁ);
            }
            r0.ᛶᛴᛵᲁ.invalidate();
            r12.ᛸᛲᛵᲁ = false;
        }
    }

    public ᲈᲁᲀᲀ ᲈᛶᛱᛳ(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ᲈᲁᲀᲀ) {
            return new ᲈᲁᲀᲀ((ᲈᲁᲀᲀ) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ᲈᲁᲀᲀ((ViewGroup.MarginLayoutParams) layoutParams) : new ᲈᲁᲀᲀ(layoutParams);
    }

    public final boolean ᲈᛷᛵᛱ(View view, int i, int i2, ᲈᲁᲀᲀ r5) {
        return (this.ᲁᲈᲁᛶ && ᛶᛵ(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) r5).width) && ᛶᛵ(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) r5).height)) ? false : true;
    }

    public void ᲈᛸᲇᛴ(Rect rect, int i, int i2) {
        int i3 = ᛶᲈᛸ() + ᲀᲈᛳᲁ() + rect.width();
        int i4 = ᲇᛵᲀᛷ() + ᛵᛸᛵᛴ() + rect.height();
        ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ.setMeasuredDimension(ᛲᛲᛸᲈ(i, i3, r1.getMinimumWidth()), ᛲᛲᛸᲈ(i2, i4, this.ᲈᛵᲇᛶ.getMinimumHeight()));
    }

    public final void ᲈᲇᛱᲀ(int i, int i2) {
        this.ᲁᛱᲇᛳ = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.ᲁᲈᛳᛸ = mode;
        if (mode == 0) {
            boolean z = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
        }
        this.ᛲᛴᲁᛷ = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.ᛶᛲᲁᲀ = mode2;
        if (mode2 == 0) {
            boolean z2 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
        }
    }
}
