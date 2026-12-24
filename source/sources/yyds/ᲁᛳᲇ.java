package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛳᲇ {
    public Object ᛲᛲᛸᲈ;
    public Object ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᲁᛳᲇ(Context context, AlertDialog alertDialog, ᛶᲇᛸᛵ r4, LinearLayout linearLayout, ImageView imageView, TextView textView) {
        final byte b = 1;
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲇᛲᛲᛳ = context;
        this.ᛸᛲᛵᲁ = alertDialog;
        this.ᲇᛸᛵᛶ = r4;
        this.ᛴᛱᛲᛵ = linearLayout;
        this.ᲈᛵᲇᛶ = -1;
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲈᲈᲈ
            public final /* synthetic */ ᲁᛳᲇ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ᲁᛳᲇ r3 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r3.ᛲᛲᛸᲈ();
                        AlertDialog alertDialog2 = (AlertDialog) r3.ᛸᛲᛵᲁ;
                        if (alertDialog2.isShowing()) {
                            alertDialog2.dismiss();
                        }
                        break;
                    default:
                        new AlertDialog.Builder((Context) r3.ᲇᛲᛲᛳ).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350177818316800L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350199293153280L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350259422695424L), new ᛳᛲᛶᛵ(r3, (byte) 3)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350272307597312L), (DialogInterface.OnClickListener) null).show();
                        break;
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲈᲈᲈ
            public final /* synthetic */ ᲁᛳᲇ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ᲁᛳᲇ r3 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r3.ᛲᛲᛸᲈ();
                        AlertDialog alertDialog2 = (AlertDialog) r3.ᛸᛲᛵᲁ;
                        if (alertDialog2.isShowing()) {
                            alertDialog2.dismiss();
                        }
                        break;
                    default:
                        new AlertDialog.Builder((Context) r3.ᲇᛲᛲᛳ).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350177818316800L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350199293153280L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350259422695424L), new ᛳᛲᛶᛵ(r3, (byte) 3)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-350272307597312L), (DialogInterface.OnClickListener) null).show();
                        break;
                }
            }
        });
        ᛸᛲᛵᲁ();
    }

    public static ArrayList ᲁᲈᲁᛶ(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int length = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '&', i, 4);
            if (length == -1) {
                length = str.length();
            }
            int i2 = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, '=', i, 4);
            if (i2 == -1 || i2 > length) {
                arrayList.add(str.substring(i, length));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, i2));
                arrayList.add(str.substring(i2 + 1, length));
            }
            i = length + 1;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                StringBuilder sb = new StringBuilder();
                String str = (String) this.ᲇᛲᛲᛳ;
                if (str != null) {
                    sb.append(str);
                    sb.append("://");
                } else {
                    sb.append("//");
                }
                if (((String) this.ᛸᛲᛵᲁ).length() > 0 || ((String) this.ᲇᛸᛵᛶ).length() > 0) {
                    sb.append((String) this.ᛸᛲᛵᲁ);
                    if (((String) this.ᲇᛸᛵᛶ).length() > 0) {
                        sb.append(':');
                        sb.append((String) this.ᲇᛸᛵᛶ);
                    }
                    sb.append('@');
                }
                String str2 = (String) this.ᛴᛱᛲᛵ;
                if (str2 != null) {
                    if (ᛷᛶᲈᛳ.ᛳᲁᲇ(str2, ':')) {
                        sb.append('[');
                        sb.append((String) this.ᛴᛱᛲᛵ);
                        sb.append(']');
                    } else {
                        sb.append((String) this.ᛴᛱᛲᛵ);
                    }
                }
                int i = -1;
                if (this.ᲈᛵᲇᛶ != -1 || ((String) this.ᲇᛲᛲᛳ) != null) {
                    int i2 = ᲇᛲᛲᛳ();
                    String str3 = (String) this.ᲇᛲᛲᛳ;
                    if (str3 == null) {
                        sb.append(':');
                        sb.append(i2);
                    } else {
                        if (str3.equals("http")) {
                            i = 80;
                        } else if (str3.equals("https")) {
                            i = 443;
                        }
                        if (i2 != i) {
                            sb.append(':');
                            sb.append(i2);
                        }
                    }
                }
                ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sb.append('/');
                    sb.append((String) arrayList.get(i3));
                }
                if (((ArrayList) this.ᛸᛳᛱᛷ) != null) {
                    sb.append('?');
                    ArrayList arrayList2 = (ArrayList) this.ᛸᛳᛱᛷ;
                    ᲇᛳᲇᛸ r2 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, arrayList2.size()), 2);
                    int i4 = r2.ᛴᛱᛲᛵ;
                    int i5 = r2.ᛲᛲᛸᲈ;
                    int i6 = r2.ᲁᲈᲁᛶ;
                    if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                        while (true) {
                            String str4 = (String) arrayList2.get(i4);
                            String str5 = (String) arrayList2.get(i4 + 1);
                            if (i4 > 0) {
                                sb.append('&');
                            }
                            sb.append(str4);
                            if (str5 != null) {
                                sb.append('=');
                                sb.append(str5);
                            }
                            if (i4 != i5) {
                                i4 += i6;
                            }
                        }
                    }
                }
                if (((String) this.ᛲᛲᛸᲈ) != null) {
                    sb.append('#');
                    sb.append((String) this.ᛲᛲᛸᲈ);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ() {
        MediaPlayer mediaPlayer = (MediaPlayer) this.ᛲᛲᛸᲈ;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
        }
        this.ᛲᛲᛸᲈ = null;
        this.ᲈᛵᲇᛶ = -1;
    }

    public final void ᛴᛱᛲᛵ(String str) {
        this.ᲇᛸᛵᛶ = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
    }

    public final void ᛶᛴᛵᲁ(String str, String str2) {
        ArrayList arrayList = (ArrayList) this.ᛸᛳᛱᛷ;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.ᛸᛳᛱᛷ = arrayList;
        }
        arrayList.add(ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91));
        ((ArrayList) this.ᛸᛳᛱᛷ).add(str2 != null ? ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91) : null);
    }

    public final void ᛸᛲᛵᲁ() {
        LinearLayout linearLayout = (LinearLayout) this.ᛴᛱᛲᛵ;
        ᛳᛷᛶᛱ.ᛶᛴᛵᲁ.getClass();
        List list = ᛳᛷᛶᛱ.ᲈᛵᲇᛶ();
        boolean zIsEmpty = list.isEmpty();
        ᛶᲇᛸᛵ r3 = (ᛶᲇᛸᛵ) this.ᲇᛸᛵᛶ;
        byte b = 0;
        if (zIsEmpty) {
            r3.setVisibility(8);
            linearLayout.setVisibility(0);
            return;
        }
        r3.setVisibility(0);
        linearLayout.setVisibility(8);
        ᛸᲁᛲᛸ r0 = new ᛸᲁᛲᛸ(new ArrayList(list), new ᲁᲈᛳᛸ(this, (byte) 15), new ᛲᛷᲇᛱ(this, b), new ᛲᛷᲇᛱ(this, (byte) 1));
        this.ᲁᲈᲁᛶ = r0;
        r3.setAdapter(r0);
        r3.setLayoutManager(new LinearLayoutManager(1));
    }

    public final void ᛸᛳᛱᛷ(String str) {
        this.ᛸᛲᛵᲁ = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
    }

    public final int ᲇᛲᛲᛳ() {
        int i = this.ᲈᛵᲇᛶ;
        if (i != -1) {
            return i;
        }
        String str = (String) this.ᲇᛲᛲᛳ;
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[EDGE_INSN: B:31:0x0078->B:32:0x0079 BREAK  A[LOOP:0: B:13:0x0050->B:30:0x0073]] */
    public final void ᲇᛸᛵᛶ(ᲀᛳᛱᲈ r20, String str) {
        int i;
        Object obj;
        Object obj2;
        int i2;
        int i3;
        int i4;
        int i5;
        char cCharAt;
        String str2 = str;
        ArrayList arrayList = (ArrayList) this.ᲁᲈᲁᛶ;
        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
        int i6 = ᛷᲇᛱᛳ.ᛲᛲᛸᲈ(str2, 0, str2.length());
        int i7 = ᛷᲇᛱᛳ.ᲁᲈᲁᛶ(str2, i6, str2.length());
        byte b = -1;
        if (i7 - i6 < 2) {
            i = -1;
            break;
        }
        char cCharAt2 = str2.charAt(i6);
        char c = 'a';
        if ((ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt2, 97) >= 0 && ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt2, 122) <= 0) || (ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt2, 65) >= 0 && ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt2, 90) <= 0)) {
            i = i6 + 1;
            while (true) {
                if (i < i7) {
                    char cCharAt3 = str2.charAt(i);
                    if ((c > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                        if (cCharAt3 == ':') {
                            break;
                        } else {
                            break;
                        }
                    } else {
                        i++;
                        c = 'a';
                    }
                }
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        if (i != -1) {
            int i8 = i;
            i2 = 1;
            obj2 = "https";
            obj = "http";
            if (str2.regionMatches(true, i6, "https:", 0, 6)) {
                this.ᲇᛲᛲᛳ = obj2;
                i6 += 6;
                str2 = str;
            } else {
                str2 = str;
                if (!str2.regionMatches(true, i6, "http:", 0, 5)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str2.substring(0, i8) + '\'');
                }
                this.ᲇᛲᛲᛳ = obj;
                i6 += 5;
            }
        } else {
            obj = "http";
            obj2 = "https";
            i2 = 1;
            if (r20 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str2.length() > 6 ? ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(6, str2).concat("...") : str2));
                return;
            }
            this.ᲇᛲᛲᛳ = r20.ᛶᛴᛵᲁ;
        }
        int i9 = i6;
        int i10 = 0;
        while (true) {
            i3 = i2;
            if (i9 >= i7 || !((cCharAt = str2.charAt(i9)) == '/' || cCharAt == '\\')) {
                break;
            }
            i10++;
            i9++;
            i2 = i3;
        }
        byte b2 = 35;
        if (i10 >= 2 || r20 == null || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r20.ᛶᛴᛵᲁ, (String) this.ᲇᛲᛲᛳ)) {
            int i11 = i6 + i10;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i4 = ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(i11, i7, str2, "@/\\?#");
                byte bCharAt = i4 != i7 ? str2.charAt(i4) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i12 == 0) {
                        int i14 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str2, ':', i11, i4);
                        String str3 = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i11, i14, " \"':;<=>@[]^`{}|/\\?#", 112);
                        if (i13 != 0) {
                            str3 = ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder((String) this.ᛸᛲᛵᲁ), "%40", str3);
                        }
                        this.ᛸᛲᛵᲁ = str3;
                        if (i14 != i4) {
                            this.ᲇᛸᛵᛶ = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i14 + 1, i4, " \"':;<=>@[]^`{}|/\\?#", 112);
                            i12 = i3;
                        }
                        i13 = i3;
                    } else {
                        this.ᲇᛸᛵᛶ = ((String) this.ᲇᛸᛵᛶ) + "%40" + ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i11, i4, " \"':;<=>@[]^`{}|/\\?#", 112);
                    }
                    i11 = i4 + 1;
                    b2 = 35;
                    b = -1;
                }
            }
            int i15 = i11;
            while (true) {
                if (i15 < i4) {
                    char cCharAt4 = str2.charAt(i15);
                    if (cCharAt4 == ':') {
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i15++;
                            if (i15 >= i4) {
                                break;
                            }
                        } while (str2.charAt(i15) != ']');
                    }
                    i15++;
                } else {
                    i15 = i4;
                    break;
                }
            }
            int i16 = i15 + 1;
            if (i16 < i4) {
                this.ᛴᛱᛲᛵ = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(i11, i15, 4, str2));
                try {
                    i5 = Integer.parseInt(ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i16, i4, "", 120));
                    if (i3 > i5 || i5 >= 65536) {
                        i5 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.ᲈᛵᲇᛶ = i5;
                if (i5 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str2.substring(i16, i4) + '\"').toString());
                }
            } else {
                int i17 = -1;
                this.ᛴᛱᛲᛵ = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(i11, i15, 4, str2));
                String str4 = (String) this.ᲇᛲᛲᛳ;
                if (str4.equals(obj)) {
                    i17 = 80;
                } else if (str4.equals(obj2)) {
                    i17 = 443;
                }
                this.ᲈᛵᲇᛶ = i17;
            }
            if (((String) this.ᛴᛱᛲᛵ) == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str2.substring(i11, i15) + '\"').toString());
            }
            i6 = i4;
        } else {
            this.ᛸᛲᛵᲁ = r20.ᲇᛸᛵᛶ();
            this.ᲇᛸᛵᛶ = r20.ᛶᛴᛵᲁ();
            this.ᛴᛱᛲᛵ = r20.ᛸᛲᛵᲁ;
            this.ᲈᛵᲇᛶ = r20.ᲇᛸᛵᛶ;
            arrayList.clear();
            arrayList.addAll(r20.ᲇᛲᛲᛳ());
            if (i6 == i7 || str2.charAt(i6) == '#') {
                String str5 = r20.ᛸᛲᛵᲁ();
                this.ᛸᛳᛱᛷ = str5 != null ? ᲁᲈᲁᛶ(ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str5, 0, 0, " \"'<>#", 83)) : null;
            }
        }
        int i18 = ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(i6, i7, str2, "?#");
        if (i6 != i18) {
            char cCharAt5 = str2.charAt(i6);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                i6++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (i6 < i18) {
                int i19 = ᛷᲇᛱᛳ.ᲇᛲᛲᛳ(i6, i18, str2, "/\\");
                boolean z = i19 < i18;
                String str6 = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i6, i19, " \"<>^`{}|/\\?#", 112);
                if (!str6.equals(".") && !str6.equalsIgnoreCase("%2e")) {
                    if (!str6.equals("..") && !str6.equalsIgnoreCase("%2e.") && !str6.equalsIgnoreCase(".%2e") && !str6.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, str6);
                        } else {
                            arrayList.add(str6);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                i6 = z ? i19 + 1 : i19;
            }
        }
        if (i18 < i7 && str2.charAt(i18) == '?') {
            int i20 = ᛷᲇᛱᛳ.ᛸᛲᛵᲁ(str2, '#', i18, i7);
            this.ᛸᛳᛱᛷ = ᲁᲈᲁᛶ(ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i18 + 1, i20, " \"'<>#", 80));
            i18 = i20;
        }
        if (i18 >= i7 || str2.charAt(i18) != '#') {
            return;
        }
        this.ᛲᛲᛸᲈ = ᛳᛴᛱᛸ.ᲇᛸᛵᛶ(str2, i18 + 1, i7, "", 48);
    }

    public final ᲀᛳᛱᲈ ᲈᛵᲇᛶ() {
        ArrayList arrayList;
        String str = (String) this.ᲇᛲᛲᛳ;
        if (str == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("scheme == null");
            return null;
        }
        String str2 = ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 7, (String) this.ᛸᛲᛵᲁ);
        String str3 = ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 7, (String) this.ᲇᛸᛵᛶ);
        String str4 = (String) this.ᛴᛱᛲᛵ;
        if (str4 == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("host == null");
            return null;
        }
        int i = ᲇᛲᛲᛳ();
        ArrayList arrayList2 = (ArrayList) this.ᲁᲈᲁᛶ;
        ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 7, (String) it.next()));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.ᛸᛳᛱᛷ;
        if (arrayList4 != null) {
            arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList4, 10));
            for (String str5 : arrayList4) {
                arrayList.add(str5 != null ? ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 3, str5) : null);
            }
        } else {
            arrayList = null;
        }
        String str6 = (String) this.ᛲᛲᛸᲈ;
        return new ᲀᛳᛱᲈ(str, str2, str3, str4, i, arrayList, str6 != null ? ᛳᛴᛱᛸ.ᲇᲈᛷᲈ(0, 0, 7, str6) : null, toString());
    }

    public ᲁᛳᲇ() {
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᛸᛲᛵᲁ = "";
        this.ᲇᛸᛵᛶ = "";
        this.ᲈᛵᲇᛶ = -1;
        this.ᲁᲈᲁᛶ = ᛸᲁᛴᛵ.ᲇᲈᛷᲈ("");
    }
}
