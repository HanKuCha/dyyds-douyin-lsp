package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import yyds.ᛱᛵᛲᲈ;
import yyds.ᛶᲇᛱᛷ;
import yyds.ᛷᛱᛲᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ᛱᛵᛲᲈ r5) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ᛷᛱᛲᛵ r1 = remoteActionCompat.ᛶᛴᛵᲁ;
        boolean z = true;
        if (r5.ᲇᛸᛵᛶ(1)) {
            r1 = r5.ᛲᛲᛸᲈ();
        }
        remoteActionCompat.ᛶᛴᛵᲁ = (IconCompat) r1;
        CharSequence charSequence = remoteActionCompat.ᲈᛵᲇᛶ;
        if (r5.ᲇᛸᛵᛶ(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ᛶᲇᛱᛷ) r5).ᲇᛸᛵᛶ);
        }
        remoteActionCompat.ᲈᛵᲇᛶ = charSequence;
        CharSequence charSequence2 = remoteActionCompat.ᲇᛲᛲᛳ;
        if (r5.ᲇᛸᛵᛶ(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ᛶᲇᛱᛷ) r5).ᲇᛸᛵᛶ);
        }
        remoteActionCompat.ᲇᛲᛲᛳ = charSequence2;
        remoteActionCompat.ᛸᛲᛵᲁ = (PendingIntent) r5.ᛴᛱᛲᛵ(remoteActionCompat.ᛸᛲᛵᲁ, 4);
        boolean z2 = remoteActionCompat.ᲇᛸᛵᛶ;
        if (r5.ᲇᛸᛵᛶ(5)) {
            z2 = ((ᛶᲇᛱᛷ) r5).ᲇᛸᛵᛶ.readInt() != 0;
        }
        remoteActionCompat.ᲇᛸᛵᛶ = z2;
        boolean z3 = remoteActionCompat.ᛴᛱᛲᛵ;
        if (!r5.ᲇᛸᛵᛶ(6)) {
            z = z3;
        } else if (((ᛶᲇᛱᛷ) r5).ᲇᛸᛵᛶ.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.ᛴᛱᛲᛵ = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ᛱᛵᛲᲈ r5) {
        r5.getClass();
        IconCompat iconCompat = remoteActionCompat.ᛶᛴᛵᲁ;
        r5.ᲁᲈᲁᛶ(1);
        r5.ᛸᛳᛱᛷ(iconCompat);
        CharSequence charSequence = remoteActionCompat.ᲈᛵᲇᛶ;
        r5.ᲁᲈᲁᛶ(2);
        Parcel parcel = ((ᛶᲇᛱᛷ) r5).ᲇᛸᛵᛶ;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.ᲇᛲᛲᛳ;
        r5.ᲁᲈᲁᛶ(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.ᛸᛲᛵᲁ;
        r5.ᲁᲈᲁᛶ(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.ᲇᛸᛵᛶ;
        r5.ᲁᲈᲁᛶ(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.ᛴᛱᛲᛵ;
        r5.ᲁᲈᲁᛶ(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
