package yyds;

import android.os.LocaleList;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛲᛶ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲈᛲᛵᛷ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛳᛲᛶ(ᲈᛲᛵᛷ r1, byte b) {
        super(0);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        int actionMasked;
        byte b = this.ᛲᛲᛸᲈ;
        ᲈᛲᛵᛷ r5 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Boolean bool = (Boolean) r5.ᛸᛴᲈᛳ.getValue();
                bool.getClass();
                return bool;
            case 1:
                LocaleList locales = r5.getConfiguration().getLocales();
                ᲁᛶᛳᲀ r0 = new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(locales));
                if (locales.isEmpty()) {
                    r0 = new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(LocaleList.getDefault()));
                }
                ᲈᛸᛴᛷ r6 = r0.ᛶᛴᛵᲁ;
                int size = r6.ᛶᛴᛵᲁ.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new ᛸᛸᛵᛴ(r6.ᛶᛴᛵᲁ.get(i)));
                }
                return new ᲁᛵᛵᲇ(arrayList);
            case 2:
                MotionEvent motionEvent = r5.ᲈᛸᲇᛴ;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    r5.ᛵᲈᛲᛴ = SystemClock.uptimeMillis();
                    r5.post(r5.ᛱᛸᛷᲁ);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                r5.get_viewTreeOwners();
                return null;
        }
    }
}
