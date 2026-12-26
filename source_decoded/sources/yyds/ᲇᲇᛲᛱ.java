package yyds;

import android.app.Notification;
import android.graphics.Path;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲇᛲᛱ {
    public static void ᛶᛴᛵᲁ(ᛴᛸᲁᛵ r6, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        ᛶᲈᛲᲇ r2;
        ᛵᛲᛸ r3;
        ᲀᛸᲁᛱ r4;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponse = ᛸᛱᲇᛶ.ᲁᲈᛳᛸ(longSparseArray.get(jKeyAt));
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (r2 = (ᛶᲈᛲᲇ) r6.ᛲᛲᛸᲈ().ᲈᛵᲇᛶ((int) jKeyAt)) != null && (r3 = r2.ᛶᛴᛵᲁ) != null) {
                Object obj = r3.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛷᲈᛸᲀ);
                if (obj == null) {
                    obj = null;
                }
                ᛵᲈᛲᛴ r5 = (ᛵᲈᛲᛴ) obj;
                if (r5 != null && (r4 = (ᲀᛸᲁᛱ) r5.ᲈᛵᲇᛶ) != null) {
                }
            }
        }
    }

    public static void ᛸᛲᛵᲁ(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void ᲇᛲᛲᛳ(ᛴᛸᲁᛵ r7, long[] jArr, Consumer consumer) {
        ᛵᛲᛸ r2;
        for (long j : jArr) {
            ᛶᲈᛲᲇ r3 = (ᛶᲈᛲᲇ) r7.ᛲᛲᛸᲈ().ᲈᛵᲇᛶ((int) j);
            if (r3 != null && (r2 = r3.ᛶᛴᛵᲁ) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(r7.ᛴᛱᛲᛵ.getAutofillId(), r2.ᛴᛱᛲᛵ);
                Object obj = r2.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new ᲇᛶᛷᛵ(ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static Path ᲈᛵᲇᛶ(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }
}
