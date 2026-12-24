package yyds;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲀᲁᛴ implements View.OnTouchListener {
    public ᛲᛸᲀᲁ ᛲᛲᛸᲈ;
    public View ᛲᛴᲁᛷ;
    public ᛷᛷᲈᛸ ᛴᛱᛲᛵ;
    public float ᛵᛷᛶ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public final Rect ᛸᛳᛱᛷ = new Rect();
    public boolean ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public double ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public ᛶᲀᛸᛱ ᲁᲈᲁᛶ;
    public float ᲇᲈᛱᛵ;

    public static float ᛶᛴᛵᲁ(float f, float f2) {
        if (f2 > 0.0f) {
            float f3 = f / f2;
            if (f3 > 0.99f) {
                return 1.0f;
            }
            if (f3 < 0.01f) {
                return 0.0f;
            }
            if (f3 <= 0.49f || f3 >= 0.51f) {
                return f3;
            }
        }
        return 0.5f;
    }

    public static View ᛸᛲᛵᲁ(ViewGroup viewGroup, MotionEvent motionEvent) {
        boolean z;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int[] iArr = new int[2];
            childAt.getLocationOnScreen(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            int width = childAt.getWidth() + i2;
            int height = childAt.getHeight() + i3;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX >= i2 && rawX <= width && rawY >= i3 && rawY <= height) {
                boolean z2 = childAt instanceof ViewGroup;
                if (z2 && childAt.isScrollContainer()) {
                    z = ᲈᛵᲇᛶ(childAt);
                } else {
                    try {
                        z = ((childAt instanceof ᛶᲈᛳᛱ) || (childAt instanceof ᛳᲇᛵ) || (childAt instanceof WebView) || (childAt instanceof ScrollView) || (childAt instanceof ListView) || (childAt instanceof SeekBar)) ? ᲈᛵᲇᛶ(childAt) : false;
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    return childAt;
                }
                if (z2) {
                    return ᛸᛲᛵᲁ((ViewGroup) childAt, motionEvent);
                }
            }
        }
        return null;
    }

    public static boolean ᲇᛲᛲᛳ(ᛲᛸᲀᲁ r2, View view, MotionEvent motionEvent) {
        motionEvent.offsetLocation(r2.getScrollX() - view.getLeft(), r2.getScrollY() - view.getTop());
        return view.dispatchTouchEvent(motionEvent);
    }

    public static boolean ᲈᛵᲇᛶ(View view) {
        if (view instanceof ᛶᲇᛸᛵ) {
            ᛵᛷᲇᛶ layoutManager = ((ᛶᲇᛸᛵ) view).getLayoutManager();
            if (layoutManager == null) {
                return false;
            }
            if (!layoutManager.ᲇᛸᛵᛶ() && !layoutManager.ᛸᛲᛵᲁ()) {
                return false;
            }
        }
        return view.isEnabled();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0050, code lost:
    
        if (r8 != 3) goto L73;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ᛶᲀᛸᛱ r8;
        View view2;
        ᛷᛷᲈᛸ r9 = this.ᛴᛱᛲᛵ;
        ᛲᛸᲀᲁ r0 = this.ᛲᛲᛸᲈ;
        if (r9 == null || r0 == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ᛴᛱᛲᛵ();
            ᲇᛸᛵᛶ();
            this.ᛲᛴᲁᛷ = null;
            View view3 = ᛸᛲᛵᲁ(r0, motionEvent);
            if (view3 != null && ᲇᛲᛲᛳ(r0, view3, motionEvent)) {
                this.ᛲᛴᲁᛷ = view3;
                return true;
            }
        } else {
            if ((action == 1 || action == 3) && (view2 = this.ᛲᛴᲁᛷ) != null) {
                try {
                    return ᲇᛲᛲᛳ(r0, view2, motionEvent);
                } finally {
                    this.ᛲᛴᲁᛷ = null;
                }
            }
            View view4 = this.ᛲᛴᲁᛷ;
            if (view4 != null) {
                return ᲇᛲᛲᛳ(r0, view4, motionEvent);
            }
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            if (action2 != 1) {
                if (action2 == 2) {
                    float rawX = motionEvent.getRawX() - this.ᲁᲈᛳᛸ;
                    float rawY = motionEvent.getRawY() - this.ᛶᛲᲁᲀ;
                    float fMax = rawX - this.ᲇᲈᛱᛵ;
                    float fMax2 = rawY - this.ᛵᛷᛶ;
                    ᛷᛷᲈᛸ r1 = this.ᛴᛱᛲᛵ;
                    if (r1 == null || (r1.ᲇᛸᛵᛶ.flags & 512) == 0) {
                        fMax = Math.max(fMax, 0.0f);
                        fMax2 = Math.max(fMax2, 0.0f);
                    }
                    int i = (int) fMax;
                    int i2 = (int) fMax2;
                    ᛷᛷᲈᛸ r2 = this.ᛴᛱᛲᛵ;
                    if (r2 != null) {
                        WindowManager.LayoutParams layoutParams = r2.ᲇᛸᛵᛶ;
                        if (layoutParams.gravity != 51 || layoutParams.x != i || layoutParams.y != i2) {
                            layoutParams.x = i;
                            layoutParams.y = i2;
                            layoutParams.gravity = 51;
                            r2.ᲁᲈᛳᛸ();
                        }
                    }
                    if (!this.ᛸᛳᛶᲁ) {
                        float f = this.ᲇᲈᛱᛵ;
                        float x = motionEvent.getX();
                        float f2 = this.ᛵᛷᛶ;
                        float y = motionEvent.getY();
                        double d = this.ᲁᛱᲇᛳ;
                        double dApplyDimension = TypedValue.applyDimension(1, d > 0.0d ? (int) Math.ceil(d / 15.0d) : 1, Resources.getSystem().getDisplayMetrics());
                        if (Math.abs(f - x) >= dApplyDimension || Math.abs(f2 - y) >= dApplyDimension) {
                            this.ᛸᛳᛶᲁ = true;
                        }
                    }
                }
            }
            if (this.ᛸᛳᛶᲁ && this.ᛴᛱᛲᛵ != null && (r8 = this.ᲁᲈᲁᛶ) != null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369943257812992L);
                ᛷᛷᲇᲈ r10 = (ᛷᛷᲇᲈ) r8.ᛲᛲᛸᲈ;
                r10.ᲇᛸᛵᛶ();
                r10.ᛴᛱᛲᛵ.performHapticFeedback(4);
            }
            try {
                return this.ᛸᛳᛶᲁ;
            } finally {
                this.ᛸᛳᛶᲁ = false;
            }
        }
        this.ᲇᲈᛱᛵ = motionEvent.getX();
        this.ᛵᛷᛶ = motionEvent.getY();
        this.ᛸᛳᛶᲁ = false;
        return this.ᛸᛳᛶᲁ;
    }

    public final void ᛴᛱᛲᛵ() {
        Activity activity;
        ᛷᛷᲈᛸ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null || (activity = r0.ᲈᛵᲇᛶ) == null) {
            return;
        }
        View decorView = this.ᛲᛲᛸᲈ;
        if (decorView == null) {
            decorView = activity.getWindow().getDecorView();
        }
        if (decorView == null) {
            return;
        }
        Rect rect = this.ᛸᛳᛱᛷ;
        decorView.getWindowVisibleDisplayFrame(rect);
        int i = rect.right;
        int i2 = rect.left;
        this.ᲀᛵᛵᲁ = i - i2;
        this.ᛷᲈᛸᲀ = rect.bottom - rect.top;
        this.ᲁᲈᛳᛸ = Math.max(i2, 0);
        this.ᛶᛲᲁᲀ = Math.max(rect.top, 0);
    }

    public final void ᲇᛸᛵᛶ() {
        Display defaultDisplay;
        ᛷᛷᲈᛸ r0 = this.ᛴᛱᛲᛵ;
        double dSqrt = 0.0d;
        if (r0 != null && (defaultDisplay = r0.ᛸᛲᛵᲁ.getDefaultDisplay()) != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            dSqrt = Math.sqrt(Math.pow(point.y / displayMetrics.ydpi, 2.0d) + Math.pow(point.x / displayMetrics.xdpi, 2.0d));
        }
        this.ᲁᛱᲇᛳ = dSqrt;
    }
}
