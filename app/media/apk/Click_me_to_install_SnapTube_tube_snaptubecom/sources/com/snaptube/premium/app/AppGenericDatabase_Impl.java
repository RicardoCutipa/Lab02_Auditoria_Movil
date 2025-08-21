package com.snaptube.premium.app;

import androidx.room.RoomDatabase;
import androidx.room.g;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ea1;
import o.it7;
import o.jt7;
import o.p00;
import o.q00;
import o.ts4;
import o.vw7;
/* loaded from: classes4.dex */
public final class AppGenericDatabase_Impl extends AppGenericDatabase {
    public volatile p00 g;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `BannerExposureRecord`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.i0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.m0()) {
                writableDatabase.G("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public androidx.room.d createInvalidationTracker() {
        return new androidx.room.d(this, new HashMap(0), new HashMap(0), "BannerExposureRecord");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(5), "e558b7854422cfd5f8cad854573e04e5", "ffba681ee3bbdc19ddfc9e2e3469d0b5")).a());
    }

    @Override // androidx.room.RoomDatabase
    public List getAutoMigrations(Map map) {
        return Arrays.asList(new ts4[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(p00.class, q00.a());
        return hashMap;
    }

    @Override // com.snaptube.premium.app.AppGenericDatabase
    public p00 n() {
        p00 p00Var;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = new q00(this);
                }
                p00Var = this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p00Var;
    }

    /* loaded from: classes4.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `BannerExposureRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `banner_id` TEXT NOT NULL, `expose_time` INTEGER NOT NULL)");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e558b7854422cfd5f8cad854573e04e5')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `BannerExposureRecord`");
            if (((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) AppGenericDatabase_Impl.this).mDatabase = it7Var;
            AppGenericDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AppGenericDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("id", new vw7.a("id", "INTEGER", true, 1, null, 1));
            hashMap.put("banner_id", new vw7.a("banner_id", "TEXT", true, 0, null, 1));
            hashMap.put("expose_time", new vw7.a("expose_time", "INTEGER", true, 0, null, 1));
            vw7 vw7Var = new vw7("BannerExposureRecord", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "BannerExposureRecord");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "BannerExposureRecord(com.snaptube.premium.banner.BannerExposureRecord).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
