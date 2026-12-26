package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲀᛳ extends Error {
    public final Exception ᛴᛱᛲᛵ;

    public ᲀᲈᲀᛳ(String str, Exception exc) {
        super(str);
        this.ᛴᛱᛲᛵ = exc;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        if (message != null) {
            return message;
        }
        Exception exc = this.ᛴᛱᛲᛵ;
        return (exc == null || (message = exc.getMessage()) != null) ? message : exc.getClass().toString();
    }
}
