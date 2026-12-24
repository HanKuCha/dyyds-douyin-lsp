package yyds;

import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᛲᛷᛸ implements Runnable {
    public final /* synthetic */ ᛷᛷᲇᲈ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᲀᛶᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛷᛷᲈᛸ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛲᛷᛸ(ᛷᛷᲇᲈ r1, ᛷᛷᲈᛸ r2, ᲇᲀᛶᛲ r3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲀᛶᛲ r1 = this.ᛸᛳᛱᛷ;
        ᛷᛷᲈᛸ r2 = this.ᲁᲈᲁᛶ;
        ᛷᛷᲇᲈ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛷᲈᛸ r0 = r6.ᛲᛲᛸᲈ;
                FrameLayout frameLayout = r6.ᛴᛱᛲᛵ;
                if (r0 == r2 && r2.ᛴᛱᛲᛵ) {
                    int width = frameLayout.getWidth();
                    if (width < 1) {
                        width = 1;
                    }
                    int height = frameLayout.getHeight();
                    int i = height >= 1 ? height : 1;
                    ᲇᲀᛶᛲ r7 = r6.ᲈᛵᲇᛶ(((Number) r1.ᛴᛱᛲᛵ).intValue() - (width / 2), ((Number) r1.ᛲᛲᛸᲈ).intValue() - (i / 2), width, i);
                    int iIntValue = ((Number) r7.ᛴᛱᛲᛵ).intValue();
                    int iIntValue2 = ((Number) r7.ᛲᛲᛸᲈ).intValue();
                    r2.ᲀᛵᛵᲁ(iIntValue, iIntValue2);
                    ᛷᛸᛵᛴ r3 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iIntValue);
                    sb.append(',');
                    sb.append(iIntValue2);
                    String string = sb.toString();
                    r3.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15522556547072L);
                    ᛷᛸᛵᛴ.ᛴᛳᛶᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[118], string);
                    break;
                }
                break;
            default:
                r6.ᛴᛱᛲᛵ.postOnAnimation(new ᲇᛲᛷᛸ(r6, r2, r1, (byte) 0));
                break;
        }
    }
}
