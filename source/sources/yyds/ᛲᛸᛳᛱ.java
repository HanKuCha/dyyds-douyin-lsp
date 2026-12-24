package yyds;

import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛸᛳᛱ {
    public final ᲁᛴᛱᛵ ᛶᛴᛵᲁ;
    public final WeakReference ᲈᛵᲇᛶ;

    public ᛲᛸᛳᛱ(User user, ᲁᛴᛱᛵ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1024474798886912L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1024496273723392L);
        this.ᛶᛴᛵᲁ = r4;
        this.ᲈᛵᲇᛶ = new WeakReference(user);
    }

    public final boolean ᛶᛴᛵᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1024522043527168L);
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1024556403265536L))) {
            return false;
        }
        User user = (User) this.ᲈᛵᲇᛶ.get();
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(user != null ? user.uid : null, str);
    }
}
