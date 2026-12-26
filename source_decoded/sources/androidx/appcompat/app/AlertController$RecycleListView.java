package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import yyds.ᛵᛸᛸᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class AlertController$RecycleListView extends ListView {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲈᛶᛱᛳ);
        this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }
}
