package com.snaptube.premium.manager;

import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.dy4;
import o.gb9;
import o.s26;
/* loaded from: classes4.dex */
public class SearchHistoryManager {
    public static SearchHistoryManager c;
    public s26 a;
    public final Set b = new HashSet();

    /* loaded from: classes4.dex */
    public static class SearchHistory implements Serializable {
        private static final long serialVersionUID = 5804017391236580607L;
        Map<String, Long> history = new HashMap();

        /* loaded from: classes4.dex */
        public class a implements Comparator {
            public a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(Map.Entry entry, Map.Entry entry2) {
                return -((Long) entry.getValue()).compareTo((Long) entry2.getValue());
            }
        }

        public void add(String str) {
            if (this.history.containsKey(str)) {
                this.history.put(str, Long.valueOf(System.currentTimeMillis()));
            } else if (this.history.size() < 30) {
                this.history.put(str, Long.valueOf(System.currentTimeMillis()));
            } else {
                ArrayList arrayList = new ArrayList(this.history.entrySet());
                Collections.sort(arrayList, new a());
                this.history.clear();
                for (int i = 0; i < 29 && i < arrayList.size(); i++) {
                    this.history.put((String) ((Map.Entry) arrayList.get(i)).getKey(), (Long) ((Map.Entry) arrayList.get(i)).getValue());
                }
                this.history.put(str, Long.valueOf(System.currentTimeMillis()));
            }
        }

        public Map<String, Long> getHistory() {
            return this.history;
        }

        public void remove(String str) {
            if (this.history.containsKey(str)) {
                this.history.remove(str);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Map.Entry entry, Map.Entry entry2) {
            return -((Long) entry.getValue()).compareTo((Long) entry2.getValue());
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a();
    }

    public static synchronized SearchHistoryManager d() {
        SearchHistoryManager searchHistoryManager;
        synchronized (SearchHistoryManager.class) {
            try {
                if (c == null) {
                    c = new SearchHistoryManager();
                }
                searchHistoryManager = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return searchHistoryManager;
    }

    public synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (g(str)) {
            return;
        }
        SearchHistory searchHistory = (SearchHistory) e().d("key_search_history", SearchHistory.class, new SearchHistory());
        searchHistory.add(str.trim());
        e().edit().a("key_search_history", searchHistory).commit();
        h();
    }

    public synchronized void b() {
        e().edit().a("key_search_history", new SearchHistory()).commit();
        h();
    }

    public synchronized List c(String str) {
        ArrayList arrayList;
        List<String> f = f();
        arrayList = new ArrayList();
        for (String str2 : f) {
            if (str2.contains(str)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public s26 e() {
        if (this.a == null) {
            this.a = s26.c(PhoenixApplication.y(), "pref_search_history");
        }
        return this.a;
    }

    public synchronized List f() {
        ArrayList arrayList;
        try {
            ArrayList<Map.Entry> arrayList2 = new ArrayList(((SearchHistory) e().d("key_search_history", SearchHistory.class, new SearchHistory())).getHistory().entrySet());
            Collections.sort(arrayList2, new a());
            arrayList = new ArrayList();
            for (Map.Entry entry : arrayList2) {
                arrayList.add((String) entry.getKey());
            }
        }
        return arrayList;
    }

    public final boolean g(String str) {
        if (!dy4.c(str) && !dy4.e(str) && !dy4.h(str) && !gb9.p(str) && !dy4.i(str)) {
            return false;
        }
        return true;
    }

    public final void h() {
        synchronized (this.b) {
            try {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) ((WeakReference) it2.next()).get();
                    if (bVar != null) {
                        ProductionEnv.debugLog("notifyHistoryChange: ", "notifyHistoryChange");
                        bVar.a();
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.b) {
            try {
                for (WeakReference weakReference : this.b) {
                    if (bVar.equals((b) weakReference.get())) {
                        return;
                    }
                }
                this.b.add(new WeakReference(bVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void j(String str) {
        SearchHistory searchHistory;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            searchHistory = (SearchHistory) e().d("key_search_history", SearchHistory.class, new SearchHistory());
        } catch (Exception e) {
            e.printStackTrace();
            searchHistory = new SearchHistory();
        }
        searchHistory.remove(str.trim());
        e().edit().a("key_search_history", searchHistory).commit();
        h();
    }

    public void k(b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.b) {
            try {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    if (bVar.equals((b) ((WeakReference) it2.next()).get())) {
                        it2.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
