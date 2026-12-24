package yyds;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛲᛶᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛳᲇᲇᛶ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public int ᲀᛵᛵᲁ;
    public final /* synthetic */ TextView ᲁᛱᲇᛳ;
    public final /* synthetic */ long ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛲᛶᛸ(long j, ᛳᲇᲇᛶ r3, TextView textView, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲁᲈᛳᛸ = j;
        this.ᛶᛲᲁᲀ = r3;
        this.ᲁᛱᲇᛳ = textView;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005d -> B:15:0x0060). Please report as a decompilation issue!!! */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        int i;
        boolean z = this.ᛷᲈᛸᲀ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            i = (int) (this.ᲁᲈᛳᛸ / 1000);
            if (i >= 0 || !this.ᛶᛲᲁᲀ.ᛲᛴᲁᛷ) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            this.ᲁᛱᲇᛳ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826300712882176L) + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826317892751360L));
            this.ᲀᛵᛵᲁ = i;
            this.ᛷᲈᛸᲀ = true;
            Object obj2 = ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(1000L, this);
            ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r4) {
                return r4;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-826352252489728L));
                return null;
            }
            i = this.ᲀᛵᛵᲁ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        i--;
        if (i >= 0) {
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛲᛲᛶᛸ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᛲᛲᛶᛸ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r8);
    }
}
