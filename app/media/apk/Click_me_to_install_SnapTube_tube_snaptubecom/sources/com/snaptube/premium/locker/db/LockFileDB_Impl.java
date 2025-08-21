package com.snaptube.premium.locker.db;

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
import o.n84;
import o.o84;
import o.ts4;
import o.vw7;
/* loaded from: classes4.dex */
public final class LockFileDB_Impl extends LockFileDB {
    public volatile n84 c;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `lock_file`");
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
        return new d(this, new HashMap(0), new HashMap(0), "lock_file");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(1), "d4befbffd82a7dc4b6a23449b86b6a0d", "c3c32a142e906317fb7015df957e2da0")).a());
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
        hashMap.put(n84.class, o84.k());
        return hashMap;
    }

    @Override // com.snaptube.premium.locker.db.LockFileDB
    public n84 k() {
        n84 n84Var;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new o84(this);
                }
                n84Var = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n84Var;
    }

    /* loaded from: classes4.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `lock_file` (`file_path` TEXT NOT NULL, `origin_path` TEXT NOT NULL, `file_type` INTEGER NOT NULL, `created_time` INTEGER NOT NULL, PRIMARY KEY(`file_path`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd4befbffd82a7dc4b6a23449b86b6a0d')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `lock_file`");
            if (((RoomDatabase) LockFileDB_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) LockFileDB_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) LockFileDB_Impl.this).mDatabase = it7Var;
            LockFileDB_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) LockFileDB_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) LockFileDB_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("file_path", new vw7.a("file_path", "TEXT", true, 1, null, 1));
            hashMap.put("origin_path", new vw7.a("origin_path", "TEXT", true, 0, null, 1));
            hashMap.put("file_type", new vw7.a("file_type", "INTEGER", true, 0, null, 1));
            hashMap.put("created_time", new vw7.a("created_time", "INTEGER", true, 0, null, 1));
            vw7 vw7Var = new vw7("lock_file", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "lock_file");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "lock_file(com.snaptube.premium.locker.db.LockFile).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
