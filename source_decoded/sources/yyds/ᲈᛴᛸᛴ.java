package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛸᛴ {
    public static final SparseIntArray ᲁᛱᲇᛳ;
    public float ᛲᛲᛸᲈ;
    public float ᛴᛱᛲᛵ;
    public float ᛶᛲᲁᲀ;
    public float ᛶᛴᛵᲁ;
    public float ᛷᲈᛸᲀ;
    public float ᛸᛲᛵᲁ;
    public float ᛸᛳᛱᛷ;
    public float ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public float ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public float ᲈᛵᲇᛶ;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ᲁᛱᲇᛳ = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void ᛶᛴᛵᲁ(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛴᲇᲇᲀ.ᛸᛳᛱᛷ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (ᲁᛱᲇᛳ.get(index)) {
                case 1:
                    this.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index, this.ᛶᛴᛵᲁ);
                    break;
                case 2:
                    this.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getFloat(index, this.ᲈᛵᲇᛶ);
                    break;
                case 3:
                    this.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getFloat(index, this.ᲇᛲᛲᛳ);
                    break;
                case 4:
                    this.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index, this.ᛸᛲᛵᲁ);
                    break;
                case 5:
                    this.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getFloat(index, this.ᲇᛸᛵᛶ);
                    break;
                case 6:
                    this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛴᛱᛲᛵ);
                    break;
                case 7:
                    this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛲᛲᛸᲈ);
                    break;
                case 8:
                    this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛸᛳᛱᛷ);
                    break;
                case 9:
                    this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getDimension(index, this.ᲀᛵᛵᲁ);
                    break;
                case 10:
                    this.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛷᲈᛸᲀ);
                    break;
                case 11:
                    this.ᲁᲈᛳᛸ = true;
                    this.ᛶᛲᲁᲀ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛶᛲᲁᲀ);
                    break;
                case 12:
                    this.ᲁᲈᲁᛶ = ᛲᲀᛷᲈ.ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index, this.ᲁᲈᲁᛶ);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
