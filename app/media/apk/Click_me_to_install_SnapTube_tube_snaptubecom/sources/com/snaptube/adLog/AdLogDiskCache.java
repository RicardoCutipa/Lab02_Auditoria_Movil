package com.snaptube.adLog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.snaptube.adLog.model.AdLogEvent;
import com.snaptube.base.BaseApplication;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import o.d03;
/* loaded from: classes3.dex */
public class AdLogDiskCache {
    public static volatile AdLogDiskCache c;
    public Context a;
    public SharedPreferences b;

    /* loaded from: classes3.dex */
    public static class AdLogCacheItem implements Serializable {
        long clickTimestamp;
        public AdLogEvent event;

        public AdLogCacheItem(AdLogEvent adLogEvent, long j) {
            this.event = adLogEvent;
            this.clickTimestamp = j;
        }

        public static AdLogCacheItem fromJson(String str) {
            try {
                return (AdLogCacheItem) d03.b(str, AdLogCacheItem.class);
            } catch (JsonParseException unused) {
                return null;
            }
        }

        public String toJson() {
            return d03.h(this);
        }
    }

    /* loaded from: classes3.dex */
    public static class AdLogCacheItems implements Serializable {
        Map<String, AdLogCacheItem> itemMap;

        private AdLogCacheItems() {
            this.itemMap = new HashMap();
        }

        public static AdLogCacheItems formJson(String str) {
            try {
                return (AdLogCacheItems) d03.b(str, AdLogCacheItems.class);
            } catch (JsonSyntaxException unused) {
                return null;
            }
        }

        public String toJson() {
            return d03.h(this);
        }
    }

    public AdLogDiskCache(Context context) {
        this.a = context.getApplicationContext();
    }

    public static AdLogDiskCache b() {
        if (c == null) {
            synchronized (AdLogDiskCache.class) {
                try {
                    if (c == null) {
                        c = new AdLogDiskCache(BaseApplication.d());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public SharedPreferences a() {
        if (this.b == null) {
            this.b = this.a.getSharedPreferences("pref.adlog_cache", 0);
        }
        return this.b;
    }

    public final AdLogCacheItems c(String str) {
        AdLogCacheItems adLogCacheItems;
        String string = a().getString("map_" + str, null);
        if (!TextUtils.isEmpty(string)) {
            adLogCacheItems = AdLogCacheItems.formJson(string);
        } else {
            adLogCacheItems = null;
        }
        if (adLogCacheItems == null) {
            return new AdLogCacheItems();
        }
        return adLogCacheItems;
    }

    public void d(String str, AdLogEvent adLogEvent, long j) {
        if (!TextUtils.isEmpty(str)) {
            a().edit().putString(str, new AdLogCacheItem(adLogEvent, j).toJson()).apply();
        }
    }

    public void e(String str, String str2, AdLogEvent adLogEvent, long j) {
        if (!TextUtils.isEmpty(str)) {
            AdLogCacheItems c2 = c(str);
            c2.itemMap.put(str2, new AdLogCacheItem(adLogEvent, j));
            SharedPreferences.Editor edit = a().edit();
            edit.putString("map_" + str, c2.toJson()).apply();
        }
    }
}
