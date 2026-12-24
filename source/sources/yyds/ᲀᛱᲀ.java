package yyds;

import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᛱᲀ implements ᲀᛲᛷᛴ, ᛵᛴᛴᛷ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛱᲀ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    @Override // yyds.ᲀᛲᛷᛴ
    public final void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r11) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛷᛳᛸ r10 = (ᛷᛷᛳᛸ) obj2;
                ᲀᛸᲁᛱ r3 = (ᲀᛸᲁᛱ) obj;
                boolean z = ((ᛱᛷᲇᛸ) r11).ᛷᲀᛸᛶ == 2;
                if (z) {
                    int i = r10.ᛴᛱᛲᛵ;
                    ArrayList arrayList = ᛱᲁᛸᛴ.ᛶᛴᛵᲁ();
                    arrayList.remove(Integer.valueOf(i));
                    arrayList.add(0, Integer.valueOf(i));
                    if (arrayList.size() > 8) {
                        arrayList.subList(8, arrayList.size()).clear();
                    }
                    ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130765119033344L), ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130851018379264L), null, null, null, 62));
                }
                r3.ᲁᲈᲁᛶ(z ? Integer.valueOf(r10.ᛴᛱᛲᛵ) : null);
                break;
            case 1:
            default:
                ᲀᛶᛱᲀ r4 = (ᲀᛶᛱᲀ) obj;
                if (((AtomicBoolean) obj2).compareAndSet(true, false)) {
                    ᛲᛱᲈᲁ r12 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650078204727296L);
                    ᛲᛱᲈᲁ.ᛴᛱᛲᛵ.remove(r4);
                }
                break;
            case 2:
                ᛸᛲᲁᲀ r5 = (ᛸᛲᲁᲀ) obj;
                if (((AtomicBoolean) obj2).compareAndSet(true, false)) {
                    ᛷᛷᛵᛶ r13 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-629788779220992L);
                    ᛷᛷᛵᛶ.ᲁᲈᲁᛶ.remove(r5);
                }
                break;
        }
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r7) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case 1:
                ᛷᲈᲈᛸ r0 = (ᛷᲈᲈᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308173038161920L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308228872736768L);
                ᛱᛲᛱᛴ r6 = r7.ᛶᛴᛵᲁ;
                int i = r6.ᲁᲈᲁᛶ(519).ᛸᛲᛵᲁ;
                int i2 = r6.ᲁᲈᲁᛶ(8).ᛸᛲᛵᲁ;
                ((View) obj2).setPaddingRelative(r0.ᛶᛴᛵᲁ, r0.ᲈᛵᲇᛶ, r0.ᲇᛲᛲᛳ, Math.max(i, i2) + r0.ᛸᛲᛵᲁ);
                break;
            case 2:
            default:
                List list = MainActivity.ᛴᛸᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414799896252416L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414855730827264L);
                ((MainActivity) obj2).ᲈᛵᲇᛶ((ᲀᲈᛸᛳ) obj, r7);
                break;
            case 3:
                ᛷᲈᛵᛲ r5 = (ᛷᲈᛵᛲ) obj2;
                ᛶᲈᲈᛶ r1 = (ᛶᲈᲈᛶ) obj;
                if (!r5.ᛶᛴᛵᲁ) {
                    r5.ᲈᛵᲇᛶ(r7, new ᛶᲈᲈᛶ(r1));
                }
                break;
        }
        return r7;
    }
}
