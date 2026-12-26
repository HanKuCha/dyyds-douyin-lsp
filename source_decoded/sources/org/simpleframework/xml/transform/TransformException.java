package org.simpleframework.xml.transform;

import org.simpleframework.xml.core.PersistenceException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class TransformException extends PersistenceException {
    public TransformException(Throwable th, String str, Object... objArr) {
        super(String.format(str, objArr), th);
    }

    public TransformException(String str, Object... objArr) {
        super(String.format(str, objArr), new Object[0]);
    }
}
