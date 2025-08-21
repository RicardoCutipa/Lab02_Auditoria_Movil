package com.snaptube.player_guide.db;

import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ea1;
import o.it7;
import o.jt7;
import o.q9;
import o.r9;
import o.ts4;
import o.vw7;
/* loaded from: classes3.dex */
public final class AdGuideDatabase_Impl extends AdGuideDatabase {
    public volatile q9 a;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `ad_guide_statistics`");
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
        return new d(this, new HashMap(0), new HashMap(0), "ad_guide_statistics");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(1), "a8c0999cf3843731d190e506ac2d6b55", "3951e52107d9370346236d97c644dc29")).a());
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
        hashMap.put(q9.class, r9.d());
        return hashMap;
    }

    @Override // com.snaptube.player_guide.db.AdGuideDatabase
    public q9 i() {
        q9 q9Var;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new r9(this);
                }
                q9Var = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q9Var;
    }

    /* loaded from: classes3.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `ad_guide_statistics` (`package_name` TEXT NOT NULL, `activate_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`package_name`))");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a8c0999cf3843731d190e506ac2d6b55')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `ad_guide_statistics`");
            if (((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) AdGuideDatabase_Impl.this).mDatabase = it7Var;
            AdGuideDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) AdGuideDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(it7 it7Var) {
            ea1.a(it7Var);
        }

        @Override // androidx.room.g.a
        public g.b g(it7 it7Var) {
            HashMap hashMap = new HashMap(2);
            hashMap.put(CampaignEx.JSON_KEY_PACKAGE_NAME, new vw7.a(CampaignEx.JSON_KEY_PACKAGE_NAME, "TEXT", true, 1, null, 1));
            hashMap.put("activate_count", new vw7.a("activate_count", "INTEGER", true, 0, MBridgeConstans.ENDCARD_URL_TYPE_PL, 1));
            vw7 vw7Var = new vw7("ad_guide_statistics", hashMap, new HashSet(0), new HashSet(0));
            vw7 a = vw7.a(it7Var, "ad_guide_statistics");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "ad_guide_statistics(com.snaptube.player_guide.db.AdGuideStatistics).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
