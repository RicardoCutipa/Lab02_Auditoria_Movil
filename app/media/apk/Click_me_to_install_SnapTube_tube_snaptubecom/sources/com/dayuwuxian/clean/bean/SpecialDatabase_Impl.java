package com.dayuwuxian.clean.bean;

import androidx.room.RoomDatabase;
import androidx.room.d;
import androidx.room.g;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.dj7;
import o.ea1;
import o.it7;
import o.jt7;
import o.ts4;
import o.vw7;
/* loaded from: classes2.dex */
public final class SpecialDatabase_Impl extends SpecialDatabase {
    public volatile SpecialItemDao a;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        it7 writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.G("DELETE FROM `special_item`");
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
        return new d(this, new HashMap(0), new HashMap(0), "special_item");
    }

    @Override // androidx.room.RoomDatabase
    public jt7 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(jt7.b.a(aVar.b).c(aVar.c).b(new g(aVar, new a(1), "a49f1bc13eab170b53912aca5c042834", "b2c2626449c025c478025c81bc42c7d6")).a());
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
        hashMap.put(SpecialItemDao.class, dj7.g());
        return hashMap;
    }

    @Override // com.dayuwuxian.clean.bean.SpecialDatabase
    public SpecialItemDao specialItemDao() {
        SpecialItemDao specialItemDao;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new dj7(this);
                }
                specialItemDao = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return specialItemDao;
    }

    /* loaded from: classes2.dex */
    public class a extends g.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.g.a
        public void a(it7 it7Var) {
            it7Var.G("CREATE TABLE IF NOT EXISTS `special_item` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `size` INTEGER NOT NULL, `path` TEXT, `type` TEXT, `date` INTEGER, `package_name` TEXT)");
            it7Var.G("CREATE UNIQUE INDEX IF NOT EXISTS `index_special_item_path` ON `special_item` (`path`)");
            it7Var.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            it7Var.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a49f1bc13eab170b53912aca5c042834')");
        }

        @Override // androidx.room.g.a
        public void b(it7 it7Var) {
            it7Var.G("DROP TABLE IF EXISTS `special_item`");
            if (((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.get(i)).b(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void c(it7 it7Var) {
            if (((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.get(i)).a(it7Var);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(it7 it7Var) {
            ((RoomDatabase) SpecialDatabase_Impl.this).mDatabase = it7Var;
            SpecialDatabase_Impl.this.internalInitInvalidationTracker(it7Var);
            if (((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) SpecialDatabase_Impl.this).mCallbacks.get(i)).c(it7Var);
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
            hashMap.put("id", new vw7.a("id", "INTEGER", false, 1, null, 1));
            hashMap.put(Format.Fields.SIZE, new vw7.a(Format.Fields.SIZE, "INTEGER", true, 0, null, 1));
            hashMap.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, new vw7.a(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "TEXT", false, 0, null, 1));
            hashMap.put("type", new vw7.a("type", "TEXT", false, 0, null, 1));
            hashMap.put(AttributeType.DATE, new vw7.a(AttributeType.DATE, "INTEGER", false, 0, null, 1));
            hashMap.put(CampaignEx.JSON_KEY_PACKAGE_NAME, new vw7.a(CampaignEx.JSON_KEY_PACKAGE_NAME, "TEXT", false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new vw7.d("index_special_item_path", true, Arrays.asList(MBridgeConstans.DYNAMIC_VIEW_WX_PATH), Arrays.asList("ASC")));
            vw7 vw7Var = new vw7("special_item", hashMap, hashSet, hashSet2);
            vw7 a = vw7.a(it7Var, "special_item");
            if (!vw7Var.equals(a)) {
                return new g.b(false, "special_item(com.dayuwuxian.clean.bean.SpecialItem).\n Expected:\n" + vw7Var + "\n Found:\n" + a);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(it7 it7Var) {
        }
    }
}
