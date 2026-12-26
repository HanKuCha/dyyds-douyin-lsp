package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᲁᛳ {
    public int ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛴᲇᲇᲀ.ᛲᛲᛸᲈ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getFloat(index, this.ᲇᛲᛲᛳ);
            } else if (index == 0) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.ᛶᛴᛵᲁ);
                this.ᛶᛴᛵᲁ = i2;
                this.ᛶᛴᛵᲁ = ᛲᲀᛷᲈ.ᲇᛲᛲᛳ[i2];
            } else if (index == 4) {
                this.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getInt(index, this.ᲈᛵᲇᛶ);
            } else if (index == 3) {
                this.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index, this.ᛸᛲᛵᲁ);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
