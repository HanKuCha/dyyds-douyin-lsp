package yyds;

import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛵᛵᛷ extends ᛳᲀᛳᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛸᛵᛵᛷ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᛳᲀᛳᛲ
    public final void ᲈᛵᲇᛶ(ᛶᲇᛸᛵ r9, int i, int i2) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᲈᛱᲇ r8 = (ᲀᲈᛱᲇ) obj;
                int iComputeHorizontalScrollOffset = r9.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = r9.computeVerticalScrollOffset();
                int i3 = r8.ᛶᛴᛵᲁ;
                int iComputeVerticalScrollRange = r8.ᲁᛵᲀᛵ.computeVerticalScrollRange();
                int i4 = r8.ᛸᛳᛶᲁ;
                r8.ᲈᛶᛱᛳ = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
                int iComputeHorizontalScrollRange = r8.ᲁᛵᲀᛵ.computeHorizontalScrollRange();
                int i5 = r8.ᛵᛷᛶ;
                boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
                r8.ᛵᲇᛴᲇ = z;
                if (r8.ᲈᛶᛱᛳ) {
                    float f = i4;
                    r8.ᲁᲈᛳᛸ = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                    r8.ᛷᲈᛸᲀ = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
                } else if (!z) {
                    if (r8.ᛸᛴᲈᛳ != 0) {
                        r8.ᲀᛵᛵᲁ(0);
                    }
                }
                if (r8.ᛵᲇᛴᲇ) {
                    float f2 = iComputeHorizontalScrollOffset;
                    float f3 = i5;
                    r8.ᛲᛴᲁᛷ = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
                    r8.ᲁᛱᲇᛳ = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
                }
                byte b2 = r8.ᛸᛴᲈᛳ;
                if (b2 == 0 || b2 == 1) {
                    r8.ᲀᛵᛵᲁ(1);
                }
                break;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404772678111232L);
                List list = MainActivity.ᛴᛸᲁᛷ;
                ((MainActivity) obj).ᲇᛱᲈᛵ();
                break;
            default:
                ((ᲇᛷᲇᛱ) obj).run();
                break;
        }
    }
}
