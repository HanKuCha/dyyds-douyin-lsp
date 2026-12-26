package yyds;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲀᲁᛵ implements ᲀᛷᛸ {
    public final View ᛶᛴᛵᲁ;

    public ᲀᲀᲁᛵ(View view) {
        this.ᛶᛴᛵᲁ = view;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x004a  */
    public final void ᛶᛴᛵᲁ(int i) {
        int i2 = 0;
        int i3 = 16;
        if (i != 16) {
            if (i == 6) {
                i3 = 6;
            } else {
                i3 = 13;
                if (i != 13) {
                    i3 = 23;
                    if (i != 23) {
                        i3 = 3;
                        if (i != 3) {
                            if (i == 0) {
                                i3 = 0;
                            } else {
                                i3 = 17;
                                if (i != 17) {
                                    i3 = 27;
                                    if (i != 27) {
                                        i3 = 26;
                                        if (i != 26) {
                                            i3 = 9;
                                            if (i != 9) {
                                                i3 = 22;
                                                if (i != 22) {
                                                    i3 = 21;
                                                    if (i != 21) {
                                                        i3 = 1;
                                                        if (i != 1) {
                                                            i3 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        if (i3 == -1) {
            i2 = -1;
        } else if (Build.VERSION.SDK_INT < 34) {
            switch (i3) {
                case 21:
                case 23:
                case 26:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i2 = 4;
                    break;
                case 25:
                    break;
                default:
                    i2 = i3;
                    break;
            }
        } else {
            i2 = i3;
        }
        if (i2 == -1) {
            return;
        }
        this.ᛶᛴᛵᲁ.performHapticFeedback(i2);
    }
}
