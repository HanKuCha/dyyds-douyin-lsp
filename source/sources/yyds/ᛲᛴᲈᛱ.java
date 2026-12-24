package yyds;

import android.content.ComponentName;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛴᲈᛱ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ MainActivity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᛴᲈᛱ(MainActivity mainActivity, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = mainActivity;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        MainActivity mainActivity = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᛵᲇᛴᲇ();
                return r1;
            case 1:
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᛵᲇᛴᲇ();
                return r1;
            case 2:
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲈᛶᛱᛳ();
                return r1;
            case 3:
                List list4 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲈᛶᛱᛳ();
                return r1;
            case 4:
                List list5 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲈᛶᛱᛳ();
                return r1;
            default:
                List list6 = MainActivity.ᛴᛸᲁᛷ;
                String packageName = mainActivity.getPackageName();
                String name = MainActivity.class.getName();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414464888803328L);
                int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(name, '.', 0, 6);
                if (i != -1) {
                    name = name.substring(0, i);
                }
                return new ComponentName(packageName, name.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414520723378176L)));
        }
    }
}
