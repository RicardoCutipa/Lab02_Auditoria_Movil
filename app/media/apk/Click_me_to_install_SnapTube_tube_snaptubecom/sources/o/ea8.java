package o;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Calendar;
/* loaded from: classes.dex */
public class ea8 {
    public static ea8 d;
    public final Context a;
    public final LocationManager b;
    public final a c = new a();

    /* loaded from: classes.dex */
    public static class a {
        public boolean a;
        public long b;
    }

    public ea8(Context context, LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }

    public static ea8 a(Context context) {
        if (d == null) {
            Context applicationContext = context.getApplicationContext();
            d = new ea8(applicationContext, (LocationManager) applicationContext.getSystemService(SnapAdConstants.VALUE_FEATURE_LOCATION));
        }
        return d;
    }

    public final Location b() {
        Location location;
        Location location2 = null;
        if (PermissionChecker.c(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            location = c("network");
        } else {
            location = null;
        }
        if (PermissionChecker.c(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location2 = c("gps");
        }
        if (location2 != null && location != null) {
            if (location2.getTime() > location.getTime()) {
                return location2;
            }
            return location;
        } else if (location2 != null) {
            return location2;
        } else {
            return location;
        }
    }

    public final Location c(String str) {
        try {
            if (this.b.isProviderEnabled(str)) {
                return this.b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    public boolean d() {
        a aVar = this.c;
        if (e()) {
            return aVar.a;
        }
        Location b = b();
        if (b != null) {
            f(b);
            return aVar.a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        if (i >= 6 && i < 22) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (this.c.b > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public final void f(Location location) {
        boolean z;
        long j;
        a aVar = this.c;
        long currentTimeMillis = System.currentTimeMillis();
        da8 b = da8.b();
        b.a(currentTimeMillis - SignalManager.TWENTY_FOUR_HOURS_MILLIS, location.getLatitude(), location.getLongitude());
        b.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        if (b.c == 1) {
            z = true;
        } else {
            z = false;
        }
        long j2 = b.b;
        long j3 = b.a;
        b.a(currentTimeMillis + SignalManager.TWENTY_FOUR_HOURS_MILLIS, location.getLatitude(), location.getLongitude());
        long j4 = b.b;
        if (j2 != -1 && j3 != -1) {
            if (currentTimeMillis <= j3) {
                if (currentTimeMillis > j2) {
                    j4 = j3;
                } else {
                    j4 = j2;
                }
            }
            j = j4 + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        } else {
            j = currentTimeMillis + 43200000;
        }
        aVar.a = z;
        aVar.b = j;
    }
}
