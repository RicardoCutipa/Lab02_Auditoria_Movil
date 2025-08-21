package com.sensorsdata.analytics.android.sdk.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.LruCache;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class FragmentCacheUtil {
    @SuppressLint({"NewApi"})
    private static LruCache<String, WeakReference<Object>> sFragmentLruCache = new LruCache<>(Integer.MAX_VALUE);

    public static Object getFragmentFromCache(String str) {
        Object obj;
        try {
            if (!TextUtils.isEmpty(str)) {
                WeakReference<Object> weakReference = sFragmentLruCache.get(str);
                if (weakReference != null && (obj = weakReference.get()) != null) {
                    return obj;
                }
                Object newInstance = Class.forName(str).newInstance();
                sFragmentLruCache.put(str, new WeakReference<>(newInstance));
                return newInstance;
            }
            return null;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return null;
        }
    }

    public static void setFragmentToCache(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            sFragmentLruCache.put(str, new WeakReference<>(obj));
        }
    }
}
