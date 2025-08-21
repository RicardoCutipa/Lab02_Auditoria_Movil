package com.snaptube.premium.locker.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import o.cr3;
import o.m84;
import o.n84;
import o.nf1;
import o.s84;
@Database(entities = {m84.class}, exportSchema = false, version = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snaptube/premium/locker/db/LockFileDB;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lo/n84;", CampaignEx.JSON_KEY_AD_K, "()Lo/n84;", "a", "locker_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class LockFileDB extends RoomDatabase {
    public static final a a = new a(null);
    public static volatile LockFileDB b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final LockFileDB a(Context context) {
            RoomDatabase.a a = f.a(context, LockFileDB.class, "locker");
            cr3.e(a, "databaseBuilder(context,…DB::class.java, \"locker\")");
            if (context instanceof s84) {
                a.a(((s84) context).get());
            }
            RoomDatabase d = a.d();
            cr3.e(d, "dbBuilder.build()");
            return (LockFileDB) d;
        }

        public final LockFileDB b(Context context) {
            cr3.f(context, "context");
            LockFileDB lockFileDB = LockFileDB.b;
            if (lockFileDB == null) {
                synchronized (this) {
                    lockFileDB = LockFileDB.b;
                    if (lockFileDB == null) {
                        LockFileDB a = LockFileDB.a.a(context);
                        LockFileDB.b = a;
                        lockFileDB = a;
                    }
                }
            }
            return lockFileDB;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract n84 k();
}
