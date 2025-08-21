package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.LruCache;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class ag0 implements IVideoSearchEngine {
    public static final long d = TimeUnit.MINUTES.toMillis(5);
    public LruCache a = new LruCache(10);
    public List b = new ArrayList(10);
    public IVideoSearchEngine c;

    /* loaded from: classes4.dex */
    public static class a extends BroadcastReceiver {
        public WeakReference a;

        public a(ag0 ag0Var) {
            this.a = new WeakReference(ag0Var);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ag0 ag0Var;
            WeakReference weakReference = this.a;
            if (weakReference == null) {
                ag0Var = null;
            } else {
                ag0Var = (ag0) weakReference.get();
            }
            if (ag0Var == null) {
                ag0.i(this);
                return;
            }
            String stringExtra = intent.getStringExtra("query");
            if (stringExtra != null && stringExtra.length() > 0) {
                ag0Var.h(stringExtra);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public SearchResult a;
        public long b = System.currentTimeMillis() + ag0.d;

        public b(SearchResult searchResult) {
            this.a = searchResult;
        }

        public boolean a() {
            if (System.currentTimeMillis() > this.b) {
                return true;
            }
            return false;
        }
    }

    public ag0(IVideoSearchEngine iVideoSearchEngine) {
        this.c = iVideoSearchEngine;
        g();
    }

    public static String d(String str, String str2, String str3, String str4, String str5, String str6) {
        return "searchType=" + str + "&query=" + str2 + "&uploadTime=" + str3 + "&nextOffset=" + str4 + "&durationFilter=" + str5 + "&from=" + str6;
    }

    public static Method f(Class cls, String str, Class... clsArr) {
        Method method = null;
        while (cls != null) {
            try {
                method = cls.getDeclaredMethod(str, clsArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (method != null) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return method;
    }

    public static void i(BroadcastReceiver broadcastReceiver) {
        Method f;
        Context a2 = a51.a();
        if (a2 != null && broadcastReceiver != null && (f = f(a2.getClass(), "unregisterLocalReceiver", BroadcastReceiver.class)) != null) {
            try {
                f.invoke(a2, broadcastReceiver);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final String e(String str) {
        return "cache|" + str;
    }

    public final void g() {
        Method f;
        Context a2 = a51.a();
        if (a2 != null && (f = f(a2.getClass(), "registerLocalReceiver", BroadcastReceiver.class, IntentFilter.class)) != null) {
            a aVar = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("remove_search_cache");
            try {
                f.invoke(a2, aVar, intentFilter);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return this.c.getName();
    }

    public final void h(String str) {
        String str2 = "query=" + str;
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            if (str3.contains(str2) && str3.contains("searchType=all")) {
                this.a.remove(str3);
                it2.remove();
            }
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public /* synthetic */ boolean isEnabled() {
        return sh3.a(this);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        return this.c.listChannel(str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        return this.c.listPlaylist(str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.equals(str, "all")) {
            return this.c.query(str, str2, str3, str4, str5, str6);
        }
        String d2 = d(str, str2, str3, str4, str5, str6);
        b bVar = (b) this.a.get(d2);
        if (bVar != null) {
            if (!bVar.a()) {
                SearchResult searchResult = bVar.a;
                i07.b(e(this.c.getName()), str2, searchResult, 0L, 0, str6, null);
                return searchResult;
            }
            this.a.remove(d2);
            this.b.remove(d2);
        }
        SearchResult query = this.c.query(str, str2, str3, str4, str5, str6);
        if (query != null && !query.isResultEmpty()) {
            this.a.put(d2, new b(query.buildUpon().j(e(query.getEngineName())).g()));
            this.b.add(d2);
        }
        return query;
    }
}
