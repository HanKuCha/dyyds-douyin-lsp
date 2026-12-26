package yyds;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛶᛱ extends ᛱᛸᛷᲁ {
    public final /* synthetic */ ᲇᛷᲀᛳ ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public final /* synthetic */ byte ᲁᲈᲁᛶ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛴᛶᛱ(ᲇᛷᲀᛳ r2, Context context) {
        super(r2);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final int ᛴᛱᛲᛵ() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        byte b = this.ᲁᲈᲁᛶ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return !((PowerManager) obj).isPowerSaveMode() ? 1 : 2;
            default:
                ᲁᛴᛱᛵ r0 = (ᲁᛴᛱᛵ) obj;
                ᛷᲁᲀᛸ r1 = (ᛷᲁᲀᛸ) r0.ᲁᲈᲁᛶ;
                LocationManager locationManager = (LocationManager) r0.ᛲᛲᛸᲈ;
                if (r1.ᲈᛵᲇᛶ <= System.currentTimeMillis()) {
                    Context context = (Context) r0.ᛴᛱᛲᛵ;
                    Location lastKnownLocation2 = null;
                    if (ᛷᛵᛷᛳ.ᛸᛳᛱᛷ(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (ᛷᛵᛷᛳ.ᛸᛳᛱᛷ(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 != null && (location == null || lastKnownLocation2.getTime() > location.getTime())) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ᛳᛵᛷᛲ r4 = ᛳᛵᛷᛲ.ᛸᛲᛵᲁ;
                        if (r4 == null) {
                            r4 = new ᛳᛵᛷᛲ();
                            ᛳᛵᛷᛲ.ᛸᛲᛵᲁ = r4;
                        }
                        ᛳᛵᛷᛲ r13 = r4;
                        r13.ᛶᛴᛵᲁ(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        r13.ᛶᛴᛵᲁ(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = r13.ᲇᛲᛲᛳ;
                        long j2 = r13.ᲈᛵᲇᛶ;
                        long j3 = r13.ᛶᛴᛵᲁ;
                        r13.ᛶᛴᛵᲁ(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = r13.ᲈᛵᲇᛶ;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        r1.ᛶᛴᛵᲁ = z;
                        r1.ᲈᛵᲇᛶ = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = r1.ᛶᛴᛵᲁ;
                }
                return !z ? 1 : 2;
        }
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final IntentFilter ᛸᛲᛵᲁ() {
        switch (this.ᲁᲈᲁᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final void ᛸᛳᛱᛷ() {
        byte b = this.ᲁᲈᲁᛶ;
        ᲇᛷᲀᛳ r2 = this.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᛷᲈᛸᲀ(true, true);
                break;
            default:
                r2.ᛷᲈᛸᲀ(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛴᛶᛱ(ᲇᛷᲀᛳ r2, ᲁᛴᛱᛵ r3) {
        super(r2);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
    }
}
