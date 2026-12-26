package yyds;

import android.content.ClipData;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛶᛸ implements ᛵᛸᲈᲁ {
    public final ContentInfo ᛶᛴᛵᲁ;

    public ᛴᛸᛶᛸ(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.ᛶᛴᛵᲁ = ᛸᛱᲇᛶ.ᛸᛳᛱᛷ(contentInfo);
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final int getSource() {
        return this.ᛶᛴᛵᲁ.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.ᛶᛴᛵᲁ + "}";
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final ClipData ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ.getClip();
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final ContentInfo ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final int ᲈᛵᲇᛶ() {
        return this.ᛶᛴᛵᲁ.getFlags();
    }
}
