package o;

import android.os.Environment;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import java.io.File;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class fg2 implements va3 {
    @Override // o.va3
    public JSONObject a() {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        UpgradeConfig M = CheckSelfUpgradeManager.M();
        if (M != null) {
            z = M.isApkExist();
        } else {
            z = false;
        }
        jSONObject.put("is_snaptube_downloaded", z);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null && externalStorageDirectory.exists()) {
            long x = di2.x(externalStorageDirectory.getAbsolutePath());
            jSONObject.put("internal_total_storage_size", b(x));
            jSONObject.put("used_internal_storage_size", b(x - di2.y(externalStorageDirectory.getAbsolutePath())));
        }
        return jSONObject;
    }

    public final long b(long j) {
        long j2 = 1024;
        return (j / j2) / j2;
    }
}
