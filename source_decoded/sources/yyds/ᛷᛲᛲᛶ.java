package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛲᛶ extends CancellationException {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛲᛲᛶ(String str, byte b) {
        super(str);
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ);
                break;
            default:
                setStackTrace(ᛴᛵᲈᛷ.ᛸᛲᛵᲁ);
                break;
        }
        return this;
    }
}
