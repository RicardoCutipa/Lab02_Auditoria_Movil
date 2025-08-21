package com.snaptube.ad.preload;

import androidx.room.RoomDatabase;
import androidx.room.d;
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
import o.ts4;
import o.vw7;
import o.xb;
import o.yb;
/* loaded from: classes3.dex */
public final class AdResourceDatabase_Impl extends AdResourceDatabase {
    public volatile xb a;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `AdResourceCacheTable`");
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
    public d createInvalidationTracker() {
        return new d(this, new HashMap(0), new HashMap(0), "AdResourceCacheTable");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(1), "26002015d596956fb788a7978ff42f8e", "656416b8793beab86e54bd80b364dd9b")).a());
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
        hashMap.put(xb.class, yb.e());
        return hashMap;
    }

    @Override // com.snaptube.ad.preload.AdResourceDatabase
    public xb i() {
        xb xbVar;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new yb(this);
                }
                xbVar = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xbVar;
    }

    /* loaded from: classes3.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `AdResourceCacheTable` (`resource_id` TEXT NOT NULL, `parent_id` TEXT NOT NULL, `expired_time` INTEGER NOT NULL, `mime_type` TEXT NOT NULL, `resource_sha1` TEXT NOT NULL, `resource_length` INTEGER NOT NULL, PRIMARY KEY(`parent_id`, `resource_id`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '26002015d596956fb788a7978ff42f8e')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `AdResourceCacheTable`");
            if (((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) AdResourceDatabase_Impl.this).mDatabase = it7Var;
            AdResourceDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdResourceDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(6);
            hashMap.put("resource_id", new vw7.a("resource_id", "TEXT", true, 2, null, 1));
            hashMap.put("parent_id", new vw7.a("parent_id", "TEXT", true, 1, null, 1));
            hashMap.put("expired_time", new vw7.a("expired_time", "INTEGER", true, 0, null, 1));
            hashMap.put("mime_type", new vw7.a("mime_type", "TEXT", true, 0, null, 1));
            hashMap.put("resource_sha1", new vw7.a("resource_sha1", "TEXT", true, 0, null, 1));
            hashMap.put("resource_length", new vw7.a("resource_length", "INTEGER", true, 0, null, 1));
            vw7 vw7Var = new vw7("AdResourceCacheTable", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "AdResourceCacheTable");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "AdResourceCacheTable(com.snaptube.ad.preload.AdResourceEntity).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
