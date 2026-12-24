package yyds;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛱᲁᛸᛴ {
    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130859608313856L);
    }

    public static final ArrayList ᛶᛴᛵᲁ() {
        String string = ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130662039818240L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130747939164160L));
        if (string == null) {
            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130752234131456L);
        }
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return new ArrayList();
        }
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(string, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130756529098752L)}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ((String) it.next());
            if (num != null) {
                arrayList.add(num);
            }
        }
        return new ArrayList(arrayList);
    }

    public static final GradientDrawable ᲈᛵᲇᛶ(int i, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(10.0f);
        gradientDrawable.setColor(i);
        if (z) {
            gradientDrawable.setStroke(4, -1);
            return gradientDrawable;
        }
        gradientDrawable.setStroke(1, 436207616);
        return gradientDrawable;
    }
}
