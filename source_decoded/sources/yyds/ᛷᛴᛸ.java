package yyds;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᛸ {
    public final ᲁᛱᛱᛲ ᛶᛴᛵᲁ;
    public View ᲇᛸᛵᛶ;
    public byte ᛸᛲᛵᲁ = 0;
    public final ᛱᛴᛳᛴ ᲈᛵᲇᛶ = new ᛱᛴᛳᛴ();
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();

    public ᛷᛴᛸ(ᲁᛱᛱᛲ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    public final String toString() {
        return this.ᲈᛵᲇᛶ.toString() + ", hidden list:" + this.ᲇᛲᛲᛳ.size();
    }

    public final View ᛲᛲᛸᲈ(int i) {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.getChildAt(i);
    }

    public final int ᛴᛱᛲᛵ(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            ᛱᛴᛳᛴ r2 = this.ᲈᛵᲇᛶ;
            int i3 = i - (i2 - r2.ᲈᛵᲇᛶ(i2));
            if (i3 == 0) {
                while (r2.ᛸᛲᛵᲁ(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += i3;
        }
        return -1;
    }

    public final void ᛶᛴᛵᲁ(View view, int i, boolean z) {
        ᛶᲇᛸᛵ r0 = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        int childCount = i < 0 ? r0.getChildCount() : ᛴᛱᛲᛵ(i);
        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(childCount, z);
        if (z) {
            ᛸᛳᛱᛷ(view);
        }
        r0.addView(view, childCount);
        ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        ArrayList arrayList = r0.ᛵᛸᛵᛴ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ᲇᛷᛱᛴ) r0.ᛵᛸᛵᛴ.get(size)).getClass();
            }
        }
    }

    public final View ᛸᛲᛵᲁ(int i) {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.getChildAt(ᛴᛱᛲᛵ(i));
    }

    public final void ᛸᛳᛱᛷ(View view) {
        this.ᲇᛲᛲᛳ.add(view);
        ᛳᛵᲁᲈ r4 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        if (r4 != null) {
            View view2 = r4.ᛶᛴᛵᲁ;
            ᛶᲇᛸᛵ r3 = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
            int i = r4.ᲇᲈᛱᛵ;
            if (i != -1) {
                r4.ᛲᛴᲁᛷ = i;
            } else {
                r4.ᛲᛴᲁᛷ = view2.getImportantForAccessibility();
            }
            if (!r3.ᛴᛸᲁᛷ()) {
                view2.setImportantForAccessibility(4);
            } else {
                r4.ᲇᲈᛱᛵ = 4;
                r3.ᛵᲈᛲᛴ.add(r4);
            }
        }
    }

    public final void ᲀᛵᛵᲁ(View view) {
        ᛳᛵᲁᲈ r3;
        if (!this.ᲇᛲᛲᛳ.remove(view) || (r3 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view)) == null) {
            return;
        }
        ᛶᲇᛸᛵ r2 = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        int i = r3.ᛲᛴᲁᛷ;
        if (r2.ᛴᛸᲁᛷ()) {
            r3.ᲇᲈᛱᛵ = i;
            r2.ᛵᲈᛲᛴ.add(r3);
        } else {
            r3.ᛶᛴᛵᲁ.setImportantForAccessibility(i);
        }
        r3.ᛲᛴᲁᛷ = 0;
    }

    public final int ᲁᲈᲁᛶ() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.getChildCount();
    }

    public final void ᲇᛲᛲᛳ(int i) {
        int i2 = ᛴᛱᛲᛵ(i);
        this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ(i2);
        ᛶᲇᛸᛵ r3 = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        View childAt = r3.getChildAt(i2);
        if (childAt != null) {
            ᛳᛵᲁᲈ r0 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(childAt);
            if (r0 != null) {
                if (r0.ᛷᲈᛸᲀ() && !r0.ᲇᲈᛱᛵ()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(r0);
                    ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb, r3.ᲁᛵᛵᛶ());
                    return;
                } else {
                    if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                        Log.d("RecyclerView", "tmpDetach " + r0);
                    }
                    r0.ᛶᛴᛵᲁ(256);
                }
            }
        } else if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
            throw new IllegalArgumentException("No view at offset " + i2 + r3.ᲁᛵᛵᛶ());
        }
        r3.detachViewFromParent(i2);
    }

    public final int ᲇᛸᛵᛶ() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.getChildCount() - this.ᲇᛲᛲᛳ.size();
    }

    public final void ᲈᛵᲇᛶ(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        ᛶᲇᛸᛵ r0 = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        int childCount = i < 0 ? r0.getChildCount() : ᛴᛱᛲᛵ(i);
        this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ(childCount, z);
        if (z) {
            ᛸᛳᛱᛷ(view);
        }
        ᛳᛵᲁᲈ r2 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        if (r2 != null) {
            if (!r2.ᛷᲈᛸᲀ() && !r2.ᲇᲈᛱᛵ()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(r2);
                ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb, r0.ᲁᛵᛵᛶ());
                return;
            } else {
                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                    Log.d("RecyclerView", "reAttach " + r2);
                }
                r2.ᛸᛳᛱᛷ &= -257;
            }
        } else if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            String str = r0.ᲁᛵᛵᛶ();
            sb2.append(", index: ");
            sb2.append(childCount);
            sb2.append(str);
            throw new IllegalArgumentException(sb2.toString());
        }
        r0.attachViewToParent(view, childCount, layoutParams);
    }
}
