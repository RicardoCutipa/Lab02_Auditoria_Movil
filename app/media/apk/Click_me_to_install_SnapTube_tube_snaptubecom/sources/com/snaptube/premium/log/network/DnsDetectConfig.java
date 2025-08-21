package com.snaptube.premium.log.network;

import android.content.SharedPreferences;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.cr3;
import o.d03;
import o.i14;
import o.pd1;
import o.tu2;
/* loaded from: classes4.dex */
public final class DnsDetectConfig {
    public static OnlineDnsDetectConfig b;
    public static final DnsDetectConfig a = new DnsDetectConfig();
    public static final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.log.network.DnsDetectConfig$onlineConfig$2
        @Override // o.tu2
        public final SharedPreferences invoke() {
            return GlobalConfig.getPrefContent();
        }
    });
    public static final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.log.network.DnsDetectConfig$localConfig$2
        @Override // o.tu2
        public final SharedPreferences invoke() {
            return GlobalConfig.getGenericSharedPrefs();
        }
    });

    public final int a() {
        return d().getInt("current_day_detect_times", 0);
    }

    public final String b() {
        return d().getString("last_dns_detect_date", null);
    }

    public final long c() {
        return d().getLong("last_dns_detect_timestamp", 0L);
    }

    public final SharedPreferences d() {
        Object value = d.getValue();
        cr3.e(value, "<get-localConfig>(...)");
        return (SharedPreferences) value;
    }

    public final SharedPreferences e() {
        Object value = c.getValue();
        cr3.e(value, "<get-onlineConfig>(...)");
        return (SharedPreferences) value;
    }

    public final OnlineDnsDetectConfig f() {
        OnlineDnsDetectConfig onlineDnsDetectConfig = b;
        if (onlineDnsDetectConfig != null) {
            return onlineDnsDetectConfig;
        }
        String string = e().getString("key.dns_detect_config", null);
        if (string != null) {
            try {
                Object k = d03.g().k(string, OnlineDnsDetectConfig.class);
                b = (OnlineDnsDetectConfig) k;
                return (OnlineDnsDetectConfig) k;
            } catch (Exception e) {
                ProductionEnv.printStacktrace(e);
            }
        }
        return null;
    }

    public final void g() {
        String string = d().getString("last_dns_detect_date", null);
        long currentTimeMillis = System.currentTimeMillis();
        String l = pd1.l(currentTimeMillis);
        int i = 0;
        if (cr3.a(l, string)) {
            i = d().getInt("current_day_detect_times", 0) + 1;
        }
        d().edit().putLong("last_dns_detect_timestamp", currentTimeMillis).putString("last_dns_detect_date", l).putInt("current_day_detect_times", i).apply();
    }

    public final void h() {
        d().edit().putLong("last_dns_detect_timestamp", 0L).putInt("current_day_detect_times", 0).apply();
    }
}
