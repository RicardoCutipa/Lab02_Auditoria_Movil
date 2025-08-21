package com.tencent.shadow.core.common;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Base64;
import f4.d;
import f4.i;
import f4.k;
import f4.l;
import g4.b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public class StatItem {
    public String msg;
    public Map<String, String> partOfLogData;
    public Throwable throwable;

    public StatItem(String str, Map<String, String> map, Throwable th) {
        this.msg = str;
        this.partOfLogData = map;
        this.throwable = th;
    }

    public static /* synthetic */ String lambda$getLogData$0(Map.Entry entry) {
        return ((String) entry.getKey()) + "=" + ((String) entry.getValue());
    }

    public static /* synthetic */ void lambda$getLogData$1(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("`");
    }

    public static /* synthetic */ String lambda$getLogData$2(StringBuilder sb) {
        sb.setLength(sb.length() - 1);
        return Base64.encodeToString(sb.toString().getBytes(), 2);
    }

    public static String throwableToString(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().replace("\n", "\\n");
    }

    @SuppressLint({"CheckResult"})
    public Map<String, String> getDataToPost() {
        HashMap hashMap = new HashMap();
        hashMap.put("anm", "vmplayer");
        hashMap.put("os", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("brd", Build.BRAND);
        hashMap.put("mod", Build.MODEL);
        hashMap.put("logdata", getLogData());
        return hashMap;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.tencent.shadow.core.common.a] */
    public String getLogData() {
        Map<String, String> logDataMap = getLogDataMap();
        if (logDataMap != null) {
            return (String) new b(new d(new l(new i(new k(logDataMap), new l.d(9)), new c.b(2)), new Callable() { // from class: com.tencent.shadow.core.common.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new StringBuilder();
                }
            }, new c.b(3)), new l.d(10)).g();
        }
        throw new NullPointerException("item is null");
    }

    public Map<String, String> getLogDataMap() {
        HashMap hashMap;
        if (this.partOfLogData == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap(this.partOfLogData);
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        hashMap.put("project", "h5");
        hashMap.put("type", "vid_shadow");
        hashMap.put("action", this.msg);
        hashMap.put("log_id", valueOf);
        hashMap.put("logtime", valueOf);
        hashMap.put("availableExternalMemorySize", DiskUtils.getAvailableExternalMemorySize());
        hashMap.put("availableInternalMemorySize", DiskUtils.getAvailableInternalMemorySize());
        hashMap.put("shadowDid", DeviceUuidFactory.getUuid(null));
        Throwable th = this.throwable;
        if (th != null) {
            hashMap.put(Logger.STAT_EXCEPTION, throwableToString(th));
        }
        return hashMap;
    }

    public String getMsg() {
        return this.msg;
    }
}
