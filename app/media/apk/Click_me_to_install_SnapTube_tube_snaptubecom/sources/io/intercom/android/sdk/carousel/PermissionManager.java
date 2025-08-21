package io.intercom.android.sdk.carousel;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.logger.LumberMill;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes5.dex */
public class PermissionManager {
    private static final String BACKGROUND_LOCATION_PERMISSION = "android.permission.ACCESS_BACKGROUND_LOCATION";
    private static final Twig twig = LumberMill.getLogger();
    private final Activity activity;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface PermissionStatus {
        public static final int DENIED_TEMPORARILY = 1;
        public static final int GRANTED = 0;
        public static final int NEVER_ASKED_OR_DENIED_PERMANENTLY = 2;
    }

    public PermissionManager(Activity activity) {
        this.activity = activity;
    }

    public boolean anyPermissionPermanentlyDeniedInResult(String[] strArr, int[] iArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (iArr[i] == -1 && !ActivityCompat.shouldShowRequestPermissionRationale(this.activity, strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public int getPermissionStatus(String str) {
        if (ContextCompat.checkSelfPermission(this.activity, str) == 0) {
            return 0;
        }
        if (ActivityCompat.shouldShowRequestPermissionRationale(this.activity, str)) {
            return 1;
        }
        return 2;
    }

    public List<String> permissionsExistInManifest(List<String> list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<String> permissionsInManifest = permissionsInManifest();
        for (String str : list) {
            if (permissionsInManifest.contains(str)) {
                boolean equals = BACKGROUND_LOCATION_PERMISSION.equals(str);
                if (Build.VERSION.SDK_INT < 29) {
                    z = true;
                } else {
                    z = false;
                }
                if (!equals || !z) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public boolean permissionsGranted(List<String> list) {
        for (String str : list) {
            if (getPermissionStatus(str) != 0) {
                return false;
            }
        }
        return true;
    }

    @VisibleForTesting
    public List<String> permissionsInManifest() {
        try {
            return Arrays.asList(this.activity.getPackageManager().getPackageInfo(this.activity.getPackageName(), 4096).requestedPermissions);
        } catch (PackageManager.NameNotFoundException e) {
            Twig twig2 = twig;
            twig2.internal("Package name is unknown, error: " + e.getMessage());
            return new ArrayList();
        }
    }

    public void requestPermissions(@NonNull String[] strArr, @IntRange(from = 0) int i) {
        ActivityCompat.requestPermissions(this.activity, strArr, i);
    }
}
