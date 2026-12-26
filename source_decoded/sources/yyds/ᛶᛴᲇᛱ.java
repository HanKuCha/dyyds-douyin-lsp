package yyds;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛴᲇᛱ extends ᛸᛸᲁᛷ {
    public ᛶᛴᲇᛱ(ᲀᲇᲈᲇ r1, WindowInsets windowInsets) {
        super(r1, windowInsets);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛴᲇᛱ)) {
            return false;
        }
        ᛶᛴᲇᛱ r5 = (ᛶᛴᲇᛱ) obj;
        return Objects.equals(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && Objects.equals(null, null) && ᛴᛱᛷ.ᛲᲀᛳᛶ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode();
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public ᛵᲇᲀᲇ ᛲᛲᛸᲈ() {
        DisplayCutout displayCutout = this.ᲇᛲᛲᛳ.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ᛵᲇᲀᲇ(displayCutout);
    }

    @Override // yyds.ᛱᛲᛱᛴ
    public ᲀᲇᲈᲇ ᛶᛴᛵᲁ() {
        return ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, this.ᲇᛲᛲᛳ.consumeDisplayCutout());
    }
}
