package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛴᲀ {
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᛴᛲᛴᲀ(Context context, XmlResourceParser xmlResourceParser) {
        this.ᛶᛴᛵᲁ = Float.NaN;
        this.ᲈᛵᲇᛶ = Float.NaN;
        this.ᲇᛲᛲᛳ = Float.NaN;
        this.ᛸᛲᛵᲁ = Float.NaN;
        this.ᲇᛸᛵᛶ = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), ᛴᲇᲇᲀ.ᲀᛵᛵᲁ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.ᲇᛸᛵᛶ);
                this.ᲇᛸᛵᛶ = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new ᛲᲀᛷᲈ().ᛶᛴᛵᲁ(context, resourceId);
                }
            } else if (index == 1) {
                this.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛸᛲᛵᲁ);
            } else if (index == 2) {
                this.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getDimension(index, this.ᲈᛵᲇᛶ);
            } else if (index == 3) {
                this.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getDimension(index, this.ᲇᛲᛲᛳ);
            } else if (index == 4) {
                this.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getDimension(index, this.ᛶᛴᛵᲁ);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
