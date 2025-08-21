package io.intercom.android.sdk.api;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.gson.JsonSyntaxException;
import com.intercom.commons.utilities.TimeProvider;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.identity.AppConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o.b03;
/* loaded from: classes5.dex */
public class DeDuper {
    private static final String CUSTOM_ATTRIBUTES = "custom_attributes";
    private static final String EMPTY_JSON = "{}";
    private static final String PREFS_CACHED_ATTRIBUTES = "CachedAttributes";
    private static final String PREFS_EARLIEST_UPDATE_AT = "EarliestUpdateAt";
    private final Provider<AppConfig> appConfigProvider;
    private final SharedPreferences prefs;
    private final Map<String, Object> cachedAttributes = new HashMap();
    private final b03 gson = new b03();
    private long earliestUpdateAt = 0;

    public DeDuper(Provider<AppConfig> provider, SharedPreferences sharedPreferences) {
        this.appConfigProvider = provider;
        this.prefs = sharedPreferences;
    }

    private static boolean containsOnlyEmptyCustomAttributes(Map<String, Object> map) {
        if (map.size() == 1 && Collections.EMPTY_MAP.equals(map.get(CUSTOM_ATTRIBUTES))) {
            return true;
        }
        return false;
    }

    @Nullable
    private static Map<String, Object> getCustomAttributes(Map<String, ?> map) {
        Object obj = map.get(CUSTOM_ATTRIBUTES);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    private boolean hasExpiredCache() {
        if (this.earliestUpdateAt == 0) {
            return false;
        }
        if (TimeProvider.SYSTEM.currentTimeMillis() - this.earliestUpdateAt <= this.appConfigProvider.get().getUserUpdateCacheMaxAgeMs()) {
            return false;
        }
        return true;
    }

    private boolean hasNewAttributeValues(Map<String, Object> map) {
        Object value;
        Map<String, Object> customAttributes = getCustomAttributes(this.cachedAttributes);
        Map<String, Object> customAttributes2 = getCustomAttributes(map);
        if (customAttributes2 != null) {
            if (customAttributes == null) {
                return true;
            }
            for (Map.Entry<String, Object> entry : customAttributes2.entrySet()) {
                Object value2 = entry.getValue();
                if (value2 != null && !value2.equals(customAttributes.get(entry.getKey()))) {
                    return true;
                }
            }
        }
        for (Map.Entry<String, Object> entry2 : map.entrySet()) {
            if (!CUSTOM_ATTRIBUTES.equals(entry2.getKey()) && (value = entry2.getValue()) != null && !value.equals(this.cachedAttributes.get(entry2.getKey()))) {
                return true;
            }
        }
        return false;
    }

    private boolean isEmpty() {
        return this.cachedAttributes.isEmpty();
    }

    private static Map<String, Object> mergeMaps(Map<String, ?> map, Map<String, ?> map2) {
        HashMap hashMap = new HashMap(map);
        hashMap.putAll(map2);
        return hashMap;
    }

    private void persistCachedAttributes() {
        this.prefs.edit().putString(PREFS_CACHED_ATTRIBUTES, this.gson.x(new HashMap(this.cachedAttributes))).putLong(PREFS_EARLIEST_UPDATE_AT, this.earliestUpdateAt).apply();
    }

    @VisibleForTesting
    public long getEarliestUpdateAt() {
        return this.earliestUpdateAt;
    }

    @VisibleForTesting
    public Map<String, Object> getMap() {
        return this.cachedAttributes;
    }

    public void readPersistedCachedAttributes() {
        if (this.prefs.contains(PREFS_CACHED_ATTRIBUTES) && this.prefs.contains(PREFS_EARLIEST_UPDATE_AT)) {
            try {
                this.cachedAttributes.putAll((Map) this.gson.k(this.prefs.getString(PREFS_CACHED_ATTRIBUTES, EMPTY_JSON), Map.class));
                this.earliestUpdateAt = this.prefs.getLong(PREFS_EARLIEST_UPDATE_AT, 0L);
            } catch (JsonSyntaxException unused) {
            }
        }
    }

    public void reset() {
        this.cachedAttributes.clear();
        this.earliestUpdateAt = 0L;
        persistCachedAttributes();
    }

    @VisibleForTesting
    public void setEarliestUpdateAt(long j) {
        this.earliestUpdateAt = j;
    }

    public boolean shouldUpdateUser(Map<String, Object> map) {
        if (map.isEmpty() || containsOnlyEmptyCustomAttributes(map)) {
            return false;
        }
        if (!hasNewAttributeValues(map) && !isEmpty() && !hasExpiredCache()) {
            return false;
        }
        return true;
    }

    public void update(Map<String, ?> map) {
        if (hasExpiredCache()) {
            this.cachedAttributes.clear();
            setEarliestUpdateAt(TimeProvider.SYSTEM.currentTimeMillis());
        }
        if (this.earliestUpdateAt == 0) {
            setEarliestUpdateAt(TimeProvider.SYSTEM.currentTimeMillis());
        }
        Map<String, Object> customAttributes = getCustomAttributes(this.cachedAttributes);
        Map<String, Object> customAttributes2 = getCustomAttributes(map);
        this.cachedAttributes.putAll(map);
        if (customAttributes != null && customAttributes2 != null) {
            this.cachedAttributes.put(CUSTOM_ATTRIBUTES, mergeMaps(customAttributes, customAttributes2));
        }
        persistCachedAttributes();
    }
}
