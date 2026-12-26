package yyds;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲁᲈ implements ᛱᲁᲁᛷ {
    public final ContentInfo.Builder ᛶᛴᛵᲁ;

    public ᛲᛷᲁᲈ(ClipData clipData, int i) {
        this.ᛶᛴᛵᲁ = ᛸᛱᲇᛶ.ᛲᛲᛸᲈ(clipData, i);
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final ᛶᲀᛵᲈ build() {
        return new ᛶᲀᛵᲈ(new ᛴᛸᛶᛸ(this.ᛶᛴᛵᲁ.build()));
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final void setExtras(Bundle bundle) {
        this.ᛶᛴᛵᲁ.setExtras(bundle);
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final void ᛸᛲᛵᲁ(Uri uri) {
        this.ᛶᛴᛵᲁ.setLinkUri(uri);
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final void ᲇᛸᛵᛶ(int i) {
        this.ᛶᛴᛵᲁ.setFlags(i);
    }
}
