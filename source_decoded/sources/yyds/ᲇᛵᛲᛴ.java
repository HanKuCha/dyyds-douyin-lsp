package yyds;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᛲᛴ implements Executor {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛵᛲᛴ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                new Thread(runnable).start();
                break;
            case 1:
                ᲀᛵᛴᛶ.ᲈᛶᛱᛳ().post(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
