package com.snaptube.premium.background;

import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.snaptube.base.BaseService;
import java.util.HashSet;
import java.util.Set;
import o.cf7;
/* loaded from: classes4.dex */
public abstract class BaseBackgroundService extends BaseService {
    public Set a;

    public abstract BaseBackgroundScheduler c();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.a = new HashSet();
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        throw null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            cf7.a("BaseBackgroundService", "null intent");
            return 1;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("RUNNING_RUNNERS");
        String stringExtra = intent.getStringExtra("CURRENT_RUNNER");
        Intent intent2 = (Intent) intent.getParcelableExtra("COMMAND");
        cf7.a("BaseBackgroundService", "Action: " + intent.getAction());
        if (stringArrayExtra != null) {
            cf7.a("BaseBackgroundService", "Running Tokens: " + TextUtils.join("|", stringArrayExtra));
        }
        cf7.a("BaseBackgroundService", "Current Token: " + stringExtra);
        if (intent2 != null) {
            cf7.a("BaseBackgroundService", "UndergroundIntent Action: " + intent2.getAction());
        }
        cf7.a("BaseBackgroundService", "Flags: " + Integer.toHexString(i));
        if ((i & 1) != 0 && intent.hasExtra("RUNNING_RUNNERS")) {
            throw null;
        }
        if (!"CREATE".equals(intent.getAction())) {
            if (!"COMMAND".equals(intent.getAction())) {
                if (!"DESTROY".equals(intent.getAction())) {
                    if ("DESTROY_HOST".equals(intent.getAction())) {
                        stopSelf();
                        return 2;
                    }
                    return 3;
                }
                throw null;
            }
            throw null;
        }
        throw null;
    }
}
