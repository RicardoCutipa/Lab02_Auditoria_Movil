package o;

import android.util.LruCache;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.premium.extractor.ExtractorDiskCache;
import com.snaptube.premium.extractor.ktx.ExtractResultKt;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public abstract class u30 {
    public final LruCache a;

    public u30(int i) {
        this.a = new LruCache(i);
    }

    public static final void e(String str, ExtractResult extractResult) {
        cr3.f(str, "$cacheKey");
        cr3.f(extractResult, "$result");
        ExtractorDiskCache.a.b(str, extractResult);
    }

    public ExtractResult b(String str) {
        if (str == null) {
            return null;
        }
        String c = c(str);
        ExtractResult extractResult = (ExtractResult) this.a.get(c);
        if (extractResult == null) {
            return null;
        }
        if (extractResult.k()) {
            this.a.remove(c);
            return null;
        } else if (gb2.c(str)) {
            return ExtractResultKt.a(extractResult);
        } else {
            return extractResult;
        }
    }

    public final String c(String str) {
        if (GlobalConfig.isExtractCacheIgnoreFrom() && hb9.B(str)) {
            return gb2.o(str);
        }
        return str;
    }

    public void d(String str, final ExtractResult extractResult) {
        cr3.f(str, "url");
        cr3.f(extractResult, DbParams.KEY_CHANNEL_RESULT);
        final String c = c(str);
        this.a.put(c, extractResult);
        o18.i(new Runnable() { // from class: o.t30
            @Override // java.lang.Runnable
            public final void run() {
                u30.e(c, extractResult);
            }
        });
    }

    public void f(String str) {
        cr3.f(str, "url");
        this.a.remove(c(str));
    }
}
