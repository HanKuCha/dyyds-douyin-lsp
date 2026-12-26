package yyds;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛸᛸ implements TransformationMethod {
    public final TransformationMethod ᛴᛱᛲᛵ;

    public ᲈᲀᛸᛸ(TransformationMethod transformationMethod) {
        this.ᛴᛱᛲᛵ = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.ᛴᛱᛲᛵ;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ() != 1) {
            return charSequence;
        }
        ᛵᲁᛲᛱ r1 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
        r1.getClass();
        return r1.ᛴᛱᛲᛵ(0, charSequence.length(), 0, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
        TransformationMethod transformationMethod = this.ᛴᛱᛲᛵ;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z, i, rect);
        }
    }
}
