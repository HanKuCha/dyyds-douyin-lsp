package yyds;

import android.R;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᲈᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public ᛳᲇᲈᛲ(int i, byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 10:
                this.ᲈᛵᲇᛶ = i;
                break;
            default:
                this.ᲈᛵᲇᛶ = i;
                this.ᲇᛲᛲᛳ = new IdentityHashMap();
                break;
        }
    }

    public static void ᛴᛱᛲᛵ(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() != 0) {
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }
    }

    public final String toString() {
        String str;
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
                int i = this.ᲈᛵᲇᛶ;
                if (i != 1) {
                    str = i != 2 ? "null" : "Finished";
                } else {
                    str = "BoundReached";
                }
                sb.append(str);
                sb.append(", endState=");
                sb.append((ᛲᲈᲇᛷ) this.ᲇᛲᛲᛳ);
                sb.append(')');
                return sb.toString();
            case 6:
                return new String((char[]) this.ᲇᛲᛲᛳ, 0, this.ᲈᛵᲇᛶ + 1);
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ(int i, ᛷᛸᛷᲈ r10) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            ᛷᛸᛷᲈ r1 = ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i2];
            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(0L, r10.ᛲᛲᛸᲈ - r1.ᛲᛲᛸᲈ) <= 0) {
                break;
            }
            r1.ᛴᛱᛲᛵ = i;
            ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i] = r1;
            i = i2;
        }
        ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i] = r10;
        r10.ᛴᛱᛲᛵ = i;
    }

    public final void ᛶᛴᛵᲁ(long j) {
        if (ᛸᛲᛵᲁ(j)) {
            return;
        }
        int i = this.ᲈᛵᲇᛶ;
        long[] jArrCopyOf = (long[]) this.ᲇᛲᛲᛳ;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length << 1));
            this.ᲇᛲᛲᛳ = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.ᲈᛵᲇᛶ) {
            this.ᲈᛵᲇᛶ = i + 1;
        }
    }

    public final void ᛷᲈᛸᲀ(long j) {
        int i = this.ᲈᛵᲇᛶ;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.ᲇᛲᛲᛳ)[i2]) {
                int i3 = this.ᲈᛵᲇᛶ - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.ᲇᛲᛲᛳ;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.ᲈᛵᲇᛶ--;
                return;
            }
            i2++;
        }
    }

    public final boolean ᛸᛲᛵᲁ(long j) {
        int i = this.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.ᲇᛲᛲᛳ)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public final void ᛸᛳᛱᛷ(ᛶᲁᲁᲁ r12) throws Throwable {
        Object obj;
        ᲈᲇᛱᲁ r11 = (ᲈᲇᛱᲁ) this.ᲇᛲᛲᛳ;
        ᛶᲇᛳᲈ r0 = new ᛶᲇᛳᲈ(r12);
        ᛵᛴᛸᛴ r1 = (ᛵᛴᛸᛴ) r11.ᲁᲈᲁᛶ;
        String str = (String) r1.ᲈᛵᲇᛶ;
        ᛷᛱᲁᛵ r4 = r0.ᲈᛵᲇᛶ("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = r4.ᛴᛱᛲᛵ() && r4.getLong(0) != 0;
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r4, null);
            if (z) {
                ᛷᛱᲁᛵ r3 = r0.ᲈᛵᲇᛶ("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String str2 = r3.ᛴᛱᛲᛵ() ? r3.ᛸᛲᛵᲁ(0) : null;
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, null);
                    if (!str.equals(str2) && !((String) r1.ᲇᛲᛲᛳ).equals(str2)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + str + ", found: " + str2).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r3, th);
                        throw th2;
                    }
                }
            } else {
                ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r0, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    ᛷᛲᲈᛲ r2 = r1.ᛸᛴᲈᛳ(r0);
                    if (!r2.ᛶᛴᛵᲁ) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + ((String) r2.ᲈᛵᲇᛶ)).toString());
                    }
                    r1.ᲈᛶᛱᛳ();
                    r11.ᲁᲈᲁᛶ(r0);
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    if (!(obj instanceof ᛴᲇᛴᛶ)) {
                        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r0, "END TRANSACTION");
                    }
                    Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                    if (th3 != null) {
                        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r0, "ROLLBACK TRANSACTION");
                        throw th3;
                    }
                } catch (Throwable th4) {
                    obj = new ᛴᲇᛴᛶ(th4);
                }
            }
            r1.ᲁᛵᲀᛵ(r0);
            for (ᲈᛷᛷᛳ r5 : (List) r11.ᛸᛳᛱᛷ) {
                r5.getClass();
                if (r0 instanceof ᛶᲇᛳᲈ) {
                    r5.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(r0.ᛴᛱᛲᛵ);
                }
            }
            r11.ᲁᲈᛳᛸ = r12;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r4, th5);
                throw th6;
            }
        }
    }

    public final void ᲀᛵᛵᲁ(ᛶᲁᲁᲁ r5, int i, int i2) {
        ᲈᲇᛱᲁ r4 = (ᲈᲇᛱᲁ) this.ᲇᛲᛲᛳ;
        ᛶᲇᛳᲈ r0 = new ᛶᲇᛳᲈ(r5);
        ᛵᛴᛸᛴ r6 = (ᛵᛴᛸᛴ) r4.ᲁᲈᲁᛶ;
        List<ᲈᲁᛲᛱ> list = ᲈᛳᛷᛷ.ᲁᛱᲇᛳ(((ᛵᛵᛷᲀ) r4.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ, i, i2);
        if (list == null) {
            r6.ᲇᛲᛲᛳ(r0);
            Iterator it = ((List) r4.ᛸᛳᛱᛷ).iterator();
            while (it.hasNext()) {
                ((ᲈᛷᛷᛳ) it.next()).getClass();
            }
            r6.ᛶᛴᛵᲁ(r0);
            return;
        }
        r6.ᛵᲇᛴᲇ(r0);
        for (ᲈᲁᛲᛱ r7 : list) {
            r7.getClass();
            if (!(r0 instanceof ᛶᲇᛳᲈ)) {
                throw new ᛶᛳᛵᛵ("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
            }
            byte b = r7.ᲇᛲᛲᛳ;
            ᛶᲁᲁᲁ r1 = r0.ᛴᛱᛲᛵ;
            switch (b) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    r1.ᲇᛸᛵᛶ("ALTER TABLE ward_items ADD COLUMN authorName TEXT DEFAULT NULL");
                    r1.ᲇᛸᛵᛶ("ALTER TABLE ward_items ADD COLUMN authorAvatar TEXT DEFAULT NULL");
                    break;
                case 1:
                    r1.ᲇᛸᛵᛶ("ALTER TABLE ward_items ADD COLUMN authorUid TEXT DEFAULT NULL");
                    break;
                default:
                    r1.ᲇᛸᛵᛶ("ALTER TABLE ward_items ADD COLUMN type TEXT DEFAULT NULL");
                    r1.ᲇᛸᛵᛶ("UPDATE ward_items SET type = 'video' WHERE cid = '-1'");
                    r1.ᲇᛸᛵᛶ("UPDATE ward_items SET type = 'comment' WHERE cid != '-1'");
                    break;
            }
        }
        ᛷᛲᲈᛲ r8 = r6.ᛸᛴᲈᛳ(r0);
        if (!r8.ᛶᛴᛵᲁ) {
            ᛶᲀᲁᛲ.ᛳᲈᲁᛲ((String) r8.ᲈᛵᲇᛶ, "Migration didn't properly handle: ");
        } else {
            r6.ᲈᛶᛱᛳ();
            r4.ᲁᲈᲁᛶ(r0);
        }
    }

    public final void ᲁᲈᛳᛸ(ᛷᛸᛷᲈ r10) {
        ᛷᛸᛷᲈ r11;
        int i = r10.ᛴᛱᛲᛵ;
        if (i == -1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
            return;
        }
        int i2 = this.ᲈᛵᲇᛶ;
        ᛷᛸᛷᲈ[] r3 = (ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ;
        ᛷᛸᛷᲈ r4 = r3[i2];
        r10.ᛴᛱᛲᛵ = -1;
        r3[i2] = null;
        this.ᲈᛵᲇᛶ = i2 - 1;
        if (r10 == r4) {
            return;
        }
        int i3 = ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(0L, r4.ᛲᛲᛸᲈ - r10.ᛲᛲᛸᲈ);
        if (i3 == 0) {
            ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i] = r4;
            r4.ᛴᛱᛲᛵ = i;
            return;
        }
        if (i3 >= 0) {
            ᛲᛲᛸᲈ(i, r4);
            return;
        }
        while (true) {
            int i4 = i << 1;
            int i5 = i4 + 1;
            int i6 = this.ᲈᛵᲇᛶ;
            if (i5 > i6) {
                if (i4 > i6) {
                    break;
                } else {
                    r11 = ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i4];
                }
            } else {
                ᛷᛸᛷᲈ[] r5 = (ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ;
                r11 = r5[i4];
                ᛷᛸᛷᲈ r6 = r5[i5];
                if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(0L, r6.ᛲᛲᛸᲈ - r11.ᛲᛲᛸᲈ) >= 0) {
                    r11 = r6;
                }
            }
            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(0L, r11.ᛲᛲᛸᲈ - r4.ᛲᛲᛸᲈ) <= 0) {
                break;
            }
            int i7 = r11.ᛴᛱᛲᛵ;
            r11.ᛴᛱᛲᛵ = i;
            ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i] = r11;
            i = i7;
        }
        ((ᛷᛸᛷᲈ[]) this.ᲇᛲᛲᛳ)[i] = r4;
        r4.ᛴᛱᛲᛵ = i;
    }

    public final void ᲁᲈᲁᛶ(ᛶᲁᲁᲁ r9) {
        ᲈᲇᛱᲁ r8 = (ᲈᲇᛱᲁ) this.ᲇᛲᛲᛳ;
        ᛶᲇᛳᲈ r0 = new ᛶᲇᛳᲈ(r9);
        ᛵᛴᛸᛴ r10 = (ᛵᛴᛸᛴ) r8.ᲁᲈᲁᛶ;
        ᛷᛱᲁᛵ r1 = r0.ᲈᛵᲇᛶ("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (r1.ᛴᛱᛲᛵ() && r1.getLong(0) == 0) {
                z = true;
            }
            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r1, null);
            r10.ᛶᛴᛵᲁ(r0);
            if (!z) {
                ᛷᛲᲈᛲ r2 = r10.ᛸᛴᲈᛳ(r0);
                if (!r2.ᛶᛴᛵᲁ) {
                    ᛶᲀᲁᛲ.ᛳᲈᲁᛲ((String) r2.ᲈᛵᲇᛶ, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            r8.ᲁᲈᲁᛶ(r0);
            r10.ᛸᛳᛶᲁ();
            Iterator it = ((List) r8.ᛸᛳᛱᛷ).iterator();
            while (it.hasNext()) {
                ((ᲈᛷᛷᛳ) it.next()).getClass();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r1, th);
                throw th2;
            }
        }
    }

    public final void ᲇᛲᛲᛳ(char c) {
        int i = this.ᲈᛵᲇᛶ + 1;
        this.ᲈᛵᲇᛶ = i;
        char[] cArr = (char[]) this.ᲇᛲᛲᛳ;
        if (cArr.length <= i) {
            char[] cArr2 = new char[(cArr.length << 1) + 1];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.ᲇᛲᛲᛳ = cArr2;
            cArr = cArr2;
        }
        cArr[this.ᲈᛵᲇᛶ] = c;
    }

    public final ᛶᲇᛳᲀ ᲇᛸᛵᛶ() {
        ᲀᛴᛶᛶ r1 = (ᲀᛴᛶᛶ) this.ᲇᛲᛲᛳ;
        ContextThemeWrapper contextThemeWrapper = r1.ᛶᛴᛵᲁ;
        ᛶᲇᛳᲀ r0 = new ᛶᲇᛳᲀ(contextThemeWrapper, this.ᲈᛵᲇᛶ);
        View view = r1.ᲇᛸᛵᛶ;
        ᛱᛳᲀᲀ r3 = r0.ᛷᲈᛸᲀ;
        if (view != null) {
            r3.ᲁᛱᲇᛳ = view;
        } else {
            CharSequence charSequence = r1.ᛸᛲᛵᲁ;
            if (charSequence != null) {
                r3.ᛸᛲᛵᲁ = charSequence;
                TextView textView = r3.ᲁᲈᛳᛸ;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = r1.ᲇᛲᛲᛳ;
            if (drawable != null) {
                r3.ᲀᛵᛵᲁ = drawable;
                ImageView imageView = r3.ᛷᲈᛸᲀ;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    r3.ᛷᲈᛸᲀ.setImageDrawable(drawable);
                }
            }
        }
        if (r1.ᛲᛲᛸᲈ != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) r1.ᲈᛵᲇᛶ.inflate(r3.ᛸᛳᛶᲁ, (ViewGroup) null);
            int i = r1.ᛸᛳᛱᛷ ? r3.ᲁᛵᲀᛵ : r3.ᲈᛶᛱᛳ;
            ListAdapter listAdapter = r1.ᛲᛲᛸᲈ;
            if (listAdapter == null) {
                listAdapter = new ᛸᛵᲇᛸ(contextThemeWrapper, i, R.id.text1, null);
            }
            r3.ᛲᛴᲁᛷ = listAdapter;
            r3.ᲇᲈᛱᛵ = r1.ᲀᛵᛵᲁ;
            if (r1.ᲁᲈᲁᛶ != null) {
                alertController$RecycleListView.setOnItemClickListener(new ᛱᛳᛶᛳ(r1, r3));
            }
            if (r1.ᛸᛳᛱᛷ) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            r3.ᲇᛸᛵᛶ = alertController$RecycleListView;
        }
        r0.setCancelable(true);
        r0.setCanceledOnTouchOutside(true);
        r0.setOnCancelListener(null);
        r0.setOnDismissListener(null);
        ᛶᛳᛶᲇ r9 = r1.ᛴᛱᛲᛵ;
        if (r9 != null) {
            r0.setOnKeyListener(r9);
        }
        return r0;
    }

    public final void ᲈᛵᲇᛶ(ᛸᲀᲈᛷ r5) {
        while (r5 != null) {
            int i = 0;
            while (true) {
                int i2 = this.ᲈᛵᲇᛶ;
                ᛸᲀᲈᛷ[] r3 = (ᛸᲀᲈᛷ[]) this.ᲇᛲᛲᛳ;
                if (i >= i2) {
                    if (i2 >= r3.length) {
                        ᛸᲀᲈᛷ[] r1 = new ᛸᲀᲈᛷ[r3.length + 6];
                        System.arraycopy(r3, 0, r1, 0, i2);
                        this.ᲇᛲᛲᛳ = r1;
                        r3 = r1;
                    }
                    int i3 = this.ᲈᛵᲇᛶ;
                    this.ᲈᛵᲇᛶ = i3 + 1;
                    r3[i3] = r5;
                    break;
                }
                if (((String) r3[i].ᲁᲈᲁᛶ).equals((String) r5.ᲁᲈᲁᛶ)) {
                    break;
                } else {
                    i++;
                }
            }
            r5 = (ᛸᲀᲈᛷ) r5.ᛸᛳᛱᛷ;
        }
    }

    public /* synthetic */ ᛳᲇᲈᛲ(Object obj, int i, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲇᛲᛲᛳ = obj;
        this.ᲈᛵᲇᛶ = i;
    }

    public /* synthetic */ ᛳᲇᲈᛲ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛳᲇᲈᛲ(ᲈᲇᛱᲁ r2, int i) {
        this(i, (byte) 10);
        this.ᛶᛴᛵᲁ = (byte) 10;
        this.ᲇᛲᛲᛳ = r2;
    }

    public ᛳᲇᲈᛲ(ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = (byte) 11;
        this.ᲇᛲᛲᛳ = arrayList;
    }

    public ᛳᲇᲈᛲ(Context context) {
        this.ᛶᛴᛵᲁ = (byte) 0;
        int i = ᛶᲇᛳᲀ.ᲁᲈᲁᛶ(context, 0);
        this.ᲇᛲᛲᛳ = new ᲀᛴᛶᛶ(new ContextThemeWrapper(context, ᛶᲇᛳᲀ.ᲁᲈᲁᛶ(context, i)));
        this.ᲈᛵᲇᛶ = i;
    }
}
