package snap.clean.boost.fast.security.master.data;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.f;
import kotlin.Metadata;
import o.cr3;
import o.it7;
import o.jt7;
import o.nf1;
import o.ts4;
import o.xw3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Database(entities = {AppJunkRule.class, JunkInfo.class}, version = 3)
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/CleanDatabase;", "Landroidx/room/RoomDatabase;", "()V", "junkInfoDao", "Lsnap/clean/boost/fast/security/master/data/JunkInfoDao;", "junkRuleDao", "Lsnap/clean/boost/fast/security/master/data/AppJunkRuleDao;", "Companion", "lib-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public abstract class CleanDatabase extends RoomDatabase {
    @Nullable
    private static volatile CleanDatabase INSTANCE;
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final a MIGRATION_1_2 = new a();
    @NotNull
    private static final b MIGRATION_2_3 = new b();

    /* loaded from: classes5.dex */
    public static final class Companion {
        public Companion() {
        }

        public final CleanDatabase a(Context context) {
            RoomDatabase d = f.a(context.getApplicationContext(), CleanDatabase.class, "clean.db").b(CleanDatabase.MIGRATION_1_2).b(CleanDatabase.MIGRATION_2_3).d();
            cr3.e(d, "databaseBuilder(context.…\n                .build()");
            final CleanDatabase cleanDatabase = (CleanDatabase) d;
            return new CleanDatabase() { // from class: snap.clean.boost.fast.security.master.data.CleanDatabase$Companion$buildDatabase$1
                @Override // androidx.room.RoomDatabase
                public void clearAllTables() {
                    CleanDatabase.this.clearAllTables();
                }

                @Override // androidx.room.RoomDatabase
                public d createInvalidationTracker() {
                    d createInvalidationTracker;
                    createInvalidationTracker = CleanDatabase.this.createInvalidationTracker();
                    cr3.e(createInvalidationTracker, "databaseImpl.createInvalidationTracker()");
                    return createInvalidationTracker;
                }

                @Override // androidx.room.RoomDatabase
                public jt7 createOpenHelper(androidx.room.a aVar) {
                    jt7 createOpenHelper;
                    createOpenHelper = CleanDatabase.this.createOpenHelper(aVar);
                    cr3.e(createOpenHelper, "databaseImpl.createOpenHelper(config)");
                    return createOpenHelper;
                }

                @Override // snap.clean.boost.fast.security.master.data.CleanDatabase
                public JunkInfoDao junkInfoDao() {
                    return new xw3(CleanDatabase.this.junkInfoDao());
                }

                @Override // snap.clean.boost.fast.security.master.data.CleanDatabase
                public AppJunkRuleDao junkRuleDao() {
                    return CleanDatabase.this.junkRuleDao();
                }
            };
        }

        public final CleanDatabase b(Context context) {
            cr3.f(context, "context");
            CleanDatabase cleanDatabase = CleanDatabase.INSTANCE;
            if (cleanDatabase == null) {
                synchronized (this) {
                    cleanDatabase = CleanDatabase.INSTANCE;
                    if (cleanDatabase == null) {
                        CleanDatabase a = CleanDatabase.Companion.a(context);
                        CleanDatabase.INSTANCE = a;
                        cleanDatabase = a;
                    }
                }
            }
            return cleanDatabase;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ts4 {
        public a() {
            super(1, 2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("DROP INDEX IF EXISTS 'index_junk_info_path'");
            it7Var.G("CREATE UNIQUE INDEX IF NOT EXISTS `index_junk_info_path_junk_type` ON `junk_info` (`path`, `junk_type`)");
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends ts4 {
        public b() {
            super(2, 3);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("ALTER TABLE junk_info ADD COLUMN last_modified INTEGER NOT NULL DEFAULT 0");
        }
    }

    @NotNull
    public abstract JunkInfoDao junkInfoDao();

    @NotNull
    public abstract AppJunkRuleDao junkRuleDao();
}
