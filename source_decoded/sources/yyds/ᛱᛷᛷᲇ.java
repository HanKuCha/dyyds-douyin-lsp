package yyds;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛷᲇ {
    public static volatile ᛱᛷᛷᲇ ᛸᛲᛵᲁ;
    public static final File ᲇᛲᛲᛳ = new File("/proc/self/fd");
    public int ᛶᛴᛵᲁ;
    public boolean ᲈᛵᲇᛶ;

    public static ᛱᛷᛷᲇ ᛶᛴᛵᲁ() {
        if (ᛸᛲᛵᲁ == null) {
            synchronized (ᛱᛷᛷᲇ.class) {
                if (ᛸᛲᛵᲁ == null) {
                    ᛱᛷᛷᲇ r1 = new ᛱᛷᛷᲇ();
                    r1.ᲈᛵᲇᛶ = true;
                    new AtomicBoolean(false);
                    ᛸᛲᛵᲁ = r1;
                }
            }
        }
        return ᛸᛲᛵᲁ;
    }

    public final boolean ᲈᛵᲇᛶ(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (z) {
            if (z2) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                    return false;
                }
            } else if (i >= 0 && i2 >= 0) {
                synchronized (this) {
                    int i3 = this.ᛶᛴᛵᲁ + 1;
                    this.ᛶᛴᛵᲁ = i3;
                    if (i3 >= 50) {
                        this.ᛶᛴᛵᲁ = 0;
                        int length = ᲇᛲᛲᛳ.list().length;
                        boolean z4 = ((long) length) < 20000;
                        this.ᲈᛵᲇᛶ = z4;
                        if (!z4 && Log.isLoggable("Downsampler", 5)) {
                            Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit 20000");
                        }
                    }
                    z3 = this.ᲈᛵᲇᛶ;
                }
                if (z3) {
                    return true;
                }
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}
