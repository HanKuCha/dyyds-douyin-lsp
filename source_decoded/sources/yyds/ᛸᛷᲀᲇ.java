package yyds;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᛸᛷᲀᲇ extends ᲀᛵᛱᛳ {
    Activity getActivity();

    Bundle getArguments();

    boolean isAdded();

    boolean isRemoving();

    void requestPermissions(String[] strArr, int i);

    void setArguments(Bundle bundle);

    void setRetainInstance(boolean z);

    @Override // yyds.ᲀᛵᛱᛳ
    /* synthetic */ void startActivity(Intent intent);

    @Override // yyds.ᲀᛵᛱᛳ
    /* synthetic */ void startActivityForResult(Intent intent, int i);
}
