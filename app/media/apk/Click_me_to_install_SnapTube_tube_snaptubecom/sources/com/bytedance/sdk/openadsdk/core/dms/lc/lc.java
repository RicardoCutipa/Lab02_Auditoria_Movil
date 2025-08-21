package com.bytedance.sdk.openadsdk.core.dms.lc;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class lc {
    @NonNull
    private final List<String> EW;
    @NonNull
    private final Map<NP, String> NP;

    public lc(@NonNull List<String> list) {
        this.EW = list;
        HashMap hashMap = new HashMap();
        this.NP = hashMap;
        hashMap.put(NP.CACHEBUSTING, NP());
    }

    @NonNull
    private String NP() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    @NonNull
    public List<String> EW() {
        NP[] values;
        ArrayList arrayList = new ArrayList();
        for (String str : this.EW) {
            if (!TextUtils.isEmpty(str)) {
                for (NP np : NP.values()) {
                    String str2 = this.NP.get(np);
                    if (str2 == null) {
                        str2 = "";
                    }
                    str = str.replaceAll("\\[" + np.name() + "\\]", str2);
                }
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @NonNull
    private String NP(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }

    @NonNull
    public lc EW(@Nullable com.bytedance.sdk.openadsdk.core.dms.EW.EW ew) {
        if (ew != null) {
            this.NP.put(NP.ERRORCODE, ew.EW());
        }
        return this;
    }

    @NonNull
    public lc EW(@Nullable long j) {
        if (j >= 0) {
            String NP = NP(j);
            if (!TextUtils.isEmpty(NP)) {
                this.NP.put(NP.CONTENTPLAYHEAD, NP);
            }
        }
        return this;
    }

    @NonNull
    public lc EW(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.NP.put(NP.ASSETURI, str);
        }
        return this;
    }
}
