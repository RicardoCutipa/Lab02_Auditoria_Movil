package com.snaptube.player_guide.db;

import androidx.room.RoomDatabase;
import androidx.room.f;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import java.util.Set;
import o.cr3;
import o.dd8;
import o.ho3;
import o.it7;
import o.p9;
import o.q9;
import o.s9;
import o.tm6;
import o.tu2;
/* loaded from: classes3.dex */
public final class AdGuideDatabaseManager {
    public static final AdGuideDatabaseManager a;
    public static final AdGuideDatabase b;
    public static final q9 c;

    /* loaded from: classes3.dex */
    public static final class a extends RoomDatabase.b {
        @Override // androidx.room.RoomDatabase.b
        public void a(it7 it7Var) {
            cr3.f(it7Var, "db");
            super.a(it7Var);
            AdLogAttributionCache j = AdLogAttributionCache.j();
            Set<String> i = j.i();
            cr3.e(i, "adLogCache.cachedPackageName");
            for (String str : i) {
                AdLogV2Event l = j.l(str);
                if (l != null) {
                    String packageName = l.getPackageName();
                    if (ho3.k(PhoenixApplication.y(), packageName) && l.getActivateCount() > 0) {
                        cr3.e(packageName, "packageName");
                        p9 p9Var = new p9(packageName);
                        p9Var.c(l.getActivateCount());
                        it7Var.j0("ad_guide_statistics", 5, s9.a(p9Var));
                    }
                }
            }
        }

        @Override // androidx.room.RoomDatabase.b
        public void b(it7 it7Var) {
            cr3.f(it7Var, "db");
            super.b(it7Var);
            int version = it7Var.getVersion();
            int q0 = Config.q0();
            ProductionEnv.throwExceptForDebugging("DatabaseMigrationException", new IllegalStateException("ad guide db destructive migration oldVersion:" + version + " & lastInstallVersion: " + q0));
        }
    }

    static {
        AdGuideDatabaseManager adGuideDatabaseManager = new AdGuideDatabaseManager();
        a = adGuideDatabaseManager;
        AdGuideDatabase c2 = adGuideDatabaseManager.c();
        b = c2;
        c = c2.i();
    }

    public final void a(String str) {
        cr3.f(str, "packageName");
        q9 q9Var = c;
        p9 a2 = q9Var.a(str);
        if (a2 != null) {
            a2.c(a2.a() + 1);
        } else {
            a2 = new p9(str);
        }
        q9Var.b(a2);
    }

    public final void b(final String str) {
        cr3.f(str, "packageName");
        tm6.d(null, new tu2() { // from class: com.snaptube.player_guide.db.AdGuideDatabaseManager$increaseActivateCountAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m102invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m102invoke() {
                AdGuideDatabaseManager.a.a(str);
            }
        }, 1, null);
    }

    public final AdGuideDatabase c() {
        RoomDatabase d = f.a(PhoenixApplication.y(), AdGuideDatabase.class, "ad_guide.db").f().a(new a()).d();
        cr3.e(d, "databaseBuilder(PhoenixA…       }\n      }).build()");
        return (AdGuideDatabase) d;
    }

    public final void d() {
        try {
            List<p9> c2 = c.c();
            if (c2 != null) {
                for (p9 p9Var : c2) {
                    if (!ho3.k(PhoenixApplication.y(), p9Var.b())) {
                        p9Var.c(0);
                        c.b(p9Var);
                    }
                }
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("ReadDBFailedException", e);
        }
    }
}
