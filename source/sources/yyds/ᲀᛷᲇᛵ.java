package yyds;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛷᲇᛵ implements ᛵᛳᛷᛷ, ᛷᛱᛴᲇ, ᲈᲈᛷᛱ, ᛱᲁᲀᛵ, ᲁᛲᛱᛱ, ᛳᛶᛲᛱ, ᛲᲈᲈᛸ, ᛱᲇᛷᛷ, ᛱᛶᛸᲀ, ᛱᲁᛴᲇ {
    public static ᲀᛷᲇᛵ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᛷᲇᛵ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public static byte[] ᛵᲇᛴᲇ(List list) {
        ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
        for (String str : ᛸᛳᛶᲁ(list)) {
            r0.ᲀᲈᛳᲁ(str.length());
            r0.ᛷᲀᛴᛱ(str);
        }
        return r0.ᛴᛱᛲᛵ(r0.ᛲᛲᛸᲈ);
    }

    public static String ᛶᛱᛳᛸ(String str) {
        String string;
        if (str == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614975437017088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614988321918976L)).replace('\r', '\n')).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static ArrayList ᛸᛳᛶᲁ(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ᛳᛲᲈᛸ) obj) != ᛳᛲᲈᛸ.ᛲᛲᛸᲈ) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ᛳᛲᲈᛸ) it.next()).ᛴᛱᛲᛵ);
        }
        return arrayList2;
    }

    public static void ᲁᛵᲀᛵ(ᛷᛱᲁᛵ r3, Object obj) {
        ᛲᲁᛶᛱ r4 = (ᛲᲁᛶᛱ) obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-13800274661376L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-13843224334336L);
        r3.ᲈᛵᲇᛶ(1, r4.ᛶᛴᛵᲁ);
        r3.ᲈᛵᲇᛶ(2, r4.ᲈᛵᲇᛶ);
        r3.ᲈᛵᲇᛶ(3, r4.ᲇᛲᛲᛳ);
        r3.ᲈᛵᲇᛶ(4, r4.ᛸᛲᛵᲁ);
        r3.ᲈᛵᲇᛶ(5, r4.ᲇᛸᛵᛶ);
        r3.ᲈᛵᲇᛶ(6, r4.ᛴᛱᛲᛵ);
        r3.ᲁᛵᲀᛵ(7, r4.ᛲᛲᛸᲈ);
        r3.ᲁᛵᲀᛵ(8, r4.ᲁᲈᲁᛶ);
        String str = r4.ᛸᛳᛱᛷ;
        if (str == null) {
            r3.ᛸᛳᛱᛷ(9);
        } else {
            r3.ᲈᛵᲇᛶ(9, str);
        }
        String str2 = r4.ᲀᛵᛵᲁ;
        if (str2 == null) {
            r3.ᛸᛳᛱᛷ(10);
        } else {
            r3.ᲈᛵᲇᛶ(10, str2);
        }
        String str3 = r4.ᛷᲈᛸᲀ;
        if (str3 == null) {
            r3.ᛸᛳᛱᛷ(11);
        } else {
            r3.ᲈᛵᲇᛶ(11, str3);
        }
        String str4 = r4.ᲁᲈᛳᛸ;
        if (str4 == null) {
            r3.ᛸᛳᛱᛷ(12);
        } else {
            r3.ᲈᛵᲇᛶ(12, str4);
        }
    }

    public static ᛴᛲᲀᲈ ᲈᛴᛱᲇ(Aweme aweme, Comment comment) {
        String str;
        String str2;
        User user;
        String str3;
        User user2;
        String string;
        User user3;
        User user4;
        String str4 = ᛶᛱᛳᛸ(aweme != null ? aweme.desc : null);
        if (str4 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
            str4 = ᛶᛱᛳᛸ(comment != null ? comment.text : null);
        }
        if (aweme == null || (str = aweme.aid) == null) {
            str = comment != null ? comment.awemeId : null;
        }
        String str5 = ᛶᛱᛳᛸ(str);
        String str6 = str5 != null ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(128, str5) : null;
        if (aweme == null || (user4 = aweme.author) == null || (str2 = user4.uid) == null) {
            str2 = (comment == null || (user = comment.user) == null) ? null : user.uid;
        }
        String str7 = ᛶᛱᛳᛸ(str2);
        String str8 = str7 != null ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(128, str7) : null;
        if (aweme == null || (user3 = aweme.author) == null || (str3 = user3.nickname) == null) {
            str3 = (comment == null || (user2 = comment.user) == null) ? null : user2.nickname;
        }
        String str9 = ᛶᛱᛳᛸ(str3);
        String str10 = str9 != null ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(200, str9) : null;
        if (str4 == null) {
            string = null;
            break;
        }
        ᲈᛵᛱᲀ r8 = new ᲈᛵᛱᲀ(str4);
        do {
            if (!r8.hasNext()) {
                string = null;
                break;
            }
            String str11 = (String) r8.next();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-614996911853568L);
            string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str11).toString();
        } while (string.length() <= 0);
        ᛴᛲᲀᲈ r2 = new ᛴᛲᲀᲈ(str6, str8, str10, string != null ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(120, string) : null, str4 != null ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(8000, str4) : null);
        if (r2.ᛶᛴᛵᲁ()) {
            return r2;
        }
        return null;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 13:
                int iHashCode = hashCode();
                ᛶᛸᛵᛶ.ᲀᛵᛵᲁ(16);
                return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + "<" + ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᲇᲇᲈᲀ.class).ᲇᛲᛲᛳ() + ">";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᛲᛲᛸᲈ(ᲁᛱᛵᲁ r1) {
        return false;
    }

    @Override // yyds.ᛲᲈᲈᛸ
    public final boolean ᛲᛴᲁᛷ(Object obj) {
        return true;
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᛴᛱᛲᛵ(ᲁᛱᛵᲁ r1) {
        return ᲁᛱᛶᛷ.ᲈᛴᛱᲇ(ᲈᛳᛷᛷ.ᲇᛲᛲᛳ(ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1), false));
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᛵᛷᛶ(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // yyds.ᛵᲁᲀᲁ
    public final boolean ᛶᛲᲁᲀ(Object obj, File file, ᛲᛷᛴᛶ r3) {
        try {
            ᛲᛱᛱᲀ.ᲇᛸᛵᛶ(((ᛵᲁᲈᛴ) ((ᛳᛶᛴᲁ) obj).get()).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final Class ᛶᛴᛵᲁ() {
        return ParcelFileDescriptor.class;
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᛷᲈᛸᲀ(ᲀᛷᲈᲁ r2) {
        ᛵᲁᛲᲇ r1 = r2.ᛵᲇᛴᲇ();
        boolean z = false;
        if (r1 != null && r1.ᛸᛳᛱᛷ) {
            z = true;
        }
        return !z;
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᛸᛲᛵᲁ(int i, Serializable serializable) {
    }

    @Override // yyds.ᛱᲁᲀᛵ
    public final boolean ᛸᛳᛱᛷ(String str) {
        return true;
    }

    @Override // yyds.ᛷᛱᛴᲇ
    public final int ᛸᛴᲈᛳ(ᛲᛷᛴᛶ r1) {
        return 1;
    }

    @Override // yyds.ᲈᲈᛷᛱ
    public final void ᲀᛵᛵᲁ(String str, StringBuilder sb) {
        try {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt == '/') {
                    sb.append("\\/");
                } else if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                sb.append(cCharAt);
                            } else {
                                sb.append("\\u");
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                sb.append("0123456789ABCDEF".charAt(cCharAt & 15));
                            }
                            break;
                    }
                } else {
                    sb.append("\\\\");
                }
            }
        } catch (IOException unused) {
            throw new RuntimeException("Impossible Error");
        }
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        return new ᛸᛳᲇᛷ(r3.ᛲᛲᛸᲈ(Uri.class, AssetFileDescriptor.class), (byte) 0);
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᲁᲈᛳᛸ() {
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final void ᲁᲈᲁᛶ(ᲀᛷᲈᲁ r8, long j, ᛷᛶᛱᲁ r11, int i, boolean z) {
        ᛶᛸᲁᛳ r7 = r8.ᛶᲈᛸ;
        ᛴᛶᛴᲀ r9 = (ᛴᛶᛴᲀ) r7.ᛸᛳᛱᛷ;
        ᛱᲇᛶᛲ r12 = ᛴᛶᛴᲀ.ᛳᲁᲇ;
        ((ᛴᛶᛴᲀ) r7.ᛸᛳᛱᛷ).ᛴᛴᛷᛸ(ᛴᛶᛴᲀ.ᛶᛷᛷᛶ, r9.ᛳᛷᲀᛵ(j), r11, 1, z);
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final void ᲇᛲᛲᛳ(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final int ᲇᛸᛵᛶ() {
        return 8;
    }

    @Override // yyds.ᛵᛳᛷᛷ
    public final Object ᲇᲈᛱᛵ(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᲈᛵᲇᛶ(ᛷᛶᛱᲁ r1, ᲀᛷᲈᲁ r2) {
        return false;
    }

    @Override // yyds.ᛱᲁᛴᲇ
    public final void ᲈᛶᛱᛳ(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }
}
