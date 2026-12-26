package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛷᛳ {
    public final Object ᛴᛱᛲᛵ;
    public Object ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public Object ᲈᛵᲇᛶ;

    public ᛱᛶᛷᛳ(ᛵᛵᛶᲀ r1, Object obj, boolean z, ᛴᛶᛲᲀ r4, boolean z2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᲇᛲᛲᛳ = z;
        this.ᛶᛴᛵᲁ = r4;
        this.ᛸᛲᛵᲁ = z2;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛸᛵᛶ = true;
    }

    public final void ᛶᛴᛵᲁ() {
        CompoundButton compoundButton = (CompoundButton) this.ᛴᛱᛲᛵ;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.ᲇᛲᛲᛳ || this.ᛸᛲᛵᲁ) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.ᲇᛲᛲᛳ) {
                    drawableMutate.setTintList((ColorStateList) this.ᛶᛴᛵᲁ);
                }
                if (this.ᛸᛲᛵᲁ) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.ᲈᛵᲇᛶ);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void ᛸᛲᛵᲁ(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.ᛴᛱᛲᛵ;
        Context context = compoundButton.getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᛶᛲᲁᲀ;
        ᲁᛴᛱᛵ r8 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) r8.ᛲᛲᛸᲈ;
        Context context2 = compoundButton.getContext();
        TypedArray typedArray2 = (TypedArray) r8.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(compoundButton, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(ᛶᛵᲈ.ᲁᛱᲇᛳ(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(r8.ᲇᲈᛱᛵ(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArray.getInt(3, -1), null));
            }
        } finally {
            r8.ᲈᛴᛱᲇ();
        }
    }

    public final Object ᲇᛲᛲᛳ() {
        if (this.ᲇᛲᛲᛳ) {
            return null;
        }
        Object obj = this.ᲈᛵᲇᛶ;
        if (obj != null) {
            return obj;
        }
        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Unexpected form of a provided value");
        throw new ᲀᛸᛳᲀ();
    }

    public final void ᲈᛵᲇᛶ() {
        ᛶᛱᲁᛸ r0 = (ᛶᛱᲁᛸ) this.ᛴᛱᛲᛵ;
        Drawable checkMarkDrawable = r0.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.ᲇᛲᛲᛳ || this.ᛸᛲᛵᲁ) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.ᲇᛲᛲᛳ) {
                    drawableMutate.setTintList((ColorStateList) this.ᛶᛴᛵᲁ);
                }
                if (this.ᛸᛲᛵᲁ) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.ᲈᛵᲇᛶ);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(r0.getDrawableState());
                }
                r0.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public /* synthetic */ ᛱᛶᛷᛳ(TextView textView) {
        this.ᛶᛴᛵᲁ = null;
        this.ᲈᛵᲇᛶ = null;
        this.ᲇᛲᛲᛳ = false;
        this.ᛸᛲᛵᲁ = false;
        this.ᛴᛱᛲᛵ = textView;
    }
}
