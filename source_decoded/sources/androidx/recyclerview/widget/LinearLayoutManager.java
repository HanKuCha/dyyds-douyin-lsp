package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import yyds.ᛱᛴᲇᛷ;
import yyds.ᛱᛶᛴᛷ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᲀᛳᛷ;
import yyds.ᛲᛸᛸᛲ;
import yyds.ᛳᛵᲁᲈ;
import yyds.ᛴᛲᲈᲇ;
import yyds.ᛴᛵᛸᛲ;
import yyds.ᛴᲁᛲᛱ;
import yyds.ᛵᛴᛸᛴ;
import yyds.ᛵᛷᲇᛶ;
import yyds.ᛵᛸᲈᲀ;
import yyds.ᛵᲈᛶᲀ;
import yyds.ᛶᲇᛸᛵ;
import yyds.ᛷᛱᛴᛲ;
import yyds.ᛸᛳᛸᲁ;
import yyds.ᲁᛴᛸᛱ;
import yyds.ᲇᛱᲀᲇ;
import yyds.ᲈᛱᲁᛵ;
import yyds.ᲈᲁᲀᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class LinearLayoutManager extends ᛵᛷᲇᛶ implements ᛷᛱᛴᛲ {
    public final int[] ᛱᛸᛷᛸ;
    public final ᛵᲈᛶᲀ ᛲᲀᛳᛶ;
    public ᛴᛵᛸᛲ ᛳᲈᲁᛲ;
    public ᛸᛳᛸᲁ ᛵᛷᛶ;
    public boolean ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public ᛵᛴᛸᛴ ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public final ᛱᲀᛳᛷ ᲁᛵᛵᛶ;
    public boolean ᲁᛵᲀᛵ;
    public final byte ᲇᲀᛴᛸ;
    public int ᲇᲈᛱᛵ;
    public int ᲇᲈᛷᲈ;
    public final boolean ᲈᛴᛱᲇ;
    public final boolean ᲈᛶᛱᛳ;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.ᲇᲈᛱᛵ = 1;
        this.ᲈᛶᛱᛳ = false;
        this.ᛵᲇᛴᲇ = false;
        this.ᛸᛴᲈᛳ = false;
        this.ᲈᛴᛱᲇ = true;
        this.ᛶᛱᛳᛸ = -1;
        this.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        this.ᛳᲈᲁᛲ = null;
        this.ᛲᲀᛳᛶ = new ᛵᲈᛶᲀ();
        this.ᲁᛵᛵᛶ = new ᛱᲀᛳᛷ();
        this.ᲇᲀᛴᛸ = (byte) 2;
        this.ᛱᛸᛷᛸ = new int[2];
        ᛱᛴᲇᛷ r3 = ᛵᛷᲇᛶ.ᛷᲀᛴᛱ(context, attributeSet, i, i2);
        ᲀᲇᛲᛱ(r3.ᛶᛴᛵᲁ);
        boolean z = r3.ᲇᛲᛲᛳ;
        ᲇᛲᛲᛳ(null);
        if (z != this.ᲈᛶᛱᛳ) {
            this.ᲈᛶᛱᛳ = z;
            ᛸᛸᛶᲈ();
        }
        ᲇᛶᲀᛶ(r3.ᛸᛲᛵᲁ);
    }

    public final void ᛱᛳᛷᛶ(int i, int i2) {
        this.ᛵᛷᛶ.ᲇᛲᛲᛳ = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() - i2;
        ᛸᛳᛸᲁ r0 = this.ᛵᛷᛶ;
        r0.ᲇᛸᛵᛶ = this.ᛵᲇᛴᲇ ? -1 : 1;
        r0.ᛸᛲᛵᲁ = i;
        r0.ᛴᛱᛲᛵ = 1;
        r0.ᲈᛵᲇᛶ = i2;
        r0.ᛲᛲᛸᲈ = Integer.MIN_VALUE;
    }

    public final View ᛱᛴᛸ(int i, int i2) {
        int i3;
        int i4;
        ᛶᛴᛵᛷ();
        if (i2 <= i && i2 >= i) {
            return ᛵᲇᛴᲇ(i);
        }
        if (this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(ᛵᲇᛴᲇ(i)) < this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.ᲇᲈᛱᛵ == 0 ? this.ᲇᛲᛲᛳ.ᲈᛴᛱᲇ(i, i2, i3, i4) : this.ᛸᛲᛵᲁ.ᲈᛴᛱᲇ(i, i2, i3, i4);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public boolean ᛱᲀᛲᲀ(int i, Bundle bundle) {
        int iMin;
        if (super.ᛱᲀᛲᲀ(i, bundle)) {
            return true;
        }
        if (i == 16908343 && bundle != null) {
            if (this.ᲇᲈᛱᛵ == 1) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i2 < 0) {
                    return false;
                }
                ᛶᲇᛸᛵ r5 = this.ᲈᛵᲇᛶ;
                iMin = Math.min(i2, ᛵᛱᛲᛴ(r5.ᲁᲈᲁᛶ, r5.ᛱᲀᛲᲀ) - 1);
            } else {
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                ᛶᲇᛸᛵ r6 = this.ᲈᛵᲇᛶ;
                iMin = Math.min(i3, ᛶᛱᛳᛸ(r6.ᲁᲈᲁᛶ, r6.ᛱᲀᛲᲀ) - 1);
            }
            if (iMin >= 0) {
                ᲁᲀᲈᛳ(iMin, 0);
                return true;
            }
        }
        return false;
    }

    public final int ᛲᛱᛴᛸ(ᛴᲁᛲᛱ r8, ᛸᛳᛸᲁ r9, ᲈᛱᲁᛵ r10, boolean z) {
        int i;
        int i2 = r9.ᲇᛲᛲᛳ;
        int i3 = r9.ᛲᛲᛸᲈ;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                r9.ᛲᛲᛸᲈ = i3 + i2;
            }
            ᛷᛴᲀᲈ(r8, r9);
        }
        int i4 = r9.ᲇᛲᛲᛳ + r9.ᲁᲈᲁᛶ;
        while (true) {
            if ((!r9.ᲁᲈᛳᛸ && i4 <= 0) || (i = r9.ᛸᛲᛵᲁ) < 0 || i >= r10.ᲈᛵᲇᛶ()) {
                break;
            }
            ᛱᲀᛳᛷ r3 = this.ᲁᛵᛵᛶ;
            r3.ᛶᛴᛵᲁ = 0;
            r3.ᲈᛵᲇᛶ = false;
            r3.ᲇᛲᛲᛳ = false;
            r3.ᛸᛲᛵᲁ = false;
            ᲈᲇᛳᛴ(r8, r10, r9, r3);
            if (!r3.ᲈᛵᲇᛶ) {
                int i5 = r9.ᲈᛵᲇᛶ;
                int i6 = r3.ᛶᛴᛵᲁ;
                r9.ᲈᛵᲇᛶ = (r9.ᛴᛱᛲᛵ * i6) + i5;
                if (!r3.ᲇᛲᛲᛳ || r9.ᛷᲈᛸᲀ != null || !r10.ᛲᛲᛸᲈ) {
                    r9.ᲇᛲᛲᛳ -= i6;
                    i4 -= i6;
                }
                int i7 = r9.ᛲᛲᛸᲈ;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    r9.ᛲᛲᛸᲈ = i8;
                    int i9 = r9.ᲇᛲᛲᛳ;
                    if (i9 < 0) {
                        r9.ᛲᛲᛸᲈ = i8 + i9;
                    }
                    ᛷᛴᲀᲈ(r8, r9);
                }
                if (z && r3.ᛸᛲᛵᲁ) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - r9.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᛲᛱᲀ(Parcelable parcelable) {
        if (parcelable instanceof ᛴᛵᛸᛲ) {
            ᛴᛵᛸᛲ r3 = (ᛴᛵᛸᛲ) parcelable;
            this.ᛳᲈᲁᛲ = r3;
            if (this.ᛶᛱᛳᛸ != -1) {
                r3.ᛴᛱᛲᛵ = -1;
            }
            ᛸᛸᛶᲈ();
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᛲᛴᲁᛷ(ᲈᛱᲁᛵ r1) {
        return ᛴᛴᛷᛸ(r1);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᛶᲀᲀ(int i) {
        this.ᛶᛱᛳᛸ = i;
        this.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        ᛴᛵᛸᛲ r2 = this.ᛳᲈᲁᛲ;
        if (r2 != null) {
            r2.ᛴᛱᛲᛵ = -1;
        }
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᛲᛸᛱᛷ(int i, ᛴᲁᛲᛱ r4, ᲈᛱᲁᛵ r5) {
        if (this.ᲇᲈᛱᛵ == 1) {
            return 0;
        }
        return ᛲᲈᛷᛳ(i, r4, r5);
    }

    public void ᛲᛸᛱᲀ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2, ᛵᲈᛶᲀ r3, int i) {
    }

    public final int ᛲᲈᛷᛳ(int i, ᛴᲁᛲᛱ r7, ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() != 0 && i != 0) {
            ᛶᛴᛵᛷ();
            this.ᛵᛷᛶ.ᛶᛴᛵᲁ = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            ᛸᛳᛶ(i2, iAbs, true, r8);
            ᛸᛳᛸᲁ r2 = this.ᛵᛷᛶ;
            int i3 = ᛲᛱᛴᛸ(r7, r2, r8, false) + r2.ᛲᛲᛸᲈ;
            if (i3 >= 0) {
                if (iAbs > i3) {
                    i = i2 * i3;
                }
                this.ᛸᛳᛶᲁ.ᛵᛷᛶ(-i);
                this.ᛵᛷᛶ.ᲀᛵᛵᲁ = i;
                return i;
            }
        }
        return 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛳᛱᲈᛳ(AccessibilityEvent accessibilityEvent) {
        super.ᛳᛱᲈᛳ(accessibilityEvent);
        if (ᛸᛴᲈᛳ() > 0) {
            View view = ᲇᲇᛸᲁ(0, ᛸᛴᲈᛳ(), false);
            accessibilityEvent.setFromIndex(view == null ? -1 : ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view));
            View view2 = ᲇᲇᛸᲁ(ᛸᛴᲈᛳ() - 1, -1, false);
            accessibilityEvent.setToIndex(view2 != null ? ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2) : -1);
        }
    }

    public final View ᛳᛴᛴᛴ() {
        return ᛵᲇᛴᲇ(this.ᛵᲇᛴᲇ ? ᛸᛴᲈᛳ() - 1 : 0);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛳᛷᲀᛵ() {
        if (this.ᛶᛲᲁᲀ != 1073741824 && this.ᲁᲈᛳᛸ != 1073741824) {
            int i = ᛸᛴᲈᛳ();
            for (int i2 = 0; i2 < i; i2++) {
                ViewGroup.LayoutParams layoutParams = ᛵᲇᛴᲇ(i2).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final View ᛴᛲᲈᲇ(boolean z) {
        return this.ᛵᲇᛴᲇ ? ᲇᲇᛸᲁ(ᛸᛴᲈᛳ() - 1, -1, z) : ᲇᲇᛸᲁ(0, ᛸᛴᲈᛳ(), z);
    }

    public final int ᛴᛴᛷᛸ(ᲈᛱᲁᛵ r7) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        ᛶᛴᛵᛷ();
        ᛵᛴᛸᛴ r1 = this.ᛸᛳᛶᲁ;
        boolean z = !this.ᲈᛴᛱᲇ;
        return ᛲᛸᛸᛲ.ᲁᲈᲁᛶ(r7, r1, ᛴᛲᲈᲇ(z), ᛶᛶᛴᛶ(z), this, this.ᲈᛴᛱᲇ);
    }

    public void ᛴᲀᛵᲈ(ᲈᛱᲁᛵ r1, ᛸᛳᛸᲁ r2, ᲇᛱᲀᲇ r3) {
        int i = r2.ᛸᛲᛵᲁ;
        if (i < 0 || i >= r1.ᲈᛵᲇᛶ()) {
            return;
        }
        r3.ᛶᛴᛵᲁ(i, Math.max(0, r2.ᛲᛲᛸᲈ));
    }

    public final int ᛴᲈᛱᲇ(int i, ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4, boolean z) {
        int i2;
        int i3 = i - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -ᛲᲈᛷᛳ(i3, r3, r4);
        int i5 = i + i4;
        if (!z || (i2 = i5 - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ()) <= 0) {
            return i4;
        }
        this.ᛸᛳᛶᲁ.ᛵᛷᛶ(-i2);
        return i4 - i2;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public boolean ᛵᛳᛲᛴ() {
        return this.ᛳᲈᲁᛲ == null && this.ᲁᛵᲀᛵ == this.ᛸᛴᲈᛳ;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final View ᛵᛷᛶ(int i) {
        int i2 = ᛸᛴᲈᛳ();
        if (i2 == 0) {
            return null;
        }
        int i3 = i - ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(0));
        if (i3 >= 0 && i3 < i2) {
            View view = ᛵᲇᛴᲇ(i3);
            if (ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) == i) {
                return view;
            }
        }
        return super.ᛵᛷᛶ(i);
    }

    public final int ᛵᛸᲈᲀ(int i) {
        if (i == 1) {
            return (this.ᲇᲈᛱᛵ != 1 && ᲁᛵᛷᛳ()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.ᲇᲈᛱᛵ != 1 && ᲁᛵᛷᛳ()) ? -1 : 1;
        }
        if (i == 17) {
            return this.ᲇᲈᛱᛵ == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.ᲇᲈᛱᛵ == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.ᲇᲈᛱᛵ == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.ᲇᲈᛱᛵ == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛶᛲᲁᲀ(ᲈᛱᲁᛵ r1) {
        return ᲈᛳᲇᛸ(r1);
    }

    public final void ᛶᛴᛵᛷ() {
        if (this.ᛵᛷᛶ == null) {
            ᛸᛳᛸᲁ r0 = new ᛸᛳᛸᲁ();
            r0.ᛶᛴᛵᲁ = true;
            r0.ᲁᲈᲁᛶ = 0;
            r0.ᛸᛳᛱᛷ = 0;
            r0.ᛷᲈᛸᲀ = null;
            this.ᛵᛷᛶ = r0;
        }
    }

    @Override // yyds.ᛷᛱᛴᛲ
    public final PointF ᛶᛴᛵᲁ(int i) {
        if (ᛸᛴᲈᛳ() == 0) {
            return null;
        }
        int i2 = (i < ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(0))) != this.ᛵᲇᛴᲇ ? -1 : 1;
        return this.ᲇᲈᛱᛵ == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final Parcelable ᛶᛵᛵᛷ() {
        ᛴᛵᛸᛲ r0 = this.ᛳᲈᲁᛲ;
        if (r0 != null) {
            ᛴᛵᛸᛲ r3 = new ᛴᛵᛸᛲ();
            r3.ᛴᛱᛲᛵ = r0.ᛴᛱᛲᛵ;
            r3.ᛲᛲᛸᲈ = r0.ᛲᛲᛸᲈ;
            r3.ᲁᲈᲁᛶ = r0.ᲁᲈᲁᛶ;
            return r3;
        }
        ᛴᛵᛸᛲ r1 = new ᛴᛵᛸᛲ();
        if (ᛸᛴᲈᛳ() <= 0) {
            r1.ᛴᛱᛲᛵ = -1;
            return r1;
        }
        ᛶᛴᛵᛷ();
        boolean z = this.ᲁᛵᲀᛵ ^ this.ᛵᲇᛴᲇ;
        r1.ᲁᲈᲁᛶ = z;
        if (z) {
            View view = ᛸᛱᛲ();
            r1.ᛲᛲᛸᲈ = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() - this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view);
            r1.ᛴᛱᛲᛵ = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
            return r1;
        }
        View view2 = ᛳᛴᛴᛴ();
        r1.ᛴᛱᛲᛵ = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2);
        r1.ᛲᛲᛸᲈ = this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view2) - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        return r1;
    }

    public final View ᛶᛶᛴᛶ(boolean z) {
        return this.ᛵᲇᛴᲇ ? ᲇᲇᛸᲁ(0, ᛸᛴᲈᛳ(), z) : ᲇᲇᛸᲁ(ᛸᛴᲈᛳ() - 1, -1, z);
    }

    public final void ᛶᲈᛴ() {
        if (this.ᲇᲈᛱᛵ == 1 || !ᲁᛵᛷᛳ()) {
            this.ᛵᲇᛴᲇ = this.ᲈᛶᛱᛳ;
        } else {
            this.ᛵᲇᛴᲇ = !this.ᲈᛶᛱᛳ;
        }
    }

    public final void ᛷᛴᲀᲈ(ᛴᲁᛲᛱ r6, ᛸᛳᛸᲁ r7) {
        if (!r7.ᛶᛴᛵᲁ || r7.ᲁᲈᛳᛸ) {
            return;
        }
        int i = r7.ᛲᛲᛸᲈ;
        int i2 = r7.ᛸᛳᛱᛷ;
        if (r7.ᛴᛱᛲᛵ == -1) {
            int i3 = ᛸᛴᲈᛳ();
            if (i >= 0) {
                int i4 = (this.ᛸᛳᛶᲁ.ᲁᲈᲁᛶ() - i) + i2;
                if (this.ᛵᲇᛴᲇ) {
                    for (int i5 = 0; i5 < i3; i5++) {
                        View view = ᛵᲇᛴᲇ(i5);
                        if (this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view) < i4 || this.ᛸᛳᛶᲁ.ᲇᲈᛱᛵ(view) < i4) {
                            ᲁᛲᲈᛶ(r6, 0, i5);
                            return;
                        }
                    }
                    return;
                }
                int i6 = i3 - 1;
                for (int i7 = i6; i7 >= 0; i7--) {
                    View view2 = ᛵᲇᛴᲇ(i7);
                    if (this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view2) < i4 || this.ᛸᛳᛶᲁ.ᲇᲈᛱᛵ(view2) < i4) {
                        ᲁᛲᲈᛶ(r6, i6, i7);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i >= 0) {
            int i8 = i - i2;
            int i9 = ᛸᛴᲈᛳ();
            if (!this.ᛵᲇᛴᲇ) {
                for (int i10 = 0; i10 < i9; i10++) {
                    View view3 = ᛵᲇᛴᲇ(i10);
                    if (this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view3) > i8 || this.ᛸᛳᛶᲁ.ᛲᛴᲁᛷ(view3) > i8) {
                        ᲁᛲᲈᛶ(r6, 0, i10);
                        return;
                    }
                }
                return;
            }
            int i11 = i9 - 1;
            for (int i12 = i11; i12 >= 0; i12--) {
                View view4 = ᛵᲇᛴᲇ(i12);
                if (this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view4) > i8 || this.ᛸᛳᛶᲁ.ᛲᛴᲁᛷ(view4) > i8) {
                    ᲁᛲᲈᛶ(r6, i11, i12);
                    return;
                }
            }
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public void ᛷᲀᛸᛶ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2, ᛴᛲᲈᲇ r3) {
        super.ᛷᲀᛸᛶ(r1, r2, r3);
        ᛱᛶᛴᛷ r0 = this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ;
        if (r0 == null || r0.ᛶᛴᛵᲁ() <= 0) {
            return;
        }
        r3.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᛷᲈᛸᲀ(ᲈᛱᲁᛵ r1) {
        return ᲇᛸᛶᲈ(r1);
    }

    public final View ᛸᛱᛲ() {
        return ᛵᲇᛴᲇ(this.ᛵᲇᛴᲇ ? 0 : ᛸᛴᲈᛳ() - 1);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛸᛲᛵᲁ() {
        return this.ᲇᲈᛱᛵ == 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᛳᛱᛷ(int i, ᲇᛱᲀᲇ r7) {
        boolean z;
        int i2;
        ᛴᛵᛸᛲ r0 = this.ᛳᲈᲁᛲ;
        if (r0 == null || (i2 = r0.ᛴᛱᛲᛵ) < 0) {
            ᛶᲈᛴ();
            z = this.ᛵᲇᛴᲇ;
            i2 = this.ᛶᛱᛳᛸ;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = r0.ᲁᲈᲁᛶ;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.ᲇᲀᛴᛸ && i2 >= 0 && i2 < i; i4++) {
            r7.ᛶᛴᛵᲁ(i2, 0);
            i2 += i3;
        }
    }

    public final void ᛸᛳᛶ(int i, int i2, boolean z, ᲈᛱᲁᛵ r9) {
        int i3;
        int i4;
        this.ᛵᛷᛶ.ᲁᲈᛳᛸ = this.ᛸᛳᛶᲁ.ᛷᲈᛸᲀ() == 0 && this.ᛸᛳᛶᲁ.ᲁᲈᲁᛶ() == 0;
        this.ᛵᛷᛶ.ᛴᛱᛲᛵ = i;
        int[] iArr = this.ᛱᛸᛷᛸ;
        iArr[0] = 0;
        iArr[1] = 0;
        int i5 = r9.ᛶᛴᛵᲁ != -1 ? this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ() : 0;
        if (this.ᛵᛷᛶ.ᛴᛱᛲᛵ == -1) {
            i3 = 0;
        } else {
            i3 = i5;
            i5 = 0;
        }
        iArr[0] = i5;
        iArr[1] = i3;
        int iMax = Math.max(0, i5);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        ᛸᛳᛸᲁ r6 = this.ᛵᛷᛶ;
        int i6 = z2 ? iMax2 : iMax;
        r6.ᲁᲈᲁᛶ = i6;
        if (!z2) {
            iMax = iMax2;
        }
        r6.ᛸᛳᛱᛷ = iMax;
        if (z2) {
            r6.ᲁᲈᲁᛶ = this.ᛸᛳᛶᲁ.ᲀᛵᛵᲁ() + i6;
            View view = ᛸᛱᛲ();
            ᛸᛳᛸᲁ r10 = this.ᛵᛷᛶ;
            r10.ᲇᛸᛵᛶ = this.ᛵᲇᛴᲇ ? -1 : 1;
            int i7 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
            ᛸᛳᛸᲁ r1 = this.ᛵᛷᛶ;
            r10.ᛸᛲᛵᲁ = i7 + r1.ᲇᛸᛵᛶ;
            r1.ᲈᛵᲇᛶ = this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view);
            i4 = this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view) - this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
        } else {
            View view2 = ᛳᛴᛴᛴ();
            ᛸᛳᛸᲁ r11 = this.ᛵᛷᛶ;
            r11.ᲁᲈᲁᛶ = this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ() + r11.ᲁᲈᲁᛶ;
            ᛸᛳᛸᲁ r12 = this.ᛵᛷᛶ;
            r12.ᲇᛸᛵᛶ = this.ᛵᲇᛴᲇ ? 1 : -1;
            int i8 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2);
            ᛸᛳᛸᲁ r2 = this.ᛵᛷᛶ;
            r12.ᛸᛲᛵᲁ = i8 + r2.ᲇᛸᛵᛶ;
            r2.ᲈᛵᲇᛶ = this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view2);
            i4 = (-this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view2)) + this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        }
        ᛸᛳᛸᲁ r5 = this.ᛵᛷᛶ;
        r5.ᲇᛲᛲᛳ = i2;
        if (z) {
            r5.ᲇᛲᛲᛳ = i2 - i4;
        }
        r5.ᛲᛲᛸᲈ = i4;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x0237  */
    /* JADX WARN: Code duplicated, block: B:138:0x023e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0244  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:96:0x0196  */
    /* JADX WARN: Code duplicated, block: B:98:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v15 */
    @Override // yyds.ᛵᛷᲇᛶ
    public void ᛸᲀᲇᛲ(ᛴᲁᛲᛱ r18, ᲈᛱᲁᛵ r19) {
        View focusedChild;
        int i;
        ᛶᲇᛸᛵ r3;
        View focusedChild2;
        boolean z;
        boolean z2;
        View view;
        ᲈᲁᲀᲀ r8;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ?? r4;
        List list;
        int i7;
        int i8;
        int i9;
        int i10;
        View view2;
        int i11;
        int i12;
        int i13;
        int i14 = -1;
        if (!(this.ᛳᲈᲁᛲ == null && this.ᛶᛱᛳᛸ == -1) && r19.ᲈᛵᲇᛶ() == 0) {
            ᛵᛵᛴ(r18);
            return;
        }
        ᛴᛵᛸᛲ r5 = this.ᛳᲈᲁᛲ;
        if (r5 != null && (i13 = r5.ᛴᛱᛲᛵ) >= 0) {
            this.ᛶᛱᛳᛸ = i13;
        }
        ᛶᛴᛵᛷ();
        boolean z3 = false;
        this.ᛵᛷᛶ.ᛶᛴᛵᲁ = false;
        ᛶᲈᛴ();
        ᛶᲇᛸᛵ r6 = this.ᲈᛵᲇᛶ;
        if (r6 == null || (focusedChild = r6.getFocusedChild()) == null || this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.contains(focusedChild)) {
            focusedChild = null;
        }
        ᛵᲈᛶᲀ r7 = this.ᛲᲀᛳᛶ;
        if (!r7.ᲇᛸᛵᛶ || this.ᛶᛱᛳᛸ != -1 || this.ᛳᲈᲁᛲ != null) {
            r7.ᲇᛲᛲᛳ();
            r7.ᛸᛲᛵᲁ = this.ᛵᲇᛴᲇ ^ this.ᛸᛴᲈᛳ;
            if (r19.ᛲᛲᛸᲈ || (i2 = this.ᛶᛱᛳᛸ) == -1) {
                if (ᛸᛴᲈᛳ() == 0) {
                    r7.ᛶᛴᛵᲁ();
                    if (this.ᛸᛴᲈᛳ) {
                        i = r19.ᲈᛵᲇᛶ() - 1;
                    } else {
                        i = 0;
                    }
                    r7.ᲈᛵᲇᛶ = i;
                } else {
                    r3 = this.ᲈᛵᲇᛶ;
                    if (r3 != null || (focusedChild2 = r3.getFocusedChild()) == null || this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        r8 = (ᲈᲁᲀᲀ) focusedChild2.getLayoutParams();
                        if (!r8.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r8.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ() < 0 || r8.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ() >= r19.ᲈᛵᲇᛶ()) {
                            z = this.ᲁᛵᲀᛵ;
                            z2 = this.ᛸᛴᲈᛳ;
                            if (z == z2 || (view = ᲇᛷᛸᛴ(r18, r19, r7.ᛸᛲᛵᲁ, z2)) == null) {
                                r7.ᛶᛴᛵᲁ();
                                if (this.ᛸᛴᲈᛳ) {
                                    i = r19.ᲈᛵᲇᛶ() - 1;
                                } else {
                                    i = 0;
                                }
                                r7.ᲈᛵᲇᛶ = i;
                            } else {
                                int i15 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
                                boolean z4 = r7.ᛸᛲᛵᲁ;
                                ᛵᛴᛸᛴ r12 = r7.ᛶᛴᛵᲁ;
                                if (z4) {
                                    int i16 = r12.ᛸᛲᛵᲁ(view);
                                    ᛵᛴᛸᛴ r13 = r7.ᛶᛴᛵᲁ;
                                    r7.ᲇᛲᛲᛳ = (Integer.MIN_VALUE == r13.ᛶᛴᛵᲁ ? 0 : r13.ᲁᛱᲇᛳ() - r13.ᛶᛴᛵᲁ) + i16;
                                } else {
                                    r7.ᲇᛲᛲᛳ = r12.ᛲᛲᛸᲈ(view);
                                }
                                r7.ᲈᛵᲇᛶ = i15;
                                if (!r19.ᛲᛲᛸᲈ && ᛵᛳᛲᛴ()) {
                                    int i17 = this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view);
                                    int i18 = this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view);
                                    int i19 = this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
                                    int i20 = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
                                    boolean z5 = i18 <= i19 && i17 < i19;
                                    boolean z6 = i17 >= i20 && i18 > i20;
                                    if (z5 || z6) {
                                        if (r7.ᛸᛲᛵᲁ) {
                                            i19 = i20;
                                        }
                                        r7.ᲇᛲᛲᛳ = i19;
                                    }
                                }
                            }
                        } else {
                            r7.ᲈᛵᲇᛶ(focusedChild2, ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(focusedChild2));
                        }
                    } else {
                        z = this.ᲁᛵᲀᛵ;
                        z2 = this.ᛸᛴᲈᛳ;
                        if (z == z2) {
                            r7.ᛶᛴᛵᲁ();
                            if (this.ᛸᛴᲈᛳ) {
                                i = r19.ᲈᛵᲇᛶ() - 1;
                            } else {
                                i = 0;
                            }
                            r7.ᲈᛵᲇᛶ = i;
                        } else {
                            r7.ᛶᛴᛵᲁ();
                            if (this.ᛸᛴᲈᛳ) {
                                i = r19.ᲈᛵᲇᛶ() - 1;
                            } else {
                                i = 0;
                            }
                            r7.ᲈᛵᲇᛶ = i;
                        }
                    }
                }
            } else if (i2 < 0 || i2 >= r19.ᲈᛵᲇᛶ()) {
                this.ᛶᛱᛳᛸ = -1;
                this.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
                if (ᛸᛴᲈᛳ() == 0) {
                    r7.ᛶᛴᛵᲁ();
                    if (this.ᛸᛴᲈᛳ) {
                        i = r19.ᲈᛵᲇᛶ() - 1;
                    } else {
                        i = 0;
                    }
                    r7.ᲈᛵᲇᛶ = i;
                } else {
                    r3 = this.ᲈᛵᲇᛶ;
                    if (r3 != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        r8 = (ᲈᲁᲀᲀ) focusedChild2.getLayoutParams();
                        if (r8.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ()) {
                            z = this.ᲁᛵᲀᛵ;
                            z2 = this.ᛸᛴᲈᛳ;
                            if (z == z2) {
                                r7.ᛶᛴᛵᲁ();
                                if (this.ᛸᛴᲈᛳ) {
                                    i = r19.ᲈᛵᲇᛶ() - 1;
                                } else {
                                    i = 0;
                                }
                                r7.ᲈᛵᲇᛶ = i;
                            } else {
                                r7.ᛶᛴᛵᲁ();
                                if (this.ᛸᛴᲈᛳ) {
                                    i = r19.ᲈᛵᲇᛶ() - 1;
                                } else {
                                    i = 0;
                                }
                                r7.ᲈᛵᲇᛶ = i;
                            }
                        } else {
                            z = this.ᲁᛵᲀᛵ;
                            z2 = this.ᛸᛴᲈᛳ;
                            if (z == z2) {
                                r7.ᛶᛴᛵᲁ();
                                if (this.ᛸᛴᲈᛳ) {
                                    i = r19.ᲈᛵᲇᛶ() - 1;
                                } else {
                                    i = 0;
                                }
                                r7.ᲈᛵᲇᛶ = i;
                            } else {
                                r7.ᛶᛴᛵᲁ();
                                if (this.ᛸᛴᲈᛳ) {
                                    i = r19.ᲈᛵᲇᛶ() - 1;
                                } else {
                                    i = 0;
                                }
                                r7.ᲈᛵᲇᛶ = i;
                            }
                        }
                    } else {
                        z = this.ᲁᛵᲀᛵ;
                        z2 = this.ᛸᛴᲈᛳ;
                        if (z == z2) {
                            r7.ᛶᛴᛵᲁ();
                            if (this.ᛸᛴᲈᛳ) {
                                i = r19.ᲈᛵᲇᛶ() - 1;
                            } else {
                                i = 0;
                            }
                            r7.ᲈᛵᲇᛶ = i;
                        } else {
                            r7.ᛶᛴᛵᲁ();
                            if (this.ᛸᛴᲈᛳ) {
                                i = r19.ᲈᛵᲇᛶ() - 1;
                            } else {
                                i = 0;
                            }
                            r7.ᲈᛵᲇᛶ = i;
                        }
                    }
                }
            } else {
                int i21 = this.ᛶᛱᛳᛸ;
                r7.ᲈᛵᲇᛶ = i21;
                ᛴᛵᛸᛲ r9 = this.ᛳᲈᲁᛲ;
                if (r9 != null && r9.ᛴᛱᛲᛵ >= 0) {
                    boolean z7 = r9.ᲁᲈᲁᛶ;
                    r7.ᛸᛲᛵᲁ = z7;
                    ᛵᛴᛸᛴ r10 = this.ᛸᛳᛶᲁ;
                    if (z7) {
                        r7.ᲇᛲᛲᛳ = r10.ᛸᛳᛱᛷ() - this.ᛳᲈᲁᛲ.ᛲᛲᛸᲈ;
                    } else {
                        r7.ᲇᛲᛲᛳ = r10.ᛶᛲᲁᲀ() + this.ᛳᲈᲁᛲ.ᛲᛲᛸᲈ;
                    }
                } else if (this.ᲇᲈᛷᲈ == Integer.MIN_VALUE) {
                    View view3 = ᛵᛷᛶ(i21);
                    if (view3 == null) {
                        if (ᛸᛴᲈᛳ() > 0) {
                            r7.ᛸᛲᛵᲁ = (this.ᛶᛱᛳᛸ < ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(0))) == this.ᛵᲇᛴᲇ;
                        }
                        r7.ᛶᛴᛵᲁ();
                    } else if (this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view3) > this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ()) {
                        r7.ᛶᛴᛵᲁ();
                    } else {
                        int i22 = this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view3) - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
                        ᛵᛴᛸᛴ r11 = this.ᛸᛳᛶᲁ;
                        if (i22 < 0) {
                            r7.ᲇᛲᛲᛳ = r11.ᛶᛲᲁᲀ();
                            r7.ᛸᛲᛵᲁ = false;
                        } else if (r11.ᛸᛳᛱᛷ() - this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view3) < 0) {
                            r7.ᲇᛲᛲᛳ = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
                            r7.ᛸᛲᛵᲁ = true;
                        } else {
                            boolean z8 = r7.ᛸᛲᛵᲁ;
                            ᛵᛴᛸᛴ r14 = this.ᛸᛳᛶᲁ;
                            if (z8) {
                                int i23 = r14.ᛸᛲᛵᲁ(view3);
                                ᛵᛴᛸᛴ r15 = this.ᛸᛳᛶᲁ;
                                i3 = (Integer.MIN_VALUE == r15.ᛶᛴᛵᲁ ? 0 : r15.ᲁᛱᲇᛳ() - r15.ᛶᛴᛵᲁ) + i23;
                            } else {
                                i3 = r14.ᛲᛲᛸᲈ(view3);
                            }
                            r7.ᲇᛲᛲᛳ = i3;
                        }
                    }
                } else {
                    boolean z9 = this.ᛵᲇᛴᲇ;
                    r7.ᛸᛲᛵᲁ = z9;
                    ᛵᛴᛸᛴ r16 = this.ᛸᛳᛶᲁ;
                    if (z9) {
                        r7.ᲇᛲᛲᛳ = r16.ᛸᛳᛱᛷ() - this.ᲇᲈᛷᲈ;
                    } else {
                        r7.ᲇᛲᛲᛳ = r16.ᛶᛲᲁᲀ() + this.ᲇᲈᛷᲈ;
                    }
                }
            }
            r7.ᲇᛸᛵᛶ = true;
        } else if (focusedChild != null && (this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(focusedChild) >= this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() || this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(focusedChild) <= this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ())) {
            r7.ᲈᛵᲇᛶ(focusedChild, ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(focusedChild));
        }
        ᛸᛳᛸᲁ r17 = this.ᛵᛷᛶ;
        r17.ᛴᛱᛲᛵ = r17.ᲀᛵᛵᲁ >= 0 ? 1 : -1;
        int[] iArr = this.ᛱᛸᛷᛸ;
        iArr[0] = 0;
        iArr[1] = 0;
        int i24 = r19.ᛶᛴᛵᲁ != -1 ? this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ() : 0;
        if (this.ᛵᛷᛶ.ᛴᛱᛲᛵ == -1) {
            i4 = 0;
        } else {
            i4 = i24;
            i24 = 0;
        }
        iArr[0] = i24;
        iArr[1] = i4;
        int i25 = this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ() + Math.max(0, i24);
        int i26 = this.ᛸᛳᛶᲁ.ᲀᛵᛵᲁ() + Math.max(0, iArr[1]);
        if (r19.ᛲᛲᛸᲈ && (i10 = this.ᛶᛱᛳᛸ) != -1 && this.ᲇᲈᛷᲈ != Integer.MIN_VALUE && (view2 = ᛵᛷᛶ(i10)) != null) {
            boolean z10 = this.ᛵᲇᛴᲇ;
            ᛵᛴᛸᛴ r110 = this.ᛸᛳᛶᲁ;
            if (z10) {
                i12 = r110.ᛸᛳᛱᛷ() - this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view2);
                i11 = this.ᲇᲈᛷᲈ;
            } else {
                i11 = r110.ᛲᛲᛸᲈ(view2) - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
                i12 = this.ᲇᲈᛷᲈ;
            }
            int i27 = i12 - i11;
            if (i27 > 0) {
                i25 += i27;
            } else {
                i26 -= i27;
            }
        }
        boolean z11 = r7.ᛸᛲᛵᲁ;
        boolean z12 = this.ᛵᲇᛴᲇ;
        if (!z11 ? !z12 : z12) {
            i14 = 1;
        }
        ᛲᛸᛱᲀ(r18, r19, r7, i14);
        ᲇᲈᛱᛵ(r18);
        this.ᛵᛷᛶ.ᲁᲈᛳᛸ = this.ᛸᛳᛶᲁ.ᛷᲈᛸᲀ() == 0 && this.ᛸᛳᛶᲁ.ᲁᲈᲁᛶ() == 0;
        this.ᛵᛷᛶ.getClass();
        this.ᛵᛷᛶ.ᛸᛳᛱᛷ = 0;
        boolean z13 = r7.ᛸᛲᛵᲁ;
        int i28 = r7.ᲈᛵᲇᛶ;
        if (z13) {
            ᲀᛴᛴᲀ(i28, r7.ᲇᛲᛲᛳ);
            ᛸᛳᛸᲁ r20 = this.ᛵᛷᛶ;
            r20.ᲁᲈᲁᛶ = i25;
            ᛲᛱᛴᛸ(r18, r20, r19, false);
            ᛸᛳᛸᲁ r21 = this.ᛵᛷᛶ;
            i6 = r21.ᲈᛵᲇᛶ;
            int i29 = r21.ᛸᛲᛵᲁ;
            int i30 = r21.ᲇᛲᛲᛳ;
            if (i30 > 0) {
                i26 += i30;
            }
            ᛱᛳᛷᛶ(r7.ᲈᛵᲇᛶ, r7.ᲇᛲᛲᛳ);
            ᛸᛳᛸᲁ r22 = this.ᛵᛷᛶ;
            r22.ᲁᲈᲁᛶ = i26;
            r22.ᛸᛲᛵᲁ += r22.ᲇᛸᛵᛶ;
            ᛲᛱᛴᛸ(r18, r22, r19, false);
            ᛸᛳᛸᲁ r23 = this.ᛵᛷᛶ;
            i5 = r23.ᲈᛵᲇᛶ;
            int i31 = r23.ᲇᛲᛲᛳ;
            if (i31 > 0) {
                ᲀᛴᛴᲀ(i29, i6);
                ᛸᛳᛸᲁ r24 = this.ᛵᛷᛶ;
                r24.ᲁᲈᲁᛶ = i31;
                ᛲᛱᛴᛸ(r18, r24, r19, false);
                i6 = this.ᛵᛷᛶ.ᲈᛵᲇᛶ;
            }
        } else {
            ᛱᛳᛷᛶ(i28, r7.ᲇᛲᛲᛳ);
            ᛸᛳᛸᲁ r25 = this.ᛵᛷᛶ;
            r25.ᲁᲈᲁᛶ = i26;
            ᛲᛱᛴᛸ(r18, r25, r19, false);
            ᛸᛳᛸᲁ r26 = this.ᛵᛷᛶ;
            i5 = r26.ᲈᛵᲇᛶ;
            int i32 = r26.ᛸᛲᛵᲁ;
            int i33 = r26.ᲇᛲᛲᛳ;
            if (i33 > 0) {
                i25 += i33;
            }
            ᲀᛴᛴᲀ(r7.ᲈᛵᲇᛶ, r7.ᲇᛲᛲᛳ);
            ᛸᛳᛸᲁ r27 = this.ᛵᛷᛶ;
            r27.ᲁᲈᲁᛶ = i25;
            r27.ᛸᛲᛵᲁ += r27.ᲇᛸᛵᛶ;
            ᛲᛱᛴᛸ(r18, r27, r19, false);
            ᛸᛳᛸᲁ r28 = this.ᛵᛷᛶ;
            int i34 = r28.ᲈᛵᲇᛶ;
            int i35 = r28.ᲇᛲᛲᛳ;
            if (i35 > 0) {
                ᛱᛳᛷᛶ(i32, i5);
                ᛸᛳᛸᲁ r29 = this.ᛵᛷᛶ;
                r29.ᲁᲈᲁᛶ = i35;
                ᛲᛱᛴᛸ(r18, r29, r19, false);
                i5 = this.ᛵᛷᛶ.ᲈᛵᲇᛶ;
            }
            i6 = i34;
        }
        if (ᛸᛴᲈᛳ() > 0) {
            if (this.ᛵᲇᛴᲇ ^ this.ᛸᛴᲈᛳ) {
                int i36 = ᲈᛳᛴᲁ(i5, r18, r19, true);
                i7 = i6 + i36;
                i8 = i5 + i36;
                i9 = ᛴᲈᛱᲇ(i7, r18, r19, false);
            } else {
                int i37 = ᛴᲈᛱᲇ(i6, r18, r19, true);
                i7 = i6 + i37;
                i8 = i5 + i37;
                i9 = ᲈᛳᛴᲁ(i8, r18, r19, false);
            }
            i6 = i7 + i9;
            i5 = i8 + i9;
        }
        if (r19.ᛷᲈᛸᲀ && ᛸᛴᲈᛳ() != 0 && !r19.ᛲᛲᛸᲈ && ᛵᛳᛲᛴ()) {
            List list2 = r18.ᛸᛲᛵᲁ;
            int size = list2.size();
            int i38 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛵᲇᛴᲇ(0));
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            while (i39 < size) {
                ᛳᛵᲁᲈ r111 = (ᛳᛵᲁᲈ) list2.get(i39);
                boolean z14 = r111.ᛸᛳᛱᛷ();
                View view4 = r111.ᛶᛴᛵᲁ;
                if (!z14) {
                    boolean z15 = r111.ᛸᛲᛵᲁ() < i38 ? true : z3;
                    boolean z16 = this.ᛵᲇᛴᲇ;
                    ᛵᛴᛸᛴ r30 = this.ᛸᛳᛶᲁ;
                    if (z15 != z16) {
                        i40 += r30.ᲇᛸᛵᛶ(view4);
                    } else {
                        i41 += r30.ᲇᛸᛵᛶ(view4);
                    }
                }
                i39++;
                z3 = false;
            }
            this.ᛵᛷᛶ.ᛷᲈᛸᲀ = list2;
            if (i40 > 0) {
                ᲀᛴᛴᲀ(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛳᛴᛴᛴ()), i6);
                ᛸᛳᛸᲁ r31 = this.ᛵᛷᛶ;
                r31.ᲁᲈᲁᛶ = i40;
                r4 = 0;
                r31.ᲇᛲᛲᛳ = 0;
                r31.ᛶᛴᛵᲁ(null);
                ᛲᛱᛴᛸ(r18, this.ᛵᛷᛶ, r19, false);
            } else {
                r4 = 0;
            }
            if (i41 > 0) {
                ᛱᛳᛷᛶ(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(ᛸᛱᛲ()), i5);
                ᛸᛳᛸᲁ r32 = this.ᛵᛷᛶ;
                r32.ᲁᲈᲁᛶ = i41;
                r32.ᲇᛲᛲᛳ = r4;
                list = null;
                r32.ᛶᛴᛵᲁ(null);
                ᛲᛱᛴᛸ(r18, this.ᛵᛷᛶ, r19, r4);
            } else {
                list = null;
            }
            this.ᛵᛷᛶ.ᛷᲈᛸᲀ = list;
        }
        if (r19.ᛲᛲᛸᲈ) {
            r7.ᲇᛲᛲᛳ();
        } else {
            ᛵᛴᛸᛴ r1 = this.ᛸᛳᛶᲁ;
            r1.ᛶᛴᛵᲁ = r1.ᲁᛱᲇᛳ();
        }
        this.ᲁᛵᲀᛵ = this.ᛸᛴᲈᛳ;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public View ᲀᛱᛶ(View view, int i, ᛴᲁᛲᛱ r5, ᲈᛱᲁᛵ r6) {
        int i2;
        View view2;
        ᛶᲈᛴ();
        if (ᛸᛴᲈᛳ() != 0 && (i2 = ᛵᛸᲈᲀ(i)) != Integer.MIN_VALUE) {
            ᛶᛴᛵᛷ();
            ᛸᛳᛶ(i2, (int) (this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ() * 0.33333334f), false, r6);
            ᛸᛳᛸᲁ r0 = this.ᛵᛷᛶ;
            r0.ᛲᛲᛸᲈ = Integer.MIN_VALUE;
            r0.ᛶᛴᛵᲁ = false;
            ᛲᛱᛴᛸ(r5, r0, r6, true);
            boolean z = this.ᛵᲇᛴᲇ;
            if (i2 == -1) {
                view2 = z ? ᛱᛴᛸ(ᛸᛴᲈᛳ() - 1, -1) : ᛱᛴᛸ(0, ᛸᛴᲈᛳ());
            } else {
                view2 = z ? ᛱᛴᛸ(0, ᛸᛴᲈᛳ()) : ᛱᛴᛸ(ᛸᛴᲈᛳ() - 1, -1);
            }
            View view3 = i2 == -1 ? ᛳᛴᛴᛴ() : ᛸᛱᛲ();
            if (!view3.hasFocusable()) {
                return view2;
            }
            if (view2 != null) {
                return view3;
            }
        }
        return null;
    }

    public final void ᲀᛴᛴᲀ(int i, int i2) {
        this.ᛵᛷᛶ.ᲇᛲᛲᛳ = i2 - this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        ᛸᛳᛸᲁ r0 = this.ᛵᛷᛶ;
        r0.ᛸᛲᛵᲁ = i;
        r0.ᲇᛸᛵᛶ = this.ᛵᲇᛴᲇ ? 1 : -1;
        r0.ᛴᛱᛲᛵ = -1;
        r0.ᲈᛵᲇᛶ = i2;
        r0.ᛲᛲᛸᲈ = Integer.MIN_VALUE;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᲀᛵᛵᲁ(ᲈᛱᲁᛵ r1) {
        return ᲈᛳᲇᛸ(r1);
    }

    public final void ᲀᲇᛲᛱ(int i) {
        if (i != 0 && i != 1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "invalid orientation:"));
            return;
        }
        ᲇᛲᛲᛳ(null);
        if (i != this.ᲇᲈᛱᛵ || this.ᛸᛳᛶᲁ == null) {
            ᛵᛴᛸᛴ r0 = ᛵᛴᛸᛴ.ᲈᛵᲇᛶ(this, i);
            this.ᛸᛳᛶᲁ = r0;
            this.ᛲᲀᛳᛶ.ᛶᛴᛵᲁ = r0;
            this.ᲇᲈᛱᛵ = i;
            ᛸᛸᛶᲈ();
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᲁᛱᲇᛳ(ᲈᛱᲁᛵ r1) {
        return ᲇᛸᛶᲈ(r1);
    }

    public final void ᲁᛲᲈᛶ(ᛴᲁᛲᛱ r2, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    View view = ᛵᲇᛴᲇ(i);
                    ᛸᛷᛶᛳ(i);
                    r2.ᲁᲈᲁᛶ(view);
                    i--;
                }
                return;
            }
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                View view2 = ᛵᲇᛴᲇ(i3);
                ᛸᛷᛶᛳ(i3);
                r2.ᲁᲈᲁᛶ(view2);
            }
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᲁᛳᛵᲀ() {
        return this.ᲈᛶᛱᛳ;
    }

    public final boolean ᲁᛵᛷᛳ() {
        return this.ᲈᛵᲇᛶ.getLayoutDirection() == 1;
    }

    public final void ᲁᲀᲈᛳ(int i, int i2) {
        this.ᛶᛱᛳᛸ = i;
        this.ᲇᲈᛷᲈ = i2;
        ᛴᛵᛸᛲ r1 = this.ᛳᲈᲁᛲ;
        if (r1 != null) {
            r1.ᛴᛱᛲᛵ = -1;
        }
        ᛸᛸᛶᲈ();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᲁᲈᛳᛸ(ᲈᛱᲁᛵ r1) {
        return ᛴᛴᛷᛸ(r1);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲁᲈᲁᛶ(int i, int i2, ᲈᛱᲁᛵ r4, ᲇᛱᲀᲇ r5) {
        if (this.ᲇᲈᛱᛵ != 0) {
            i = i2;
        }
        if (ᛸᛴᲈᛳ() == 0 || i == 0) {
            return;
        }
        ᛶᛴᛵᛷ();
        ᛸᛳᛶ(i > 0 ? 1 : -1, Math.abs(i), true, r4);
        ᛴᲀᛵᲈ(r4, this.ᛵᛷᛶ, r5);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲇᛲᛲᛳ(String str) {
        ᛶᲇᛸᛵ r1;
        if (this.ᛳᲈᲁᛲ != null || (r1 = this.ᲈᛵᲇᛶ) == null) {
            return;
        }
        r1.ᲀᛵᛵᲁ(str);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public void ᲇᛴᲈᲈ(ᲈᛱᲁᛵ r1) {
        this.ᛳᲈᲁᛲ = null;
        this.ᛶᛱᛳᛸ = -1;
        this.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        this.ᛲᲀᛳᛶ.ᲇᛲᛲᛳ();
    }

    public void ᲇᛶᲀᛶ(boolean z) {
        ᲇᛲᛲᛳ(null);
        if (this.ᛸᛴᲈᛳ == z) {
            return;
        }
        this.ᛸᛴᲈᛳ = z;
        ᛸᛸᛶᲈ();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    public View ᲇᛷᛸᛴ(ᛴᲁᛲᛱ r17, ᲈᛱᲁᛵ r18, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        ᛶᛴᛵᛷ();
        int i4 = ᛸᛴᲈᛳ();
        if (z2) {
            i2 = ᛸᛴᲈᛳ() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = i4;
            i2 = 0;
            i3 = 1;
        }
        int i5 = r18.ᲈᛵᲇᛶ();
        int i6 = this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        int i7 = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i2 != i) {
            View view4 = ᛵᲇᛴᲇ(i2);
            int i8 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view4);
            int i9 = this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view4);
            int i10 = this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view4);
            if (i8 >= 0 && i8 < i5) {
                if (!((ᲈᲁᲀᲀ) view4.getLayoutParams()).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ()) {
                    boolean z3 = i10 <= i6 && i9 < i6;
                    boolean z4 = i9 >= i7 && i10 > i7;
                    if (!z3 && !z4) {
                        return view4;
                    }
                    if (z) {
                        if (z4) {
                            view2 = view4;
                        } else if (view == null) {
                            view = view4;
                        }
                    } else if (z3) {
                        view2 = view4;
                    } else if (view == null) {
                        view = view4;
                    }
                } else if (view3 == null) {
                    view3 = view4;
                }
            }
            i2 += i3;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲇᲈᛱᛵ == 1;
    }

    public final int ᲇᛸᛶᲈ(ᲈᛱᲁᛵ r8) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        ᛶᛴᛵᛷ();
        ᛵᛴᛸᛴ r1 = this.ᛸᛳᛶᲁ;
        boolean z = !this.ᲈᛴᛱᲇ;
        return ᛲᛸᛸᛲ.ᛲᛲᛸᲈ(r8, r1, ᛴᛲᲈᲇ(z), ᛶᛶᛴᛶ(z), this, this.ᲈᛴᛱᲇ, this.ᛵᲇᛴᲇ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public int ᲇᲀᛵᛴ(int i, ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4) {
        if (this.ᲇᲈᛱᛵ == 0) {
            return 0;
        }
        return ᛲᲈᛷᛳ(i, r3, r4);
    }

    public final View ᲇᲇᛸᲁ(int i, int i2, boolean z) {
        ᛶᛴᛵᛷ();
        int i3 = z ? 24579 : 320;
        return this.ᲇᲈᛱᛵ == 0 ? this.ᲇᛲᛲᛳ.ᲈᛴᛱᲇ(i, i2, i3, 320) : this.ᛸᛲᛵᲁ.ᲈᛴᛱᲇ(i, i2, i3, 320);
    }

    public final int ᲈᛳᛴᲁ(int i, ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4, boolean z) {
        int i2;
        int i3 = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -ᛲᲈᛷᛳ(-i3, r3, r4);
        int i5 = i + i4;
        if (!z || (i2 = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ() - i5) <= 0) {
            return i4;
        }
        this.ᛸᛳᛶᲁ.ᛵᛷᛶ(i2);
        return i2 + i4;
    }

    public final int ᲈᛳᲇᛸ(ᲈᛱᲁᛵ r7) {
        if (ᛸᛴᲈᛳ() == 0) {
            return 0;
        }
        ᛶᛴᛵᛷ();
        ᛵᛴᛸᛴ r1 = this.ᛸᛳᛶᲁ;
        boolean z = !this.ᲈᛴᛱᲇ;
        return ᛲᛸᛸᛲ.ᛴᛱᛲᛵ(r7, r1, ᛴᛲᲈᲇ(z), ᛶᛶᛴᛶ(z), this, this.ᲈᛴᛱᲇ);
    }

    public void ᲈᲇᛳᛴ(ᛴᲁᛲᛱ r11, ᲈᛱᲁᛵ r12, ᛸᛳᛸᲁ r13, ᛱᲀᛳᛷ r14) {
        int i;
        int i2;
        int i3;
        int i4;
        View view = r13.ᲈᛵᲇᛶ(r11);
        if (view == null) {
            r14.ᲈᛵᲇᛶ = true;
            return;
        }
        ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        List list = r13.ᛷᲈᛸᲀ;
        boolean z = this.ᛵᲇᛴᲇ;
        int i5 = r13.ᛴᛱᛲᛵ;
        if (list == null) {
            if (z == (i5 == -1)) {
                ᲈᛵᲇᛶ(view, -1, false);
            } else {
                ᲈᛵᲇᛶ(view, 0, false);
            }
        } else {
            if (z == (i5 == -1)) {
                ᲈᛵᲇᛶ(view, -1, true);
            } else {
                ᲈᛵᲇᛶ(view, 0, true);
            }
        }
        ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        Rect rect = this.ᲈᛵᲇᛶ.ᲁᛳᛵᲀ(view);
        int i6 = rect.left + rect.right;
        int i7 = rect.top + rect.bottom;
        int i8 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(ᛸᛲᛵᲁ(), this.ᲁᛱᲇᛳ, this.ᲁᲈᛳᛸ, ᛶᲈᛸ() + ᲀᲈᛳᲁ() + ((ViewGroup.MarginLayoutParams) r1).leftMargin + ((ViewGroup.MarginLayoutParams) r1).rightMargin + i6, ((ViewGroup.MarginLayoutParams) r1).width);
        int i9 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(ᲇᛸᛵᛶ(), this.ᛲᛴᲁᛷ, this.ᛶᛲᲁᲀ, ᲇᛵᲀᛷ() + ᛵᛸᛵᛴ() + ((ViewGroup.MarginLayoutParams) r1).topMargin + ((ViewGroup.MarginLayoutParams) r1).bottomMargin + i7, ((ViewGroup.MarginLayoutParams) r1).height);
        if (ᛲᛵᛱᛲ(view, i8, i9, r1)) {
            view.measure(i8, i9);
        }
        r14.ᛶᛴᛵᲁ = this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view);
        if (this.ᲇᲈᛱᛵ == 1) {
            if (ᲁᛵᛷᛳ()) {
                i4 = this.ᲁᛱᲇᛳ - ᛶᲈᛸ();
                i2 = i4 - this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view);
            } else {
                int i10 = ᲀᲈᛳᲁ();
                i4 = this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view) + i10;
                i2 = i10;
            }
            int i11 = r13.ᛴᛱᛲᛵ;
            i3 = r13.ᲈᛵᲇᛶ;
            int i12 = r14.ᛶᛴᛵᲁ;
            if (i11 == -1) {
                int i13 = i3 - i12;
                i = i3;
                i3 = i13;
            } else {
                i = i12 + i3;
            }
        } else {
            int i14 = ᛵᛸᛵᛴ();
            int i15 = this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view) + i14;
            int i16 = r13.ᛴᛱᛲᛵ;
            int i17 = r13.ᲈᛵᲇᛶ;
            int i18 = r14.ᛶᛴᛵᲁ;
            if (i16 == -1) {
                int i19 = i17 - i18;
                i4 = i17;
                i3 = i14;
                i = i15;
                i2 = i19;
            } else {
                int i20 = i17 + i18;
                i = i15;
                i2 = i17;
                i3 = i14;
                i4 = i20;
            }
        }
        ᛵᛷᲇᛶ.ᛴᛸᲁᛷ(view, i2, i3, i4, i);
        if (r0.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r0.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
            r14.ᲇᛲᛲᛳ = true;
        }
        r14.ᛸᛲᛵᲁ = view.hasFocusable();
    }

    public LinearLayoutManager(int i) {
        this.ᲇᲈᛱᛵ = 1;
        this.ᲈᛶᛱᛳ = false;
        this.ᛵᲇᛴᲇ = false;
        this.ᛸᛴᲈᛳ = false;
        this.ᲈᛴᛱᲇ = true;
        this.ᛶᛱᛳᛸ = -1;
        this.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        this.ᛳᲈᲁᛲ = null;
        this.ᛲᲀᛳᛶ = new ᛵᲈᛶᲀ();
        this.ᲁᛵᛵᛶ = new ᛱᲀᛳᛷ();
        this.ᲇᲀᛴᛸ = (byte) 2;
        this.ᛱᛸᛷᛸ = new int[2];
        ᲀᲇᛲᛱ(i);
        ᲇᛲᛲᛳ(null);
        if (this.ᲈᛶᛱᛳ) {
            this.ᲈᛶᛱᛳ = false;
            ᛸᛸᛶᲈ();
        }
    }
}
