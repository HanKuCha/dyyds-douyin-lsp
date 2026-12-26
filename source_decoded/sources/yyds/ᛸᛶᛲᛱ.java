package yyds;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛲᛱ {
    public final /* synthetic */ StaggeredGridLayoutManager ᛲᛲᛸᲈ;
    public int[] ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛸᛶᛲᛱ(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.ᛲᛲᛸᲈ = staggeredGridLayoutManager;
        ᛶᛴᛵᲁ();
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ = -1;
        this.ᲈᛵᲇᛶ = Integer.MIN_VALUE;
        this.ᲇᛲᛲᛳ = false;
        this.ᛸᛲᛵᲁ = false;
        this.ᲇᛸᛵᛶ = false;
        int[] iArr = this.ᛴᛱᛲᛵ;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
