package yyds;

import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛳᛱ {
    public final ᲁᛴᛱᛵ ᛶᛴᛵᲁ;
    public final WeakReference ᲈᛵᲇᛶ;

    public final boolean ᛶᛴᛵᲁ(String str) {
        String str2;
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && !str.equals("0")) {
            User user = (User) this.ᲈᛵᲇᛶ.get();
            if (user != null) {
                str2 = user.uid;
            } else {
                str2 = null;
            }
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ᛲᛸᛳᛱ(User user, ᲁᛴᛱᛵ r4) {
        this.ᛶᛴᛵᲁ = r4;
        this.ᲈᛵᲇᛶ = new WeakReference(user);
    }
}
