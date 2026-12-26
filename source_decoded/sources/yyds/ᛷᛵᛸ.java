package yyds;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛸ implements ᛱᲁᲁᛷ, ᛵᛸᲈᲁ {
    public Bundle ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 0;
    public boolean ᛸᛲᛵᲁ;
    public byte ᲇᛲᛲᛳ;
    public Uri ᲇᛸᛵᛶ;
    public ClipData ᲈᛵᲇᛶ;

    public ᛷᛵᛸ(ᛷᛵᛸ r4) {
        ClipData clipData = r4.ᲈᛵᲇᛶ;
        clipData.getClass();
        this.ᲈᛵᲇᛶ = clipData;
        byte b = r4.ᲇᛲᛲᛳ;
        if (b < 0) {
            Locale locale = Locale.US;
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.ᲇᛲᛲᛳ = b;
        this.ᛸᛲᛵᲁ = r4.ᛸᛲᛵᲁ;
        this.ᲇᛸᛵᛶ = r4.ᲇᛸᛵᛶ;
        this.ᛴᛱᛲᛵ = r4.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final ᛶᲀᛵᲈ build() {
        return new ᛶᲀᛵᲈ(new ᛷᛵᛸ(this));
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final int getSource() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final void setExtras(Bundle bundle) {
        this.ᛴᛱᛲᛵ = bundle;
    }

    public final String toString() {
        String strValueOf;
        String str;
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                Uri uri = this.ᲇᛸᛵᛶ;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.ᲈᛵᲇᛶ.getDescription());
                sb.append(", source=");
                byte b = this.ᲇᛲᛲᛳ;
                if (b == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (b == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (b == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (b == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (b != 4) {
                    strValueOf = b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                boolean z = this.ᛸᛲᛵᲁ;
                sb.append(z ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(z ? 1 : 0));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(sb, this.ᛴᛱᛲᛵ != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final ClipData ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛱᲁᲁᛷ
    public final void ᛸᛲᛵᲁ(Uri uri) {
        this.ᲇᛸᛵᛶ = uri;
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final ContentInfo ᲇᛲᛲᛳ() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛱᲁᲁᛷ
    public final void ᲇᛸᛵᛶ(int i) {
        this.ᛸᛲᛵᲁ = i;
    }

    @Override // yyds.ᛵᛸᲈᲁ
    public final int ᲈᛵᲇᛶ() {
        return this.ᛸᛲᛵᲁ ? 1 : 0;
    }

    public /* synthetic */ ᛷᛵᛸ() {
    }
}
