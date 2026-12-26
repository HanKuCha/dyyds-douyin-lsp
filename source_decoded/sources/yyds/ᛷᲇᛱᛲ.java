package yyds;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛱᛲ {
    public final TextView ᛶᛴᛵᲁ;
    public final ᛷᛲᛴᛵ ᲈᛵᲇᛶ;

    public ᛷᲇᛱᛲ(TextView textView) {
        this.ᛶᛴᛵᲁ = textView;
        this.ᲈᛵᲇᛶ = new ᛷᛲᛴᛵ(textView);
    }

    public final void ᛶᛴᛵᲁ(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.ᛶᛴᛵᲁ.getContext().obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛸᛳᛱᛷ, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ᲇᛲᛲᛳ(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void ᲇᛲᛲᛳ(boolean z) {
        ((ᲈᛳᛷᛷ) this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).ᲀᲈᛳᲁ(z);
    }

    public final void ᲈᛵᲇᛶ(boolean z) {
        ((ᲈᛳᛷᛷ) this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).ᲇᛵᲀᛷ(z);
    }
}
