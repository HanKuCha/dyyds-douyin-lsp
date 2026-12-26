package yyds;

import android.os.Build;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛷᛵ implements Runnable {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛷᲈᛸᲀ;
    public Interpolator ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲇᛸᛵ ᲁᲈᛳᛸ;
    public OverScroller ᲁᲈᲁᛶ;

    public ᛷᲇᛷᛵ(ᛶᲇᛸᛵ r3) {
        this.ᲁᲈᛳᛸ = r3;
        ᛱᲁᛲᲇ r0 = ᛶᲇᛸᛵ.ᛵᛸᲈᲀ;
        this.ᛸᛳᛱᛷ = r0;
        this.ᲀᛵᛵᲁ = false;
        this.ᛷᲈᛸᲀ = false;
        this.ᲁᲈᲁᛶ = new OverScroller(r3.getContext(), r0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ᛶᲇᛸᛵ r0 = this.ᲁᲈᛳᛸ;
        int[] iArr = r0.ᲈᛸᲇᛴ;
        if (r0.ᲁᛵᲀᛵ == null) {
            r0.removeCallbacks(this);
            this.ᲁᲈᲁᛶ.abortAnimation();
            return;
        }
        this.ᛷᲈᛸᲀ = false;
        this.ᲀᛵᛵᲁ = true;
        r0.ᛲᛴᲁᛷ();
        OverScroller overScroller = this.ᲁᲈᲁᛶ;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.ᛴᛱᛲᛵ;
            int i7 = currY - this.ᛲᛲᛸᲈ;
            this.ᛴᛱᛲᛵ = currX;
            this.ᛲᛲᛸᲈ = currY;
            int i8 = ᛶᲇᛸᛵ.ᲁᛱᲇᛳ(i6, r0.ᲁᛳᛵᲀ, r0.ᛴᛸᲁᛷ, r0.getWidth());
            int i9 = ᛶᲇᛸᛵ.ᲁᛱᲇᛳ(i7, r0.ᛶᛵ, r0.ᛳᲁᲇ, r0.getHeight());
            int[] iArr2 = r0.ᲈᛸᲇᛴ;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (r0.ᛵᲇᛴᲇ(i8, i9, 1, iArr2, null)) {
                i8 -= iArr[0];
                i9 -= iArr[1];
            }
            if (r0.getOverScrollMode() != 2) {
                r0.ᛶᛲᲁᲀ(i8, i9);
            }
            if (r0.ᛸᛳᛶᲁ != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                r0.ᛲᛲᛱᲀ(i8, i9, iArr);
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = i8 - i10;
                int i13 = i9 - i11;
                ᛸᛲᛷᲈ r5 = r0.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ;
                if (r5 != null && !r5.ᛸᛲᛵᲁ && r5.ᲇᛸᛵᛶ) {
                    int i14 = r0.ᛱᲀᛲᲀ.ᲈᛵᲇᛶ();
                    if (i14 == 0) {
                        r5.ᛲᛲᛸᲈ();
                    } else if (r5.ᛶᛴᛵᲁ >= i14) {
                        r5.ᛶᛴᛵᲁ = i14 - 1;
                        r5.ᲇᛸᛵᛶ(i10, i11);
                    } else {
                        r5.ᲇᛸᛵᛶ(i10, i11);
                    }
                }
                i = i12;
                i3 = i10;
                i2 = i13;
                i4 = i11;
            } else {
                i = i8;
                i2 = i9;
                i3 = 0;
                i4 = 0;
            }
            if (!r0.ᛵᲇᛴᲇ.isEmpty()) {
                r0.invalidate();
            }
            int[] iArr3 = r0.ᲈᛸᲇᛴ;
            iArr3[0] = 0;
            iArr3[1] = 0;
            r0.ᛸᛴᲈᛳ(i3, i4, i, i2, null, 1, iArr3);
            int i15 = i - iArr[0];
            int i16 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                r0.ᲈᛴᛱᲇ(i3, i4);
            }
            if (!r0.awakenScrollBars()) {
                r0.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i15 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i16 != 0));
            ᛸᛲᛷᲈ r6 = r0.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ;
            if ((r6 == null || !r6.ᛸᛲᛵᲁ) && z) {
                if (r0.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i15 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i15 > 0 ? currVelocity : 0;
                    }
                    if (i16 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i16 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        r0.ᲇᲈᛷᲈ();
                        if (r0.ᲁᛳᛵᲀ.isFinished()) {
                            r0.ᲁᛳᛵᲀ.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        r0.ᛳᲈᲁᛲ();
                        if (r0.ᛴᛸᲁᛷ.isFinished()) {
                            r0.ᛴᛸᲁᛷ.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        r0.ᛲᲀᛳᛶ();
                        if (r0.ᛶᛵ.isFinished()) {
                            r0.ᛶᛵ.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        r0.ᛶᛱᛳᛸ();
                        if (r0.ᛳᲁᲇ.isFinished()) {
                            r0.ᛳᲁᲇ.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        r0.postInvalidateOnAnimation();
                    }
                }
                ᲇᛱᲀᲇ r1 = r0.ᛳᛵᲀᛶ;
                int[] iArr4 = (int[]) r1.ᲈᛵᲇᛶ;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                r1.ᛸᛲᛵᲁ = 0;
            } else {
                ᲈᛵᲇᛶ();
                ᛴᛱᛱᛳ r3 = r0.ᛶᛵᛵᛷ;
                if (r3 != null) {
                    r3.ᛶᛴᛵᲁ(r0, i3, i4);
                }
            }
            if (Build.VERSION.SDK_INT >= 35) {
                ᛲᲀᛵ.ᛶᛴᛵᲁ(r0, Math.abs(overScroller.getCurrVelocity()));
            }
        }
        ᛸᛲᛷᲈ r2 = r0.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ;
        if (r2 != null && r2.ᛸᛲᛵᲁ) {
            r2.ᲇᛸᛵᛶ(0, 0);
        }
        this.ᲀᛵᛵᲁ = false;
        if (!this.ᛷᲈᛸᲀ) {
            r0.setScrollState(0);
            r0.ᛳᛶᲇᛵ(1);
        } else {
            r0.removeCallbacks(this);
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            r0.postOnAnimation(this);
        }
    }

    public final void ᛶᛴᛵᲁ(int i, int i2) {
        ᛶᲇᛸᛵ r1 = this.ᲁᲈᛳᛸ;
        r1.setScrollState(2);
        this.ᛲᛲᛸᲈ = 0;
        this.ᛴᛱᛲᛵ = 0;
        Interpolator interpolator = this.ᛸᛳᛱᛷ;
        ᛱᲁᛲᲇ r2 = ᛶᲇᛸᛵ.ᛵᛸᲈᲀ;
        if (interpolator != r2) {
            this.ᛸᛳᛱᛷ = r2;
            this.ᲁᲈᲁᛶ = new OverScroller(r1.getContext(), r2);
        }
        this.ᲁᲈᲁᛶ.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        ᲈᛵᲇᛶ();
    }

    public final void ᲇᛲᛲᛳ(int i, int i2, int i3, BaseInterpolator baseInterpolator) {
        int height;
        ᛶᲇᛸᛵ r1 = this.ᲁᲈᛳᛸ;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            if (iAbs > iAbs2) {
                height = r1.getWidth();
            } else {
                height = r1.getHeight();
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / height) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = ᛶᲇᛸᛵ.ᛵᛸᲈᲀ;
        }
        if (this.ᛸᛳᛱᛷ != interpolator) {
            this.ᛸᛳᛱᛷ = interpolator;
            this.ᲁᲈᲁᛶ = new OverScroller(r1.getContext(), interpolator);
        }
        this.ᛲᛲᛸᲈ = 0;
        this.ᛴᛱᛲᛵ = 0;
        r1.setScrollState(2);
        this.ᲁᲈᲁᛶ.startScroll(0, 0, i, i2, i4);
        ᲈᛵᲇᛶ();
    }

    public final void ᲈᛵᲇᛶ() {
        if (this.ᲀᛵᛵᲁ) {
            this.ᛷᲈᛸᲀ = true;
            return;
        }
        ᛶᲇᛸᛵ r0 = this.ᲁᲈᛳᛸ;
        r0.removeCallbacks(this);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        r0.postOnAnimation(this);
    }
}
