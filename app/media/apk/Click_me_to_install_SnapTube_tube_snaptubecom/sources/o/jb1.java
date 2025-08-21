package o;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import snap.clean.boost.fast.security.master.data.AppJunkRule;
import snap.clean.boost.fast.security.master.data.AppJunkRuleDao;
import snap.clean.boost.fast.security.master.data.CleanDatabase;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.data.JunkInfoDao;
import snap.clean.boost.fast.security.master.data.JunkSizeInfo;
/* loaded from: classes5.dex */
public class jb1 {
    public static volatile jb1 c;
    public static final Long d = -1L;
    public static Context e;
    public d a = new d(this, null);
    public e b = new e(this, null);

    /* loaded from: classes5.dex */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            jb1 jb1Var = jb1.this;
            return jb1Var.f(jb1Var.j().getJunkInfoWithChildren());
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Callable {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AppJunkRule call() {
            return jb1.this.m().getAppJunkRuleByPackageName(this.a);
        }
    }

    /* loaded from: classes5.dex */
    public class c implements Callable {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            return jb1.this.q();
        }
    }

    /* loaded from: classes5.dex */
    public class e extends d {
        public e() {
            super(jb1.this, null);
        }

        @Override // o.jb1.d
        public List a() {
            return jb1.this.j().getJunkSizeInfoByType(GarbageType.TYPE_LARGE_FILE.getStringValue());
        }

        public /* synthetic */ e(jb1 jb1Var, ib1 ib1Var) {
            this();
        }
    }

    public jb1(Context context) {
        e = context.getApplicationContext();
    }

    public static Long c(List list) {
        Iterator it2 = new HashSet(list).iterator();
        long j = 0;
        while (it2.hasNext()) {
            JunkSizeInfo junkSizeInfo = (JunkSizeInfo) it2.next();
            if (u(junkSizeInfo.getPath(), junkSizeInfo.getJunkType())) {
                j += junkSizeInfo.getJunkSize();
            }
        }
        return Long.valueOf(j);
    }

    public static Context i() {
        return e;
    }

    public static jb1 s(Context context) {
        if (c == null) {
            synchronized (vt6.class) {
                try {
                    if (c == null) {
                        c = new jb1(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static boolean u(String str, GarbageType garbageType) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (garbageType == GarbageType.TYPE_EMPTY_DIR) {
            if (!rs.d() || !gi2.b(str)) {
                return false;
            }
            return gi2.i(new File(str));
        }
        if ((garbageType == GarbageType.TYPE_APP_CACHE || garbageType == GarbageType.TYPE_APP_FILE) && rs.e()) {
            String str2 = File.separator;
            if (!str.startsWith(str2)) {
                String[] split = str.split(str2);
                if (split.length < 2) {
                    return false;
                }
                wo1 b2 = wo1.b(s20.a.a(), xr6.a(split[0], split[1]));
                if (b2 == null || !b2.a()) {
                    return false;
                }
                return true;
            }
        }
        return gi2.b(str);
    }

    public static boolean v(JunkInfo junkInfo) {
        return u(junkInfo.getPath(), junkInfo.getJunkType());
    }

    public static boolean w(GarbageType garbageType) {
        if (garbageType == GarbageType.TYPE_LARGE_FILE) {
            return true;
        }
        return false;
    }

    public static boolean x(GarbageType garbageType) {
        if (garbageType != GarbageType.TYPE_APP_CACHE && garbageType != GarbageType.TYPE_APP_FILE && garbageType != GarbageType.TYPE_AD && garbageType != GarbageType.TYPE_TEMP && garbageType != GarbageType.TYPE_UNINSTALL && garbageType != GarbageType.TYPE_APP_CACHE_IN_SYSTEM && garbageType != GarbageType.TYPE_APK && (!rs.d() || (garbageType != GarbageType.TYPE_TRASH && garbageType != GarbageType.TYPE_THUMB && garbageType != GarbageType.TYPE_EMPTY_DIR && garbageType != GarbageType.TYPE_COMPRESSED_FILE))) {
            return false;
        }
        return true;
    }

    public void A(JunkInfo junkInfo) {
        if (junkInfo == null) {
            return;
        }
        try {
            if (junkInfo.isChild()) {
                t(junkInfo);
            } else {
                y(junkInfo);
            }
        } catch (Exception e2) {
            b56.b("DaoManager", e2);
        }
    }

    public ox0 b(List list) {
        return j().insertAll(list);
    }

    public void d() {
        j().deleteAllJunkInfo();
    }

    public void e() {
        j().deleteAllLargeJunkInfo();
    }

    public synchronized List f(List list) {
        LinkedList linkedList;
        try {
            linkedList = new LinkedList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ax3 ax3Var = (ax3) it2.next();
                if (ax3Var.b().isChild()) {
                    if (v(ax3Var.b())) {
                        linkedList.add(ax3Var.b());
                    }
                } else {
                    ax3Var.b().setChildren(ax3Var.a());
                    ArrayList arrayList = new ArrayList();
                    for (JunkInfo junkInfo : ax3Var.b().getChildren()) {
                        if (!v(junkInfo)) {
                            arrayList.add(junkInfo);
                        }
                    }
                    ax3Var.b().getChildren().removeAll(arrayList);
                    if (ax3Var.b().getChildren().size() > 0 && ax3Var.b().getJunkType() != GarbageType.TYPE_APP_FILE && ax3Var.b().getJunkType() != GarbageType.TYPE_APP_CACHE && ax3Var.b().getJunkType() != GarbageType.TYPE_UNINSTALL) {
                        linkedList.add(ax3Var.b());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return linkedList;
    }

    public void g() {
        xw3.b.a();
    }

    public List h() {
        return j().getAllApkInfo();
    }

    public JunkInfoDao j() {
        return CleanDatabase.Companion.b(e).junkInfoDao();
    }

    public vc5 k() {
        return this.a.b();
    }

    public vc5 l() {
        return vc5.l(new a());
    }

    public AppJunkRuleDao m() {
        return CleanDatabase.Companion.b(e).junkRuleDao();
    }

    public vc5 n() {
        return this.b.b();
    }

    public Long o() {
        return Long.valueOf(this.b.c());
    }

    public vc5 p() {
        return vc5.l(new c());
    }

    public List q() {
        return f(j().getLargeJunkInfoByType(GarbageType.TYPE_LARGE_FILE.getStringValue()));
    }

    public vc5 r(String str) {
        return vc5.l(new b(str));
    }

    public final void t(JunkInfo junkInfo) {
        j().insert(junkInfo);
    }

    public final void y(JunkInfo junkInfo) {
        List<JunkInfo> children = junkInfo.getChildren();
        if (children.isEmpty()) {
            return;
        }
        long insert = j().insert(junkInfo);
        for (JunkInfo junkInfo2 : children) {
            junkInfo2.setParentId(Long.valueOf(insert));
            t(junkInfo2);
        }
    }

    public void z(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            A((JunkInfo) it2.next());
        }
    }

    /* loaded from: classes5.dex */
    public class d {
        public int a;
        public long b;
        public vc5 c;

        /* loaded from: classes5.dex */
        public class a implements Callable {
            public a() {
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Long call() {
                return Long.valueOf(d.this.c());
            }
        }

        public d() {
            this.a = -1;
            this.b = 0L;
        }

        public List a() {
            return jb1.this.j().getJunkSizeInfo();
        }

        public vc5 b() {
            if (this.c == null) {
                synchronized (this) {
                    try {
                        if (this.c == null) {
                            this.c = e().v();
                        }
                    } finally {
                    }
                }
            }
            return this.c;
        }

        public long c() {
            long d;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                return d();
            }
            synchronized (this) {
                d = d();
            }
            return d;
        }

        public final long d() {
            int i = xw3.b.b().get();
            if (i > this.a) {
                this.b = jb1.c(a()).longValue();
                this.a = i;
            }
            return this.b;
        }

        public vc5 e() {
            return vc5.l(new a());
        }

        public /* synthetic */ d(jb1 jb1Var, ib1 ib1Var) {
            this();
        }
    }
}
