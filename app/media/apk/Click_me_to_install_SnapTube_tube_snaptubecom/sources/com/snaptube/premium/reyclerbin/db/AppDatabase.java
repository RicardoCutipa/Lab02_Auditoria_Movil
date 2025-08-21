package com.snaptube.premium.reyclerbin.db;

import android.content.Context;
import android.os.Environment;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
import kotlin.Metadata;
import o.au7;
import o.cr3;
import o.ek1;
import o.fb1;
import o.fk1;
import o.it7;
import o.lk4;
import o.m33;
import o.mk4;
import o.nf1;
import o.ts4;
import o.wt7;
import o.y23;
@Database(entities = {ek1.class, lk4.class, y23.class, au7.class}, exportSchema = false, version = 6)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/snaptube/premium/reyclerbin/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lo/fk1;", TtmlNode.TAG_P, "()Lo/fk1;", "Lo/mk4;", CampaignEx.JSON_KEY_AD_R, "()Lo/mk4;", "Lo/m33;", "q", "()Lo/m33;", "Lo/wt7;", "s", "()Lo/wt7;", "a", com.snaptube.player_guide.f.c, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class AppDatabase extends RoomDatabase {
    public static final f a = new f(null);
    public static final String b = Environment.getExternalStorageDirectory().getPath() + "/snaptube/db/app_database.db";
    public static final a c = new a();
    public static final b d = new b();
    public static final c e = new c();
    public static final d f = new d();
    public static final e g = new e();

    /* loaded from: classes4.dex */
    public static final class a extends ts4 {
        public a() {
            super(1, 2);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("CREATE TABLE IF NOT EXISTS `history` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `mediaType` INTEGER NOT NULL, `downloadTime` INTEGER NOT NULL, `downloadUrl` TEXT NOT NULL, `path` TEXT NOT NULL, `referrer` TEXT, `format` TEXT, `cover` TEXT, `extra` TEXT, PRIMARY KEY(`id`))");
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ts4 {
        public b() {
            super(2, 3);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("ALTER TABLE 'delete_record' ADD COLUMN 'delete_source' INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends ts4 {
        public c() {
            super(3, 4);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("ALTER TABLE 'history' ADD COLUMN 'is_lock' INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends ts4 {
        public d() {
            super(4, 5);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("ALTER TABLE 'history' ADD COLUMN 'plugin_message' TEXT");
            it7Var.G("ALTER TABLE 'history' ADD COLUMN 'duration' INTEGER NOT NULL DEFAULT 0");
            it7Var.G("ALTER TABLE 'delete_record' ADD COLUMN 'plugin_message' TEXT");
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends ts4 {
        public e() {
            super(5, 6);
        }

        @Override // o.ts4
        public void a(it7 it7Var) {
            cr3.f(it7Var, "database");
            it7Var.G("CREATE TABLE IF NOT EXISTS 'user_sync' ('history_id' TEXT NOT NULL, 'user_id' TEXT NOT NULL, 'sync_time' INTEGER NOT NULL, PRIMARY KEY ('history_id', 'user_id'))");
        }
    }

    /* loaded from: classes4.dex */
    public static final class f {
        public f() {
        }

        public final AppDatabase a(Context context) {
            cr3.f(context, "context");
            RoomDatabase.a a = androidx.room.f.a(context.getApplicationContext(), AppDatabase.class, AppDatabase.b);
            a.e();
            a.f();
            RoomDatabase d = a.b(AppDatabase.c).b(AppDatabase.d).b(AppDatabase.e).b(AppDatabase.f).b(AppDatabase.g).d();
            cr3.e(d, "databaseBuilder(context.…ION_5_6)\n        .build()");
            return (AppDatabase) d;
        }

        public final boolean b() {
            return new File(AppDatabase.b).exists();
        }

        public final void c() {
            File file = new File(AppDatabase.b);
            if (file.exists()) {
                file.delete();
            }
        }

        public final AppDatabase d() {
            AppDatabase b0 = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).b0();
            cr3.e(b0, "get<AppComponent>(Phoeni…text()).provideDatabase()");
            return b0;
        }

        public /* synthetic */ f(nf1 nf1Var) {
            this();
        }
    }

    public static final AppDatabase o(Context context) {
        return a.a(context);
    }

    public abstract fk1 p();

    public abstract m33 q();

    public abstract mk4 r();

    public abstract wt7 s();
}
