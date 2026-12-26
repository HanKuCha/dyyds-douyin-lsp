package yyds;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛱᛴ extends ᛱᛶᛶᛳ {
    public float ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public Rect ᛲᲀᛳᛶ;
    public float ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public ArrayList ᛵᲇᛴᲇ;
    public GestureDetector ᛶᛱᛳᛸ;
    public final ᲇᲀᛱᲁ ᛶᛲᲁᲀ;
    public float ᛷᲈᛸᲀ;
    public float ᛸᛲᛵᲁ;
    public float ᛸᛳᛱᛷ;
    public ᛶᲇᛸᛵ ᛸᛳᛶᲁ;
    public ArrayList ᛸᛴᲈᛳ;
    public float ᲀᛵᛵᲁ;
    public long ᲁᛵᛵᛶ;
    public float ᲁᲈᲁᛶ;
    public float ᲇᛸᛵᛶ;
    public ᛷᛵᛳᲈ ᲇᲈᛷᲈ;
    public VelocityTracker ᲈᛶᛱᛳ;
    public final ArrayList ᛶᛴᛵᲁ = new ArrayList();
    public final float[] ᲈᛵᲇᛶ = new float[2];
    public ᛳᛵᲁᲈ ᲇᛲᛲᛳ = null;
    public int ᲁᲈᛳᛸ = -1;
    public byte ᲁᛱᲇᛳ = 0;
    public final ArrayList ᲇᲈᛱᛵ = new ArrayList();
    public final ᛵᲁᲈᲁ ᲁᛵᲀᛵ = new ᛵᲁᲈᲁ(this, 11);
    public View ᲈᛴᛱᲇ = null;
    public final ᲀᲈᛳᛲ ᛳᲈᲁᛲ = new ᲀᲈᛳᛲ(this);

    public ᲇᛷᛱᛴ(ᲇᲀᛱᲁ r4) {
        this.ᛶᛲᲁᲀ = r4;
    }

    public static boolean ᲁᛱᲇᛳ(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    public final void ᛲᛲᛸᲈ(ᛶᲇᛸᛵ r8) {
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛶᲁ;
        if (r0 == r8) {
            return;
        }
        ᲀᲈᛳᛲ r1 = this.ᛳᲈᲁᛲ;
        if (r0 != null) {
            r0.ᛸᛲᛱᲀ(this);
            ᛶᲇᛸᛵ r2 = this.ᛸᛳᛶᲁ;
            r2.ᛸᛴᲈᛳ.remove(r1);
            if (r2.ᲈᛴᛱᲇ == r1) {
                r2.ᲈᛴᛱᲇ = null;
            }
            ArrayList arrayList = this.ᛸᛳᛶᲁ.ᛵᛸᛵᛴ;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.ᲇᲈᛱᛵ;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                ᛲᲀᛶᲇ r4 = (ᛲᲀᛶᲇ) arrayList2.get(0);
                r4.ᛲᛲᛸᲈ.cancel();
                this.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(this.ᛸᛳᛶᲁ, r4.ᲇᛸᛵᛶ);
            }
            arrayList2.clear();
            this.ᲈᛴᛱᲇ = null;
            VelocityTracker velocityTracker = this.ᲈᛶᛱᛳ;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.ᲈᛶᛱᛳ = null;
            }
            ᛷᛵᛳᲈ r3 = this.ᲇᲈᛷᲈ;
            if (r3 != null) {
                r3.ᛶᛴᛵᲁ = false;
                this.ᲇᲈᛷᲈ = null;
            }
            if (this.ᛶᛱᛳᛸ != null) {
                this.ᛶᛱᛳᛸ = null;
            }
        }
        this.ᛸᛳᛶᲁ = r8;
        Resources resources = r8.getResources();
        this.ᛴᛱᛲᛵ = resources.getDimension(1711734944);
        this.ᛲᛲᛸᲈ = resources.getDimension(1711734943);
        this.ᛵᛷᛶ = ViewConfiguration.get(this.ᛸᛳᛶᲁ.getContext()).getScaledTouchSlop();
        this.ᛸᛳᛶᲁ.ᲁᲈᲁᛶ(this);
        this.ᛸᛳᛶᲁ.ᛸᛴᲈᛳ.add(r1);
        ᛶᲇᛸᛵ r9 = this.ᛸᛳᛶᲁ;
        ArrayList arrayList3 = r9.ᛵᛸᛵᛴ;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            r9.ᛵᛸᛵᛴ = arrayList3;
        }
        arrayList3.add(this);
        this.ᲇᲈᛷᲈ = new ᛷᛵᛳᲈ(this);
        this.ᛶᛱᛳᛸ = new GestureDetector(this.ᛸᛳᛶᲁ.getContext(), this.ᲇᲈᛷᲈ);
    }

    public final void ᛲᛴᲁᛷ(ᛳᛵᲁᲈ r22) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        if (this.ᛸᛳᛶᲁ.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.ᲁᛱᲇᛳ == 2) {
            int i = (int) (this.ᲀᛵᛵᲁ + this.ᲁᲈᲁᛶ);
            int i2 = (int) (this.ᛷᲈᛸᲀ + this.ᛸᛳᛱᛷ);
            View view = r22.ᛶᛴᛵᲁ;
            if (Math.abs(i2 - view.getTop()) >= view.getHeight() * 0.5f || Math.abs(i - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList = this.ᛵᲇᛴᲇ;
                if (arrayList == null) {
                    this.ᛵᲇᛴᲇ = new ArrayList();
                    this.ᛸᛴᲈᛳ = new ArrayList();
                } else {
                    arrayList.clear();
                    this.ᛸᛴᲈᛳ.clear();
                }
                int iRound = Math.round(this.ᲀᛵᛵᲁ + this.ᲁᲈᲁᛶ);
                int iRound2 = Math.round(this.ᛷᲈᛸᲀ + this.ᛸᛳᛱᛷ);
                int width = view.getWidth() + iRound;
                int height = view.getHeight() + iRound2;
                int i3 = (iRound + width) / 2;
                int i4 = (iRound2 + height) / 2;
                ᛵᛷᲇᛶ layoutManager = this.ᛸᛳᛶᲁ.getLayoutManager();
                int i5 = layoutManager.ᛸᛴᲈᛳ();
                int i6 = 0;
                while (i6 < i5) {
                    char c2 = c;
                    View view2 = layoutManager.ᛵᲇᛴᲇ(i6);
                    if (view2 != view && view2.getBottom() >= iRound2 && view2.getTop() <= height && view2.getRight() >= iRound && view2.getLeft() <= width) {
                        ᛳᛵᲁᲈ r14 = this.ᛸᛳᛶᲁ.ᛵᛱᛲᛴ(view2);
                        int iAbs5 = Math.abs(i3 - ((view2.getRight() + view2.getLeft()) / 2));
                        int iAbs6 = Math.abs(i4 - ((view2.getBottom() + view2.getTop()) / 2));
                        int i7 = (iAbs6 * iAbs6) + (iAbs5 * iAbs5);
                        int size = this.ᛵᲇᛴᲇ.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < size) {
                            int i10 = size;
                            if (i7 <= ((Integer) this.ᛸᛴᲈᛳ.get(i8)).intValue()) {
                                break;
                            }
                            i9++;
                            i8++;
                            size = i10;
                        }
                        this.ᛵᲇᛴᲇ.add(i9, r14);
                        this.ᛸᛴᲈᛳ.add(i9, Integer.valueOf(i7));
                    }
                    i6++;
                    c = c2;
                    i = i;
                    i2 = i2;
                    iRound = iRound;
                }
                int i11 = i;
                int i12 = i2;
                ArrayList arrayList2 = this.ᛵᲇᛴᲇ;
                if (arrayList2.size() != 0) {
                    int width2 = view.getWidth() + i11;
                    int height2 = view.getHeight() + i12;
                    int left2 = i11 - view.getLeft();
                    int top2 = i12 - view.getTop();
                    int size2 = arrayList2.size();
                    ᛳᛵᲁᲈ r10 = null;
                    int i13 = -1;
                    for (int i14 = 0; i14 < size2; i14++) {
                        ᛳᛵᲁᲈ r12 = (ᛳᛵᲁᲈ) arrayList2.get(i14);
                        if (left2 > 0 && (right = r12.ᛶᛴᛵᲁ.getRight() - width2) < 0 && r12.ᛶᛴᛵᲁ.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i13) {
                            i13 = iAbs4;
                            r10 = r12;
                        }
                        if (left2 < 0 && (left = r12.ᛶᛴᛵᲁ.getLeft() - i11) > 0 && r12.ᛶᛴᛵᲁ.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i13) {
                            i13 = iAbs3;
                            r10 = r12;
                        }
                        if (top2 < 0 && (top = r12.ᛶᛴᛵᲁ.getTop() - i12) > 0 && r12.ᛶᛴᛵᲁ.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i13) {
                            i13 = iAbs2;
                            r10 = r12;
                        }
                        if (top2 > 0 && (bottom = r12.ᛶᛴᛵᲁ.getBottom() - height2) < 0 && r12.ᛶᛴᛵᲁ.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i13) {
                            i13 = iAbs;
                            r10 = r12;
                        }
                    }
                    if (r10 == null) {
                        this.ᛵᲇᛴᲇ.clear();
                        this.ᛸᛴᲈᛳ.clear();
                        return;
                    }
                    View view3 = r10.ᛶᛴᛵᲁ;
                    int i15 = r10.ᲈᛵᲇᛶ();
                    r22.ᲈᛵᲇᛶ();
                    if (this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ(this.ᛸᛳᛶᲁ, r22, r10)) {
                        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛶᲁ;
                        ᛵᛷᲇᛶ layoutManager2 = r0.getLayoutManager();
                        if (!(layoutManager2 instanceof LinearLayoutManager)) {
                            if (layoutManager2.ᛸᛲᛵᲁ()) {
                                if (ᛵᛷᲇᛶ.ᛳᲈᲁᛲ(view3) <= r0.getPaddingLeft()) {
                                    r0.ᛶᛵᛵᛷ(i15);
                                }
                                if (ᛵᛷᲇᛶ.ᲁᛵᛵᛶ(view3) >= r0.getWidth() - r0.getPaddingRight()) {
                                    r0.ᛶᛵᛵᛷ(i15);
                                }
                            }
                            if (layoutManager2.ᲇᛸᛵᛶ()) {
                                if (ᛵᛷᲇᛶ.ᲇᲀᛴᛸ(view3) <= r0.getPaddingTop()) {
                                    r0.ᛶᛵᛵᛷ(i15);
                                }
                                if (ᛵᛷᲇᛶ.ᲇᲈᛷᲈ(view3) >= r0.getHeight() - r0.getPaddingBottom()) {
                                    r0.ᛶᛵᛵᛷ(i15);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                        linearLayoutManager.ᲇᛲᛲᛳ("Cannot drop a view during a scroll or layout calculation");
                        linearLayoutManager.ᛶᛴᛵᛷ();
                        linearLayoutManager.ᛶᲈᛴ();
                        int i16 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
                        int i17 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view3);
                        byte b = i16 < i17 ? (byte) 1 : (byte) -1;
                        boolean z = linearLayoutManager.ᛵᲇᛴᲇ;
                        ᛵᛴᛸᛴ r7 = linearLayoutManager.ᛸᛳᛶᲁ;
                        if (z) {
                            if (b == 1) {
                                linearLayoutManager.ᲁᲀᲈᛳ(i17, r7.ᛸᛳᛱᛷ() - (linearLayoutManager.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view) + linearLayoutManager.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view3)));
                                return;
                            } else {
                                linearLayoutManager.ᲁᲀᲈᛳ(i17, r7.ᛸᛳᛱᛷ() - linearLayoutManager.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view3));
                                return;
                            }
                        }
                        if (b == -1) {
                            linearLayoutManager.ᲁᲀᲈᛳ(i17, r7.ᛲᛲᛸᲈ(view3));
                        } else {
                            linearLayoutManager.ᲁᲀᲈᛳ(i17, r7.ᛸᛲᛵᲁ(view3) - linearLayoutManager.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view));
                        }
                    }
                }
            }
        }
    }

    @Override // yyds.ᛱᛶᛶᛳ
    public final void ᛴᛱᛲᛵ(Canvas canvas, ᛶᲇᛸᛵ r9) {
        boolean z = false;
        if (this.ᲇᛲᛲᛳ != null) {
            float[] fArr = this.ᲈᛵᲇᛶ;
            ᛶᛲᲁᲀ(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        ᛳᛵᲁᲈ r0 = this.ᲇᛲᛲᛳ;
        ArrayList arrayList = this.ᲇᲈᛱᛵ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᛲᲀᛶᲇ r5 = (ᛲᲀᛶᲇ) arrayList.get(i);
            int iSave = canvas.save();
            View view = r5.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ;
            canvas.restoreToCount(iSave);
        }
        if (r0 != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            ᛲᲀᛶᲇ r8 = (ᛲᲀᛶᲇ) arrayList.get(i2);
            if (!r8.ᲁᲈᛳᛸ) {
                z = true;
            } else if (!r8.ᲁᲈᲁᛶ) {
                arrayList.remove(i2);
            }
        }
        if (z) {
            r9.invalidate();
        }
    }

    public final void ᛵᛷᛶ(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float fMax = x - this.ᛸᛲᛵᲁ;
        this.ᲁᲈᲁᛶ = fMax;
        this.ᛸᛳᛱᛷ = y - this.ᲇᛸᛵᛶ;
        if ((i & 4) == 0) {
            fMax = Math.max(0.0f, fMax);
            this.ᲁᲈᲁᛶ = fMax;
        }
        if ((i & 8) == 0) {
            this.ᲁᲈᲁᛶ = Math.min(0.0f, fMax);
        }
        if ((i & 1) == 0) {
            this.ᛸᛳᛱᛷ = Math.max(0.0f, this.ᛸᛳᛱᛷ);
        }
        if ((i & 2) == 0) {
            this.ᛸᛳᛱᛷ = Math.min(0.0f, this.ᛸᛳᛱᛷ);
        }
    }

    public final void ᛶᛲᲁᲀ(float[] fArr) {
        if ((this.ᛲᛴᲁᛷ & 12) != 0) {
            fArr[0] = (this.ᲀᛵᛵᲁ + this.ᲁᲈᲁᛶ) - this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getLeft();
        } else {
            fArr[0] = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getTranslationX();
        }
        if ((this.ᛲᛴᲁᛷ & 3) != 0) {
            fArr[1] = (this.ᛷᲈᛸᲀ + this.ᛸᛳᛱᛷ) - this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getTop();
        } else {
            fArr[1] = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getTranslationY();
        }
    }

    public final void ᛷᲈᛸᲀ(ᛳᛵᲁᲈ r4, boolean z) {
        ArrayList arrayList = this.ᲇᲈᛱᛵ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᛲᲀᛶᲇ r1 = (ᛲᲀᛶᲇ) arrayList.get(size);
            if (r1.ᲇᛸᛵᛶ == r4) {
                r1.ᛷᲈᛸᲀ |= z;
                if (!r1.ᲁᲈᛳᛸ) {
                    r1.ᛲᛲᛸᲈ.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    @Override // yyds.ᛱᛶᛶᛳ
    public final void ᛸᛲᛵᲁ(Rect rect, View view) {
        rect.setEmpty();
    }

    public final void ᛸᛳᛱᛷ(int i, int i2, MotionEvent motionEvent) {
        int i3;
        View view;
        if (this.ᲇᛲᛲᛳ != null || i != 2 || this.ᲁᛱᲇᛳ == 2 || this.ᛸᛳᛶᲁ.getScrollState() == 1) {
            return;
        }
        ᛵᛷᲇᛶ layoutManager = this.ᛸᛳᛶᲁ.getLayoutManager();
        int i4 = this.ᲁᲈᛳᛸ;
        ᛳᛵᲁᲈ r4 = null;
        if (i4 != -1) {
            int iFindPointerIndex = motionEvent.findPointerIndex(i4);
            float x = motionEvent.getX(iFindPointerIndex) - this.ᛸᛲᛵᲁ;
            float y = motionEvent.getY(iFindPointerIndex) - this.ᲇᛸᛵᛶ;
            float fAbs = Math.abs(x);
            float fAbs2 = Math.abs(y);
            float f = this.ᛵᛷᛶ;
            if ((fAbs >= f || fAbs2 >= f) && ((fAbs <= fAbs2 || !layoutManager.ᛸᛲᛵᲁ()) && ((fAbs2 <= fAbs || !layoutManager.ᲇᛸᛵᛶ()) && (view = ᲁᲈᛳᛸ(motionEvent)) != null))) {
                r4 = this.ᛸᛳᛶᲁ.ᛵᛱᛲᛴ(view);
            }
        }
        if (r4 == null || (i3 = (ᲇᲀᛱᲁ.ᲈᛵᲇᛶ(196611, this.ᛸᛳᛶᲁ.getLayoutDirection()) & 65280) >> 8) == 0) {
            return;
        }
        float x2 = motionEvent.getX(i2);
        float y2 = motionEvent.getY(i2);
        float f2 = x2 - this.ᛸᛲᛵᲁ;
        float f3 = y2 - this.ᲇᛸᛵᛶ;
        float fAbs3 = Math.abs(f2);
        float fAbs4 = Math.abs(f3);
        float f4 = this.ᛵᛷᛶ;
        if (fAbs3 >= f4 || fAbs4 >= f4) {
            if (fAbs3 > fAbs4) {
                if (f2 < 0.0f && (i3 & 4) == 0) {
                    return;
                }
                if (f2 > 0.0f && (i3 & 8) == 0) {
                    return;
                }
            } else {
                if (f3 < 0.0f && (i3 & 1) == 0) {
                    return;
                }
                if (f3 > 0.0f && (i3 & 2) == 0) {
                    return;
                }
            }
            this.ᛸᛳᛱᛷ = 0.0f;
            this.ᲁᲈᲁᛶ = 0.0f;
            this.ᲁᲈᛳᛸ = motionEvent.getPointerId(0);
            ᲇᲈᛱᛵ(r4, 1);
        }
    }

    public final int ᲀᛵᛵᲁ(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.ᛸᛳᛱᛷ > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.ᲈᛶᛱᛳ;
        if (velocityTracker != null && this.ᲁᲈᛳᛸ > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.ᛲᛲᛸᲈ);
            float xVelocity = this.ᲈᛶᛱᛳ.getXVelocity(this.ᲁᲈᛳᛸ);
            float yVelocity = this.ᲈᛶᛱᛳ.getYVelocity(this.ᲁᲈᛳᛸ);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.ᛴᛱᛲᛵ && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.ᛸᛳᛶᲁ.getHeight() * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.ᛸᛳᛱᛷ) <= height) {
            return 0;
        }
        return i2;
    }

    public final View ᲁᲈᛳᛸ(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ᛳᛵᲁᲈ r1 = this.ᲇᛲᛲᛳ;
        if (r1 != null) {
            View view = r1.ᛶᛴᛵᲁ;
            if (ᲁᛱᲇᛳ(view, x, y, this.ᲀᛵᛵᲁ + this.ᲁᲈᲁᛶ, this.ᛷᲈᛸᲀ + this.ᛸᛳᛱᛷ)) {
                return view;
            }
        }
        ArrayList arrayList = this.ᲇᲈᛱᛵ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᛲᲀᛶᲇ r3 = (ᛲᲀᛶᲇ) arrayList.get(size);
            View view2 = r3.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ;
            if (ᲁᛱᲇᛳ(view2, x, y, r3.ᛸᛳᛱᛷ, r3.ᲀᛵᛵᲁ)) {
                return view2;
            }
        }
        ᛶᲇᛸᛵ r6 = this.ᛸᛳᛶᲁ;
        for (int i = r6.ᛷᲈᛸᲀ.ᲇᛸᛵᛶ() - 1; i >= 0; i--) {
            View view3 = r6.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(i);
            float translationX = view3.getTranslationX();
            float translationY = view3.getTranslationY();
            if (x >= view3.getLeft() + translationX && x <= view3.getRight() + translationX && y >= view3.getTop() + translationY && y <= view3.getBottom() + translationY) {
                return view3;
            }
        }
        return null;
    }

    public final int ᲁᲈᲁᛶ(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.ᲁᲈᲁᛶ > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.ᲈᛶᛱᛳ;
        if (velocityTracker != null && this.ᲁᲈᛳᛸ > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.ᛲᛲᛸᲈ);
            float xVelocity = this.ᲈᛶᛱᛳ.getXVelocity(this.ᲁᲈᛳᛸ);
            float yVelocity = this.ᲈᛶᛱᛳ.getYVelocity(this.ᲁᲈᛳᛸ);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.ᛴᛱᛲᛵ && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.ᛸᛳᛶᲁ.getWidth() * 0.5f;
        if ((i & i2) == 0 || Math.abs(this.ᲁᲈᲁᛶ) <= width) {
            return 0;
        }
        return i2;
    }

    @Override // yyds.ᛱᛶᛶᛳ
    public final void ᲇᛸᛵᛶ(Canvas canvas, ᛶᲇᛸᛵ r14) {
        float f;
        float f2;
        if (this.ᲇᛲᛲᛳ != null) {
            float[] fArr = this.ᲈᛵᲇᛶ;
            ᛶᛲᲁᲀ(fArr);
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        ᛳᛵᲁᲈ r4 = this.ᲇᛲᛲᛳ;
        ArrayList arrayList = this.ᲇᲈᛱᛵ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᛲᲀᛶᲇ r7 = (ᛲᲀᛶᲇ) arrayList.get(i);
            ᛳᛵᲁᲈ r8 = r7.ᲇᛸᛵᛶ;
            float f3 = r7.ᛶᛴᛵᲁ;
            float f4 = r7.ᲇᛲᛲᛳ;
            if (f3 == f4) {
                r7.ᛸᛳᛱᛷ = r8.ᛶᛴᛵᲁ.getTranslationX();
            } else {
                r7.ᛸᛳᛱᛷ = ((f4 - f3) * r7.ᛶᛲᲁᲀ) + f3;
            }
            float f5 = r7.ᲈᛵᲇᛶ;
            float f6 = r7.ᛸᛲᛵᲁ;
            if (f5 == f6) {
                r7.ᲀᛵᛵᲁ = r8.ᛶᛴᛵᲁ.getTranslationY();
            } else {
                r7.ᲀᛵᛵᲁ = ((f6 - f5) * r7.ᛶᛲᲁᲀ) + f5;
            }
            int iSave = canvas.save();
            ᲇᲀᛱᲁ.ᛴᛱᛲᛵ(r14, r7.ᲇᛸᛵᛶ, r7.ᛸᛳᛱᛷ, r7.ᲀᛵᛵᲁ, false);
            canvas.restoreToCount(iSave);
        }
        if (r4 != null) {
            int iSave2 = canvas.save();
            ᲇᲀᛱᲁ.ᛴᛱᛲᛵ(r14, r4, f, f2, true);
            canvas.restoreToCount(iSave2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r24v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [yyds.ᛳᛵᲁᲈ] */
    /* JADX WARN: Type inference failed for: r4v1, types: [yyds.ᲇᲀᛱᲁ] */
    /* JADX WARN: Type inference failed for: r4v2, types: [yyds.ᲇᲀᛱᲁ] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᲇᲈᛱᛵ(ᛳᛵᲁᲈ r23, int i) {
        ?? r12;
        boolean z;
        ?? r4;
        ?? r13;
        ᛳᛵᲁᲈ r0;
        ?? r5;
        int i2;
        char c;
        float fSignum;
        char c2;
        long j;
        int i3;
        if (r23 == this.ᲇᛲᛲᛳ && i == this.ᲁᛱᲇᛳ) {
            return;
        }
        this.ᲁᛵᛵᛶ = Long.MIN_VALUE;
        byte b = this.ᲁᛱᲇᛳ;
        ᛷᲈᛸᲀ(r23, true);
        this.ᲁᛱᲇᛳ = i;
        if (i == 2) {
            if (r23 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must pass a ViewHolder when dragging");
                return;
            }
            this.ᲈᛴᛱᲇ = r23.ᛶᛴᛵᲁ;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        ?? r2 = this.ᲇᛲᛲᛳ;
        ᲇᲀᛱᲁ r6 = this.ᛶᛲᲁᲀ;
        if (r2 != 0) {
            View view = r2.ᛶᛴᛵᲁ;
            if (view.getParent() != null) {
                if (b == 2 || this.ᲁᛱᲇᛳ == 2 || (i3 = (ᲇᲀᛱᲁ.ᲈᛵᲇᛶ(196611, this.ᛸᛳᛶᲁ.getLayoutDirection()) & 65280) >> 8) == 0) {
                    i2 = 0;
                } else if (Math.abs(this.ᲁᲈᲁᛶ) > Math.abs(this.ᛸᛳᛱᛷ)) {
                    int i5 = ᲁᲈᲁᛶ(i3);
                    if (i5 > 0) {
                        i2 = ᲇᲀᛱᲁ.ᛸᛲᛵᲁ(i5, this.ᛸᛳᛶᲁ.getLayoutDirection());
                    } else {
                        i2 = ᲀᛵᛵᲁ(i3);
                        if (i2 <= 0) {
                            i2 = 0;
                        }
                    }
                } else {
                    int i6 = ᲀᛵᛵᲁ(i3);
                    if (i6 > 0) {
                        i2 = i6;
                    } else {
                        int i7 = ᲁᲈᲁᛶ(i3);
                        if (i7 > 0) {
                            i2 = ᲇᲀᛱᲁ.ᛸᛲᛵᲁ(i7, this.ᛸᛳᛶᲁ.getLayoutDirection());
                        } else {
                            i2 = 0;
                        }
                    }
                }
                VelocityTracker velocityTracker = this.ᲈᛶᛱᛳ;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.ᲈᛶᛱᛳ = null;
                }
                float fSignum2 = 0.0f;
                if (i2 == 1 || i2 == 2) {
                    c = 0;
                    fSignum = Math.signum(this.ᛸᛳᛱᛷ) * this.ᛸᛳᛶᲁ.getHeight();
                    c2 = 4;
                } else if (i2 == 4 || i2 == 8 || i2 == 16 || i2 == 32) {
                    c = 0;
                    fSignum2 = Math.signum(this.ᲁᲈᲁᛶ) * this.ᛸᛳᛶᲁ.getWidth();
                    c2 = 4;
                    fSignum = 0.0f;
                } else {
                    c2 = 4;
                    fSignum = 0.0f;
                    c = 0;
                }
                if (b == 2) {
                    c2 = '\b';
                } else if (i2 > 0) {
                    c2 = 2;
                }
                float[] fArr = this.ᲈᛵᲇᛶ;
                ᛶᛲᲁᲀ(fArr);
                char c3 = c2;
                ?? r14 = c;
                ᛲᲀᛶᲇ r1 = new ᛲᲀᛶᲇ(this, r2, b, fArr[c], fArr[1], fSignum2, fSignum, i2, r2);
                ᛸᛲᛸᲈ itemAnimator = this.ᛸᛳᛶᲁ.getItemAnimator();
                if (itemAnimator == null) {
                    j = c3 == '\b' ? 200L : 250L;
                } else {
                    j = c3 == '\b' ? itemAnimator.ᲇᛸᛵᛶ : itemAnimator.ᛸᛲᛵᲁ;
                }
                ValueAnimator valueAnimator = r1.ᛲᛲᛸᲈ;
                valueAnimator.setDuration(j);
                this.ᲇᲈᛱᛵ.add(r1);
                r2.ᛲᛴᲁᛷ(r14);
                valueAnimator.start();
                r5 = r6;
                r0 = null;
                z = true;
                r13 = r14;
            } else {
                r13 = 0;
                if (view == this.ᲈᛴᛱᲇ) {
                    r0 = null;
                    this.ᲈᛴᛱᲇ = null;
                } else {
                    r0 = null;
                }
                ?? r7 = r6;
                r7.ᛶᛴᛵᲁ(this.ᛸᛳᛶᲁ, r2);
                z = false;
                r5 = r7;
            }
            this.ᲇᛲᛲᛳ = r0;
            r4 = r5;
            r12 = r13;
        } else {
            r12 = 0;
            z = false;
            r4 = r6;
        }
        if (r23 != null) {
            View view2 = r23.ᛶᛴᛵᲁ;
            this.ᛲᛴᲁᛷ = (ᲇᲀᛱᲁ.ᲈᛵᲇᛶ(196611, this.ᛸᛳᛶᲁ.getLayoutDirection()) & i4) >> (this.ᲁᛱᲇᛳ << 3);
            this.ᲀᛵᛵᲁ = view2.getLeft();
            this.ᛷᲈᛸᲀ = view2.getTop();
            this.ᲇᛲᛲᛳ = r23;
            if (i == 2) {
                view2.performHapticFeedback(r12 == true ? 1 : 0);
            }
        }
        ?? parent = this.ᛸᛳᛶᲁ.getParent();
        if (parent != 0) {
            ?? r15 = r12;
            if (this.ᲇᛲᛲᛳ != null) {
                r15 = 1;
            }
            parent.requestDisallowInterceptTouchEvent(r15);
        }
        if (!z) {
            this.ᛸᛳᛶᲁ.getLayoutManager().ᛴᛱᛲᛵ = true;
        }
        r4.ᛷᲈᛸᲀ(this.ᲇᛲᛲᛳ, this.ᲁᛱᲇᛳ);
        this.ᛸᛳᛶᲁ.invalidate();
    }
}
