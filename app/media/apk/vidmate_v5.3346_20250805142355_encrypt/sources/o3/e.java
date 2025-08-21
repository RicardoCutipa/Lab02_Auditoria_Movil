package o3;

import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.nemo.vidmate.MyApplication;
import com.tencent.shadow.core.common.DeviceUuidFactory;
import java.util.HashMap;
import java.util.UUID;
/* compiled from: VdmCommonParamProvider.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f3313a;

    static {
        boolean z5;
        boolean z6;
        HashMap hashMap = new HashMap();
        f3313a = hashMap;
        hashMap.put("osver", String.valueOf(Build.VERSION.SDK_INT));
        boolean z7 = false;
        SharedPreferences sharedPreferences = MyApplication.f1031g.getSharedPreferences(DeviceUuidFactory.PREFS_FILE, 0);
        String string = sharedPreferences.getString("clientid", "");
        y4.f.c(string);
        if (string.length() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            hashMap.put("clientid", string);
            String string2 = sharedPreferences.getString("did", "");
            y4.f.c(string2);
            String string3 = sharedPreferences.getString("tempCId", "");
            if (string2.length() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                hashMap.put("did", string2);
            }
            if (!((string3 == null || string3.length() == 0) ? true : true)) {
                hashMap.put("tempCId", string3);
            }
        } else if (y4.f.a(MyApplication.getProcessName(), "com.video.fun.app")) {
            synchronized (hashMap) {
                String string4 = sharedPreferences.getString("clientid", "");
                y4.f.c(string4);
                if (string4.length() == 0) {
                    z7 = true;
                }
                if (z7) {
                    String uuid = UUID.randomUUID().toString();
                    y4.f.e(uuid, "toString(...)");
                    hashMap.put("clientid", uuid);
                    hashMap.put("did", uuid);
                    hashMap.put("tempCId", uuid);
                    Log.w("CommonParam", "generate clientId:" + uuid);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("tempCId", uuid);
                    edit.putString("did", uuid);
                    edit.putString("clientid", uuid).apply();
                }
            }
        }
    }

    public e(MyApplication myApplication) {
    }
}
