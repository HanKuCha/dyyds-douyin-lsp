package yyds;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᛶᛳ extends ᲇᲀᛱᲁ implements Runnable, ᛵᛴᛴᛷ, View.OnAttachStateChangeListener {
    public final ᛱᲀᲀᲈ ᛲᛴᲁᛷ;
    public final ᛱᛳᛵᛴ ᛶᛲᲁᲀ;
    public ᲀᲇᲈᲇ ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public final ᛸᛱᛴᛸ ᲁᛱᲇᛳ;
    public final ᛴᲀᛶᛷ ᲁᲈᛳᛸ;

    public ᛲᛳᛶᛳ() {
        super(1);
        ᛴᲀᛶᛷ r0 = new ᛴᲀᛶᛷ(9);
        ᛱᛷᛵ.ᛶᛴᛵᲁ.getClass();
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᲈᛵᲇᛶ, new ᲈᛲᲀᲈ("caption bar"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᲇᛲᛲᛳ, new ᲈᛲᲀᲈ("display cutout"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᛸᛲᛵᲁ, new ᲈᛲᲀᲈ("ime"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᲇᛸᛵᛶ, new ᲈᛲᲀᲈ("mandatory system gestures"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᛴᛱᛲᛵ, new ᲈᛲᲀᲈ("navigation bars"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᛲᛲᛸᲈ, new ᲈᛲᲀᲈ("status bars"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᲁᲈᲁᛶ, new ᲈᛲᲀᲈ("system gestures"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᛸᛳᛱᛷ, new ᲈᛲᲀᲈ("tappable element"));
        r0.ᲁᲈᛳᛸ(ᛱᛴᲇᛵ.ᲀᛵᛵᲁ, new ᲈᛲᲀᲈ("waterfall"));
        this.ᲁᲈᛳᛸ = r0;
        this.ᛶᛲᲁᲀ = new ᛱᛳᛵᛴ(0);
        this.ᲁᛱᲇᛳ = new ᛸᛱᛴᛸ(4);
        this.ᛲᛴᲁᛷ = new ᛱᲀᲀᲈ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(view, this);
        ᛸᛴᲀᲈ.ᲁᲈᛳᛸ(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.ᛸᛳᛱᛷ) {
            this.ᲀᛵᛵᲁ = 0;
            this.ᛸᛳᛱᛷ = false;
            ᲀᲇᲈᲇ r0 = this.ᛷᲈᛸᲀ;
            if (r0 != null) {
                ᲁᛱᲇᛳ(r0);
                this.ᛷᲈᛸᲀ = null;
            }
        }
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛲᛲᛸᲈ(ᛵᛵᛳᲁ r6) {
        boolean z = false;
        this.ᛸᛳᛱᛷ = false;
        int typeMask = ((WindowInsetsAnimation) r6.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getTypeMask();
        this.ᲀᛵᛵᲁ &= ~typeMask;
        this.ᛷᲈᛸᲀ = null;
        ᛱᛷᛵ r7 = (ᛱᛷᛵ) ᛳᛳᛱᲇ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(typeMask);
        if (r7 != null) {
            ᲈᛲᲀᲈ r8 = (ᲈᛲᲀᲈ) this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(r7);
            r8.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(0.0f);
            r8.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(1.0f);
            r8.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(0L);
            r8.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(0.0f);
            r8.ᲈᛵᲇᛶ.setValue(Boolean.FALSE);
            r8.ᲀᛵᛵᲁ = -1L;
            r8.ᛷᲈᛸᲀ = -1L;
            ᛱᛳᛵᛴ r5 = this.ᛶᛲᲁᲀ;
            r5.ᲁᲈᲁᛶ(r5.ᛲᛲᛸᲈ() + 1);
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                ᛷᛲᛱᲇ r9 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
                if (r9 != null && r9.ᲁᲈᲁᛶ()) {
                    z = true;
                }
            }
            if (z) {
                ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
            }
        }
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛸᛳᛱᛷ() {
        this.ᛸᛳᛱᛷ = true;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲀᲇᲈᲇ ᲀᛵᛵᲁ(ᲀᲇᲈᲇ r7, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ᛵᛵᛳᲁ r2 = (ᛵᛵᛳᲁ) list.get(i);
            ᛱᛷᛵ r3 = (ᛱᛷᛵ) ᛳᛳᛱᲇ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(((WindowInsetsAnimation) r2.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getTypeMask());
            if (r3 != null) {
                ᲈᛲᲀᲈ r4 = (ᲈᛲᲀᲈ) this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(r3);
                if (((Boolean) r4.ᲈᛵᲇᛶ.getValue()).booleanValue()) {
                    ᛸᛴᲀᲈ r5 = r2.ᛶᛴᛵᲁ;
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) r5.ᛲᛲᛸᲈ;
                    WindowInsetsAnimation windowInsetsAnimation2 = (WindowInsetsAnimation) r5.ᛲᛲᛸᲈ;
                    r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(windowInsetsAnimation.getInterpolatedFraction());
                    r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(windowInsetsAnimation2.getAlpha());
                    r4.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(windowInsetsAnimation2.getDurationMillis());
                }
            }
        }
        ᲁᛱᲇᛳ(r7);
        return r7;
    }

    public final void ᲁᛱᲇᛳ(ᲀᲇᲈᲇ r28) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        ᛱᛲᛱᲀ r2 = ᛳᛳᛱᲇ.ᛶᛴᛵᲁ;
        int[] iArr2 = r2.ᲈᛵᲇᛶ;
        Object[] objArr3 = r2.ᲇᛲᛲᛳ;
        long[] jArr2 = r2.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            ᛱᛷᛵ r9 = (ᛱᛷᛵ) objArr3[i6];
                            ᛱᛵᲁᲇ r10 = r28.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(i7);
                            long j3 = (((long) r10.ᛶᛴᛵᲁ) << 48) | (((long) r10.ᲈᛵᲇᛶ) << 32) | (((long) r10.ᲇᛲᛲᛳ) << 16) | ((long) r10.ᛸᛲᛵᲁ);
                            ᲈᛲᲀᲈ r11 = (ᲈᛲᲀᲈ) this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(r9);
                            if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j3, r11.ᲁᲈᲁᛶ)) {
                                r11.ᲁᲈᲁᛶ = j3;
                                z2 = true;
                                if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                ᛱᛵᲁᲇ r3 = r28.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) r3.ᛶᛴᛵᲁ) << 48) | (((long) r3.ᲈᛵᲇᛶ) << 32) | (((long) r3.ᲇᛲᛲᛳ) << 16) | ((long) r3.ᛸᛲᛵᲁ);
                                if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(r11.ᛸᛳᛱᛷ, j4)) {
                                    r11.ᛸᛳᛱᛷ = j4;
                                    z2 = true;
                                    if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            r11.ᛶᛴᛵᲁ.setValue(Boolean.valueOf(r28.ᛶᛴᛵᲁ.ᛵᛷᛶ(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        ᛵᲇᲀᲇ r1 = r28.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
        if (r1 == null) {
            j = 0;
        } else {
            ᛱᛵᲁᲇ r4 = ᛱᛵᲁᲇ.ᲈᛵᲇᛶ(r1.ᛶᛴᛵᲁ.getWaterfallInsets());
            j = (((long) r4.ᛶᛴᛵᲁ) << c3) | (((long) r4.ᲈᛵᲇᛶ) << c2) | (((long) r4.ᲇᛲᛲᛳ) << c) | ((long) r4.ᛸᛲᛵᲁ);
        }
        ᛴᲀᛶᛷ r5 = this.ᲁᲈᛳᛸ;
        ᛱᛷᛵ.ᛶᛴᛵᲁ.getClass();
        ᲈᛲᲀᲈ r6 = (ᲈᛲᲀᲈ) r5.ᛲᛲᛸᲈ(ᛱᛴᲇᛵ.ᲀᛵᛵᲁ);
        r6.ᛶᛴᛵᲁ.setValue(Boolean.valueOf(!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j, 0L)));
        if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(r6.ᲁᲈᲁᛶ, j)) {
            r6.ᲁᲈᲁᛶ = j;
            r6.ᛸᛳᛱᛷ = j;
            z2 = z;
            if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j, 0L)) {
                z3 = z2;
            }
        }
        if (r1 == null) {
            ᛸᛱᛴᛸ r7 = this.ᲁᛱᲇᛳ;
            if (r7.ᲈᛵᲇᛶ > 0) {
                r7.ᛸᛲᛵᲁ();
                this.ᛲᛴᲁᛷ.clear();
                z2 = z;
            }
        } else {
            List<Rect> boundingRects = r1.ᛶᛴᛵᲁ.getBoundingRects();
            int size = boundingRects.size();
            ᛸᛱᛴᛸ r8 = this.ᲁᛱᲇᛳ;
            if (size < r8.ᲈᛵᲇᛶ) {
                r8.ᲁᲈᛳᛸ(boundingRects.size(), this.ᲁᛱᲇᛳ.ᲈᛵᲇᛶ);
                this.ᛲᛴᲁᛷ.ᛸᛲᛵᲁ(boundingRects.size(), this.ᛲᛴᲁᛷ.size());
                z2 = z;
            } else {
                int size2 = boundingRects.size() - this.ᲁᛱᲇᛳ.ᲈᛵᲇᛶ;
                int i8 = 0;
                while (i8 < size2) {
                    ᛸᛱᛴᛸ r12 = this.ᲁᛱᲇᛳ;
                    r12.ᛶᛴᛵᲁ(ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(boundingRects.get(r12.ᲈᛵᲇᛶ)));
                    this.ᛲᛴᲁᛷ.add(new ᛶᛲᛷᛸ("display cutout rect " + this.ᲁᛱᲇᛳ.ᲈᛵᲇᛶ));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = boundingRects.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = boundingRects.get(i9);
                ᛶᛴᛶᛵ r13 = (ᛶᛴᛶᛵ) this.ᲁᛱᲇᛳ.ᛴᛱᛲᛵ(i9);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r13.getValue(), rect)) {
                    r13.setValue(rect);
                    z2 = z;
                }
            }
            if (!boundingRects.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ() != 0) && z2) {
            ᛱᛳᛵᛴ r0 = this.ᛶᛲᲁᲀ;
            r0.ᲁᲈᲁᛶ(r0.ᛲᛲᛸᲈ() + 1);
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                ᛷᛲᛱᲇ r14 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
                z4 = (r14 == null || r14.ᲁᲈᲁᛶ() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
            }
        }
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲁᛱᛸᛱ ᲁᲈᛳᛸ(ᛵᛵᛳᲁ r9, ᲁᛱᛸᛱ r10) {
        ᲀᲇᲈᲇ r0 = this.ᛷᲈᛸᲀ;
        boolean z = false;
        this.ᛸᛳᛱᛷ = false;
        this.ᛷᲈᛸᲀ = null;
        if (((WindowInsetsAnimation) r9.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getDurationMillis() > 0 && r0 != null) {
            int typeMask = ((WindowInsetsAnimation) r9.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getTypeMask();
            this.ᲀᛵᛵᲁ |= typeMask;
            ᛱᛷᛵ r3 = (ᛱᛷᛵ) ᛳᛳᛱᲇ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(typeMask);
            if (r3 != null) {
                ᲈᛲᲀᲈ r4 = (ᲈᛲᲀᲈ) this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(r3);
                ᛱᛵᲁᲇ r1 = r0.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(typeMask);
                long j = (((long) r1.ᛶᛴᛵᲁ) << 48) | (((long) r1.ᲈᛵᲇᛶ) << 32) | (((long) r1.ᲇᛲᛲᛳ) << 16) | ((long) r1.ᛸᛲᛵᲁ);
                long j2 = r4.ᲁᲈᲁᛶ;
                if (!ᛶᛱᛱᛸ.ᲀᛵᛵᲁ(j, j2)) {
                    r4.ᲀᛵᛵᲁ = j2;
                    r4.ᛷᲈᛸᲀ = j;
                    r4.ᲈᛵᲇᛶ.setValue(Boolean.TRUE);
                    ᛸᛴᲀᲈ r11 = r9.ᛶᛴᛵᲁ;
                    r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(((WindowInsetsAnimation) r11.ᛲᛲᛸᲈ).getInterpolatedFraction());
                    r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(((WindowInsetsAnimation) r11.ᛲᛲᛸᲈ).getAlpha());
                    r4.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(((WindowInsetsAnimation) r11.ᛲᛲᛸᲈ).getDurationMillis());
                    ᛱᛳᛵᛴ r8 = this.ᛶᛲᲁᲀ;
                    r8.ᲁᲈᲁᛶ(r8.ᛲᛲᛸᲈ() + 1);
                    synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                        ᛷᛲᛱᲇ r12 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
                        if (r12 != null && r12.ᲁᲈᲁᛶ()) {
                            z = true;
                        }
                    }
                    if (z) {
                        ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
                        return r10;
                    }
                }
            }
        }
        return r10;
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r4) {
        if (this.ᛸᛳᛱᛷ) {
            this.ᛷᲈᛸᲀ = r4;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return r4;
            }
        } else if (this.ᲀᛵᛵᲁ == 0) {
            ᲁᛱᲇᛳ(r4);
        }
        return r4;
    }
}
