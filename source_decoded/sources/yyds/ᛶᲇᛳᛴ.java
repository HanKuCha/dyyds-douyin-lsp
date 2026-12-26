package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛳᛴ {
    public static final SparseIntArray ᲀᛵᛵᲁ;
    public int ᛲᛲᛸᲈ;
    public float ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public String ᲁᲈᲁᛶ;
    public int ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ᲀᛵᛵᲁ = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void ᛶᛴᛵᲁ(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛴᲇᲇᲀ.ᛴᛱᛲᛵ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (ᲀᛵᛵᲁ.get(index)) {
                case 1:
                    this.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getFloat(index, this.ᲇᛸᛵᛶ);
                    break;
                case 2:
                    this.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getInt(index, this.ᲇᛲᛲᛳ);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = ᛸᛴᛷᛷ.ᲇᛸᛵᛶ[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.ᛶᛴᛵᲁ = ᛲᲀᛷᲈ.ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index, this.ᛶᛴᛵᲁ);
                    break;
                case 6:
                    this.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getInteger(index, this.ᲈᛵᲇᛶ);
                    break;
                case 7:
                    this.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index, this.ᛸᛲᛵᲁ);
                    break;
                case 8:
                    this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getInteger(index, this.ᛲᛲᛸᲈ);
                    break;
                case 9:
                    this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getFloat(index, this.ᛴᛱᛲᛵ);
                    break;
                case 10:
                    int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i2 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.ᲁᲈᲁᛶ = string;
                        if (string.indexOf("/") > 0) {
                            this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.ᛸᛳᛱᛷ);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
