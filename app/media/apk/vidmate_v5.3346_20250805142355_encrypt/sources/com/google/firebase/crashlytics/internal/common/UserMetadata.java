package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class UserMetadata {

    /* renamed from: a  reason: collision with root package name */
    public String f670a = null;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f671b = new ConcurrentHashMap<>();

    public static String a(String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() > 1024) {
                return trim.substring(0, 1024);
            }
            return trim;
        }
        return str;
    }

    public Map<String, String> getCustomKeys() {
        return Collections.unmodifiableMap(this.f671b);
    }

    public String getUserId() {
        return this.f670a;
    }

    public void setCustomKey(String str, String str2) {
        String a6;
        if (str != null) {
            String a7 = a(str);
            if (this.f671b.size() >= 64 && !this.f671b.containsKey(a7)) {
                Logger.getLogger().d("Exceeded maximum number of custom attributes (64)");
                return;
            }
            if (str2 == null) {
                a6 = "";
            } else {
                a6 = a(str2);
            }
            this.f671b.put(a7, a6);
            return;
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public void setUserId(String str) {
        this.f670a = a(str);
    }
}
