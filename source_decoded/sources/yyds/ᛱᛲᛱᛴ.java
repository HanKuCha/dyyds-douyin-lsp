package yyds;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᛲᛱᛴ {
    public static final ᲀᲇᲈᲇ ᲈᛵᲇᛶ;
    public final ᲀᲇᲈᲇ ᛶᛴᛵᲁ;

    static {
        ᛸᲇᲈᛵ r0;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            r0 = new ᲈᛸᛲᛶ();
        } else if (i >= 35) {
            r0 = new ᲈᛶᛵᲁ();
        } else if (i >= 34) {
            r0 = new ᛵᛳᛱᛳ();
        } else {
            r0 = i >= 31 ? new ᲀᛶᛴᲁ() : new ᛱᲁᛵᲁ();
        }
        ᲈᛵᲇᛶ = r0.ᲈᛵᲇᛶ().ᛶᛴᛵᲁ.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ().ᛶᛴᛵᲁ.ᲇᛲᛲᛳ();
    }

    public ᛱᛲᛱᛴ(ᲀᲇᲈᲇ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛲᛱᛴ)) {
            return false;
        }
        ᛱᛲᛱᛴ r5 = (ᛱᛲᛱᛴ) obj;
        return ᲇᲈᛱᛵ() == r5.ᲇᲈᛱᛵ() && ᛲᛴᲁᛷ() == r5.ᛲᛴᲁᛷ() && Objects.equals(ᛷᲈᛸᲀ(), r5.ᛷᲈᛸᲀ()) && Objects.equals(ᲀᛵᛵᲁ(), r5.ᲀᛵᛵᲁ()) && Objects.equals(ᛲᛲᛸᲈ(), r5.ᛲᛲᛸᲈ());
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(ᲇᲈᛱᛵ()), Boolean.valueOf(ᛲᛴᲁᛷ()), ᛷᲈᛸᲀ(), ᲀᛵᛵᲁ(), ᛲᛲᛸᲈ());
    }

    public ᛵᲇᲀᲇ ᛲᛲᛸᲈ() {
        return null;
    }

    public boolean ᛲᛴᲁᛷ() {
        return false;
    }

    public List<Rect> ᛴᛱᛲᛵ(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean ᛵᛷᛶ(int i) {
        return true;
    }

    public void ᛵᲇᛴᲇ(int i) {
    }

    public void ᛶᛲᲁᲀ() {
    }

    public ᲀᲇᲈᲇ ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    public ᛱᛵᲁᲇ ᛷᲈᛸᲀ() {
        return ᛱᛵᲁᲇ.ᲇᛸᛵᛶ;
    }

    public void ᛸᛲᛵᲁ(View view) {
    }

    public ᛱᛵᲁᲇ ᛸᛳᛱᛷ(int i) {
        if ((i & 8) == 0) {
            return ᛱᛵᲁᲇ.ᲇᛸᛵᛶ;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unable to query the maximum insets for IME");
        return null;
    }

    public void ᛸᛳᛶᲁ(ᛲᲁᲇ r1) {
    }

    public void ᛸᛴᲈᛳ(Rect[][] rectArr) {
    }

    public ᛱᛵᲁᲇ ᲀᛵᛵᲁ() {
        return ᛱᛵᲁᲇ.ᲇᛸᛵᛶ;
    }

    public ᲀᲇᲈᲇ ᲁᛱᲇᛳ(int i, int i2, int i3, int i4) {
        return ᲈᛵᲇᛶ;
    }

    public void ᲁᛵᲀᛵ(ᛱᛵᲁᲇ[] r1) {
    }

    public void ᲁᲈᛳᛸ(View view) {
    }

    public ᛱᛵᲁᲇ ᲁᲈᲁᛶ(int i) {
        return ᛱᛵᲁᲇ.ᲇᛸᛵᛶ;
    }

    public ᲀᲇᲈᲇ ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ;
    }

    public List<Rect> ᲇᛸᛵᛶ(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean ᲇᲈᛱᛵ() {
        return false;
    }

    public void ᲈᛴᛱᲇ(Rect[][] rectArr) {
    }

    public ᲀᲇᲈᲇ ᲈᛵᲇᛶ() {
        return this.ᛶᛴᛵᲁ;
    }

    public void ᲈᛶᛱᛳ(ᲀᲇᲈᲇ r1) {
    }
}
