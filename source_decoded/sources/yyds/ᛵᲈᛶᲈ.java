package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲈᛶᲈ extends View {
    public int ᛲᛲᛸᲈ;
    public int[] ᛴᛱᛲᛵ;
    public String ᛷᲈᛸᲀ;
    public ᲈᛴᛷᛵ ᛸᛳᛱᛷ;
    public String ᲀᛵᛵᲁ;
    public HashMap ᲁᲈᛳᛸ;
    public Context ᲁᲈᲁᛶ;

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.ᲀᛵᛵᲁ;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.ᛷᲈᛸᲀ;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.ᲀᛵᛵᲁ = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.ᛲᛲᛸᲈ = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                ᛶᛴᛵᲁ(str.substring(i));
                return;
            } else {
                ᛶᛴᛵᲁ(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.ᛷᲈᛸᲀ = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.ᛲᛲᛸᲈ = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                ᲇᛲᛲᛳ(str.substring(i));
                return;
            } else {
                ᲇᛲᛲᛳ(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.ᲀᛵᛵᲁ = null;
        this.ᛲᛲᛸᲈ = 0;
        for (int i : iArr) {
            ᲈᛵᲇᛶ(i);
        }
    }

    @Override // android.view.View
    public final void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.ᲀᛵᛵᲁ == null) {
            ᲈᛵᲇᛶ(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    public final void ᛶᛴᛵᲁ(String str) {
        int identifier;
        HashMap map;
        Context context = this.ᲁᲈᲁᛶ;
        if (str.length() == 0 || context == null) {
            return;
        }
        String strTrim = str.trim();
        ᲀᛳᛲᲈ r1 = getParent() instanceof ᲀᛳᛲᲈ ? (ᲀᛳᛲᲈ) getParent() : null;
        if (!isInEditMode() || r1 == null) {
            identifier = 0;
        } else {
            Object obj = (strTrim == null || (map = r1.ᛸᛳᛶᲁ) == null || !map.containsKey(strTrim)) ? null : r1.ᛸᛳᛶᲁ.get(strTrim);
            if (obj instanceof Integer) {
                identifier = ((Integer) obj).intValue();
            } else {
                identifier = 0;
            }
        }
        if (identifier == 0 && r1 != null) {
            identifier = ᛸᛲᛵᲁ(r1, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = ᛷᛱᛲᛶ.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strTrim, Name.MARK, context.getPackageName());
        }
        if (identifier != 0) {
            this.ᲁᲈᛳᛸ.put(Integer.valueOf(identifier), strTrim);
            ᲈᛵᲇᛶ(identifier);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final int ᛸᛲᛵᲁ(ᲀᛳᛲᲈ r7, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.ᲁᲈᲁᛶ.getResources()) != null) {
            int childCount = r7.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r7.getChildAt(i);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public final void ᲇᛲᛲᛳ(String str) {
        if (str.length() == 0 || this.ᲁᲈᲁᛶ == null) {
            return;
        }
        String strTrim = str.trim();
        ᲀᛳᛲᲈ r0 = getParent() instanceof ᲀᛳᛲᲈ ? (ᲀᛳᛲᲈ) getParent() : null;
        if (r0 == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = r0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r0.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ᛶᛵᲁᲀ) && strTrim.equals(((ᛶᛵᲁᲀ) layoutParams).ᛷᲇᛲᛷ)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    ᲈᛵᲇᛶ(childAt.getId());
                }
            }
        }
    }

    public final void ᲇᛸᛵᛶ() {
        if (this.ᛸᛳᛱᛷ != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ᛶᛵᲁᲀ) {
                ((ᛶᛵᲁᲀ) layoutParams).ᛸᛸᛶᲈ = this.ᛸᛳᛱᛷ;
            }
        }
    }

    public final void ᲈᛵᲇᛶ(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.ᛲᛲᛸᲈ + 1;
        int[] iArrCopyOf = this.ᛴᛱᛲᛵ;
        if (i2 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
            this.ᛴᛱᛲᛵ = iArrCopyOf;
        }
        int i3 = this.ᛲᛲᛸᲈ;
        iArrCopyOf[i3] = i;
        this.ᛲᛲᛸᲈ = i3 + 1;
    }
}
