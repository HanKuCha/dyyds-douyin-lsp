package yyds;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᛷ extends Handler {
    public static final ᲇᛳᛷ ᛶᛴᛵᲁ = new ᲇᛳᛷ();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int iMin;
        CopyOnWriteArraySet copyOnWriteArraySet = ᛸᛴᲈᛶ.ᛶᛴᛵᲁ;
        String loggerName = logRecord.getLoggerName();
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        Throwable thrown = logRecord.getThrown();
        String str = (String) ᛸᛴᲈᛶ.ᲈᛵᲇᛶ.get(loggerName);
        if (str == null) {
            str = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(23, loggerName);
        }
        if (Log.isLoggable(str, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int i3 = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(message, '\n', i2, 4);
                if (i3 == -1) {
                    i3 = length;
                }
                while (true) {
                    iMin = Math.min(i3, i2 + 4000);
                    Log.println(i, str, message.substring(i2, iMin));
                    if (iMin >= i3) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
