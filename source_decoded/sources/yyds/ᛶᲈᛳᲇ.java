package yyds;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᛳᲇ extends ᲈᛳᛷᛷ {
    public boolean ᛷᲈᛸᲀ = true;
    public final TextView ᛸᛳᛱᛷ;
    public final ᲁᛸᲈᛵ ᲀᛵᛵᲁ;

    public ᛶᲈᛳᲇ(TextView textView) {
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = new ᲁᛸᲈᛵ(textView);
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final InputFilter[] ᛵᲇᛴᲇ(InputFilter[] inputFilterArr) {
        if (!this.ᛷᲈᛸᲀ) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof ᲁᛸᲈᛵ) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            ᲁᛸᲈᛵ r4 = this.ᲀᛵᛵᲁ;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = r4;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == r4) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    public final void ᛷᲀᛴᛱ() {
        TextView textView = this.ᛸᛳᛱᛷ;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.ᛷᲈᛸᲀ) {
            if (!(transformationMethod instanceof ᲈᲀᛸᛸ) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new ᲈᲀᛸᛸ(transformationMethod);
            }
        } else if (transformationMethod instanceof ᲈᲀᛸᛸ) {
            transformationMethod = ((ᲈᲀᛸᛸ) transformationMethod).ᛴᛱᛲᛵ;
        }
        textView.setTransformationMethod(transformationMethod);
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᲀᲈᛳᲁ(boolean z) {
        this.ᛷᲈᛸᲀ = z;
        ᛷᲀᛴᛱ();
        TextView textView = this.ᛸᛳᛱᛷ;
        textView.setFilters(ᛵᲇᛴᲇ(textView.getFilters()));
    }

    @Override // yyds.ᲈᛳᛷᛷ
    public final void ᲇᛵᲀᛷ(boolean z) {
        if (z) {
            ᛷᲀᛴᛱ();
        }
    }
}
