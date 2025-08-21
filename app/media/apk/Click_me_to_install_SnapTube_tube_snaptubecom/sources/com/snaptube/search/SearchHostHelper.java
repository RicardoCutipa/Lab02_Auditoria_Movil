package com.snaptube.search;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import java.io.InputStream;
import java.io.Reader;
import java.util.List;
import java.util.Map;
import o.di6;
import o.ee5;
import o.gk6;
@Keep
/* loaded from: classes4.dex */
public class SearchHostHelper implements IHttpHelper {
    private static SearchHostHelper sInstance = new SearchHostHelper();
    private ee5 mClient;

    private SearchHostHelper() {
    }

    @Keep
    public static SearchHostHelper getInstance() {
        return sInstance;
    }

    private static di6.a getRequestBuilder(String str, Map<String, List<String>> map) {
        List<String> list;
        di6.a s = new di6.a().s(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (!TextUtils.isEmpty(str2) && (list = map.get(str2)) != null) {
                    for (String str3 : list) {
                        if (str3 != null) {
                            s.a(str2, str3);
                        }
                    }
                }
            }
        }
        return s;
    }

    private gk6 httpGet(String str, Map<String, List<String>> map) throws Exception {
        gk6 execute = FirebasePerfOkHttpClient.execute(this.mClient.a(getRequestBuilder(str, map).b()));
        if (execute.isSuccessful()) {
            return execute;
        }
        SearchException searchException = new SearchException(SearchError.NETWORK_ERROR, execute.toString());
        searchException.setHttpErrorCode(execute.f());
        throw searchException;
    }

    @Override // com.snaptube.search.IHttpHelper
    @Keep
    public InputStream httpGetByteStream(String str, Map<String, List<String>> map) throws Exception {
        return httpGet(str, map).a().byteStream();
    }

    @Override // com.snaptube.search.IHttpHelper
    @Keep
    public Reader httpGetCharStream(String str, Map<String, List<String>> map) throws Exception {
        return httpGet(str, map).a().charStream();
    }

    @Override // com.snaptube.search.IHttpHelper
    @Keep
    public String httpGetString(String str, Map<String, List<String>> map) throws Exception {
        return httpGet(str, map).a().string();
    }

    public void init(ee5 ee5Var) {
        this.mClient = ee5Var;
    }
}
