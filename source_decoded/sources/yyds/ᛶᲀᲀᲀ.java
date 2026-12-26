package yyds;

import android.content.DialogInterface;
import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᲀᲀᲀ extends ᛵᛵᛱᛳ implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final ᛶᲁᛱᲁ ᛵᛷᛶ;
    public int ᛸᛳᛶᲁ;
    public boolean ᲁᛵᲀᛵ;
    public boolean ᲈᛶᛱᛳ;

    public ᛶᲀᲀᲀ() {
        new ᛵᲁᲈᲁ(this, (byte) 5);
        this.ᛵᛷᛶ = new ᛶᲁᛱᲁ();
        this.ᛸᛳᛶᲁ = -1;
        new ᛴᛶᛲᲀ(this);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.ᲁᛵᲀᛵ) {
            return;
        }
        if (ᲇᛴᲀᛲ.ᛲᛲᛸᲈ(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        ᛲᛲᛸᲈ();
    }

    public final void ᛲᛲᛸᲈ() {
        String str;
        if (this.ᲈᛶᛱᛳ) {
            return;
        }
        this.ᲈᛶᛱᛳ = true;
        this.ᲁᛵᲀᛵ = true;
        if (this.ᛸᛳᛶᲁ >= 0) {
            ᲇᛴᲀᛲ r0 = ᛴᛱᛲᛵ();
            int i = this.ᛸᛳᛶᲁ;
            if (i < 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Bad id: "));
                return;
            }
            synchronized (((ArrayList) r0.ᲇᛲᛲᛳ)) {
            }
            this.ᛸᛳᛶᲁ = -1;
            return;
        }
        ᛴᲁᛴᲀ r3 = new ᛴᲁᛴᲀ(ᛴᛱᛲᛵ());
        ᛱᛳᛳᲀ r1 = new ᛱᛳᛳᲀ(3, this);
        ((ArrayList) r3.ᛸᛲᛵᲁ).add(r1);
        r1.ᲇᛲᛲᛳ = 0;
        r1.ᛸᛲᛵᲁ = 0;
        r1.ᲇᛸᛵᛶ = 0;
        r1.ᛴᛱᛲᛵ = 0;
        ᲇᛴᲀᛲ r2 = (ᲇᛴᲀᛲ) r3.ᲇᛸᛵᛶ;
        if (r3.ᲇᛲᛲᛳ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("commit already called");
            return;
        }
        if (ᲇᛴᲀᛲ.ᛲᛲᛸᲈ(2)) {
            Log.v("FragmentManager", "Commit: " + r3);
            PrintWriter printWriter = new PrintWriter(new ᛲᲁᛶᲈ());
            ArrayList arrayList = (ArrayList) r3.ᛸᛲᛵᲁ;
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(r3.ᲈᛵᲇᛶ);
            printWriter.print(" mCommitted=");
            printWriter.println(r3.ᲇᛲᛲᛳ);
            if (!arrayList.isEmpty()) {
                printWriter.print("  ");
                printWriter.println("Operations:");
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ᛱᛳᛳᲀ r8 = (ᛱᛳᛳᲀ) arrayList.get(i2);
                    switch (r8.ᛶᛴᛵᲁ) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            str = "NULL";
                            break;
                        case 1:
                            str = "ADD";
                            break;
                        case 2:
                            str = "REPLACE";
                            break;
                        case 3:
                            str = "REMOVE";
                            break;
                        case 4:
                            str = "HIDE";
                            break;
                        case 5:
                            str = "SHOW";
                            break;
                        case 6:
                            str = "DETACH";
                            break;
                        case 7:
                            str = "ATTACH";
                            break;
                        case 8:
                            str = "SET_PRIMARY_NAV";
                            break;
                        case 9:
                            str = "UNSET_PRIMARY_NAV";
                            break;
                        case 10:
                            str = "OP_SET_MAX_LIFECYCLE";
                            break;
                        default:
                            str = "cmd=" + r8.ᛶᛴᛵᲁ;
                            break;
                    }
                    printWriter.print("  ");
                    printWriter.print("  Op #");
                    printWriter.print(i2);
                    printWriter.print(": ");
                    printWriter.print(str);
                    printWriter.print(" ");
                    printWriter.println(r8.ᲈᛵᲇᛶ);
                    if (r8.ᲇᛲᛲᛳ != 0 || r8.ᛸᛲᛵᲁ != 0) {
                        printWriter.print("  ");
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(r8.ᲇᛲᛲᛳ));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(r8.ᛸᛲᛵᲁ));
                    }
                    if (r8.ᲇᛸᛵᛶ != 0 || r8.ᛴᛱᛲᛵ != 0) {
                        printWriter.print("  ");
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(r8.ᲇᛸᛵᛶ));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(r8.ᛴᛱᛲᛵ));
                    }
                }
            }
            printWriter.close();
        }
        r3.ᲇᛲᛲᛳ = true;
        r3.ᲈᛵᲇᛶ = -1;
        synchronized (((ArrayList) r2.ᲇᛲᛲᛳ)) {
        }
    }
}
