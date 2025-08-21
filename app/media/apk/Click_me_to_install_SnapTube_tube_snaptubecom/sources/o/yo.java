package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import snap.clean.boost.fast.security.master.data.AppJunkRule;
import snap.clean.boost.fast.security.master.data.AppJunkRuleDao;
import snap.clean.boost.fast.security.master.data.CleanRuleConvert;
/* loaded from: classes5.dex */
public final class yo implements AppJunkRuleDao {
    public final RoomDatabase a;
    public final b42 b;
    public final CleanRuleConvert c = new CleanRuleConvert();

    /* loaded from: classes5.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR REPLACE INTO `app_junk_rule` (`package_name`,`rank`,`version`,`app_name`,`clean_rule`) VALUES (?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, AppJunkRule appJunkRule) {
            if (appJunkRule.getPn() == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, appJunkRule.getPn());
            }
            if (appJunkRule.getRank() == null) {
                mt7Var.k0(2);
            } else {
                mt7Var.c0(2, appJunkRule.getRank().intValue());
            }
            if (appJunkRule.getVersion() == null) {
                mt7Var.k0(3);
            } else {
                mt7Var.c0(3, appJunkRule.getVersion().longValue());
            }
            if (appJunkRule.getApp() == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, appJunkRule.getApp());
            }
            String a = yo.this.c.a(appJunkRule.getRules());
            if (a == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.X(5, a);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Callable {
        public final /* synthetic */ List a;

        public b(List list) {
            this.a = list;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            yo.this.a.beginTransaction();
            try {
                yo.this.b.h(this.a);
                yo.this.a.setTransactionSuccessful();
                yo.this.a.endTransaction();
                return null;
            } catch (Throwable th) {
                yo.this.a.endTransaction();
                throw th;
            }
        }
    }

    public yo(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
    }

    public static List d() {
        return Collections.emptyList();
    }

    @Override // snap.clean.boost.fast.security.master.data.AppJunkRuleDao
    public List getAllSync() {
        String string;
        Integer valueOf;
        Long valueOf2;
        String string2;
        String string3;
        tl6 c = tl6.c("SELECT * FROM APP_JUNK_RULE", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            int e2 = y81.e(b2, "rank");
            int e3 = y81.e(b2, "version");
            int e4 = y81.e(b2, "app_name");
            int e5 = y81.e(b2, "clean_rule");
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (b2.isNull(e2)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(b2.getInt(e2));
                }
                if (b2.isNull(e3)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e3));
                }
                if (b2.isNull(e4)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e4);
                }
                if (b2.isNull(e5)) {
                    string3 = null;
                } else {
                    string3 = b2.getString(e5);
                }
                List d = this.c.d(string3);
                if (d != null) {
                    arrayList.add(new AppJunkRule(string, valueOf, valueOf2, string2, d));
                } else {
                    throw new IllegalStateException("Expected non-null java.util.List<snap.clean.boost.fast.security.master.data.CleanRule>, but it was null.");
                }
            }
            b2.close();
            c.release();
            return arrayList;
        } catch (Throwable th) {
            b2.close();
            c.release();
            throw th;
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.AppJunkRuleDao
    public AppJunkRule getAppJunkRuleByPackageName(String str) {
        String string;
        Integer valueOf;
        Long valueOf2;
        String string2;
        tl6 c = tl6.c("SELECT * FROM APP_JUNK_RULE where package_name Like ?", 1);
        if (str == null) {
            c.k0(1);
        } else {
            c.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        AppJunkRule appJunkRule = null;
        String string3 = null;
        Cursor b2 = ea1.b(this.a, c, false, null);
        try {
            int e = y81.e(b2, CampaignEx.JSON_KEY_PACKAGE_NAME);
            int e2 = y81.e(b2, "rank");
            int e3 = y81.e(b2, "version");
            int e4 = y81.e(b2, "app_name");
            int e5 = y81.e(b2, "clean_rule");
            if (b2.moveToFirst()) {
                if (b2.isNull(e)) {
                    string = null;
                } else {
                    string = b2.getString(e);
                }
                if (b2.isNull(e2)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(b2.getInt(e2));
                }
                if (b2.isNull(e3)) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(b2.getLong(e3));
                }
                if (b2.isNull(e4)) {
                    string2 = null;
                } else {
                    string2 = b2.getString(e4);
                }
                if (!b2.isNull(e5)) {
                    string3 = b2.getString(e5);
                }
                List d = this.c.d(string3);
                if (d != null) {
                    appJunkRule = new AppJunkRule(string, valueOf, valueOf2, string2, d);
                } else {
                    throw new IllegalStateException("Expected non-null java.util.List<snap.clean.boost.fast.security.master.data.CleanRule>, but it was null.");
                }
            }
            b2.close();
            c.release();
            return appJunkRule;
        } catch (Throwable th) {
            b2.close();
            c.release();
            throw th;
        }
    }

    @Override // snap.clean.boost.fast.security.master.data.AppJunkRuleDao
    public ox0 insertAll(List list) {
        return ox0.a(new b(list));
    }
}
