package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import yyds.ᛱᛴᲇᛷ;
import yyds.ᛱᛵᛷᲁ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᲁᲁ;
import yyds.ᛲᛸᛸᛲ;
import yyds.ᛴᛲᲈᲇ;
import yyds.ᛴᲁᛲᛱ;
import yyds.ᛵᛴᛸᛴ;
import yyds.ᛵᛷᲇᛶ;
import yyds.ᛵᲁᛶᲈ;
import yyds.ᛵᲁᲈᲁ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᲀᛸᛱ;
import yyds.ᛶᲇᛸᛵ;
import yyds.ᛷᛱᛴᛲ;
import yyds.ᛸᛲᛷᲈ;
import yyds.ᛸᛳᲈᛶ;
import yyds.ᛸᛶᛲᛱ;
import yyds.ᲇᛱᛳᛶ;
import yyds.ᲇᛱᲀᲇ;
import yyds.ᲇᛳᲀ;
import yyds.ᲈᛱᲁᛵ;
import yyds.ᲈᲁᲀᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class StaggeredGridLayoutManager extends ᛵᛷᲇᛶ implements ᛷᛱᛴᛲ {
    public boolean ᛱᛸᛷᛸ;
    public final ᛵᲁᲈᲁ ᛵᛱᛲᛴ;
    public final ᛵᲁᛶᲈ[] ᛵᛷᛶ;
    public final ᛸᛶᛲᛱ ᛵᛸᛵᛴ;
    public int ᛵᲇᛴᲇ;
    public final Rect ᛶᲈᛸ;
    public int[] ᛷᲀᛴᛱ;
    public final ᛵᛴᛸᛴ ᛸᛳᛶᲁ;
    public final ᛱᛵᛷᲁ ᛸᛴᲈᛳ;
    public ᛸᛳᲈᛶ ᲀᲈᛳᲁ;
    public final boolean ᲁᛱᲀᲈ;
    public final ᲇᛱᛳᛶ ᲁᛵᛵᛶ;
    public final ᛵᛴᛸᛴ ᲁᛵᲀᛵ;
    public boolean ᲇᛵᲀᛷ;
    public final byte ᲇᲀᛴᛸ;
    public final int ᲇᲈᛱᛵ;
    public final BitSet ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public final int ᲈᛶᛱᛳ;
    public boolean ᛶᛱᛳᛸ = false;
    public int ᛳᲈᲁᛲ = -1;
    public int ᛲᲀᛳᛶ = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.ᲇᲈᛱᛵ = -1;
        this.ᲈᛴᛱᲇ = false;
        ᲇᛱᛳᛶ r0 = new ᲇᛱᛳᛶ((byte) 22);
        this.ᲁᛵᛵᛶ = r0;
        this.ᲇᲀᛴᛸ = (byte) 2;
        this.ᛶᲈᛸ = new Rect();
        this.ᛵᛸᛵᛴ = new ᛸᛶᛲᛱ(this);
        this.ᲁᛱᲀᲈ = true;
        this.ᛵᛱᛲᛴ = new ᛵᲁᲈᲁ(this, (byte) 17);
        ᛱᛴᲇᛷ r6 = ᛵᛷᲇᛶ.ᛷᲀᛴᛱ(context, attributeSet, i, i2);
        int i3 = r6.ᛶᛴᛵᲁ;
        if (i3 != 0 && i3 != 1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid orientation.");
            throw null;
        }
        ᲇᛲᛲᛳ(null);
        if (i3 != this.ᲈᛶᛱᛳ) {
            this.ᲈᛶᛱᛳ = i3;
            ᛵᛴᛸᛴ r7 = this.ᛸᛳᛶᲁ;
            this.ᛸᛳᛶᲁ = this.ᲁᛵᲀᛵ;
            this.ᲁᛵᲀᛵ = r7;
            ᛸᛸᛶᲈ();
        }
        int i4 = r6.ᲈᛵᲇᛶ;
        ᲇᛲᛲᛳ(null);
        if (i4 != this.ᲇᲈᛱᛵ) {
            r0.ᛸᛲᛵᲁ();
            ᛸᛸᛶᲈ();
            this.ᲇᲈᛱᛵ = i4;
            this.ᲇᲈᛷᲈ = new BitSet(this.ᲇᲈᛱᛵ);
            this.ᛵᛷᛶ = new ᛵᲁᛶᲈ[this.ᲇᲈᛱᛵ];
            for (int i5 = 0; i5 < this.ᲇᲈᛱᛵ; i5++) {
                this.ᛵᛷᛶ[i5] = new ᛵᲁᛶᲈ(this, i5);
            }
            ᛸᛸᛶᲈ();
        }
        boolean z = r6.ᲇᛲᛲᛳ;
        ᲇᛲᛲᛳ(null);
        ᛸᛳᲈᛶ r8 = this.ᲀᲈᛳᲁ;
        if (r8 != null && r8.ᛶᛲᲁᲀ != z) {
            r8.ᛶᛲᲁᲀ = z;
        }
        this.ᲈᛴᛱᲇ = z;
        ᛸᛸᛶᲈ();
        ᛱᛵᛷᲁ r9 = new ᛱᛵᛷᲁ();
        r9.ᛶᛴᛵᲁ = true;
        r9.ᛴᛱᛲᛵ = 0;
        r9.ᛲᛲᛸᲈ = 0;
        this.ᛸᛴᲈᛳ = r9;
        this.ᛸᛳᛶᲁ = ᛵᛴᛸᛴ.ᲈᛵᲇᛶ(this, this.ᲈᛶᛱᛳ);
        this.ᲁᛵᲀᛵ = ᛵᛴᛸᛴ.ᲈᛵᲇᛶ(this, 1 - this.ᲈᛶᛱᛳ);
    }

    public static int ᛸᛳᛶ(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final int ᛱᛴᛸ(int i) {
        int i2 = this.ᛵᛷᛶ[0].ᛴᛱᛲᛵ(i);
        for (int i3 = 1; i3 < this.ᲇᲈᛱᛵ; i3++) {
            int i4 = this.ᛵᛷᛶ[i3].ᛴᛱᛲᛵ(i);
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛱᛸᛷᲁ(ᛶᲇᛸᛵ r2, int i) {
        ᛸᛲᛷᲈ r0 = new ᛸᛲᛷᲈ(r2.getContext());
        r0.ᛶᛴᛵᲁ = i;
        ᛲᲈᛳᲀ(r0);
    }

    public final void ᛲᛱᛴᛸ(ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4, boolean z) {
        int i;
        int i2 = ᲇᲇᛸᲁ(Integer.MAX_VALUE);
        if (i2 == Integer.MAX_VALUE || (i = i2 - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ()) <= 0) {
            return;
        }
        int i3 = i - ᛲᲈᛷᛳ(i, r3, r4);
        if (!z || i3 <= 0) {
            return;
        }
        this.ᛸᛳᛶᲁ.ᛵᛷᛶ(-i3);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᛲᛱᲀ(Parcelable parcelable) {
        if (parcelable instanceof ᛸᛳᲈᛶ) {
            ᛸᛳᲈᛶ r3 = (ᛸᛳᲈᛶ) parcelable;
            this.ᲀᲈᛳᲁ = r3;
            if (this.ᛳᲈᲁᛲ != -1) {
                r3.ᛴᛱᛲᛵ = -1;
                r3.ᛲᛲᛸᲈ = -1;
                r3.ᛸᛳᛱᛷ = null;
                r3.ᲁᲈᲁᛶ = 0;
                r3.ᲀᛵᛵᲁ = 0;
                r3.ᛷᲈᛸᲀ = null;
                r3.ᲁᲈᛳᛸ = null;
            }
            ᛸᛸᛶᲈ();
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛲᛴᲁᛷ(ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        boolean z = !this.ᲁᛱᲀᲈ;
        return ᛲᛸᛸᛲ.ᲁᲈᲁᛶ(r8, this.ᛸᛳᛶᲁ, ᛵᛸᲈᲀ(z), ᛴᛴᛷᛸ(z), this, this.ᲁᛱᲀᲈ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᛶᲀᲀ(int i) {
        ᛸᛳᲈᛶ r0 = this.ᲀᲈᛳᲁ;
        if (r0 != null && r0.ᛴᛱᛲᛵ != i) {
            r0.ᛸᛳᛱᛷ = null;
            r0.ᲁᲈᲁᛶ = 0;
            r0.ᛴᛱᛲᛵ = -1;
            r0.ᛲᛲᛸᲈ = -1;
        }
        this.ᛳᲈᲁᛲ = i;
        this.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛲᛸᛱᛷ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        return ᛲᲈᛷᛳ(i, r2, r3);
    }

    public final void ᛲᛸᛱᲀ(ᛴᲁᛲᛱ r7, ᛱᛵᛷᲁ r8) {
        if (!r8.ᛶᛴᛵᲁ || r8.ᛸᛳᛱᛷ) {
            return;
        }
        int i = r8.ᲈᛵᲇᛶ;
        int i2 = r8.ᲇᛸᛵᛶ;
        if (i == 0) {
            if (i2 == -1) {
                ᛷᛴᲀᲈ(r7, r8.ᛲᛲᛸᲈ);
                return;
            } else {
                ᲁᛲᲈᛶ(r7, r8.ᛴᛱᛲᛵ);
                return;
            }
        }
        int i3 = this.ᲇᲈᛱᛵ;
        ᛵᲁᛶᲈ[] r3 = this.ᛵᛷᛶ;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = r8.ᛴᛱᛲᛵ;
            int i6 = r3[0].ᲁᲈᲁᛶ(i5);
            while (i4 < i3) {
                int i7 = r3[i4].ᲁᲈᲁᛶ(i5);
                if (i7 > i6) {
                    i6 = i7;
                }
                i4++;
            }
            int i8 = i5 - i6;
            int iMin = r8.ᛲᛲᛸᲈ;
            if (i8 >= 0) {
                iMin -= Math.min(i8, r8.ᲈᛵᲇᛶ);
            }
            ᛷᛴᲀᲈ(r7, iMin);
            return;
        }
        int i9 = r8.ᛲᛲᛸᲈ;
        int i10 = r3[0].ᛴᛱᛲᛵ(i9);
        while (i4 < i3) {
            int i11 = r3[i4].ᛴᛱᛲᛵ(i9);
            if (i11 < i10) {
                i10 = i11;
            }
            i4++;
        }
        int i12 = i10 - r8.ᛲᛲᛸᲈ;
        int iMin2 = r8.ᛴᛱᛲᛵ;
        if (i12 >= 0) {
            iMin2 += Math.min(i12, r8.ᲈᛵᲇᛶ);
        }
        ᲁᛲᲈᛶ(r7, iMin2);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᲁᛷᛶ(int i, int i2) {
        ᲇᛷᛸᛴ(i, i2, 1);
    }

    public final int ᛲᲈᛷᛳ(int i, ᛴᲁᛲᛱ r5, ᲈᛱᲁᛵ r6) {
        if (ᛸᛴᲈᛳ() == 0 || i == 0) {
            return 0;
        }
        ᲈᲇᛳᛴ(i, r6);
        ᛱᛵᛷᲁ r0 = this.ᛸᛴᲈᛳ;
        int i2 = ᲇᛸᛶᲈ(r5, r0, r6);
        if (r0.ᲈᛵᲇᛶ >= i2) {
            i = i < 0 ? -i2 : i2;
        }
        this.ᛸᛳᛶᲁ.ᛵᛷᛶ(-i);
        this.ᛱᛸᛷᛸ = this.ᛶᛱᛳᛸ;
        r0.ᲈᛵᲇᛶ = 0;
        ᛲᛸᛱᲀ(r5, r0);
        return i;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛳᛱᲈᛳ(AccessibilityEvent accessibilityEvent) {
        super.ᛳᛱᲈᛳ(accessibilityEvent);
        if (ᛸᛴᲈᛳ() > 0) {
            View view = ᛵᛸᲈᲀ(false);
            View view2 = ᛴᛴᛷᛸ(false);
            if (view == null || view2 == null) {
                return;
            }
            int i = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
            int i2 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2);
            if (i < i2) {
                accessibilityEvent.setFromIndex(i);
                accessibilityEvent.setToIndex(i2);
            } else {
                accessibilityEvent.setFromIndex(i2);
                accessibilityEvent.setToIndex(i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:180:0x0286 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0288  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:254:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01f2 A[SYNTHETIC] */
    public final void ᛳᛴᛴᛴ(ᛴᲁᛲᛱ r18, ᲈᛱᲁᛵ r19, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ᛸᛳᲈᛶ r4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        ᛸᛳᲈᛶ r3 = this.ᲀᲈᛳᲁ;
        ᛸᛶᛲᛱ r5 = this.ᛵᛸᛵᛴ;
        if (!(r3 == null && this.ᛳᲈᲁᛲ == -1) && r19.ᲈᛵᲇᛶ() == 0) {
            ᛵᛵᛴ(r18);
            r5.ᛶᛴᛵᲁ();
            return;
        }
        boolean z6 = r5.ᲇᛸᛵᛶ;
        StaggeredGridLayoutManager staggeredGridLayoutManager = r5.ᛲᛲᛸᲈ;
        boolean z7 = (z6 && this.ᛳᲈᲁᛲ == -1 && this.ᲀᲈᛳᲁ == null) ? false : true;
        ᛵᲁᛶᲈ[] r9 = this.ᛵᛷᛶ;
        int i8 = this.ᲇᲈᛱᛵ;
        ᲇᛱᛳᛶ r11 = this.ᲁᛵᛵᛶ;
        if (z7) {
            r5.ᛶᛴᛵᲁ();
            ᛸᛳᲈᛶ r13 = this.ᲀᲈᛳᲁ;
            ᛵᛴᛸᛴ r14 = this.ᛸᛳᛶᲁ;
            if (r13 != null) {
                int i9 = r13.ᲁᲈᲁᛶ;
                if (i9 > 0) {
                    if (i9 == i8) {
                        for (int i10 = 0; i10 < i8; i10++) {
                            r9[i10].ᲈᛵᲇᛶ();
                            ᛸᛳᲈᛶ r15 = this.ᲀᲈᛳᲁ;
                            int i11 = r15.ᛸᛳᛱᛷ[i10];
                            if (i11 != Integer.MIN_VALUE) {
                                i11 += r15.ᲁᛱᲇᛳ ? r14.ᛸᛳᛱᛷ() : r14.ᛶᛲᲁᲀ();
                            }
                            ᛵᲁᛶᲈ r16 = r9[i10];
                            r16.ᲈᛵᲇᛶ = i11;
                            r16.ᲇᛲᛲᛳ = i11;
                        }
                    } else {
                        r13.ᛸᛳᛱᛷ = null;
                        r13.ᲁᲈᲁᛶ = 0;
                        r13.ᲀᛵᛵᲁ = 0;
                        r13.ᛷᲈᛸᲀ = null;
                        r13.ᲁᲈᛳᛸ = null;
                        r13.ᛴᛱᛲᛵ = r13.ᛲᛲᛸᲈ;
                    }
                }
                ᛸᛳᲈᛶ r6 = this.ᲀᲈᛳᲁ;
                this.ᲇᛵᲀᛷ = r6.ᛲᛴᲁᛷ;
                boolean z8 = r6.ᛶᛲᲁᲀ;
                ᲇᛲᛲᛳ(null);
                ᛸᛳᲈᛶ r8 = this.ᲀᲈᛳᲁ;
                if (r8 != null && r8.ᛶᛲᲁᲀ != z8) {
                    r8.ᛶᛲᲁᲀ = z8;
                }
                this.ᲈᛴᛱᲇ = z8;
                ᛸᛸᛶᲈ();
                ᛶᲈᛴ();
                ᛸᛳᲈᛶ r7 = this.ᲀᲈᛳᲁ;
                int i12 = r7.ᛴᛱᛲᛵ;
                if (i12 != -1) {
                    this.ᛳᲈᲁᛲ = i12;
                    r5.ᲇᛲᛲᛳ = r7.ᲁᛱᲇᛳ;
                } else {
                    r5.ᲇᛲᛲᛳ = this.ᛶᛱᛳᛸ;
                }
                if (r7.ᲀᛵᛵᲁ > 1) {
                    r11.ᛲᛲᛸᲈ = r7.ᛷᲈᛸᲀ;
                    r11.ᲁᲈᲁᛶ = r7.ᲁᲈᛳᛸ;
                }
            } else {
                ᛶᲈᛴ();
                r5.ᲇᛲᛲᛳ = this.ᛶᛱᛳᛸ;
            }
            if (r19.ᛲᛲᛸᲈ || (i7 = this.ᛳᲈᲁᛲ) == -1) {
                if (this.ᛱᛸᛷᛸ) {
                    int i13 = r19.ᲈᛵᲇᛶ();
                    i6 = ᛸᛴᲈᛳ() - 1;
                    while (true) {
                        if (i6 < 0) {
                            i5 = 0;
                            break;
                        }
                        i5 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(i6));
                        if (i5 < 0 && i5 < i13) {
                            break;
                        } else {
                            i6--;
                        }
                    }
                } else {
                    int i14 = r19.ᲈᛵᲇᛶ();
                    i2 = ᛸᛴᲈᛳ();
                    i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            i5 = 0;
                            break;
                        }
                        i4 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(i3));
                        if (i4 < 0 && i4 < i14) {
                            i5 = i4;
                            break;
                        }
                        i3++;
                    }
                }
                r5.ᛶᛴᛵᲁ = i5;
                r5.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                z4 = true;
            } else if (i7 < 0 || i7 >= r19.ᲈᛵᲇᛶ()) {
                this.ᛳᲈᲁᛲ = -1;
                this.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
                if (this.ᛱᛸᛷᛸ) {
                    int i15 = r19.ᲈᛵᲇᛶ();
                    i6 = ᛸᛴᲈᛳ() - 1;
                    while (true) {
                        if (i6 < 0) {
                            i5 = 0;
                            break;
                        } else {
                            i5 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(i6));
                            if (i5 < 0) {
                            }
                            i6--;
                        }
                    }
                } else {
                    int i16 = r19.ᲈᛵᲇᛶ();
                    i2 = ᛸᛴᲈᛳ();
                    i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            i5 = 0;
                            break;
                        } else {
                            i4 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(i3));
                            if (i4 < 0) {
                            }
                            i3++;
                        }
                    }
                }
                r5.ᛶᛴᛵᲁ = i5;
                r5.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                z4 = true;
            } else {
                ᛸᛳᲈᛶ r10 = this.ᲀᲈᛳᲁ;
                if (r10 == null || r10.ᛴᛱᛲᛵ == -1 || r10.ᲁᲈᲁᛶ < 1) {
                    View view = ᛵᛷᛶ(this.ᛳᲈᲁᛲ);
                    if (view != null) {
                        r5.ᛶᛴᛵᲁ = this.ᛶᛱᛳᛸ ? ᛴᛲᲈᲇ() : ᛶᛶᛴᛶ();
                        if (this.ᛲᲀᛳᛶ != Integer.MIN_VALUE) {
                            if (r5.ᲇᛲᛲᛳ) {
                                r5.ᲈᛵᲇᛶ = (r14.ᛸᛳᛱᛷ() - this.ᛲᲀᛳᛶ) - r14.ᛸᛲᛵᲁ(view);
                            } else {
                                r5.ᲈᛵᲇᛶ = (r14.ᛶᛲᲁᲀ() + this.ᛲᲀᛳᛶ) - r14.ᛲᛲᛸᲈ(view);
                            }
                        } else if (r14.ᲇᛸᛵᛶ(view) > r14.ᲁᛱᲇᛳ()) {
                            r5.ᲈᛵᲇᛶ = r5.ᲇᛲᛲᛳ ? r14.ᛸᛳᛱᛷ() : r14.ᛶᛲᲁᲀ();
                        } else {
                            int i17 = r14.ᛲᛲᛸᲈ(view) - r14.ᛶᛲᲁᲀ();
                            if (i17 < 0) {
                                r5.ᲈᛵᲇᛶ = -i17;
                            } else {
                                int i18 = r14.ᛸᛳᛱᛷ() - r14.ᛸᛲᛵᲁ(view);
                                if (i18 < 0) {
                                    r5.ᲈᛵᲇᛶ = i18;
                                } else {
                                    r5.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i19 = this.ᛳᲈᲁᛲ;
                        r5.ᛶᛴᛵᲁ = i19;
                        int i20 = this.ᛲᲀᛳᛶ;
                        if (i20 == Integer.MIN_VALUE) {
                            if (ᛸᛴᲈᛳ() != 0) {
                                if ((i19 < ᛶᛶᛴᛶ()) != this.ᛶᛱᛳᛸ) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.ᛶᛱᛳᛸ) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            r5.ᲇᛲᛲᛳ = z5;
                            ᛵᛴᛸᛴ r12 = staggeredGridLayoutManager.ᛸᛳᛶᲁ;
                            r5.ᲈᛵᲇᛶ = z5 ? r12.ᛸᛳᛱᛷ() : r12.ᛶᛲᲁᲀ();
                        } else {
                            boolean z9 = r5.ᲇᛲᛲᛳ;
                            ᛵᛴᛸᛴ r17 = staggeredGridLayoutManager.ᛸᛳᛶᲁ;
                            if (z9) {
                                r5.ᲈᛵᲇᛶ = r17.ᛸᛳᛱᛷ() - i20;
                            } else {
                                r5.ᲈᛵᲇᛶ = r17.ᛶᛲᲁᲀ() + i20;
                            }
                        }
                        z4 = true;
                        r5.ᛸᛲᛵᲁ = true;
                    }
                } else {
                    r5.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                    r5.ᛶᛴᛵᲁ = this.ᛳᲈᲁᛲ;
                }
                z4 = true;
            }
            r5.ᲇᛸᛵᛶ = z4;
        }
        if (this.ᲀᲈᛳᲁ == null && this.ᛳᲈᲁᛲ == -1 && !(r5.ᲇᛲᛲᛳ == this.ᛱᛸᛷᛸ && ᛴᲈᛱᲇ() == this.ᲇᛵᲀᛷ)) {
            r11.ᛸᛲᛵᲁ();
            i = 1;
            r5.ᛸᛲᛵᲁ = true;
        } else {
            i = 1;
        }
        if (ᛸᛴᲈᛳ() > 0 && ((r4 = this.ᲀᲈᛳᲁ) == null || r4.ᲁᲈᲁᛶ < i)) {
            if (r5.ᛸᛲᛵᲁ) {
                for (int i21 = 0; i21 < i8; i21++) {
                    r9[i21].ᲈᛵᲇᛶ();
                    int i22 = r5.ᲈᛵᲇᛶ;
                    if (i22 != Integer.MIN_VALUE) {
                        ᛵᲁᛶᲈ r20 = r9[i21];
                        r20.ᲈᛵᲇᛶ = i22;
                        r20.ᲇᛲᛲᛳ = i22;
                    }
                }
            } else if (z7 || r5.ᛴᛱᛲᛵ == null) {
                for (int i23 = 0; i23 < i8; i23++) {
                    ᛵᲁᛶᲈ r21 = r9[i23];
                    boolean z10 = this.ᛶᛱᛳᛸ;
                    int i24 = r5.ᲈᛵᲇᛶ;
                    int i25 = z10 ? r21.ᛴᛱᛲᛵ(Integer.MIN_VALUE) : r21.ᲁᲈᲁᛶ(Integer.MIN_VALUE);
                    r21.ᲈᛵᲇᛶ();
                    if (i25 != Integer.MIN_VALUE) {
                        ᛵᛴᛸᛴ r110 = r21.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ;
                        if (z10) {
                            if (i25 >= r110.ᛸᛳᛱᛷ()) {
                                if (i24 != Integer.MIN_VALUE) {
                                    i25 += i24;
                                }
                                r21.ᲇᛲᛲᛳ = i25;
                                r21.ᲈᛵᲇᛶ = i25;
                            }
                        } else if (i25 <= r110.ᛶᛲᲁᲀ()) {
                            if (i24 != Integer.MIN_VALUE) {
                                i25 += i24;
                            }
                            r21.ᲇᛲᛲᛳ = i25;
                            r21.ᲈᛵᲇᛶ = i25;
                        }
                    }
                }
                int length = r9.length;
                int[] iArr = r5.ᛴᛱᛲᛵ;
                if (iArr == null || iArr.length < length) {
                    r5.ᛴᛱᛲᛵ = new int[staggeredGridLayoutManager.ᛵᛷᛶ.length];
                }
                for (int i26 = 0; i26 < length; i26++) {
                    r5.ᛴᛱᛲᛵ[i26] = r9[i26].ᲁᲈᲁᛶ(Integer.MIN_VALUE);
                }
            } else {
                for (int i27 = 0; i27 < i8; i27++) {
                    ᛵᲁᛶᲈ r22 = r9[i27];
                    r22.ᲈᛵᲇᛶ();
                    int i28 = r5.ᛴᛱᛲᛵ[i27];
                    r22.ᲈᛵᲇᛶ = i28;
                    r22.ᲇᛲᛲᛳ = i28;
                }
            }
        }
        ᲇᲈᛱᛵ(r18);
        ᛱᛵᛷᲁ r23 = this.ᛸᛴᲈᛳ;
        r23.ᛶᛴᛵᲁ = false;
        ᛵᛴᛸᛴ r24 = this.ᲁᛵᲀᛵ;
        this.ᛵᲇᛴᲇ = r24.ᲁᛱᲇᛳ() / i8;
        r24.ᛷᲈᛸᲀ();
        ᲀᲇᛲᛱ(r5.ᛶᛴᛵᲁ, r19);
        if (r5.ᲇᛲᛲᛳ) {
            ᲁᲀᲈᛳ(-1);
            ᲇᛸᛶᲈ(r18, r23, r19);
            ᲁᲀᲈᛳ(1);
            r23.ᲇᛲᛲᛳ = r5.ᛶᛴᛵᲁ + r23.ᛸᛲᛵᲁ;
            ᲇᛸᛶᲈ(r18, r23, r19);
        } else {
            ᲁᲀᲈᛳ(1);
            ᲇᛸᛶᲈ(r18, r23, r19);
            ᲁᲀᲈᛳ(-1);
            r23.ᲇᛲᛲᛳ = r5.ᛶᛴᛵᲁ + r23.ᛸᛲᛵᲁ;
            ᲇᛸᛶᲈ(r18, r23, r19);
        }
        if (r24.ᛷᲈᛸᲀ() != 1073741824) {
            int i29 = ᛸᛴᲈᛳ();
            float fMax = 0.0f;
            for (int i30 = 0; i30 < i29; i30++) {
                View view2 = ᛵᲇᛴᲇ(i30);
                float f = r24.ᲇᛸᛵᛶ(view2);
                if (f >= fMax) {
                    ((ᲇᛳᲀ) view2.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, f);
                }
            }
            int i31 = this.ᛵᲇᛴᲇ;
            int iRound = Math.round(fMax * i8);
            if (r24.ᛷᲈᛸᲀ() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, r24.ᲁᛱᲇᛳ());
            }
            this.ᛵᲇᛴᲇ = iRound / i8;
            r24.ᛷᲈᛸᲀ();
            if (this.ᛵᲇᛴᲇ != i31) {
                for (int i32 = 0; i32 < i29; i32++) {
                    View view3 = ᛵᲇᛴᲇ(i32);
                    ᲇᛳᲀ r25 = (ᲇᛳᲀ) view3.getLayoutParams();
                    r25.getClass();
                    boolean z11 = ᛴᲈᛱᲇ();
                    int i33 = this.ᲈᛶᛱᛳ;
                    if (z11 && i33 == 1) {
                        int i34 = -((i8 - 1) - r25.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ);
                        view3.offsetLeftAndRight((this.ᛵᲇᛴᲇ * i34) - (i34 * i31));
                    } else {
                        int i35 = r25.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                        int i36 = (this.ᛵᲇᛴᲇ * i35) - (i35 * i31);
                        if (i33 == 1) {
                            view3.offsetLeftAndRight(i36);
                        } else {
                            view3.offsetTopAndBottom(i36);
                        }
                    }
                }
            }
        }
        if (ᛸᛴᲈᛳ() > 0) {
            z2 = true;
            if (this.ᛶᛱᛳᛸ) {
                ᛶᛴᛵᛷ(r18, r19, true);
                ᛲᛱᛴᛸ(r18, r19, false);
            } else {
                ᛲᛱᛴᛸ(r18, r19, true);
                ᛶᛴᛵᛷ(r18, r19, false);
            }
        } else {
            z2 = true;
        }
        if (!z || r19.ᛲᛲᛸᲈ || this.ᲇᲀᛴᛸ == 0 || ᛸᛴᲈᛳ() <= 0 || ᲈᛳᛴᲁ() == null) {
            z3 = false;
        } else {
            ᛶᲇᛸᛵ r26 = this.ᲈᛵᲇᛶ;
            if (r26 != null) {
                r26.removeCallbacks(this.ᛵᛱᛲᛴ);
            }
            if (ᛴᲀᛵᲈ()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (r19.ᛲᛲᛸᲈ) {
            r5.ᛶᛴᛵᲁ();
        }
        this.ᛱᛸᛷᛸ = r5.ᲇᛲᛲᛳ;
        this.ᲇᛵᲀᛷ = ᛴᲈᛱᲇ();
        if (z3) {
            r5.ᛶᛴᛵᲁ();
            ᛳᛴᛴᛴ(r18, r19, false);
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛳᛵᲀᛶ(int i) {
        if (i == 0) {
            ᛴᲀᛵᲈ();
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛳᲁᲇ(int i) {
        super.ᛳᲁᲇ(i);
        for (int i2 = 0; i2 < this.ᲇᲈᛱᛵ; i2++) {
            ᛵᲁᛶᲈ r1 = this.ᛵᛷᛶ[i2];
            int i3 = r1.ᲈᛵᲇᛶ;
            if (i3 != Integer.MIN_VALUE) {
                r1.ᲈᛵᲇᛶ = i3 + i;
            }
            int i4 = r1.ᲇᛲᛲᛳ;
            if (i4 != Integer.MIN_VALUE) {
                r1.ᲇᛲᛲᛳ = i4 + i;
            }
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛴᛱᛲᛵ(ᲈᲁᲀᲀ r1) {
        return r1 instanceof ᲇᛳᲀ;
    }

    public final int ᛴᛲᲈᲇ() {
        int i = ᛸᛴᲈᛳ();
        if (i == 0) {
            return 0;
        }
        return ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(i - 1));
    }

    public final View ᛴᛴᛷᛸ(boolean z) {
        ᛵᛴᛸᛴ r0 = this.ᛸᛳᛶᲁ;
        int i = r0.ᛶᛲᲁᲀ();
        int i2 = r0.ᛸᛳᛱᛷ();
        View view = null;
        for (int i3 = ᛸᛴᲈᛳ() - 1; i3 >= 0; i3--) {
            View view2 = ᛵᲇᛴᲇ(i3);
            int i4 = r0.ᛲᛲᛸᲈ(view2);
            int i5 = r0.ᛸᛲᛵᲁ(view2);
            if (i5 > i && i4 < i2) {
                if (i5 <= i2 || !z) {
                    return view2;
                }
                if (view == null) {
                    view = view2;
                }
            }
        }
        return view;
    }

    public final boolean ᛴᲀᛵᲈ() {
        int i;
        if (ᛸᛴᲈᛳ() != 0 && this.ᲇᲀᛴᛸ != 0 && this.ᛲᛲᛸᲈ) {
            if (this.ᛶᛱᛳᛸ) {
                i = ᛴᛲᲈᲇ();
                ᛶᛶᛴᛶ();
            } else {
                i = ᛶᛶᛴᛶ();
                ᛴᛲᲈᲇ();
            }
            if (i == 0 && ᲈᛳᛴᲁ() != null) {
                this.ᲁᛵᛵᛶ.ᛸᛲᛵᲁ();
                this.ᛴᛱᛲᛵ = true;
                ᛸᛸᛶᲈ();
                return true;
            }
        }
        return false;
    }

    public final boolean ᛴᲈᛱᲇ() {
        return this.ᲈᛵᲇᛶ.getLayoutDirection() == 1;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛵᛱᛲᛴ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2) {
        if (this.ᲈᛶᛱᛳ == 0) {
            return Math.min(this.ᲇᲈᛱᛵ, r2.ᲈᛵᲇᛶ());
        }
        return -1;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛵᛳᛲᛴ() {
        return this.ᲀᲈᛳᲁ == null;
    }

    public final View ᛵᛸᲈᲀ(boolean z) {
        ᛵᛴᛸᛴ r0 = this.ᛸᛳᛶᲁ;
        int i = r0.ᛶᛲᲁᲀ();
        int i2 = r0.ᛸᛳᛱᛷ();
        int i3 = ᛸᛴᲈᛳ();
        View view = null;
        for (int i4 = 0; i4 < i3; i4++) {
            View view2 = ᛵᲇᛴᲇ(i4);
            int i5 = r0.ᛲᛲᛸᲈ(view2);
            if (r0.ᛸᛲᛵᲁ(view2) > i && i5 < i2) {
                if (i5 >= i || !z) {
                    return view2;
                }
                if (view == null) {
                    view = view2;
                }
            }
        }
        return view;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛶᛱᛳᛸ(ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        if (this.ᲈᛶᛱᛳ == 1) {
            return Math.min(this.ᲇᲈᛱᛵ, r3.ᲈᛵᲇᛶ());
        }
        return -1;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛶᛱᛸᛲ(int i) {
        super.ᛶᛱᛸᛲ(i);
        for (int i2 = 0; i2 < this.ᲇᲈᛱᛵ; i2++) {
            ᛵᲁᛶᲈ r1 = this.ᛵᛷᛶ[i2];
            int i3 = r1.ᲈᛵᲇᛶ;
            if (i3 != Integer.MIN_VALUE) {
                r1.ᲈᛵᲇᛶ = i3 + i;
            }
            int i4 = r1.ᲇᛲᛲᛳ;
            if (i4 != Integer.MIN_VALUE) {
                r1.ᲇᛲᛲᛳ = i4 + i;
            }
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛶᛲᲁᲀ(ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        boolean z = !this.ᲁᛱᲀᲈ;
        return ᛲᛸᛸᛲ.ᛴᛱᛲᛵ(r8, this.ᛸᛳᛶᲁ, ᛵᛸᲈᲀ(z), ᛴᛴᛷᛸ(z), this, this.ᲁᛱᲀᲈ);
    }

    public final void ᛶᛴᛵᛷ(ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4, boolean z) {
        int i;
        int i2 = ᛱᛴᛸ(Integer.MIN_VALUE);
        if (i2 == Integer.MIN_VALUE || (i = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() - i2) <= 0) {
            return;
        }
        int i3 = i - (-ᛲᲈᛷᛳ(-i, r3, r4));
        if (!z || i3 <= 0) {
            return;
        }
        this.ᛸᛳᛶᲁ.ᛵᛷᛶ(i3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    @Override // yyds.ᛷᛱᛴᛲ
    public final PointF ᛶᛴᛵᲁ(int i) {
        int i2 = -1;
        if (ᛸᛴᲈᛳ() != 0) {
            if ((i < ᛶᛶᛴᛶ()) == this.ᛶᛱᛳᛸ) {
                i2 = 1;
            }
        } else if (this.ᛶᛱᛳᛸ) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.ᲈᛶᛱᛳ == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final Parcelable ᛶᛵᛵᛷ() {
        int i;
        int i2;
        int[] iArr;
        ᛸᛳᲈᛶ r0 = this.ᲀᲈᛳᲁ;
        if (r0 != null) {
            ᛸᛳᲈᛶ r7 = new ᛸᛳᲈᛶ();
            r7.ᲁᲈᲁᛶ = r0.ᲁᲈᲁᛶ;
            r7.ᛴᛱᛲᛵ = r0.ᛴᛱᛲᛵ;
            r7.ᛲᛲᛸᲈ = r0.ᛲᛲᛸᲈ;
            r7.ᛸᛳᛱᛷ = r0.ᛸᛳᛱᛷ;
            r7.ᲀᛵᛵᲁ = r0.ᲀᛵᛵᲁ;
            r7.ᛷᲈᛸᲀ = r0.ᛷᲈᛸᲀ;
            r7.ᛶᛲᲁᲀ = r0.ᛶᛲᲁᲀ;
            r7.ᲁᛱᲇᛳ = r0.ᲁᛱᲇᛳ;
            r7.ᛲᛴᲁᛷ = r0.ᛲᛴᲁᛷ;
            r7.ᲁᲈᛳᛸ = r0.ᲁᲈᛳᛸ;
            return r7;
        }
        ᛸᛳᲈᛶ r1 = new ᛸᛳᲈᛶ();
        r1.ᛶᛲᲁᲀ = this.ᲈᛴᛱᲇ;
        r1.ᲁᛱᲇᛳ = this.ᛱᛸᛷᛸ;
        r1.ᛲᛴᲁᛷ = this.ᲇᛵᲀᛷ;
        ᲇᛱᛳᛶ r2 = this.ᲁᛵᛵᛶ;
        if (r2 == null || (iArr = (int[]) r2.ᛲᛲᛸᲈ) == null) {
            r1.ᲀᛵᛵᲁ = 0;
        } else {
            r1.ᛷᲈᛸᲀ = iArr;
            r1.ᲀᛵᛵᲁ = iArr.length;
            r1.ᲁᲈᛳᛸ = (ArrayList) r2.ᲁᲈᲁᛶ;
        }
        if (ᛸᛴᲈᛳ() <= 0) {
            r1.ᛴᛱᛲᛵ = -1;
            r1.ᛲᛲᛸᲈ = -1;
            r1.ᲁᲈᲁᛶ = 0;
            return r1;
        }
        r1.ᛴᛱᛲᛵ = this.ᛱᛸᛷᛸ ? ᛴᛲᲈᲇ() : ᛶᛶᛴᛶ();
        View view = this.ᛶᛱᛳᛸ ? ᛴᛴᛷᛸ(true) : ᛵᛸᲈᲀ(true);
        r1.ᛲᛲᛸᲈ = view != null ? ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) : -1;
        int i3 = this.ᲇᲈᛱᛵ;
        r1.ᲁᲈᲁᛶ = i3;
        r1.ᛸᛳᛱᛷ = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            boolean z = this.ᛱᛸᛷᛸ;
            ᛵᛴᛸᛴ r4 = this.ᛸᛳᛶᲁ;
            ᛵᲁᛶᲈ[] r6 = this.ᛵᛷᛶ;
            if (z) {
                i = r6[i4].ᛴᛱᛲᛵ(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    i2 = r4.ᛸᛳᛱᛷ();
                    i -= i2;
                }
            } else {
                i = r6[i4].ᲁᲈᲁᛶ(Integer.MIN_VALUE);
                if (i != Integer.MIN_VALUE) {
                    i2 = r4.ᛶᛲᲁᲀ();
                    i -= i2;
                }
            }
            r1.ᛸᛳᛱᛷ[i4] = i;
        }
        return r1;
    }

    public final int ᛶᛶᛴᛶ() {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        return ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(0));
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛶᛷᛷᛶ(ᛶᲇᛸᛵ r3) {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            r0.removeCallbacks(this.ᛵᛱᛲᛴ);
        }
        for (int i = 0; i < this.ᲇᲈᛱᛵ; i++) {
            this.ᛵᛷᛶ[i].ᲈᛵᲇᛶ();
        }
        r3.requestLayout();
    }

    public final void ᛶᲈᛴ() {
        if (this.ᲈᛶᛱᛳ == 1 || !ᛴᲈᛱᲇ()) {
            this.ᛶᛱᛳᛸ = this.ᲈᛴᛱᲇ;
        } else {
            this.ᛶᛱᛳᛸ = !this.ᲈᛴᛱᲇ;
        }
    }

    public final void ᛷᛴᲀᲈ(ᛴᲁᛲᛱ r9, int i) {
        for (int i2 = ᛸᛴᲈᛳ() - 1; i2 >= 0; i2--) {
            View view = ᛵᲇᛴᲇ(i2);
            ᛵᛴᛸᛴ r3 = this.ᛸᛳᛶᲁ;
            if (r3.ᛲᛲᛸᲈ(view) < i || r3.ᲇᲈᛱᛵ(view) < i) {
                return;
            }
            ᲇᛳᲀ r4 = (ᲇᛳᲀ) view.getLayoutParams();
            r4.getClass();
            if (r4.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ.size() == 1) {
                return;
            }
            ᛵᲁᛶᲈ r5 = r4.ᲇᛸᛵᛶ;
            ArrayList arrayList = r5.ᛶᛴᛵᲁ;
            int size = arrayList.size();
            View view2 = (View) arrayList.remove(size - 1);
            ᲇᛳᲀ r6 = (ᲇᛳᲀ) view2.getLayoutParams();
            r6.ᲇᛸᛵᛶ = null;
            if (r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r6.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
                r5.ᛸᛲᛵᲁ -= r5.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view2);
            }
            if (size == 1) {
                r5.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
            }
            r5.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
            ᛶᛱᲇᛶ(view, r9);
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛷᲀᛸᛶ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2, ᛴᛲᲈᲇ r3) {
        super.ᛷᲀᛸᛶ(r1, r2, r3);
        r3.ᛲᛲᛸᲈ("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛷᲇᛲᛷ(ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3, View view, ᛴᛲᲈᲇ r5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ᲇᛳᲀ)) {
            ᲇᛳᛸᛱ(view, r5);
            return;
        }
        ᛵᲁᛶᲈ r4 = ((ᲇᛳᲀ) layoutParams).ᲇᛸᛵᛶ;
        if (this.ᲈᛶᛱᛳ == 0) {
            r5.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(false, r4 == null ? -1 : r4.ᲇᛸᛵᛶ, 1, -1, -1));
        } else {
            r5.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(false, -1, -1, r4 == null ? -1 : r4.ᲇᛸᛵᛶ, 1));
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛷᲈᛸᲀ(ᲈᛱᲁᛵ r1) {
        return ᲈᛳᲇᛸ(r1);
    }

    public final void ᛸᛱᛲ(View view, int i, int i2) {
        ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
        Rect rect = this.ᛶᲈᛸ;
        if (r0 == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(r0.ᲁᛳᛵᲀ(view));
        }
        ᲇᛳᲀ r1 = (ᲇᛳᲀ) view.getLayoutParams();
        int i3 = ᛸᛳᛶ(i, ((ViewGroup.MarginLayoutParams) r1).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) r1).rightMargin + rect.right);
        int i4 = ᛸᛳᛶ(i2, ((ViewGroup.MarginLayoutParams) r1).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) r1).bottomMargin + rect.bottom);
        if (ᛲᛵᛱᛲ(view, i3, i4, r1)) {
            view.measure(i3, i4);
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᛲᛱᲀ(int i, int i2) {
        ᲇᛷᛸᛴ(i, i2, 4);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛸᛲᛵᲁ() {
        return this.ᲈᛶᛱᛳ == 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᛲᲁᲀ() {
        this.ᲁᛵᛵᛶ.ᛸᛲᛵᲁ();
        for (int i = 0; i < this.ᲇᲈᛱᛵ; i++) {
            this.ᛵᛷᛶ[i].ᲈᛵᲇᛶ();
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᛸᛳᛶᲁ() {
        return this.ᲈᛶᛱᛳ == 0 ? new ᲇᛳᲀ(-2, -1) : new ᲇᛳᲀ(-1, -2);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᲀᲇᛲ(ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        ᛳᛴᛴᛴ(r2, r3, true);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᲁᲈᲀ(int i, int i2) {
        ᲇᛷᛸᛴ(i, i2, 8);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x005c  */
    @Override // yyds.ᛵᛷᲇᛶ
    public final View ᲀᛱᛶ(View view, int i, ᛴᲁᛲᛱ r11, ᲈᛱᲁᛵ r12) {
        View view2;
        int i2;
        if (ᛸᛴᲈᛳ() != 0) {
            ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
            if (r0 == null || (view2 = r0.ᛱᛸᛷᛸ(view)) == null || this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.contains(view2)) {
                view2 = null;
            }
            if (view2 != null) {
                ᛶᲈᛴ();
                int i3 = this.ᲈᛶᛱᛳ;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 != 0) {
                            i2 = Integer.MIN_VALUE;
                        } else {
                            i2 = -1;
                        }
                    } else if (i3 == 1 || !ᛴᲈᛱᲇ()) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                } else if (i3 == 1 || !ᛴᲈᛱᲇ()) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    ᲇᛳᲀ r1 = (ᲇᛳᲀ) view2.getLayoutParams();
                    r1.getClass();
                    ᛵᲁᛶᲈ r2 = r1.ᲇᛸᛵᛶ;
                    int i4 = i2 == 1 ? ᛴᛲᲈᲇ() : ᛶᛶᛴᛶ();
                    ᲀᲇᛲᛱ(i4, r12);
                    ᲁᲀᲈᛳ(i2);
                    ᛱᛵᛷᲁ r5 = this.ᛸᛴᲈᛳ;
                    r5.ᲇᛲᛲᛳ = r5.ᛸᛲᛵᲁ + i4;
                    r5.ᲈᛵᲇᛶ = (int) (this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ() * 0.33333334f);
                    r5.ᲁᲈᲁᛶ = true;
                    r5.ᛶᛴᛵᲁ = false;
                    ᲇᛸᛶᲈ(r11, r5, r12);
                    this.ᛱᛸᛷᛸ = this.ᛶᛱᛳᛸ;
                    View view3 = r2.ᛲᛲᛸᲈ(i4, i2);
                    if (view3 != null && view3 != view2) {
                        return view3;
                    }
                    boolean z = ᲁᛵᛷᛳ(i2);
                    ᛵᲁᛶᲈ[] r13 = this.ᛵᛷᛶ;
                    int i5 = this.ᲇᲈᛱᛵ;
                    if (z) {
                        for (int i6 = i5 - 1; i6 >= 0; i6--) {
                            View view4 = r13[i6].ᛲᛲᛸᲈ(i4, i2);
                            if (view4 != null && view4 != view2) {
                                return view4;
                            }
                        }
                    } else {
                        for (int i7 = 0; i7 < i5; i7++) {
                            View view5 = r13[i7].ᛲᛲᛸᲈ(i4, i2);
                            if (view5 != null && view5 != view2) {
                                return view5;
                            }
                        }
                    }
                    boolean z2 = (this.ᲈᛴᛱᲇ ^ true) == (i2 == -1);
                    View view6 = ᛵᛷᛶ(z2 ? r2.ᲇᛲᛲᛳ() : r2.ᛸᛲᛵᲁ());
                    if (view6 != null && view6 != view2) {
                        return view6;
                    }
                    if (ᲁᛵᛷᛳ(i2)) {
                        for (int i8 = i5 - 1; i8 >= 0; i8--) {
                            if (i8 != r2.ᲇᛸᛵᛶ) {
                                View view7 = ᛵᛷᛶ(z2 ? r13[i8].ᲇᛲᛲᛳ() : r13[i8].ᛸᛲᛵᲁ());
                                if (view7 != null && view7 != view2) {
                                    return view7;
                                }
                            }
                        }
                    } else {
                        for (int i9 = 0; i9 < i5; i9++) {
                            View view8 = ᛵᛷᛶ(z2 ? r13[i9].ᲇᛲᛲᛳ() : r13[i9].ᛸᛲᛵᲁ());
                            if (view8 != null && view8 != view2) {
                                return view8;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᲀᛵᛵᲁ(ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        boolean z = !this.ᲁᛱᲀᲈ;
        return ᛲᛸᛸᛲ.ᛴᛱᛲᛵ(r8, this.ᛸᛳᛶᲁ, ᛵᛸᲈᲀ(z), ᛴᛴᛷᛸ(z), this, this.ᲁᛱᲀᲈ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲀᛷᛲᲈ() {
        this.ᲁᛵᛵᛶ.ᛸᛲᛵᲁ();
        ᛸᛸᛶᲈ();
    }

    public final void ᲀᲇᛲᛱ(int i, ᲈᛱᲁᛵ r7) {
        int i2;
        int i3;
        int i4;
        ᛱᛵᛷᲁ r0 = this.ᛸᛴᲈᛳ;
        boolean z = false;
        r0.ᲈᛵᲇᛶ = 0;
        r0.ᲇᛲᛲᛳ = i;
        ᛸᛲᛷᲈ r2 = this.ᲇᛸᛵᛶ;
        ᛵᛴᛸᛴ r3 = this.ᛸᛳᛶᲁ;
        if (r2 == null || !r2.ᲇᛸᛵᛶ || (i4 = r7.ᛶᛴᛵᲁ) == -1) {
            i2 = 0;
            i3 = 0;
        } else {
            if (this.ᛶᛱᛳᛸ == (i4 < i)) {
                i2 = r3.ᲁᛱᲇᛳ();
                i3 = 0;
            } else {
                i3 = r3.ᲁᛱᲇᛳ();
                i2 = 0;
            }
        }
        ᛶᲇᛸᛵ r5 = this.ᲈᛵᲇᛶ;
        if (r5 == null || !r5.ᛶᛲᲁᲀ) {
            r0.ᛲᛲᛸᲈ = r3.ᲁᲈᲁᛶ() + i2;
            r0.ᛴᛱᛲᛵ = -i3;
        } else {
            r0.ᛴᛱᛲᛵ = r3.ᛶᛲᲁᲀ() - i3;
            r0.ᛲᛲᛸᲈ = r3.ᛸᛳᛱᛷ() + i2;
        }
        r0.ᲁᲈᲁᛶ = false;
        r0.ᛶᛴᛵᲁ = true;
        if (r3.ᛷᲈᛸᲀ() == 0 && r3.ᲁᲈᲁᛶ() == 0) {
            z = true;
        }
        r0.ᛸᛳᛱᛷ = z;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᲁᛱᲇᛳ(ᲈᛱᲁᛵ r1) {
        return ᲈᛳᲇᛸ(r1);
    }

    public final void ᲁᛲᲈᛶ(ᛴᲁᛲᛱ r7, int i) {
        while (ᛸᛴᲈᛳ() > 0) {
            View view = ᛵᲇᛴᲇ(0);
            ᛵᛴᛸᛴ r2 = this.ᛸᛳᛶᲁ;
            if (r2.ᛸᛲᛵᲁ(view) > i || r2.ᛲᛴᲁᛷ(view) > i) {
                return;
            }
            ᲇᛳᲀ r3 = (ᲇᛳᲀ) view.getLayoutParams();
            r3.getClass();
            if (r3.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ.size() == 1) {
                return;
            }
            ᛵᲁᛶᲈ r4 = r3.ᲇᛸᛵᛶ;
            ArrayList arrayList = r4.ᛶᛴᛵᲁ;
            View view2 = (View) arrayList.remove(0);
            ᲇᛳᲀ r5 = (ᲇᛳᲀ) view2.getLayoutParams();
            r5.ᲇᛸᛵᛶ = null;
            if (arrayList.size() == 0) {
                r4.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
            }
            if (r5.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r5.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
                r4.ᛸᛲᛵᲁ -= r4.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view2);
            }
            r4.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
            ᛶᛱᲇᛶ(view, r7);
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᲁᛳᛵᲀ() {
        return this.ᲈᛴᛱᲇ;
    }

    public final boolean ᲁᛵᛷᛳ(int i) {
        if (this.ᲈᛶᛱᛳ == 0) {
            return (i == -1) != this.ᛶᛱᛳᛸ;
        }
        return ((i == -1) == this.ᛶᛱᛳᛸ) == ᛴᲈᛱᲇ();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᲁᛵᲀᛵ(Context context, AttributeSet attributeSet) {
        return new ᲇᛳᲀ(context, attributeSet);
    }

    public final void ᲁᲀᲈᛳ(int i) {
        ᛱᛵᛷᲁ r0 = this.ᛸᛴᲈᛳ;
        r0.ᲇᛸᛵᛶ = i;
        r0.ᛸᛲᛵᲁ = this.ᛶᛱᛳᛸ != (i == -1) ? -1 : 1;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᲁᲈᛳᛸ(ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        boolean z = !this.ᲁᛱᲀᲈ;
        return ᛲᛸᛸᛲ.ᲁᲈᲁᛶ(r8, this.ᛸᛳᛶᲁ, ᛵᛸᲈᲀ(z), ᛴᛴᛷᛸ(z), this, this.ᲁᛱᲀᲈ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲁᲈᲁᛶ(int i, int i2, ᲈᛱᲁᛵ r9, ᲇᛱᲀᲇ r10) {
        ᛱᛵᛷᲁ r2;
        int i3;
        if (this.ᲈᛶᛱᛳ != 0) {
            i = i2;
        }
        if (ᛸᛴᲈᛳ() == 0 || i == 0) {
            return;
        }
        ᲈᲇᛳᛴ(i, r9);
        int[] iArr = this.ᛷᲀᛴᛱ;
        int i4 = this.ᲇᲈᛱᛵ;
        if (iArr == null || iArr.length < i4) {
            this.ᛷᲀᛴᛱ = new int[i4];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            r2 = this.ᛸᛴᲈᛳ;
            if (i5 >= i4) {
                break;
            }
            int i7 = r2.ᛸᛲᛵᲁ;
            ᛵᲁᛶᲈ[] r5 = this.ᛵᛷᛶ;
            if (i7 == -1) {
                int i8 = r2.ᛴᛱᛲᛵ;
                i3 = i8 - r5[i5].ᲁᲈᲁᛶ(i8);
            } else {
                i3 = r5[i5].ᛴᛱᛲᛵ(r2.ᛲᛲᛸᲈ) - r2.ᛲᛲᛸᲈ;
            }
            if (i3 >= 0) {
                this.ᛷᲀᛴᛱ[i6] = i3;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.ᛷᲀᛴᛱ, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = r2.ᲇᛲᛲᛳ;
            if (i10 < 0 || i10 >= r9.ᲈᛵᲇᛶ()) {
                return;
            }
            r10.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, this.ᛷᲀᛴᛱ[i9]);
            r2.ᲇᛲᛲᛳ += r2.ᛸᛲᛵᲁ;
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᲇᛱᲈᛵ() {
        return this.ᲇᲀᛴᛸ != 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲇᛲᛲᛳ(String str) {
        ᛶᲇᛸᛵ r1;
        if (this.ᲀᲈᛳᲁ != null || (r1 = this.ᲈᛵᲇᛶ) == null) {
            return;
        }
        r1.ᲀᛵᛵᲁ(str);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲇᛴᲈᲈ(ᲈᛱᲁᛵ r1) {
        this.ᛳᲈᲁᛲ = -1;
        this.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
        this.ᲀᲈᛳᲁ = null;
        this.ᛵᛸᛵᛴ.ᛶᛴᛵᲁ();
    }

    public final void ᲇᛶᲀᛶ(ᛵᲁᛶᲈ r6, int i, int i2) {
        int i3 = r6.ᛸᛲᛵᲁ;
        int i4 = r6.ᲇᛸᛵᛶ;
        BitSet bitSet = this.ᲇᲈᛷᲈ;
        if (i != -1) {
            int i5 = r6.ᲇᛲᛲᛳ;
            if (i5 == Integer.MIN_VALUE) {
                r6.ᛶᛴᛵᲁ();
                i5 = r6.ᲇᛲᛲᛳ;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = r6.ᲈᛵᲇᛶ;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) r6.ᛶᛴᛵᲁ.get(0);
            ᲇᛳᲀ r2 = (ᲇᛳᲀ) view.getLayoutParams();
            r6.ᲈᛵᲇᛶ = r6.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view);
            r2.getClass();
            i6 = r6.ᲈᛵᲇᛶ;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046 A[LOOP:0: B:20:0x0036->B:23:0x0046, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c A[LOOP:1: B:28:0x005c->B:31:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x004a A[EDGE_INSN: B:56:0x004a->B:25:0x004a BREAK  A[LOOP:0: B:20:0x0036->B:23:0x0046], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0070 A[EDGE_INSN: B:58:0x0070->B:33:0x0070 BREAK  A[LOOP:1: B:28:0x005c->B:31:0x006c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public final void ᲇᛷᛸᛴ(int i, int i2, int i3) {
        int i4;
        int i5;
        ᲇᛱᛳᛶ r4;
        int[] iArr;
        int i6;
        ArrayList arrayList;
        int i7;
        int[] iArr2;
        int size;
        ᛱᲁᲁ r8;
        int size2;
        int i8;
        int i9 = this.ᛶᛱᛳᛸ ? ᛴᛲᲈᲇ() : ᛶᛶᛴᛶ();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            r4 = this.ᲁᛵᛵᛶ;
            iArr = (int[]) r4.ᛲᛲᛸᲈ;
            if (iArr != null && i5 < iArr.length) {
                arrayList = (ArrayList) r4.ᲁᲈᲁᛶ;
                if (arrayList != null) {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            r8 = null;
                            break;
                        }
                        r8 = (ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(size);
                        if (r8.ᛴᛱᛲᛵ != i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (r8 != null) {
                        ((ArrayList) r4.ᲁᲈᲁᛶ).remove(r8);
                    }
                    size2 = ((ArrayList) r4.ᲁᲈᲁᛶ).size();
                    i8 = 0;
                    while (true) {
                        if (i8 < size2) {
                            i8 = -1;
                            break;
                        } else if (((ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(i8)).ᛴᛱᛲᛵ < i5) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    if (i8 != -1) {
                        ᛱᲁᲁ r5 = (ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(i8);
                        ((ArrayList) r4.ᲁᲈᲁᛶ).remove(i8);
                        i7 = r5.ᛴᛱᛲᛵ;
                    } else {
                        i7 = -1;
                    }
                } else {
                    i7 = -1;
                }
                iArr2 = (int[]) r4.ᛲᛲᛸᲈ;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = ((int[]) r4.ᛲᛲᛸᲈ).length;
                } else {
                    Arrays.fill((int[]) r4.ᛲᛲᛸᲈ, i5, Math.min(i7 + 1, iArr2.length), -1);
                }
            }
            if (i3 != 1) {
                r4.ᛵᛸᛵᛴ(i, i2);
            } else if (i3 != 2) {
                r4.ᲁᛱᲀᲈ(i, i2);
            } else if (i3 == 8) {
                r4.ᲁᛱᲀᲈ(i, 1);
                r4.ᛵᛸᛵᛴ(i2, 1);
            }
            if (i4 > i9) {
                if (this.ᛶᛱᛳᛸ) {
                    i6 = ᛶᛶᛴᛶ();
                } else {
                    i6 = ᛴᛲᲈᲇ();
                }
                if (i5 <= i6) {
                    ᛸᛸᛶᲈ();
                }
            }
        }
        i4 = i + i2;
        i5 = i;
        r4 = this.ᲁᛵᛵᛶ;
        iArr = (int[]) r4.ᛲᛲᛸᲈ;
        if (iArr != null) {
            arrayList = (ArrayList) r4.ᲁᲈᲁᛶ;
            if (arrayList != null) {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        r8 = null;
                        break;
                    }
                    r8 = (ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(size);
                    if (r8.ᛴᛱᛲᛵ != i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (r8 != null) {
                    ((ArrayList) r4.ᲁᲈᲁᛶ).remove(r8);
                }
                size2 = ((ArrayList) r4.ᲁᲈᲁᛶ).size();
                i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        i8 = -1;
                        break;
                    } else {
                        if (((ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(i8)).ᛴᛱᛲᛵ < i5) {
                            break;
                            break;
                        }
                        i8++;
                    }
                }
                if (i8 != -1) {
                    ᛱᲁᲁ r6 = (ᛱᲁᲁ) ((ArrayList) r4.ᲁᲈᲁᛶ).get(i8);
                    ((ArrayList) r4.ᲁᲈᲁᛶ).remove(i8);
                    i7 = r6.ᛴᛱᛲᛵ;
                } else {
                    i7 = -1;
                }
            } else {
                i7 = -1;
            }
            iArr2 = (int[]) r4.ᛲᛲᛸᲈ;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = ((int[]) r4.ᛲᛲᛸᲈ).length;
            } else {
                Arrays.fill((int[]) r4.ᛲᛲᛸᲈ, i5, Math.min(i7 + 1, iArr2.length), -1);
            }
        }
        if (i3 != 1) {
            r4.ᛵᛸᛵᛴ(i, i2);
        } else if (i3 != 2) {
            r4.ᲁᛱᲀᲈ(i, i2);
        } else if (i3 == 8) {
            r4.ᲁᛱᲀᲈ(i, 1);
            r4.ᛵᛸᛵᛴ(i2, 1);
        }
        if (i4 > i9) {
            if (this.ᛶᛱᛳᛸ) {
                i6 = ᛶᛶᛴᛶ();
            } else {
                i6 = ᛴᛲᲈᲇ();
            }
            if (i5 <= i6) {
                ᛸᛸᛶᲈ();
            }
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲈᛶᛱᛳ == 1;
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int ᲇᛸᛶᲈ(ᛴᲁᛲᛱ r25, ᛱᛵᛷᲁ r26, ᲈᛱᲁᛵ r27) {
        int i;
        int i2;
        ᛵᲁᛶᲈ[] r13;
        int i3;
        BitSet bitSet;
        ᛵᲁᛶᲈ[] r22;
        ᛵᲁᛶᲈ r3;
        ?? r5;
        int i4;
        int i5;
        int i6;
        int i7;
        BitSet bitSet2;
        int i8;
        int i9;
        ᛴᲁᛲᛱ r1 = r25;
        BitSet bitSet3 = this.ᲇᲈᛷᲈ;
        int i10 = this.ᲇᲈᛱᛵ;
        bitSet3.set(0, i10, true);
        ᛱᛵᛷᲁ r7 = this.ᛸᛴᲈᛳ;
        if (r7.ᛸᛳᛱᛷ) {
            i = r26.ᲇᛸᛵᛶ;
            i2 = i == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = r26.ᲇᛸᛵᛶ;
            i2 = i == 1 ? r26.ᛲᛲᛸᲈ + r26.ᲈᛵᲇᛶ : r26.ᛴᛱᛲᛵ - r26.ᲈᛵᲇᛶ;
        }
        int i11 = 0;
        while (true) {
            r13 = this.ᛵᛷᛶ;
            if (i11 >= i10) {
                break;
            }
            if (!r13[i11].ᛶᛴᛵᲁ.isEmpty()) {
                ᲇᛶᲀᛶ(r13[i11], i, i2);
            }
            i11++;
        }
        boolean z = this.ᛶᛱᛳᛸ;
        ᛵᛴᛸᛴ r12 = this.ᛸᛳᛶᲁ;
        int i12 = z ? r12.ᛸᛳᛱᛷ() : r12.ᛶᛲᲁᲀ();
        boolean z2 = false;
        while (true) {
            int i13 = r26.ᲇᛲᛲᛳ;
            if (i13 < 0 || i13 >= r27.ᲈᛵᲇᛶ() || (!r7.ᛸᛳᛱᛷ && bitSet3.isEmpty())) {
                break;
            }
            View view = r1.ᛷᲈᛸᲀ(r26.ᲇᛲᛲᛳ, Long.MAX_VALUE).ᛶᛴᛵᲁ;
            r26.ᲇᛲᛲᛳ += r26.ᛸᛲᛵᲁ;
            ᲇᛳᲀ r14 = (ᲇᛳᲀ) view.getLayoutParams();
            int i14 = r14.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
            ᲇᛱᛳᛶ r4 = this.ᲁᛵᛵᛶ;
            int[] iArr = (int[]) r4.ᛲᛲᛸᲈ;
            int i15 = (iArr == null || i14 >= iArr.length) ? -1 : iArr[i14];
            if (i15 == -1) {
                if (ᲁᛵᛷᛳ(r26.ᲇᛸᛵᛶ)) {
                    i9 = i10 - 1;
                    i10 = -1;
                    i8 = -1;
                } else {
                    i8 = 1;
                    i9 = 0;
                }
                ᛵᲁᛶᲈ r20 = null;
                int i16 = i8;
                if (r26.ᲇᛸᛵᛶ == 1) {
                    int i17 = r12.ᛶᛲᲁᲀ();
                    r22 = r13;
                    int i18 = i9;
                    int i19 = Integer.MAX_VALUE;
                    while (i18 != i10) {
                        int i20 = i18;
                        ᛵᲁᛶᲈ r10 = r22[i20];
                        BitSet bitSet4 = bitSet3;
                        int i21 = r10.ᛴᛱᛲᛵ(i17);
                        if (i21 < i19) {
                            i19 = i21;
                            r20 = r10;
                        }
                        i18 = i20 + i16;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    r22 = r13;
                    int i22 = r12.ᛸᛳᛱᛷ();
                    int i23 = i9;
                    int i24 = Integer.MIN_VALUE;
                    while (i23 != i10) {
                        ᛵᲁᛶᲈ r15 = r22[i23];
                        int i25 = i10;
                        int i26 = r15.ᲁᲈᲁᛶ(i22);
                        if (i26 > i24) {
                            i24 = i26;
                            r20 = r15;
                        }
                        i23 += i16;
                        i10 = i25;
                    }
                }
                r3 = r20;
                r4.ᲈᛶᛱᛳ(i14);
                ((int[]) r4.ᛲᛲᛸᲈ)[i14] = r3.ᲇᛸᛵᛶ;
            } else {
                bitSet = bitSet3;
                i10 = i10;
                r22 = r13;
                r3 = r22[i15];
            }
            r14.ᲇᛸᛵᛶ = r3;
            if (r26.ᲇᛸᛵᛶ == 1) {
                r5 = 0;
                ᲈᛵᲇᛶ(view, -1, false);
            } else {
                r5 = 0;
                ᲈᛵᲇᛶ(view, 0, false);
            }
            int i27 = this.ᲈᛶᛱᛳ;
            if (i27 == 1) {
                ᛸᛱᛲ(view, ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(r5, this.ᛵᲇᛴᲇ, this.ᲁᲈᛳᛸ, r5, ((ViewGroup.MarginLayoutParams) r14).width), ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(true, this.ᛲᛴᲁᛷ, this.ᛶᛲᲁᲀ, ᲇᛵᲀᛷ() + ᛵᛸᛵᛴ(), ((ViewGroup.MarginLayoutParams) r14).height));
            } else {
                ᛸᛱᛲ(view, ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(true, this.ᲁᛱᲇᛳ, this.ᲁᲈᛳᛸ, ᛶᲈᛸ() + ᲀᲈᛳᲁ(), ((ViewGroup.MarginLayoutParams) r14).width), ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(false, this.ᛵᲇᛴᲇ, this.ᛶᛲᲁᲀ, 0, ((ViewGroup.MarginLayoutParams) r14).height));
            }
            if (r26.ᲇᛸᛵᛶ == 1) {
                i5 = r3.ᛴᛱᛲᛵ(i12);
                i4 = r12.ᲇᛸᛵᛶ(view) + i5;
            } else {
                i4 = r3.ᲁᲈᲁᛶ(i12);
                i5 = i4 - r12.ᲇᛸᛵᛶ(view);
            }
            int i28 = r26.ᲇᛸᛵᛶ;
            ᛵᲁᛶᲈ r16 = r14.ᲇᛸᛵᛶ;
            if (i28 == 1) {
                r16.getClass();
                ᲇᛳᲀ r6 = (ᲇᛳᲀ) view.getLayoutParams();
                r6.ᲇᛸᛵᛶ = r16;
                ArrayList arrayList = r16.ᛶᛴᛵᲁ;
                arrayList.add(view);
                r16.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    r16.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                }
                if (r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r6.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
                    r16.ᛸᛲᛵᲁ = r16.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view) + r16.ᛸᛲᛵᲁ;
                }
            } else {
                r16.getClass();
                ᲇᛳᲀ r8 = (ᲇᛳᲀ) view.getLayoutParams();
                r8.ᲇᛸᛵᛶ = r16;
                ArrayList arrayList2 = r16.ᛶᛴᛵᲁ;
                arrayList2.add(0, view);
                r16.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    r16.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
                }
                if (r8.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r8.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
                    r16.ᛸᛲᛵᲁ = r16.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view) + r16.ᛸᛲᛵᲁ;
                }
            }
            boolean z3 = ᛴᲈᛱᲇ();
            ᛵᛴᛸᛴ r11 = this.ᲁᛵᲀᛵ;
            if (z3 && i27 == 1) {
                i7 = r11.ᛸᛳᛱᛷ() - (((i10 - 1) - r3.ᲇᛸᛵᛶ) * this.ᛵᲇᛴᲇ);
                i6 = i7 - r11.ᲇᛸᛵᛶ(view);
            } else {
                int i29 = (r3.ᲇᛸᛵᛶ * this.ᛵᲇᛴᲇ) + r11.ᛶᛲᲁᲀ();
                int i30 = r11.ᲇᛸᛵᛶ(view) + i29;
                i6 = i29;
                i7 = i30;
            }
            z2 = true;
            if (i27 == 1) {
                ᛵᛷᲇᛶ.ᛴᛸᲁᛷ(view, i6, i5, i7, i4);
            } else {
                ᛵᛷᲇᛶ.ᛴᛸᲁᛷ(view, i5, i6, i4, i7);
            }
            ᲇᛶᲀᛶ(r3, r7.ᲇᛸᛵᛶ, i2);
            r1 = r25;
            ᛲᛸᛱᲀ(r1, r7);
            if (r7.ᲁᲈᲁᛶ && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(r3.ᲇᛸᛵᛶ, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i10 = i10;
            r13 = r22;
        }
        if (!z2) {
            ᛲᛸᛱᲀ(r1, r7);
        }
        if (r7.ᲇᛸᛵᛶ == -1) {
            i3 = r12.ᛶᛲᲁᲀ() - ᲇᲇᛸᲁ(r12.ᛶᛲᲁᲀ());
        } else {
            i3 = ᛱᛴᛸ(r12.ᛸᛳᛱᛷ()) - r12.ᛸᛳᛱᛷ();
        }
        if (i3 > 0) {
            return Math.min(r26.ᲈᛵᲇᛶ, i3);
        }
        return 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᲇᲀᛵᛴ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        return ᛲᲈᛷᛳ(i, r2, r3);
    }

    public final int ᲇᲇᛸᲁ(int i) {
        int i2 = this.ᛵᛷᛶ[0].ᲁᲈᲁᛶ(i);
        for (int i3 = 1; i3 < this.ᲇᲈᛱᛵ; i3++) {
            int i4 = this.ᛵᛷᛶ[i3].ᲁᲈᲁᛶ(i);
            if (i4 < i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x002a A[SYNTHETIC] */
    public final View ᲈᛳᛴᲁ() {
        boolean z;
        boolean z2;
        int i = ᛸᛴᲈᛳ();
        int i2 = i - 1;
        int i3 = this.ᲇᲈᛱᛵ;
        BitSet bitSet = new BitSet(i3);
        bitSet.set(0, i3, true);
        byte b = (this.ᲈᛶᛱᛳ == 1 && ᛴᲈᛱᲇ()) ? (byte) 1 : (byte) -1;
        if (this.ᛶᛱᛳᛸ) {
            i = -1;
        } else {
            i2 = 0;
        }
        int i4 = i2 < i ? 1 : -1;
        while (i2 != i) {
            View view = ᛵᲇᛴᲇ(i2);
            ᲇᛳᲀ r8 = (ᲇᛳᲀ) view.getLayoutParams();
            boolean z3 = bitSet.get(r8.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ);
            ᛵᛴᛸᛴ r10 = this.ᛸᛳᛶᲁ;
            if (z3) {
                ᛵᲁᛶᲈ r9 = r8.ᲇᛸᛵᛶ;
                if (this.ᛶᛱᛳᛸ) {
                    int i5 = r9.ᲇᛲᛲᛳ;
                    if (i5 == Integer.MIN_VALUE) {
                        r9.ᛶᛴᛵᲁ();
                        i5 = r9.ᲇᛲᛲᛳ;
                    }
                    if (i5 < r10.ᛸᛳᛱᛷ()) {
                        ArrayList arrayList = r9.ᛶᛴᛵᲁ;
                        ((ᲇᛳᲀ) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return view;
                    }
                } else {
                    int i6 = r9.ᲈᛵᲇᛶ;
                    ArrayList arrayList2 = r9.ᛶᛴᛵᲁ;
                    if (i6 == Integer.MIN_VALUE) {
                        View view2 = (View) arrayList2.get(0);
                        ᲇᛳᲀ r12 = (ᲇᛳᲀ) view2.getLayoutParams();
                        r9.ᲈᛵᲇᛶ = r9.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view2);
                        r12.getClass();
                        i6 = r9.ᲈᛵᲇᛶ;
                    }
                    if (i6 > r10.ᛶᛲᲁᲀ()) {
                        ((ᲇᛳᲀ) ((View) arrayList2.get(0)).getLayoutParams()).getClass();
                        return view;
                    }
                }
                bitSet.clear(r8.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ);
            }
            i2 += i4;
            if (i2 != i) {
                View view3 = ᛵᲇᛴᲇ(i2);
                if (this.ᛶᛱᛳᛸ) {
                    int i7 = r10.ᛸᛲᛵᲁ(view);
                    int i8 = r10.ᛸᛲᛵᲁ(view3);
                    if (i7 >= i8) {
                        if (i7 == i8) {
                            if (r8.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ - ((ᲇᛳᲀ) view3.getLayoutParams()).ᲇᛸᛵᛶ.ᲇᛸᛵᛶ < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return view;
                }
                int i9 = r10.ᛲᛲᛸᲈ(view);
                int i10 = r10.ᛲᛲᛸᲈ(view3);
                if (i9 <= i10) {
                    if (i9 == i10) {
                        if (r8.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ - ((ᲇᛳᲀ) view3.getLayoutParams()).ᲇᛸᛵᛶ.ᲇᛸᛵᛶ < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return view;
            }
        }
        return null;
    }

    public final int ᲈᛳᲇᛸ(ᲈᛱᲁᛵ r9) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        boolean z = !this.ᲁᛱᲀᲈ;
        return ᛲᛸᛸᛲ.ᛲᛲᛸᲈ(r9, this.ᛸᛳᛶᲁ, ᛵᛸᲈᲀ(z), ᛴᛴᛷᛸ(z), this, this.ᲁᛱᲀᲈ, this.ᛶᛱᛳᛸ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲈᛴᛸᲀ(int i, int i2) {
        ᲇᛷᛸᛴ(i, i2, 2);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᲈᛶᛱᛳ(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ᲇᛳᲀ((ViewGroup.MarginLayoutParams) layoutParams) : new ᲇᛳᲀ(layoutParams);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲈᛸᲇᛴ(Rect rect, int i, int i2) {
        int i3;
        int i4;
        int i5 = ᛶᲈᛸ() + ᲀᲈᛳᲁ();
        int i6 = ᲇᛵᲀᛷ() + ᛵᛸᛵᛴ();
        int i7 = this.ᲈᛶᛱᛳ;
        int i8 = this.ᲇᲈᛱᛵ;
        if (i7 == 1) {
            int iHeight = rect.height() + i6;
            ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            i4 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i2, iHeight, r0.getMinimumHeight());
            i3 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i, (this.ᛵᲇᛴᲇ * i8) + i5, this.ᲈᛵᲇᛶ.getMinimumWidth());
        } else {
            int iWidth = rect.width() + i5;
            ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
            WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            i3 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i, iWidth, r1.getMinimumWidth());
            i4 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i2, (this.ᛵᲇᛴᲇ * i8) + i6, this.ᲈᛵᲇᛶ.getMinimumHeight());
        }
        this.ᲈᛵᲇᛶ.setMeasuredDimension(i3, i4);
    }

    public final void ᲈᲇᛳᛴ(int i, ᲈᛱᲁᛵ r6) {
        int i2;
        int i3;
        if (i > 0) {
            i2 = ᛴᛲᲈᲇ();
            i3 = 1;
        } else {
            i2 = ᛶᛶᛴᛶ();
            i3 = -1;
        }
        ᛱᛵᛷᲁ r3 = this.ᛸᛴᲈᛳ;
        r3.ᛶᛴᛵᲁ = true;
        ᲀᲇᛲᛱ(i2, r6);
        ᲁᲀᲈᛳ(i3);
        r3.ᲇᛲᛲᛳ = i2 + r3.ᛸᛲᛵᲁ;
        r3.ᲈᛵᲇᛶ = Math.abs(i);
    }
}
