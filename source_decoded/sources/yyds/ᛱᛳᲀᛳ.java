package yyds;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᲀᛳ implements ᛳᛳᲇᛱ {
    public Context ᛲᛲᛸᲈ;
    public Drawable ᛲᛴᲁᛷ;
    public ᲀᛴᛴᲀ ᛲᲀᛳᛶ;
    public ᛲᲀᛱᲁ ᛳᲈᲁᛲ;
    public final Context ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public ᛱᛳᛷᛶ ᛶᛱᛳᛸ;
    public ᲀᲈᲁᛷ ᛶᛲᲁᲀ;
    public final LayoutInflater ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public ᲇᛸᲁᛷ ᲀᛵᛵᲁ;
    public ᲀᛴᛱᲀ ᲁᛱᲇᛳ;
    public int ᲁᛵᲀᛵ;
    public ᛳᛱᛶᲈ ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;
    public ᛱᛳᛷᛶ ᲇᲈᛷᲈ;
    public int ᲈᛶᛱᛳ;
    public final int ᛷᲈᛸᲀ = 1712062467;
    public final int ᲁᲈᛳᛸ = 1712062466;
    public final SparseBooleanArray ᲈᛴᛱᲇ = new SparseBooleanArray();
    public final ᛶᲀᛸᛱ ᲁᛵᛵᛶ = new ᛶᲀᛸᛱ((Object) this, (byte) 4);

    public ᛱᛳᲀᛳ(Context context) {
        this.ᛴᛱᛲᛵ = context;
        this.ᛸᛳᛱᛷ = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛲᛲᛸᲈ(ᲀᛲᲁᛲ r9) {
        boolean z;
        if (r9.hasVisibleItems()) {
            ᲀᛲᲁᛲ r0 = r9;
            while (true) {
                ᛳᛱᛶᲈ r2 = r0.ᲇᛵᲀᛷ;
                if (r2 == this.ᲁᲈᲁᛶ) {
                    break;
                }
                r0 = (ᲀᛲᲁᛲ) r2;
            }
            ᛷᛲᛱ r1 = r0.ᲀᲈᛳᲁ;
            ViewGroup viewGroup = (ViewGroup) this.ᛶᛲᲁᲀ;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof ᲇᲁᲀᛱ) && ((ᲇᲁᲀᛱ) childAt).getItemData() == r1) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = r9.ᛷᲈᛸᲀ.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = r9.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                ᛱᛳᛷᛶ r3 = new ᛱᛳᛷᛶ(this, this.ᛲᛲᛸᲈ, r9, view);
                this.ᲇᲈᛷᲈ = r3;
                r3.ᛲᛲᛸᲈ = z;
                ᛷᛷᲈᲈ r4 = r3.ᛸᛳᛱᛷ;
                if (r4 != null) {
                    r4.ᲁᛱᲇᛳ(z);
                }
                ᛱᛳᛷᛶ r5 = this.ᲇᲈᛷᲈ;
                if (!r5.ᲈᛵᲇᛶ()) {
                    if (r5.ᲇᛸᛵᛶ == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    r5.ᛸᛲᛵᲁ(0, 0, false, false);
                }
                ᲇᛸᲁᛷ r8 = this.ᲀᛵᛵᲁ;
                if (r8 != null) {
                    r8.ᲇᛸᛵᛶ(r9);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean ᛴᛱᛲᛵ() {
        Object obj;
        ᛲᲀᛱᲁ r0 = this.ᛳᲈᲁᛲ;
        if (r0 != null && (obj = this.ᛶᛲᲁᲀ) != null) {
            ((View) obj).removeCallbacks(r0);
            this.ᛳᲈᲁᛲ = null;
            return true;
        }
        ᛱᛳᛷᛶ r3 = this.ᛶᛱᛳᛸ;
        if (r3 == null) {
            return false;
        }
        if (r3.ᲈᛵᲇᛶ()) {
            r3.ᛸᛳᛱᛷ.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View ᛶᛴᛵᲁ(ᛷᛲᛱ r4, View view, ViewGroup viewGroup) {
        View actionView = r4.getActionView();
        if (actionView == null || r4.ᲇᛸᛵᛶ()) {
            ᲇᲁᲀᛱ r5 = view instanceof ᲇᲁᲀᛱ ? (ᲇᲁᲀᛱ) view : (ᲇᲁᲀᛱ) this.ᛸᛳᛱᛷ.inflate(this.ᲁᲈᛳᛸ, viewGroup, false);
            r5.ᛶᛴᛵᲁ(r4);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) r5;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.ᛶᛲᲁᲀ);
            ᲀᛴᛴᲀ r0 = this.ᛲᲀᛳᛶ;
            if (r0 == null) {
                r0 = new ᲀᛴᛴᲀ(this);
                this.ᛲᲀᛳᛶ = r0;
            }
            actionMenuItemView.setPopupCallback(r0);
            actionView = (View) r5;
        }
        actionView.setVisibility(r4.ᛵᛸᛵᛴ ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ᲇᛵᲀᛸ)) {
            actionView.setLayoutParams(ActionMenuView.ᲀᛵᛵᲁ(layoutParams));
        }
        return actionView;
    }

    public final boolean ᛷᲈᛸᲀ() {
        ᛱᛳᛷᛶ r0 = this.ᛶᛱᛳᛸ;
        return r0 != null && r0.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᛸᛲᛵᲁ(ᲇᛸᲁᛷ r1) {
        throw null;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛸᛳᛱᛷ(ᛷᛲᛱ r1) {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲀᛵᛵᲁ(ᛷᛲᛱ r1) {
        return false;
    }

    public final boolean ᲁᲈᛳᛸ() {
        ᛳᛱᛶᲈ r0;
        byte b = 0;
        if (this.ᛵᛷᛶ && !ᛷᲈᛸᲀ() && (r0 = this.ᲁᲈᲁᛶ) != null && this.ᛶᛲᲁᲀ != null && this.ᛳᲈᲁᛲ == null) {
            r0.ᛸᛳᛱᛷ();
            if (!r0.ᛲᛴᲁᛷ.isEmpty()) {
                ᛲᲀᛱᲁ r2 = new ᛲᲀᛱᲁ(this, new ᛱᛳᛷᛶ(this, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᲁᛱᲇᛳ), b);
                this.ᛳᲈᲁᛲ = r2;
                ((View) this.ᛶᛲᲁᲀ).post(r2);
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲁᲈᲁᛶ() {
        ArrayList arrayList;
        int size;
        int i;
        boolean z;
        boolean z2;
        ᛳᛱᛶᲈ r1 = this.ᲁᲈᲁᛶ;
        View view = null;
        if (r1 != null) {
            arrayList = r1.ᲁᲈᛳᛸ();
            size = arrayList.size();
        } else {
            arrayList = null;
            size = 0;
        }
        int i2 = this.ᛵᲇᛴᲇ;
        int i3 = this.ᲈᛶᛱᛳ;
        ViewGroup viewGroup = (ViewGroup) this.ᛶᛲᲁᲀ;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            ᛷᛲᛱ r14 = (ᛷᛲᛱ) arrayList.get(i4);
            int i7 = r14.ᛱᛸᛷᛸ;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z3 = true;
            }
            if (this.ᛸᛴᲈᛳ && r14.ᛵᛸᛵᛴ) {
                i2 = 0;
            }
            i4++;
        }
        if (this.ᛵᛷᛶ && (z3 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.ᲈᛴᛱᲇ;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            ᛷᛲᛱ r10 = (ᛷᛲᛱ) arrayList.get(i9);
            int i11 = r10.ᛱᛸᛷᛸ;
            boolean z4 = (i11 & 2) == i ? z : false;
            int i12 = r10.ᛲᛲᛸᲈ;
            if (z4) {
                View view2 = ᛶᛴᛵᲁ(r10, view, viewGroup);
                view2.measure(0, 0);
                int measuredWidth = view2.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                r10.ᛴᛱᛲᛵ(z);
                z2 = z;
            } else if ((i11 & 1) == z) {
                boolean z5 = sparseBooleanArray.get(i12);
                boolean z6 = ((i8 > 0 || z5) && i3 > 0) ? z : false;
                if (z6) {
                    View view3 = ᛶᛴᛵᲁ(r10, view, viewGroup);
                    view3.measure(0, 0);
                    int measuredWidth2 = view3.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z6 &= i3 + i10 > 0 ? z : false;
                }
                if (z6 && i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                } else if (z5) {
                    sparseBooleanArray.put(i12, false);
                    int i13 = 0;
                    while (i13 < i9) {
                        ᛷᛲᛱ r11 = (ᛷᛲᛱ) arrayList.get(i13);
                        if (r11.ᛲᛲᛸᲈ == i12) {
                            if ((r11.ᲇᲀᛴᛸ & 32) == 32) {
                                i8++;
                            }
                            r11.ᛴᛱᛲᛵ(false);
                        }
                        i13++;
                        z = z;
                    }
                }
                z2 = z;
                if (z6) {
                    i8--;
                }
                r10.ᛴᛱᛲᛵ(z6);
            } else {
                z2 = z;
                r10.ᛴᛱᛲᛵ(false);
            }
            i9++;
            z = z2;
            view = null;
            i = 2;
        }
        return z;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛲᛲᛳ(Context context, ᛳᛱᛶᲈ r6) {
        this.ᛲᛲᛸᲈ = context;
        LayoutInflater.from(context);
        this.ᲁᲈᲁᛶ = r6;
        Resources resources = context.getResources();
        if (!this.ᛸᛳᛶᲁ) {
            this.ᛵᛷᛶ = true;
        }
        int i = 2;
        this.ᲁᛵᲀᛵ = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.ᛵᲇᛴᲇ = i;
        int measuredWidth = this.ᲁᛵᲀᛵ;
        if (this.ᛵᛷᛶ) {
            if (this.ᲁᛱᲇᛳ == null) {
                ᲀᛴᛱᲀ r0 = new ᲀᛴᛱᲀ(this, this.ᛴᛱᛲᛵ);
                this.ᲁᛱᲇᛳ = r0;
                if (this.ᲇᲈᛱᛵ) {
                    r0.setImageDrawable(this.ᛲᛴᲁᛷ);
                    this.ᛲᛴᲁᛷ = null;
                    this.ᲇᲈᛱᛵ = false;
                }
                this.ᲁᛱᲇᛳ.measure(0, 0);
            }
            measuredWidth -= this.ᲁᛱᲇᛳ.getMeasuredWidth();
        } else {
            this.ᲁᛱᲇᛳ = null;
        }
        this.ᲈᛶᛱᛳ = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛸᛵᛶ() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.ᛶᛲᲁᲀ;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            ᛳᛱᛶᲈ r3 = this.ᲁᲈᲁᛶ;
            if (r3 != null) {
                r3.ᛸᛳᛱᛷ();
                ArrayList arrayList2 = this.ᲁᲈᲁᛶ.ᲁᲈᛳᛸ();
                int size = arrayList2.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    ᛷᛲᛱ r7 = (ᛷᛲᛱ) arrayList2.get(i2);
                    if ((r7.ᲇᲀᛴᛸ & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        ᛷᛲᛱ itemData = childAt instanceof ᲇᲁᲀᛱ ? ((ᲇᲁᲀᛱ) childAt).getItemData() : null;
                        View view = ᛶᛴᛵᲁ(r7, childAt, viewGroup);
                        if (r7 != itemData) {
                            view.setPressed(false);
                            view.jumpDrawablesToCurrentState();
                        }
                        if (view != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(view);
                            }
                            ((ViewGroup) this.ᛶᛲᲁᲀ).addView(view, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.ᲁᛱᲇᛳ) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.ᛶᛲᲁᲀ).requestLayout();
        ᛳᛱᛶᲈ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᛸᛳᛱᛷ();
            ArrayList arrayList3 = r0.ᲁᛱᲇᛳ;
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ᛶᛴᲈᛶ r5 = ((ᛷᛲᛱ) arrayList3.get(i3)).ᲀᲈᛳᲁ;
            }
        }
        ᛳᛱᛶᲈ r1 = this.ᲁᲈᲁᛶ;
        if (r1 != null) {
            r1.ᛸᛳᛱᛷ();
            arrayList = r1.ᛲᛴᲁᛷ;
        }
        if (this.ᛵᛷᛶ && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((ᛷᛲᛱ) arrayList.get(0)).ᛵᛸᛵᛴ;
            } else if (size3 > 0) {
                z = true;
            }
        }
        ᲀᛴᛱᲀ r2 = this.ᲁᛱᲇᛳ;
        if (z) {
            if (r2 == null) {
                r2 = new ᲀᛴᛱᲀ(this, this.ᛴᛱᛲᛵ);
                this.ᲁᛱᲇᛳ = r2;
            }
            ViewGroup viewGroup3 = (ViewGroup) r2.getParent();
            if (viewGroup3 != this.ᛶᛲᲁᲀ) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.ᲁᛱᲇᛳ);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.ᛶᛲᲁᲀ;
                ᲀᛴᛱᲀ r4 = this.ᲁᛱᲇᛳ;
                actionMenuView.getClass();
                ᲇᛵᲀᛸ r6 = ActionMenuView.ᛸᛳᛱᛷ();
                r6.ᛶᛴᛵᲁ = true;
                actionMenuView.addView(r4, r6);
            }
        } else if (r2 != null) {
            Object parent = r2.getParent();
            Object obj = this.ᛶᛲᲁᲀ;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.ᲁᛱᲇᛳ);
            }
        }
        ((ActionMenuView) this.ᛶᛲᲁᲀ).setOverflowReserved(this.ᛵᛷᛶ);
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r3, boolean z) {
        ᛴᛱᛲᛵ();
        ᛱᛳᛷᛶ r0 = this.ᲇᲈᛷᲈ;
        if (r0 != null && r0.ᲈᛵᲇᛶ()) {
            r0.ᛸᛳᛱᛷ.dismiss();
        }
        ᲇᛸᲁᛷ r2 = this.ᲀᛵᛵᲁ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ(r3, z);
        }
    }
}
