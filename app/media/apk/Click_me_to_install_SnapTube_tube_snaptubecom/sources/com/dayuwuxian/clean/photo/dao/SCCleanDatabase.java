package com.dayuwuxian.clean.photo.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.f;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import snap.clean.boost.fast.security.master.data.GarbageType;
@TypeConverters({GarbageType.a.class})
@Database(entities = {PhotoInfo.class}, version = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/dayuwuxian/clean/photo/dao/SCCleanDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/dayuwuxian/clean/photo/dao/PhotoInfoDao;", CampaignEx.JSON_KEY_AD_K, "()Lcom/dayuwuxian/clean/photo/dao/PhotoInfoDao;", "a", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public abstract class SCCleanDatabase extends RoomDatabase {
    public static final a a = new a(null);
    public static volatile SCCleanDatabase b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final SCCleanDatabase a(Context context) {
            RoomDatabase d = f.a(context.getApplicationContext(), SCCleanDatabase.class, "sc-clean-db").d();
            cr3.e(d, "databaseBuilder(context.…\n                .build()");
            return (SCCleanDatabase) d;
        }

        public final SCCleanDatabase b(Context context) {
            cr3.f(context, "context");
            SCCleanDatabase sCCleanDatabase = SCCleanDatabase.b;
            if (sCCleanDatabase == null) {
                synchronized (this) {
                    sCCleanDatabase = SCCleanDatabase.b;
                    if (sCCleanDatabase == null) {
                        SCCleanDatabase a = SCCleanDatabase.a.a(context);
                        SCCleanDatabase.b = a;
                        sCCleanDatabase = a;
                    }
                }
            }
            return sCCleanDatabase;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract PhotoInfoDao k();
}
