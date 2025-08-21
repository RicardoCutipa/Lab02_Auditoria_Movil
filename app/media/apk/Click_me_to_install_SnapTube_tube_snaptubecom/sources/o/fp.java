package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public class fp {
    public static fp f;
    public Context a;
    public Map b = new ConcurrentHashMap();
    public List c = new CopyOnWriteArrayList();
    public Map d = new ConcurrentHashMap();
    public List e = new CopyOnWriteArrayList();

    /* loaded from: classes3.dex */
    public class a extends j {
        public final /* synthetic */ String b;
        public final /* synthetic */ j c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, j jVar) {
            super(str);
            this.b = str2;
            this.c = jVar;
        }

        @Override // o.fp.j
        public void a(String str) {
            if (!TextUtils.isEmpty(this.b)) {
                fp.this.e(this.b, str);
            }
            this.c.a(str);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(String str) {
            fp.this.r(this.a, str);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            fp.this.r(this.a, null);
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Callable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            return ij8.a(fp.this.a, this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class e implements w3 {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(String str) {
            fp.this.s(this.a, str);
        }
    }

    /* loaded from: classes3.dex */
    public class f implements w3 {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            fp.this.s(this.a, null);
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Callable {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            return ij8.a(fp.this.a, fp.this.a.getPackageManager().getPackageInfo(this.a, 0).applicationInfo.sourceDir);
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class h {
        public final String a;

        public h(String str) {
            this.a = str;
        }

        public abstract void a(String str);
    }

    /* loaded from: classes3.dex */
    public class i extends BroadcastReceiver {
        public i() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            String dataString;
            String str = null;
            if (intent == null) {
                action = null;
            } else {
                action = intent.getAction();
            }
            if (intent == null) {
                dataString = null;
            } else {
                dataString = intent.getDataString();
            }
            Log.d("AppMD5Manager", "receive : " + action + " : " + dataString);
            if (TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REMOVED") || TextUtils.equals(action, "android.intent.action.PACKAGE_CHANGED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REPLACED")) {
                if (!TextUtils.isEmpty(dataString)) {
                    str = dataString.replace("package:", "").trim();
                }
                if (!TextUtils.isEmpty(str)) {
                    fp.this.p(str);
                }
            }
        }

        public /* synthetic */ i(fp fpVar, a aVar) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class j {
        public final String a;

        public j(String str) {
            this.a = str;
        }

        public abstract void a(String str);
    }

    public fp(Context context) {
        this.a = context.getApplicationContext();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        i iVar = new i(this, null);
        if (Build.VERSION.SDK_INT >= 34) {
            this.a.registerReceiver(iVar, intentFilter, 2);
        } else {
            this.a.registerReceiver(iVar, intentFilter);
        }
        Log.d("AppMD5Manager", "init");
    }

    public static fp k(Context context) {
        if (f == null) {
            synchronized (fp.class) {
                try {
                    if (f == null) {
                        f = new fp(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void e(String str, String str2) {
        f(str, Collections.singletonList(str2));
    }

    public void f(String str, Collection collection) {
        if (!TextUtils.isEmpty(str) && collection != null && !collection.isEmpty()) {
            Log.d("AppMD5Manager", "addOwnChannelMD5 : " + str + " : " + TextUtils.join(RequestTimeModel.DELIMITER, collection));
            Set l = l(str);
            l.addAll(collection);
            q(str, l);
        }
    }

    public void g(String str) {
        Log.d("AppMD5Manager", "calculateFileMD5 : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        rx.c.K(new d(str)).x0(pu6.d()).W(yh.c()).s0(new b(str), new c(str));
    }

    public void h(j jVar) {
        Log.d("AppMD5Manager", "getFileMD5 : " + jVar.a);
        if (TextUtils.isEmpty(jVar.a)) {
            return;
        }
        String str = (String) this.d.get(jVar.a);
        if (TextUtils.isEmpty(str)) {
            this.e.add(jVar);
            g(jVar.a);
            return;
        }
        jVar.a(str);
    }

    public void i(String str, j jVar) {
        h(new a(jVar.a, str, jVar));
    }

    public void j(h hVar) {
        Log.d("AppMD5Manager", "getInstalledPackageMD5 : " + hVar.a);
        if (TextUtils.isEmpty(hVar.a)) {
            return;
        }
        String str = (String) this.b.get(hVar.a);
        if (TextUtils.isEmpty(str)) {
            this.c.add(hVar);
            p(hVar.a);
            return;
        }
        hVar.a(str);
    }

    public Set l(String str) {
        Set<String> stringSet = m().getStringSet(str, null);
        HashSet hashSet = new HashSet();
        if (stringSet != null) {
            hashSet.addAll(stringSet);
        }
        Log.d("AppMD5Manager", "getOwnChannelMD5 : " + str + " : " + TextUtils.join(RequestTimeModel.DELIMITER, hashSet));
        return hashSet;
    }

    public final SharedPreferences m() {
        return this.a.getSharedPreferences("pref.app_md5_manager", 0);
    }

    public final void n(String str, String str2) {
        Log.d("AppMD5Manager", "invokeFileMD5Callbacks : " + str2 + " : " + str);
        for (j jVar : this.e) {
            if (TextUtils.equals(str, jVar.a)) {
                jVar.a(str2);
                this.e.remove(jVar);
            }
        }
    }

    public final void o(String str, String str2) {
        Log.d("AppMD5Manager", "invokePackageMD5Callbacks : " + str2 + " : " + str);
        for (h hVar : this.c) {
            if (hVar != null && TextUtils.equals(str, hVar.a)) {
                hVar.a(str2);
                this.c.remove(hVar);
            }
        }
    }

    public final void p(String str) {
        Log.d("AppMD5Manager", "onPackageUpdated : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.remove(str);
        rx.c.K(new g(str)).x0(pu6.d()).W(yh.c()).s0(new e(str), new f(str));
    }

    public final void q(String str, Set set) {
        String join;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor edit = m().edit();
        if (set == null) {
            edit.remove(str);
        } else {
            edit.putStringSet(str, set);
        }
        edit.apply();
        StringBuilder sb = new StringBuilder();
        sb.append("setOwnChannelMD5 : ");
        sb.append(str);
        sb.append(" : ");
        if (set == null) {
            join = null;
        } else {
            join = TextUtils.join(RequestTimeModel.DELIMITER, set);
        }
        sb.append(join);
        Log.d("AppMD5Manager", sb.toString());
    }

    public final void r(String str, String str2) {
        Log.d("AppMD5Manager", "updateFileMD5 : " + str2 + " : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            this.d.remove(str);
        } else {
            this.d.put(str, str2);
        }
        n(str, str2);
    }

    public final void s(String str, String str2) {
        Log.d("AppMD5Manager", "updatePackageMD5 : " + str2 + " : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            this.b.remove(str);
        } else {
            this.b.put(str, str2);
        }
        o(str, str2);
    }
}
