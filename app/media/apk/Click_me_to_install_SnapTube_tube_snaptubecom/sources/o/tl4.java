package o;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.media.MediaDBException;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public class tl4 {
    public final d a;
    public final pu2 b = new a();
    public final pu2 c = new b();
    public final pu2 d = new c();

    /* loaded from: classes3.dex */
    public class a implements pu2 {
        public a() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public IPlaylist call(IPlaylist iPlaylist) {
            if (iPlaylist != null) {
                Cursor cursor = null;
                try {
                    try {
                        SQLiteDatabase writableDatabase = tl4.this.a.getWritableDatabase();
                        cursor = writableDatabase.rawQuery(String.format(tl4.e() + " WHERE %s.%s=?", tl4.d()), new String[]{String.valueOf(iPlaylist.getId())});
                        iPlaylist.c(tl4.D(cursor));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } finally {
                    jd3.a(cursor);
                }
            }
            return iPlaylist;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public IPlaylist call(IPlaylist iPlaylist) {
            if (iPlaylist != null) {
                Cursor cursor = null;
                try {
                    try {
                        SQLiteDatabase readableDatabase = tl4.this.a.getReadableDatabase();
                        cursor = readableDatabase.rawQuery(String.format(tl4.e() + " WHERE %s.%s=? LIMIT ?,?", tl4.d()), new String[]{String.valueOf(iPlaylist.getId()), String.valueOf(iPlaylist.g().c()), String.valueOf(iPlaylist.g().a())});
                        iPlaylist.c(tl4.D(cursor));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } finally {
                    jd3.a(cursor);
                }
            }
            return iPlaylist;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public IPlaylist call(IPlaylist iPlaylist) {
            if (iPlaylist != null) {
                Cursor cursor = null;
                try {
                    try {
                        SQLiteDatabase writableDatabase = tl4.this.a.getWritableDatabase();
                        cursor = writableDatabase.rawQuery(String.format(tl4.e() + " WHERE %s.%s=? And  %s.%s=?", tl4.f()), new String[]{String.valueOf(iPlaylist.getId()), "1"});
                        iPlaylist.c(tl4.D(cursor));
                    } catch (Exception e) {
                        e.printStackTrace();
                        ProductionEnv.logException("get_vault_playlist_exception", e);
                    }
                } finally {
                    jd3.a(cursor);
                }
            }
            return iPlaylist;
        }
    }

    /* loaded from: classes3.dex */
    public static class d extends SQLiteOpenHelper {
        public d(Context context) {
            super(context, "media.db", (SQLiteDatabase.CursorFactory) null, 10);
        }

        public static void d(SQLiteDatabase sQLiteDatabase) {
            for (DefaultPlaylist defaultPlaylist : DefaultPlaylist.values()) {
                tl4.o0(sQLiteDatabase, defaultPlaylist.getPlaylist());
            }
        }

        public final void a(SQLiteDatabase sQLiteDatabase) {
            tl4.j(sQLiteDatabase, "online_media", "cache_key", "TEXT");
            tl4.j(sQLiteDatabase, "online_media", Format.Fields.SIZE, "INTEGER DEFAULT 0");
        }

        public final void b(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("CREATE TABLE online_media(referrer_url TEXT, media_id TEXT PRIMARY KEY, title TEXT, cover_url TEXT, creator TEXT, duration INTEGER, added_time INTEGER, modified_time INTEGER, list_index INTEGER, extra TEXT, cache_key TEXT, size INTEGER)");
        }

        public final void c(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS online_media");
        }

        public final void f(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("CREATE TABLE online_media(referrer_url TEXT, media_id TEXT PRIMARY KEY, title TEXT, cover_url TEXT, creator TEXT, duration INTEGER, added_time INTEGER, modified_time INTEGER, list_index INTEGER, extra TEXT)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (o18.c()) {
                ProductionEnv.throwExceptForDebugging("MediaDBException", new MediaDBException("Create database in main thread!"));
            }
            sQLiteDatabase.execSQL("CREATE TABLE media_file(_id INTEGER PRIMARY KEY AUTOINCREMENT,taskId INTEGER, path TEXT NOT NULL UNIQUE, fileSize INTEGER, dateAdded INTEGER, dateModified INTEGER, mimeType TEXT, mediaType INTEGER, width INTEGER, height INTEGER, referrerUrl TEXT, title TEXT, duration INTEGER, album TEXT, artist TEXT, year INTEGER, genre TEXT, artworkUrl TEXT, metaProviderId TEXT, metaProviderName TEXT, metaProviderUrl TEXT, metaAudioId TEXT, thumbnailUrl TEXT, format TEXT, lock INTEGER DEFAULT 0, origin_path TEXT, unread INTEGER DEFAULT 0, is_system_file INTEGER DEFAULT 0,media_store_uri TEXT )");
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_task_id", "media_file", "taskId"));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_path", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_media_type", "media_file", "mediaType"));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_album", "media_file", "album"));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_artist", "media_file", "artist"));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_genre", "media_file", "genre"));
            sQLiteDatabase.execSQL("CREATE TABLE playlist(_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT, type INTEGER NOT NULL, sortType INTEGER, dateAdded INTEGER)");
            d(sQLiteDatabase);
            sQLiteDatabase.execSQL("CREATE TABLE playlist_item(_id INTEGER PRIMARY KEY AUTOINCREMENT,playlistId INTEGER NOT NULL, mediaFileId INTEGER NOT NULL, lastPlayingPos INTEGER, dateAdded INTEGER, UNIQUE(playlistId, mediaFileId) ON CONFLICT REPLACE)");
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s)", "idx_playlist_id", "playlist_item", "playlistId"));
            sQLiteDatabase.execSQL(String.format("CREATE INDEX %s ON %s (%s, %s)", "idx_playlist_id_media_id", "playlist_item", "playlistId", "mediaFileId"));
            b(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS media_file");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS playlist");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS playlist_item");
            c(sQLiteDatabase);
            try {
                onCreate(sQLiteDatabase);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            while (true) {
                i++;
                if (i <= i2) {
                    if (i == 2) {
                        try {
                            tl4.j(sQLiteDatabase, "media_file", SnaptubeAdModel.KEY_FORMAT, "TEXT");
                        } catch (Throwable th) {
                            ProductionEnv.logException("UpgradeDbException", th);
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS media_file");
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS playlist");
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS playlist_item");
                            c(sQLiteDatabase);
                            onCreate(sQLiteDatabase);
                            return;
                        }
                    } else if (i == 3) {
                        tl4.j(sQLiteDatabase, "media_file", "lock", "INTEGER DEFAULT 0");
                    } else if (i == 4) {
                        tl4.j(sQLiteDatabase, "media_file", "origin_path", "TEXT");
                    } else if (i == 5) {
                        tl4.j(sQLiteDatabase, "media_file", "unread", "INTEGER DEFAULT 0");
                    } else if (i == 6) {
                        tl4.M0(sQLiteDatabase);
                        d(sQLiteDatabase);
                    } else if (i == 7) {
                        tl4.j(sQLiteDatabase, "media_file", "is_system_file", "INTEGER DEFAULT 0");
                    } else if (i == 8) {
                        c(sQLiteDatabase);
                        f(sQLiteDatabase);
                    } else if (i == 9) {
                        a(sQLiteDatabase);
                    } else if (i == 10) {
                        tl4.j(sQLiteDatabase, "media_file", "media_store_uri", "TEXT");
                    }
                } else {
                    return;
                }
            }
        }
    }

    public tl4(Context context) {
        this.a = new d(context);
    }

    public static List B(Cursor cursor) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2 = new ArrayList(cursor.getCount());
        try {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(Format.Fields.FILE_SIZE);
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("dateAdded");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("mediaType");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("referrerUrl");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("title");
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(IntentUtil.DURATION);
            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("artist");
            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("thumbnailUrl");
            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(SnaptubeAdModel.KEY_FORMAT);
            int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("lock");
            int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("is_system_file");
            int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("origin_path");
            int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("unread");
            ArrayList arrayList3 = arrayList2;
            try {
                int columnIndexOrThrow15 = cursor.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow16 = cursor.getColumnIndexOrThrow("media_store_uri");
                while (cursor.moveToNext()) {
                    int i = columnIndexOrThrow16;
                    hm4 hm4Var = new hm4();
                    int i2 = columnIndexOrThrow14;
                    hm4Var.Y(cursor.getString(columnIndexOrThrow));
                    int i3 = columnIndexOrThrow13;
                    hm4Var.s0(cursor.getLong(columnIndexOrThrow2));
                    hm4Var.B(w0(cursor, columnIndexOrThrow3));
                    hm4Var.m0(cursor.getInt(columnIndexOrThrow4));
                    hm4Var.j0(cursor.getString(columnIndexOrThrow5));
                    hm4Var.d0(cursor.getString(columnIndexOrThrow6));
                    hm4Var.setDuration(cursor.getLong(columnIndexOrThrow7));
                    hm4Var.R(cursor.getString(columnIndexOrThrow8));
                    hm4Var.N(cursor.getString(columnIndexOrThrow9));
                    hm4Var.J(cursor.getString(columnIndexOrThrow10));
                    if (cursor.getInt(columnIndexOrThrow11) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hm4Var.G(z);
                    if (cursor.getInt(columnIndexOrThrow12) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hm4Var.l0(z2);
                    columnIndexOrThrow13 = i3;
                    hm4Var.i0(cursor.getString(columnIndexOrThrow13));
                    columnIndexOrThrow14 = i2;
                    int i4 = columnIndexOrThrow;
                    int i5 = columnIndexOrThrow2;
                    boolean z3 = true;
                    if (cursor.getInt(columnIndexOrThrow14) != 1) {
                        z3 = false;
                    }
                    hm4Var.O(z3);
                    int i6 = columnIndexOrThrow15;
                    columnIndexOrThrow15 = i6;
                    hm4Var.C(cursor.getInt(i6));
                    hm4Var.o0(cursor.getString(i));
                    arrayList = arrayList3;
                    try {
                        arrayList.add(hm4Var);
                        columnIndexOrThrow16 = i;
                        arrayList3 = arrayList;
                        columnIndexOrThrow = i4;
                        columnIndexOrThrow2 = i5;
                    } catch (Exception e) {
                        e = e;
                        ProductionEnv.throwExceptForDebugging(e);
                        return arrayList;
                    }
                }
                return arrayList3;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList3;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = arrayList2;
        }
    }

    public static List C(Cursor cursor) {
        ArrayList arrayList;
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList2 = new ArrayList(cursor.getCount());
        try {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(Format.Fields.FILE_SIZE);
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("dateAdded");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("mediaType");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("referrerUrl");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("title");
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(IntentUtil.DURATION);
            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("artist");
            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("thumbnailUrl");
            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(SnaptubeAdModel.KEY_FORMAT);
            int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("lock");
            int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("lock");
            int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("origin_path");
            int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("unread");
            ArrayList arrayList3 = arrayList2;
            try {
                int columnIndexOrThrow15 = cursor.getColumnIndexOrThrow("_id");
                try {
                    i = cursor.getColumnIndexOrThrow("media_store_uri");
                } catch (Throwable unused) {
                    i = -1;
                }
                while (cursor.moveToNext()) {
                    int i2 = i;
                    hm4 hm4Var = new hm4();
                    int i3 = columnIndexOrThrow14;
                    hm4Var.Y(cursor.getString(columnIndexOrThrow));
                    int i4 = columnIndexOrThrow13;
                    hm4Var.s0(cursor.getLong(columnIndexOrThrow2));
                    hm4Var.B(w0(cursor, columnIndexOrThrow3));
                    hm4Var.m0(cursor.getInt(columnIndexOrThrow4));
                    hm4Var.j0(cursor.getString(columnIndexOrThrow5));
                    hm4Var.d0(cursor.getString(columnIndexOrThrow6));
                    hm4Var.setDuration(cursor.getLong(columnIndexOrThrow7));
                    hm4Var.R(cursor.getString(columnIndexOrThrow8));
                    hm4Var.N(cursor.getString(columnIndexOrThrow9));
                    hm4Var.J(cursor.getString(columnIndexOrThrow10));
                    if (cursor.getInt(columnIndexOrThrow11) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hm4Var.G(z);
                    if (cursor.getInt(columnIndexOrThrow12) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hm4Var.l0(z2);
                    columnIndexOrThrow13 = i4;
                    hm4Var.i0(cursor.getString(columnIndexOrThrow13));
                    columnIndexOrThrow14 = i3;
                    int i5 = columnIndexOrThrow12;
                    int i6 = columnIndexOrThrow;
                    boolean z3 = true;
                    if (cursor.getInt(columnIndexOrThrow14) != 1) {
                        z3 = false;
                    }
                    hm4Var.O(z3);
                    int i7 = columnIndexOrThrow15;
                    int i8 = columnIndexOrThrow2;
                    hm4Var.C(cursor.getInt(i7));
                    try {
                        hm4Var.o0(cursor.getString(i2));
                    } catch (Throwable unused2) {
                    }
                    arrayList = arrayList3;
                    try {
                        arrayList.add(hm4Var);
                        i = i2;
                        arrayList3 = arrayList;
                        columnIndexOrThrow2 = i8;
                        columnIndexOrThrow = i6;
                        columnIndexOrThrow15 = i7;
                        columnIndexOrThrow12 = i5;
                    } catch (Exception e) {
                        e = e;
                        ProductionEnv.throwExceptForDebugging(e);
                        return arrayList;
                    }
                }
                return arrayList3;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList3;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = arrayList2;
        }
    }

    public static List D(Cursor cursor) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2 = new ArrayList(cursor.getCount());
        try {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("mediaFileId");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("lastPlayingPos");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("dateAdded");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("playlistId");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("taskId");
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(Format.Fields.FILE_SIZE);
            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("dateAdded");
            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow("dateModified");
            int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("mimeType");
            int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("mediaType");
            int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("width");
            int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("height");
            ArrayList arrayList3 = arrayList2;
            try {
                int columnIndexOrThrow15 = cursor.getColumnIndexOrThrow("referrerUrl");
                int columnIndexOrThrow16 = cursor.getColumnIndexOrThrow("title");
                int columnIndexOrThrow17 = cursor.getColumnIndexOrThrow(IntentUtil.DURATION);
                int columnIndexOrThrow18 = cursor.getColumnIndexOrThrow("album");
                int columnIndexOrThrow19 = cursor.getColumnIndexOrThrow("artist");
                int columnIndexOrThrow20 = cursor.getColumnIndexOrThrow("year");
                int columnIndexOrThrow21 = cursor.getColumnIndexOrThrow("genre");
                int columnIndexOrThrow22 = cursor.getColumnIndexOrThrow("artworkUrl");
                int columnIndexOrThrow23 = cursor.getColumnIndexOrThrow("metaProviderId");
                int columnIndexOrThrow24 = cursor.getColumnIndexOrThrow("metaProviderName");
                int columnIndexOrThrow25 = cursor.getColumnIndexOrThrow("metaProviderUrl");
                int columnIndexOrThrow26 = cursor.getColumnIndexOrThrow("metaAudioId");
                int columnIndexOrThrow27 = cursor.getColumnIndexOrThrow("thumbnailUrl");
                int columnIndexOrThrow28 = cursor.getColumnIndexOrThrow(SnaptubeAdModel.KEY_FORMAT);
                int columnIndexOrThrow29 = cursor.getColumnIndexOrThrow("lock");
                int columnIndexOrThrow30 = cursor.getColumnIndexOrThrow("is_system_file");
                int columnIndexOrThrow31 = cursor.getColumnIndexOrThrow("origin_path");
                int columnIndexOrThrow32 = cursor.getColumnIndexOrThrow("unread");
                int columnIndexOrThrow33 = cursor.getColumnIndexOrThrow("media_store_uri");
                while (cursor.moveToNext()) {
                    int i = columnIndexOrThrow33;
                    fw5 fw5Var = new fw5();
                    int i2 = columnIndexOrThrow13;
                    int i3 = columnIndexOrThrow14;
                    fw5Var.b(cursor.getLong(columnIndexOrThrow));
                    fw5Var.d(cursor.getLong(columnIndexOrThrow5));
                    fw5Var.c(cursor.getLong(columnIndexOrThrow3));
                    fw5Var.B(w0(cursor, columnIndexOrThrow4));
                    hm4 hm4Var = new hm4();
                    int i4 = columnIndexOrThrow3;
                    int i5 = columnIndexOrThrow4;
                    hm4Var.C(cursor.getLong(columnIndexOrThrow2));
                    hm4Var.K(cursor.getLong(columnIndexOrThrow6));
                    hm4Var.Y(cursor.getString(columnIndexOrThrow7));
                    hm4Var.s0(cursor.getLong(columnIndexOrThrow8));
                    hm4Var.B(w0(cursor, columnIndexOrThrow9));
                    hm4Var.a0(w0(cursor, columnIndexOrThrow10));
                    hm4Var.r0(cursor.getString(columnIndexOrThrow11));
                    hm4Var.m0(cursor.getInt(columnIndexOrThrow12));
                    hm4Var.q0(cursor.getInt(i2));
                    int i6 = columnIndexOrThrow9;
                    hm4Var.k0(cursor.getInt(i3));
                    int i7 = columnIndexOrThrow15;
                    int i8 = columnIndexOrThrow;
                    hm4Var.j0(cursor.getString(i7));
                    int i9 = columnIndexOrThrow16;
                    hm4Var.d0(cursor.getString(i9));
                    int i10 = columnIndexOrThrow17;
                    int i11 = columnIndexOrThrow2;
                    hm4Var.setDuration(cursor.getLong(i10));
                    int i12 = columnIndexOrThrow18;
                    hm4Var.E(cursor.getString(i12));
                    int i13 = columnIndexOrThrow19;
                    hm4Var.R(cursor.getString(i13));
                    int i14 = columnIndexOrThrow20;
                    hm4Var.b0(cursor.getLong(i14));
                    int i15 = columnIndexOrThrow21;
                    hm4Var.T(cursor.getString(i15));
                    int i16 = columnIndexOrThrow22;
                    hm4Var.F(cursor.getString(i16));
                    int i17 = columnIndexOrThrow23;
                    hm4Var.n0(cursor.getString(i17));
                    columnIndexOrThrow23 = i17;
                    int i18 = columnIndexOrThrow24;
                    hm4Var.Z(cursor.getString(i18));
                    columnIndexOrThrow24 = i18;
                    int i19 = columnIndexOrThrow25;
                    hm4Var.I(cursor.getString(i19));
                    columnIndexOrThrow25 = i19;
                    int i20 = columnIndexOrThrow26;
                    hm4Var.V(cursor.getString(i20));
                    columnIndexOrThrow26 = i20;
                    int i21 = columnIndexOrThrow27;
                    hm4Var.N(cursor.getString(i21));
                    columnIndexOrThrow27 = i21;
                    int i22 = columnIndexOrThrow28;
                    hm4Var.J(cursor.getString(i22));
                    columnIndexOrThrow28 = i22;
                    int i23 = columnIndexOrThrow29;
                    if (cursor.getInt(i23) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hm4Var.G(z);
                    int i24 = columnIndexOrThrow30;
                    if (cursor.getInt(i24) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hm4Var.l0(z2);
                    int i25 = columnIndexOrThrow31;
                    hm4Var.i0(cursor.getString(i25));
                    int i26 = columnIndexOrThrow32;
                    int i27 = cursor.getInt(i26);
                    boolean z3 = true;
                    if (i27 != 1) {
                        z3 = false;
                    }
                    hm4Var.O(z3);
                    hm4Var.o0(cursor.getString(i));
                    fw5Var.e(hm4Var);
                    arrayList = arrayList3;
                    try {
                        arrayList.add(fw5Var);
                        columnIndexOrThrow33 = i;
                        arrayList3 = arrayList;
                        columnIndexOrThrow31 = i25;
                        columnIndexOrThrow13 = i2;
                        columnIndexOrThrow3 = i4;
                        columnIndexOrThrow = i8;
                        columnIndexOrThrow15 = i7;
                        columnIndexOrThrow2 = i11;
                        columnIndexOrThrow17 = i10;
                        columnIndexOrThrow18 = i12;
                        columnIndexOrThrow19 = i13;
                        columnIndexOrThrow20 = i14;
                        columnIndexOrThrow21 = i15;
                        columnIndexOrThrow22 = i16;
                        columnIndexOrThrow30 = i24;
                        columnIndexOrThrow9 = i6;
                        columnIndexOrThrow16 = i9;
                        columnIndexOrThrow29 = i23;
                        columnIndexOrThrow32 = i26;
                        columnIndexOrThrow14 = i3;
                        columnIndexOrThrow4 = i5;
                    } catch (Exception e) {
                        e = e;
                        ProductionEnv.throwExceptForDebugging(e);
                        ProductionEnv.logException("get_vault_playlist_exception", e);
                        return arrayList;
                    }
                }
                return arrayList3;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList3;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = arrayList2;
        }
    }

    public static int L(String str) {
        return mc3.b(str);
    }

    public static void M0(SQLiteDatabase sQLiteDatabase) {
        List<IMediaFile> N = N(sQLiteDatabase, 2L, true);
        List<IMediaFile> N2 = N(sQLiteDatabase, 3L, true);
        if (N != null) {
            for (IMediaFile iMediaFile : N) {
                i(sQLiteDatabase, iMediaFile, DefaultPlaylist.ALL_VAULT_AUDIOS.getId());
            }
        }
        if (N2 != null) {
            for (IMediaFile iMediaFile2 : N2) {
                i(sQLiteDatabase, iMediaFile2, DefaultPlaylist.ALL_VAULT_VIDEOS.getId());
            }
        }
    }

    public static List N(SQLiteDatabase sQLiteDatabase, long j, boolean z) {
        String str;
        List arrayList = new ArrayList();
        String format = String.format("SELECT %s FROM %s WHERE %s=? AND %s=? ORDER BY %s desc", P(), "media_file", "mediaType", "lock", "dateAdded");
        Cursor cursor = null;
        try {
            try {
                String valueOf = String.valueOf(j);
                if (z) {
                    str = "1";
                } else {
                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                }
                cursor = sQLiteDatabase.rawQuery(format, new String[]{valueOf, str});
                arrayList = C(cursor);
            } catch (Exception e) {
                ProductionEnv.logException("GetMediaDbException", e);
            }
            jd3.a(cursor);
            return arrayList;
        } catch (Throwable th) {
            jd3.a(cursor);
            throw th;
        }
    }

    public static String O() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(Format.Fields.FILE_SIZE);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("dateAdded");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("mediaType");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("referrerUrl");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("title");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(IntentUtil.DURATION);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("thumbnailUrl");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("artist");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(SnaptubeAdModel.KEY_FORMAT);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("origin_path");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("unread");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("is_system_file");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("lock");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("media_store_uri");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("_id");
        return stringBuffer.toString();
    }

    public static String P() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(Format.Fields.FILE_SIZE);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("dateAdded");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("mediaType");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("referrerUrl");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("title");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(IntentUtil.DURATION);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("thumbnailUrl");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("artist");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append(SnaptubeAdModel.KEY_FORMAT);
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("origin_path");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("unread");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("lock");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("media_store_uri");
        stringBuffer.append(RequestTimeModel.DELIMITER);
        stringBuffer.append("_id");
        return stringBuffer.toString();
    }

    public static /* bridge */ /* synthetic */ Object[] d() {
        return f0();
    }

    public static /* bridge */ /* synthetic */ String e() {
        return g0();
    }

    public static /* bridge */ /* synthetic */ Object[] f() {
        return h0();
    }

    public static Object[] f0() {
        return new Object[]{"playlist_item", "_id", "playlist_item", "mediaFileId", "playlist_item", "lastPlayingPos", "playlist_item", "dateAdded", "playlist_item", "playlistId", "media_file", "taskId", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "media_file", Format.Fields.FILE_SIZE, "media_file", "dateAdded", "media_file", "dateModified", "media_file", "mimeType", "media_file", "mediaType", "media_file", "width", "media_file", "height", "media_file", "referrerUrl", "media_file", "title", "media_file", IntentUtil.DURATION, "media_file", "album", "media_file", "artist", "media_file", "year", "media_file", "genre", "media_file", "artworkUrl", "media_file", "metaProviderId", "media_file", "metaProviderName", "media_file", "metaProviderUrl", "media_file", "metaAudioId", "media_file", "thumbnailUrl", "media_file", SnaptubeAdModel.KEY_FORMAT, "media_file", "lock", "media_file", "origin_path", "media_file", "unread", "media_file", "is_system_file", "media_file", "media_store_uri", "playlist_item", "media_file", "playlist_item", "mediaFileId", "media_file", "_id", "playlist_item", "playlistId"};
    }

    public static String g0() {
        return "SELECT %s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s,%s.%s FROM %s INNER JOIN %s ON %s.%s = %s.%s";
    }

    public static Object[] h0() {
        return new Object[]{"playlist_item", "_id", "playlist_item", "mediaFileId", "playlist_item", "lastPlayingPos", "playlist_item", "dateAdded", "playlist_item", "playlistId", "media_file", "taskId", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "media_file", Format.Fields.FILE_SIZE, "media_file", "dateAdded", "media_file", "dateModified", "media_file", "mimeType", "media_file", "mediaType", "media_file", "width", "media_file", "height", "media_file", "referrerUrl", "media_file", "title", "media_file", IntentUtil.DURATION, "media_file", "album", "media_file", "artist", "media_file", "year", "media_file", "genre", "media_file", "artworkUrl", "media_file", "metaProviderId", "media_file", "metaProviderName", "media_file", "metaProviderUrl", "media_file", "metaAudioId", "media_file", "thumbnailUrl", "media_file", SnaptubeAdModel.KEY_FORMAT, "media_file", "lock", "media_file", "origin_path", "media_file", "unread", "media_file", "is_system_file", "media_file", "media_store_uri", "playlist_item", "media_file", "playlist_item", "mediaFileId", "media_file", "_id", "playlist_item", "playlistId", "media_file", "lock"};
    }

    public static void i(SQLiteDatabase sQLiteDatabase, IMediaFile iMediaFile, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("playlistId", Long.valueOf(j));
        contentValues.put("mediaFileId", Long.valueOf(iMediaFile.getId()));
        contentValues.put("dateAdded", Long.valueOf(System.currentTimeMillis()));
        sQLiteDatabase.update("playlist_item", contentValues, "mediaFileId=?", new String[]{String.valueOf(iMediaFile.getId())});
        RxBus.d().i(new RxBus.d(9, Long.valueOf(j)));
    }

    public static void j(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3);
    }

    public static long j0(SQLiteDatabase sQLiteDatabase, IMediaFile iMediaFile, boolean z) {
        int i;
        ContentValues q = q(iMediaFile);
        if (z) {
            i = 5;
        } else {
            i = 4;
        }
        return sQLiteDatabase.insertWithOnConflict("media_file", null, q, i);
    }

    public static long o0(SQLiteDatabase sQLiteDatabase, IPlaylist iPlaylist) {
        return sQLiteDatabase.insertWithOnConflict("playlist", null, r(iPlaylist), 4);
    }

    public static long p0(SQLiteDatabase sQLiteDatabase, long j, long j2) {
        return q0(sQLiteDatabase, j, j2, false);
    }

    public static ContentValues q(IMediaFile iMediaFile) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("taskId", Long.valueOf(iMediaFile.Q()));
        contentValues.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, iMediaFile.z());
        contentValues.put(Format.Fields.FILE_SIZE, Long.valueOf(iMediaFile.v0()));
        if (iMediaFile.A() != null) {
            contentValues.put("dateAdded", Long.valueOf(iMediaFile.A().getTime()));
        }
        if (iMediaFile.w0() != null) {
            contentValues.put("dateModified", Long.valueOf(iMediaFile.w0().getTime()));
        }
        contentValues.put("mimeType", iMediaFile.W());
        contentValues.put("mediaType", Integer.valueOf(iMediaFile.getMediaType()));
        contentValues.put("width", Integer.valueOf(iMediaFile.getWidth()));
        contentValues.put("height", Integer.valueOf(iMediaFile.getHeight()));
        contentValues.put("referrerUrl", iMediaFile.f0());
        contentValues.put("title", iMediaFile.getTitle());
        contentValues.put(IntentUtil.DURATION, Long.valueOf(iMediaFile.getDuration()));
        contentValues.put("album", iMediaFile.P());
        contentValues.put("artist", iMediaFile.e0());
        contentValues.put("year", Long.valueOf(iMediaFile.g0()));
        contentValues.put("genre", iMediaFile.c0());
        contentValues.put("artworkUrl", iMediaFile.U());
        contentValues.put("metaProviderId", iMediaFile.S());
        contentValues.put("metaProviderName", iMediaFile.H());
        contentValues.put("metaProviderUrl", iMediaFile.u0());
        contentValues.put("metaAudioId", iMediaFile.X());
        contentValues.put("thumbnailUrl", iMediaFile.L());
        contentValues.put(SnaptubeAdModel.KEY_FORMAT, iMediaFile.y0());
        contentValues.put("lock", Integer.valueOf(iMediaFile.t0() ? 1 : 0));
        contentValues.put("is_system_file", Integer.valueOf(iMediaFile.D() ? 1 : 0));
        contentValues.put("origin_path", iMediaFile.p0());
        contentValues.put("unread", Integer.valueOf(iMediaFile.x0() ? 1 : 0));
        contentValues.put("media_store_uri", iMediaFile.h0());
        return contentValues;
    }

    public static long q0(SQLiteDatabase sQLiteDatabase, long j, long j2, boolean z) {
        long v = v(j2, j, sQLiteDatabase, z);
        RxBus.d().i(new RxBus.d(9, Long.valueOf(j2)));
        return v;
    }

    public static ContentValues r(IPlaylist iPlaylist) {
        ContentValues contentValues = new ContentValues();
        if (iPlaylist.getId() != 0) {
            contentValues.put("_id", Long.valueOf(iPlaylist.getId()));
        }
        contentValues.put("name", iPlaylist.getName());
        contentValues.put("type", Integer.valueOf(iPlaylist.getType()));
        contentValues.put("sortType", Integer.valueOf(iPlaylist.b()));
        if (iPlaylist.A() != null) {
            contentValues.put("dateAdded", Long.valueOf(iPlaylist.A().getTime()));
        }
        return contentValues;
    }

    public static long r0(SQLiteDatabase sQLiteDatabase, long j, long j2, boolean z) {
        return v(j2, j, sQLiteDatabase, z);
    }

    public static long v(long j, long j2, SQLiteDatabase sQLiteDatabase, boolean z) {
        int i;
        ContentValues contentValues = new ContentValues();
        contentValues.put("playlistId", Long.valueOf(j));
        contentValues.put("mediaFileId", Long.valueOf(j2));
        contentValues.put("dateAdded", Long.valueOf(System.currentTimeMillis()));
        if (z) {
            i = 5;
        } else {
            i = 4;
        }
        return sQLiteDatabase.insertWithOnConflict("playlist_item", null, contentValues, i);
    }

    public static Date w0(Cursor cursor, int i) {
        long j = cursor.getLong(i);
        if (j == 0) {
            return null;
        }
        return new Date(j);
    }

    public static Date x0(Cursor cursor, String str) {
        return w0(cursor, cursor.getColumnIndexOrThrow(str));
    }

    public sh5 A() {
        try {
            Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s ORDER BY %s ASC LIMIT 1", "online_media", "added_time"), null);
            if (!rawQuery.moveToFirst()) {
                rawQuery.close();
                return null;
            }
            sh5 c2 = sh5.c(rawQuery);
            rawQuery.close();
            return c2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void A0(List list) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                for (int i = 0; i < list.size(); i++) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("list_index", Integer.valueOf(i));
                    writableDatabase.update("online_media", contentValues, "media_id=?", new String[]{(String) list.get(i)});
                }
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
            }
            writableDatabase.endTransaction();
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.wandoujia.base.utils.RxBus] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Long, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Long, java.lang.Object] */
    public void B0() {
        RxBus.d dVar;
        ?? writableDatabase = this.a.getWritableDatabase();
        long j = Long.MAX_VALUE;
        j = Long.MAX_VALUE;
        try {
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete("media_file", "lock=?", new String[]{String.valueOf(1)});
                writableDatabase.delete("playlist_item", "playlistId IN (?, ?)", new String[]{String.valueOf(DefaultPlaylist.ALL_VAULT_VIDEOS.getId()), String.valueOf(DefaultPlaylist.ALL_VAULT_AUDIOS.getId())});
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                RxBus d2 = RxBus.d();
                dVar = new RxBus.d(9, (Object) Long.MAX_VALUE);
                writableDatabase = d2;
                j = Long.MAX_VALUE;
            } catch (Exception e) {
                e.printStackTrace();
                ProductionEnv.logException("get_vault_playlist_exception", e);
                writableDatabase.endTransaction();
                RxBus d3 = RxBus.d();
                dVar = new RxBus.d(9, (Object) Long.MAX_VALUE);
                writableDatabase = d3;
                j = Long.MAX_VALUE;
            }
            writableDatabase.i(dVar);
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            RxBus.d().i(new RxBus.d(9, Long.valueOf(j)));
            throw th;
        }
    }

    public void C0(String str, String str2, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str2);
        contentValues.put("origin_path", str);
        contentValues.put("lock", Integer.valueOf(z ? 1 : 0));
        contentValues.put("dateAdded", Long.valueOf(System.currentTimeMillis()));
        this.a.getWritableDatabase().update("media_file", contentValues, "path=?", new String[]{str});
    }

    public void D0(String str, long j) {
        IMediaFile F = F(str);
        if (F == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("playlistId", Long.valueOf(j));
        contentValues.put("mediaFileId", Long.valueOf(F.getId()));
        contentValues.put("dateAdded", Long.valueOf(System.currentTimeMillis()));
        this.a.getWritableDatabase().update("playlist_item", contentValues, "mediaFileId=?", new String[]{String.valueOf(F.getId())});
        RxBus.d().i(new RxBus.d(9, Long.valueOf(j)));
    }

    public IMediaFile E(long j) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s WHERE %s=? LIMIT 1", "media_file", "_id"), new String[]{String.valueOf(j)});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            return s0(rawQuery);
        } finally {
            rawQuery.close();
        }
    }

    public final ContentValues E0(ContentValues contentValues, MediaMetadataCompat mediaMetadataCompat) {
        long j = mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION);
        if (j > 0) {
            contentValues.put(IntentUtil.DURATION, Long.valueOf(j));
        }
        String string = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ARTIST);
        if (!TextUtils.isEmpty(string)) {
            contentValues.put("artist", e08.a(string));
        }
        String string2 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM);
        if (!TextUtils.isEmpty(string2)) {
            contentValues.put("album", e08.a(string2));
        }
        long j2 = mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_YEAR);
        if (j2 > 0) {
            contentValues.put("year", Long.valueOf(j2));
        }
        String string3 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_GENRE);
        if (!TextUtils.isEmpty(string3)) {
            contentValues.put("genre", e08.a(string3));
        }
        String string4 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI);
        if (!TextUtils.isEmpty(string4)) {
            contentValues.put("artworkUrl", e08.a(string4));
        }
        String string5 = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_ID");
        if (!TextUtils.isEmpty(string5)) {
            contentValues.put("metaProviderId", e08.a(string5));
        }
        String string6 = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_NAME");
        if (!TextUtils.isEmpty(string6)) {
            contentValues.put("metaProviderName", e08.a(string6));
        }
        String string7 = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_URI");
        if (!TextUtils.isEmpty(string7)) {
            contentValues.put("metaProviderUrl", e08.a(string7));
        }
        String string8 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE);
        if (!TextUtils.isEmpty(string8)) {
            contentValues.put("title", e08.a(string8));
        }
        return contentValues;
    }

    public IMediaFile F(String str) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s WHERE %s=? LIMIT 1", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            return s0(rawQuery);
        } finally {
            rawQuery.close();
        }
    }

    public Integer F0(long j, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("lastPlayingPos", Long.valueOf(j2));
        return Integer.valueOf(this.a.getWritableDatabase().update("playlist_item", contentValues, "_id=?", new String[]{String.valueOf(j)}));
    }

    public List G(List list) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb2.append("?");
            if (i != list.size() - 1) {
                sb2.append(RequestTimeModel.DELIMITER);
            }
        }
        sb.append("SELECT * FROM ");
        sb.append("media_file");
        sb.append(" WHERE ");
        sb.append(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        sb.append(" IN ");
        sb.append("(");
        sb.append((CharSequence) sb2);
        sb.append(")");
        sb.append(" COLLATE NOCASE");
        Cursor u0 = u0(sb.toString(), (String[]) list.toArray(new String[0]));
        ArrayList arrayList = new ArrayList(u0.getCount());
        while (u0.moveToNext()) {
            arrayList.add(s0(u0));
        }
        return arrayList;
    }

    public boolean G0(String str, ContentValues contentValues) {
        if (this.a.getWritableDatabase().update("media_file", contentValues, "path=?", new String[]{str}) == 1) {
            return true;
        }
        return false;
    }

    public List H(int i) {
        List arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s FROM %s WHERE %s=? AND %s=? ORDER BY %s desc", O(), "media_file", "mediaType", "lock", "dateAdded"), new String[]{String.valueOf(i), "1"});
                arrayList = B(cursor);
            } catch (Exception e) {
                ProductionEnv.logException("get_vault_playlist_exception", e);
            }
            return arrayList;
        } finally {
            jd3.a(cursor);
        }
    }

    public Boolean H0(String str) {
        MediaMetadataCompat k = jn4.k(str);
        if (k == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(G0(str, E0(new ContentValues(), k)));
    }

    public Long I(String str) {
        return Long.valueOf(J(str));
    }

    public Integer I0(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str2);
        return Integer.valueOf(this.a.getWritableDatabase().update("media_file", contentValues, "path=?", new String[]{str}));
    }

    public final long J(String str) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s FROM %s WHERE %s=? LIMIT 1", "_id", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return -1L;
            }
            return rawQuery.getLong(0);
        } finally {
            rawQuery.close();
        }
    }

    public int J0(String str, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("unread", Integer.valueOf(z ? 1 : 0));
        int update = this.a.getWritableDatabase().update("media_file", contentValues, "path=?", new String[]{str});
        ProductionEnv.d("media", "media_file update unread" + update);
        return update;
    }

    public String K(String str) {
        Cursor u0 = u0(String.format("SELECT %s.%s from %s INNER JOIN %s ON %s.%s = %s.%s WHERE %s.%s=?", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "playlist_item", "media_file", "playlist_item", "mediaFileId", "media_file", "_id", "playlist_item", "_id"), str);
        try {
            if (!u0.moveToNext()) {
                u0.close();
                return null;
            }
            return u0.getString(0);
        } finally {
            u0.close();
        }
    }

    public final void K0(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && URLUtil.isNetworkUrl(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("referrerUrl", str2);
            G0(str, contentValues);
        }
    }

    public Integer L0(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str2);
        return Integer.valueOf(this.a.getWritableDatabase().update("media_file", contentValues, "path=?", new String[]{str}));
    }

    public List M(long j, boolean z) {
        String str;
        List arrayList = new ArrayList();
        String format = String.format("SELECT %s FROM %s WHERE %s=? AND %s=? ORDER BY %s desc", O(), "media_file", "mediaType", "lock", "dateAdded");
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                String valueOf = String.valueOf(j);
                if (z) {
                    str = "1";
                } else {
                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                }
                cursor = writableDatabase.rawQuery(format, new String[]{valueOf, str});
                arrayList = B(cursor);
            } catch (Exception e) {
                ProductionEnv.logException("GetMediaDbException", e);
            }
            jd3.a(cursor);
            return arrayList;
        } catch (Throwable th) {
            jd3.a(cursor);
            throw th;
        }
    }

    public Long Q(int i, int i2) {
        long j;
        Cursor rawQuery;
        long j2 = 0;
        if (i == 2) {
            j = DefaultPlaylist.ALL_AUDIOS.getId();
        } else if (i == 1) {
            j = DefaultPlaylist.ALL_VIDEOS.getId();
        } else if (i == 3) {
            j = DefaultPlaylist.ALL_VIDEOS.getId();
        } else {
            j = 0;
        }
        String format = String.format("SELECT SUM(%s.%s) FROM %s INNER JOIN %s ON %s.%s=%s.%s WHERE (%s.%s=? OR %s.%s=?)", "media_file", Format.Fields.FILE_SIZE, "playlist_item", "media_file", "playlist_item", "mediaFileId", "media_file", "_id", "playlist_item", "playlistId", "playlist_item", "playlistId");
        StringBuilder sb = new StringBuilder();
        if (i2 == 2) {
            sb.append(" And (media_file.path like '%");
            String[] strArr = GlobalConfig.CONTENT_DIRS;
            sb.append(strArr[GlobalConfig.ContentDir.AUDIO.ordinal()]);
            sb.append("%'");
            sb.append(" OR media_file.path like '%");
            sb.append(strArr[GlobalConfig.ContentDir.VIDEO.ordinal()]);
            sb.append("%')");
        } else if (i2 == 3) {
            sb.append(" And (media_file.path not like '%");
            String[] strArr2 = GlobalConfig.CONTENT_DIRS;
            sb.append(strArr2[GlobalConfig.ContentDir.AUDIO.ordinal()]);
            sb.append("%'");
            sb.append(" And media_file.path not like '%");
            sb.append(strArr2[GlobalConfig.ContentDir.VIDEO.ordinal()]);
            sb.append("%')");
        }
        String str = format + ((Object) sb);
        Cursor cursor = null;
        try {
            if (i == 3) {
                rawQuery = this.a.getWritableDatabase().rawQuery(str, new String[]{String.valueOf(DefaultPlaylist.ALL_AUDIOS.getId()), String.valueOf(DefaultPlaylist.ALL_VIDEOS.getId())});
            } else {
                rawQuery = this.a.getWritableDatabase().rawQuery(str, new String[]{String.valueOf(j)});
            }
            cursor = rawQuery;
            if (cursor.getCount() > 0) {
                cursor.moveToFirst();
                j2 = cursor.getLong(0);
            }
            jd3.a(cursor);
            return Long.valueOf(j2);
        } catch (Throwable th) {
            jd3.a(cursor);
            throw th;
        }
    }

    public Integer R(long j) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s.%s FROM %s INNER JOIN %s ON %s.%s=%s.%s WHERE %s.%s=? LIMIT 1", "playlist", "type", "playlist_item", "playlist", "playlist_item", "playlistId", "playlist", "_id", "playlist_item", "_id"), new String[]{String.valueOf(j)});
        try {
            if (!rawQuery.moveToNext()) {
                return 0;
            }
            return Integer.valueOf(rawQuery.getInt(0));
        } finally {
            rawQuery.close();
        }
    }

    public List S(long j, int i) {
        return p(String.format(Locale.US, "SELECT * FROM %s WHERE %s>? ORDER BY %s ASC LIMIT ?", "online_media", "added_time", "added_time"), j, i);
    }

    public long T() {
        try {
            return DatabaseUtils.queryNumEntries(this.a.getReadableDatabase(), "online_media");
        } catch (Exception e) {
            ProductionEnv.logException("MediaDBException", e);
            return 0L;
        }
    }

    public sh5 U(String str) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s WHERE %s=? LIMIT 1", "online_media", "media_id"), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            return sh5.c(rawQuery);
        } finally {
            rawQuery.close();
        }
    }

    public long V(String str) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s WHERE %s=? LIMIT 1", "online_media", "media_id"), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return 0L;
            }
            return rawQuery.getLong(rawQuery.getColumnIndex("added_time"));
        } finally {
            rawQuery.close();
        }
    }

    public IPlaylist W(int i, int i2) {
        long j;
        Cursor rawQuery;
        if (i == 2) {
            j = DefaultPlaylist.ALL_AUDIOS.getId();
        } else if (i == 1) {
            j = DefaultPlaylist.ALL_VIDEOS.getId();
        } else if (i == 3) {
            j = DefaultPlaylist.ALL_VIDEOS.getId();
        } else {
            j = 0;
        }
        IPlaylist v0 = v0("SELECT * FROM playlist WHERE _id=?", new String[]{String.valueOf(j)});
        String format = String.format(g0() + " WHERE (%s.%s=?", f0());
        StringBuilder sb = new StringBuilder();
        if (i2 == 2) {
            sb.append(" And (media_file.path like '%");
            String[] strArr = GlobalConfig.CONTENT_DIRS;
            sb.append(strArr[GlobalConfig.ContentDir.AUDIO.ordinal()]);
            sb.append("%'");
            sb.append(" OR media_file.path like '%");
            sb.append(strArr[GlobalConfig.ContentDir.VIDEO.ordinal()]);
            sb.append("%')");
        } else if (i2 == 3) {
            sb.append(" And (media_file.path not like '%");
            String[] strArr2 = GlobalConfig.CONTENT_DIRS;
            sb.append(strArr2[GlobalConfig.ContentDir.AUDIO.ordinal()]);
            sb.append("%'");
            sb.append(" And media_file.path not like '%");
            sb.append(strArr2[GlobalConfig.ContentDir.VIDEO.ordinal()]);
            sb.append("%')");
        }
        String str = format + " OR playlist_item.playlistId=?)" + ((Object) sb);
        if (i == 3) {
            rawQuery = this.a.getWritableDatabase().rawQuery(str, new String[]{String.valueOf(DefaultPlaylist.ALL_AUDIOS.getId()), String.valueOf(DefaultPlaylist.ALL_VIDEOS.getId())});
        } else {
            rawQuery = this.a.getWritableDatabase().rawQuery(str, new String[]{String.valueOf(j)});
        }
        try {
            v0.c(D(rawQuery));
            return v0;
        } finally {
            jd3.a(rawQuery);
        }
    }

    public IPlaylist X(long j) {
        return (IPlaylist) this.b.call(v0("SELECT * FROM playlist WHERE _id=?", new String[]{String.valueOf(j)}));
    }

    public IPlaylist Y(long j) {
        Cursor u0 = u0(String.format("SELECT %s FROM %s WHERE %s=?", "playlistId", "playlist_item", "_id"), String.valueOf(j));
        try {
            if (u0.moveToNext()) {
                return X(u0.getLong(0));
            }
            u0.close();
            return null;
        } finally {
            u0.close();
        }
    }

    public Integer Z(long j) {
        Cursor u0 = u0(String.format("SELECT %s.%s FROM %s WHERE %s.%s=?", "playlist_item", "playlistId", "playlist_item", "playlist_item", "_id"), String.valueOf(j));
        try {
            if (!u0.moveToNext()) {
                u0.close();
                return null;
            }
            return Integer.valueOf(u0.getInt(0));
        } finally {
            u0.close();
        }
    }

    public qe3 a0(long j) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s,%s,%s,%s,%s FROM %s WHERE %s=? LIMIT 1", "_id", "playlistId", "mediaFileId", "lastPlayingPos", "dateAdded", "playlist_item", "_id"), new String[]{String.valueOf(j)});
        try {
            if (!rawQuery.moveToNext()) {
                return null;
            }
            IMediaFile E = E(rawQuery.getLong(rawQuery.getColumnIndexOrThrow("mediaFileId")));
            if (E == null) {
                return null;
            }
            qe3 t0 = t0(rawQuery);
            if (t0 == null) {
                return null;
            }
            t0.e(E);
            return t0;
        } finally {
            rawQuery.close();
        }
    }

    public qe3 b0(long j, IMediaFile iMediaFile) {
        qe3 y0;
        IPlaylist X = X(j);
        if (X != null && iMediaFile != null && (y0 = y0(X.getId(), iMediaFile.getId())) != null) {
            y0.e(iMediaFile);
            return y0;
        }
        return null;
    }

    public String c0(String str) {
        boolean z;
        long id;
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        Cursor rawQuery = writableDatabase.rawQuery(String.format("SELECT %s,%s,%s FROM %s WHERE %s=? LIMIT 1", "_id", "mediaType", "lock", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                return null;
            }
            long j = rawQuery.getLong(0);
            int i = rawQuery.getInt(1);
            if (rawQuery.getInt(2) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (i == 2) {
                if (z) {
                    id = DefaultPlaylist.ALL_VAULT_AUDIOS.getId();
                } else {
                    id = DefaultPlaylist.ALL_AUDIOS.getPlaylist().getId();
                }
            } else if (i != 3) {
                return null;
            } else {
                if (z) {
                    id = DefaultPlaylist.ALL_VAULT_VIDEOS.getId();
                } else {
                    id = DefaultPlaylist.ALL_VIDEOS.getPlaylist().getId();
                }
            }
            rawQuery = writableDatabase.rawQuery(String.format("SELECT %s FROM %s WHERE %s=? and %s=? LIMIT 1", "_id", "playlist_item", "playlistId", "mediaFileId"), new String[]{String.valueOf(id), String.valueOf(j)});
            try {
                if (!rawQuery.moveToNext()) {
                    return null;
                }
                return String.valueOf(rawQuery.getLong(0));
            } finally {
            }
        } finally {
        }
    }

    public Integer d0(long j) {
        Cursor u0 = u0(String.format("SELECT %s.%s FROM %s INNER JOIN %s ON %s.%s = %s.%s WHERE %s.%s=?", "playlist", "type", "playlist_item", "playlist", "playlist_item", "playlistId", "playlist", "_id", "playlist_item", "_id"), String.valueOf(j));
        try {
            if (!u0.moveToNext()) {
                u0.close();
                return null;
            }
            return Integer.valueOf(u0.getInt(0));
        } finally {
            u0.close();
        }
    }

    public List e0(long j, int i) {
        return p(String.format(Locale.US, "SELECT * FROM %s WHERE %s<? ORDER BY %s DESC LIMIT ?", "online_media", "added_time", "added_time"), j, i);
    }

    public String i0(String str) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        Cursor rawQuery = writableDatabase.rawQuery(String.format("SELECT %s FROM %s WHERE %s=? LIMIT 1", "_id", "media_file", MBridgeConstans.DYNAMIC_VIEW_WX_PATH), new String[]{str});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            long j = rawQuery.getLong(0);
            rawQuery.close();
            writableDatabase.beginTransaction();
            try {
                long id = DefaultPlaylist.TEMP_SINGLE_AUDIO.getPlaylist().getId();
                writableDatabase.execSQL(String.format("DELETE FROM %s WHERE %s=?", "playlist_item", "playlistId"), new String[]{String.valueOf(id)});
                long p0 = p0(writableDatabase, j, id);
                writableDatabase.setTransactionSuccessful();
                return String.valueOf(p0);
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public Integer k(List list) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        writableDatabase.beginTransaction();
        int i = 0;
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Long l = (Long) it2.next();
                i += writableDatabase.delete("media_file", "_id=?", new String[]{String.valueOf(l)});
                writableDatabase.delete("playlist_item", "mediaFileId=?", new String[]{String.valueOf(l)});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            if (i > 0) {
                RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
            }
            return Integer.valueOf(i);
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            if (i > 0) {
                RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
            }
            throw th;
        }
    }

    public Long k0(long j, long j2) {
        return Long.valueOf(p0(this.a.getWritableDatabase(), j, j2));
    }

    public Integer l(Collection collection) {
        return m(collection, false);
    }

    public Long l0(TaskInfo taskInfo) {
        String str;
        String i = taskInfo.i();
        if (TextUtils.isEmpty(i)) {
            return -1L;
        }
        File file = new File(i);
        if (!file.exists()) {
            return -1L;
        }
        if (taskInfo.G) {
            str = LockManager.a.G(i);
        } else {
            str = i;
        }
        int L = L(str);
        if (L == 0) {
            return -1L;
        }
        long J = J(i);
        if (J != -1) {
            ProductionEnv.d("MediaDBImpl", "MediaLibrary", "insertMediaFileWithTaskInfo fail cause exist" + taskInfo.i());
            K0(i, taskInfo.n());
            return Long.valueOf(J);
        }
        ProductionEnv.d("MediaDBImpl", "MediaLibrary", "insertMediaFileWithTaskInfo start: " + taskInfo.i());
        ContentValues contentValues = new ContentValues();
        contentValues.put(Format.Fields.FILE_SIZE, Long.valueOf(file.length()));
        contentValues.put("mediaType", Integer.valueOf(L));
        long insertWithOnConflict = this.a.getWritableDatabase().insertWithOnConflict("media_file", null, s(contentValues, taskInfo), 4);
        ProductionEnv.d("MediaDBImpl", "MediaLibrary", "insertMediaFileWithTaskInfo end: " + taskInfo.i() + " & mediaFileId: " + insertWithOnConflict);
        if (insertWithOnConflict == -1) {
            K0(i, taskInfo.n());
            return -1L;
        }
        DefaultPlaylist fromMediaType = DefaultPlaylist.fromMediaType(L, taskInfo.G);
        if (fromMediaType != null) {
            if (p0(this.a.getWritableDatabase(), insertWithOnConflict, fromMediaType.getId()) != -1) {
                ProductionEnv.d("media", "add playlist item: " + i);
                if (taskInfo.G) {
                    xp0.n0(xp0.u() + 1);
                    LockManager lockManager = LockManager.a;
                    String str2 = taskInfo.M;
                    lockManager.l0(str2, lp4.d(str2));
                    LockerManager.a.h(p84.b(taskInfo));
                }
            } else {
                ProductionEnv.errorLog("media", "failed to add playlist item: " + i);
            }
        }
        return Long.valueOf(insertWithOnConflict);
    }

    public Integer m(Collection collection, boolean z) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        writableDatabase.beginTransaction();
        int i = 0;
        try {
            Iterator it2 = collection.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                try {
                    IMediaFile iMediaFile = (IMediaFile) it2.next();
                    long j0 = j0(writableDatabase, iMediaFile, z);
                    if (j0 == -1) {
                        ProductionEnv.errorLog("media", "failed to add file: " + iMediaFile.z());
                    } else {
                        iMediaFile.C(j0);
                        DefaultPlaylist fromMediaType = DefaultPlaylist.fromMediaType(iMediaFile.getMediaType(), iMediaFile.t0());
                        if (fromMediaType != null && r0(writableDatabase, iMediaFile.getId(), fromMediaType.getId(), z) == -1) {
                            ProductionEnv.errorLog("media", "failed to add playlist item: " + iMediaFile.z());
                        }
                        i2++;
                    }
                } catch (Throwable th) {
                    th = th;
                    i = i2;
                    writableDatabase.endTransaction();
                    if (i > 0) {
                        RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
                    }
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            if (i2 > 0) {
                RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
            }
            return Integer.valueOf(i2);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public List m0(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(l0((TaskInfo) it2.next()));
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return arrayList;
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    public int n(List list) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        writableDatabase.beginTransaction();
        int i = 0;
        try {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (n0((sh5) it2.next(), writableDatabase) != -1) {
                        i++;
                    }
                }
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
            }
            writableDatabase.endTransaction();
            return i;
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    public long n0(sh5 sh5Var, SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.a.getWritableDatabase();
        }
        try {
            return sQLiteDatabase.insertWithOnConflict("online_media", null, sh5.r(sh5Var), 4);
        } catch (Exception e) {
            ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
            return -1L;
        }
    }

    public void o() {
        try {
            this.a.getWritableDatabase().execSQL("DELETE FROM online_media");
        } catch (Exception e) {
            ProductionEnv.logException("MediaDBException", e);
        }
    }

    public final List p(String str, long j, int i) {
        ArrayList arrayList;
        Cursor rawQuery;
        Cursor cursor = null;
        try {
            try {
                rawQuery = this.a.getWritableDatabase().rawQuery(str, new String[]{String.valueOf(j), String.valueOf(i)});
            } catch (Exception e) {
                e = e;
                arrayList = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                arrayList = new ArrayList(rawQuery.getCount());
                while (rawQuery.moveToNext()) {
                    try {
                        arrayList.add(sh5.c(rawQuery));
                    } catch (Exception e2) {
                        e = e2;
                        cursor = rawQuery;
                        ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
                        jd3.a(cursor);
                        return arrayList;
                    }
                }
                jd3.a(rawQuery);
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursor = rawQuery;
            jd3.a(cursor);
            throw th;
        }
    }

    public final ContentValues s(ContentValues contentValues, TaskInfo taskInfo) {
        String i = taskInfo.i();
        MediaMetadataCompat n = jn4.n(i);
        if (n != null) {
            E0(contentValues, n);
        }
        contentValues.put("taskId", Long.valueOf(taskInfo.a));
        contentValues.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, i);
        contentValues.put("dateAdded", Long.valueOf(taskInfo.m * 1000));
        contentValues.put("dateModified", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mimeType", ws4.d(di2.C(i)));
        contentValues.put("referrerUrl", taskInfo.n());
        contentValues.put("title", e08.a(taskInfo.k));
        contentValues.put("metaAudioId", taskInfo.y);
        contentValues.put("thumbnailUrl", taskInfo.l);
        contentValues.put(IntentUtil.DURATION, Long.valueOf(taskInfo.k()));
        contentValues.put(SnaptubeAdModel.KEY_FORMAT, taskInfo.p);
        contentValues.put("lock", Integer.valueOf(taskInfo.G ? 1 : 0));
        contentValues.put("origin_path", taskInfo.M);
        contentValues.put("unread", (Integer) 1);
        contentValues.put("is_system_file", Integer.valueOf(1 ^ (di2.d(new File(i).getParentFile()) ? 1 : 0)));
        return contentValues;
    }

    public final IMediaFile s0(Cursor cursor) {
        boolean z;
        boolean z2;
        hm4 hm4Var = new hm4();
        hm4Var.C(cursor.getLong(cursor.getColumnIndexOrThrow("_id")));
        hm4Var.K(cursor.getLong(cursor.getColumnIndexOrThrow("taskId")));
        hm4Var.Y(cursor.getString(cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH)));
        hm4Var.s0(cursor.getLong(cursor.getColumnIndexOrThrow(Format.Fields.FILE_SIZE)));
        hm4Var.B(x0(cursor, "dateAdded"));
        hm4Var.a0(x0(cursor, "dateModified"));
        hm4Var.r0(cursor.getString(cursor.getColumnIndexOrThrow("mimeType")));
        hm4Var.m0(cursor.getInt(cursor.getColumnIndexOrThrow("mediaType")));
        hm4Var.q0(cursor.getInt(cursor.getColumnIndexOrThrow("width")));
        hm4Var.k0(cursor.getInt(cursor.getColumnIndexOrThrow("height")));
        hm4Var.j0(cursor.getString(cursor.getColumnIndexOrThrow("referrerUrl")));
        hm4Var.d0(cursor.getString(cursor.getColumnIndexOrThrow("title")));
        hm4Var.setDuration(cursor.getLong(cursor.getColumnIndexOrThrow(IntentUtil.DURATION)));
        hm4Var.E(cursor.getString(cursor.getColumnIndexOrThrow("album")));
        hm4Var.R(cursor.getString(cursor.getColumnIndexOrThrow("artist")));
        hm4Var.b0(cursor.getLong(cursor.getColumnIndexOrThrow("year")));
        hm4Var.T(cursor.getString(cursor.getColumnIndexOrThrow("genre")));
        hm4Var.F(cursor.getString(cursor.getColumnIndexOrThrow("artworkUrl")));
        hm4Var.n0(cursor.getString(cursor.getColumnIndexOrThrow("metaProviderId")));
        hm4Var.Z(cursor.getString(cursor.getColumnIndexOrThrow("metaProviderName")));
        hm4Var.I(cursor.getString(cursor.getColumnIndexOrThrow("metaProviderUrl")));
        hm4Var.V(cursor.getString(cursor.getColumnIndexOrThrow("metaAudioId")));
        hm4Var.N(cursor.getString(cursor.getColumnIndexOrThrow("thumbnailUrl")));
        hm4Var.J(cursor.getString(cursor.getColumnIndexOrThrow(SnaptubeAdModel.KEY_FORMAT)));
        boolean z3 = false;
        if (cursor.getInt(cursor.getColumnIndexOrThrow("lock")) == 1) {
            z = true;
        } else {
            z = false;
        }
        hm4Var.G(z);
        if (cursor.getInt(cursor.getColumnIndexOrThrow("unread")) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hm4Var.O(z2);
        hm4Var.i0(cursor.getString(cursor.getColumnIndexOrThrow("origin_path")));
        if (cursor.getInt(cursor.getColumnIndexOrThrow("is_system_file")) == 1) {
            z3 = true;
        }
        hm4Var.l0(z3);
        hm4Var.o0(cursor.getString(cursor.getColumnIndexOrThrow("media_store_uri")));
        return hm4Var;
    }

    public List t(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
            try {
                try {
                    writableDatabase.beginTransaction();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        long J = J(str);
                        if (J == -1) {
                            arrayList.add(str);
                        } else {
                            int delete = writableDatabase.delete("media_file", "_id=?", new String[]{String.valueOf(J)});
                            writableDatabase.delete("playlist_item", "mediaFileId=?", new String[]{String.valueOf(J)});
                            if (delete > 0) {
                                arrayList.add(str);
                            }
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging("MediaDBException", e);
                }
                writableDatabase.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        }
        throw new IllegalStateException("Path list is null");
    }

    public final qe3 t0(Cursor cursor) {
        fw5 fw5Var = new fw5();
        fw5Var.b(cursor.getLong(cursor.getColumnIndexOrThrow("_id")));
        fw5Var.d(cursor.getLong(cursor.getColumnIndexOrThrow("playlistId")));
        fw5Var.c(cursor.getLong(cursor.getColumnIndexOrThrow("lastPlayingPos")));
        fw5Var.B(x0(cursor, "dateAdded"));
        return fw5Var;
    }

    public void u(String str) {
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            try {
                writableDatabase.delete("online_media", "media_id=?", new String[]{str});
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public Cursor u0(String str, String... strArr) {
        return this.a.getWritableDatabase().rawQuery(str, strArr);
    }

    public final IPlaylist v0(String str, String[] strArr) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(str, strArr);
        try {
            if (rawQuery.moveToNext()) {
                lw5 lw5Var = new lw5();
                lw5Var.C(rawQuery.getLong(rawQuery.getColumnIndexOrThrow("_id")));
                lw5Var.h(rawQuery.getString(rawQuery.getColumnIndexOrThrow("name")));
                lw5Var.e(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("type")));
                lw5Var.d(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("sortType")));
                lw5Var.B(x0(rawQuery, "dateAdded"));
                rawQuery.close();
                return lw5Var;
            }
        } catch (Throwable unused) {
        }
        rawQuery.close();
        return null;
    }

    public List w() {
        List arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s FROM %s WHERE %s=? ORDER BY %s desc", O(), "media_file", "lock", "dateAdded"), new String[]{"1"});
                arrayList = B(cursor);
            } catch (Exception e) {
                ProductionEnv.logException("get_vault_playlist_exception", e);
            }
            return arrayList;
        } finally {
            jd3.a(cursor);
        }
    }

    public List x() {
        Throwable th;
        Cursor cursor;
        ArrayList arrayList;
        Exception e;
        try {
            cursor = this.a.getWritableDatabase().rawQuery(String.format("SELECT * FROM %s ORDER BY %s ASC", "online_media", "added_time"), null);
            try {
                try {
                    arrayList = new ArrayList(cursor.getCount());
                    while (cursor.moveToNext()) {
                        try {
                            arrayList.add(sh5.c(cursor));
                        } catch (Exception e2) {
                            e = e2;
                            ProductionEnv.toastExceptionForDebugging("MediaDBException", e);
                            jd3.a(cursor);
                            return arrayList;
                        }
                    }
                } catch (Exception e3) {
                    arrayList = null;
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
                jd3.a(cursor);
                throw th;
            }
        } catch (Exception e4) {
            arrayList = null;
            e = e4;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        jd3.a(cursor);
        return arrayList;
    }

    public List y(long j, int i) {
        return p(String.format(Locale.US, "SELECT * FROM %s WHERE %s>=? ORDER BY %s ASC LIMIT ?", "online_media", "added_time", "added_time"), j, i);
    }

    public final qe3 y0(long j, long j2) {
        Cursor rawQuery = this.a.getWritableDatabase().rawQuery(String.format("SELECT %s,%s,%s,%s FROM %s WHERE %s=? AND %s=? LIMIT 1", "_id", "playlistId", "lastPlayingPos", "dateAdded", "playlist_item", "playlistId", "mediaFileId"), new String[]{String.valueOf(j), String.valueOf(j2)});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            return t0(rawQuery);
        } finally {
            rawQuery.close();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b2, code lost:
        if (r12 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Long z(long r7, long r9, java.lang.String r11, java.lang.String r12) {
        /*
            r6 = this;
            r0 = 12
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "media_file"
            r2 = 0
            r0[r2] = r1
            java.lang.String r3 = "fileSize"
            r4 = 1
            r0[r4] = r3
            java.lang.String r3 = "playlist_item"
            r4 = 2
            r0[r4] = r3
            r4 = 3
            r0[r4] = r1
            r4 = 4
            r0[r4] = r3
            java.lang.String r4 = "mediaFileId"
            r5 = 5
            r0[r5] = r4
            r4 = 6
            r0[r4] = r1
            java.lang.String r4 = "_id"
            r5 = 7
            r0[r5] = r4
            r4 = 8
            r0[r4] = r3
            java.lang.String r4 = "playlistId"
            r5 = 9
            r0[r5] = r4
            r5 = 10
            r0[r5] = r3
            r3 = 11
            r0[r3] = r4
            java.lang.String r3 = "SELECT SUM(%s.%s) FROM %s INNER JOIN %s ON %s.%s=%s.%s WHERE (%s.%s=? OR %s.%s=?)"
            java.lang.String r0 = java.lang.String.format(r3, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " And ("
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = "."
            r3.append(r0)
            java.lang.String r4 = "path"
            r3.append(r4)
            java.lang.String r5 = " like '%"
            r3.append(r5)
            r3.append(r11)
            java.lang.String r11 = "%' OR "
            r3.append(r11)
            r3.append(r1)
            r3.append(r0)
            r3.append(r4)
            r3.append(r5)
            r3.append(r12)
            java.lang.String r11 = "%')"
            r3.append(r11)
            java.lang.String r11 = r3.toString()
            r0 = 0
            r12 = 0
            o.tl4$d r3 = r6.a     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            java.lang.String r8 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            java.lang.String[] r7 = new java.lang.String[]{r7, r8}     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            android.database.Cursor r12 = r3.rawQuery(r11, r7)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            int r7 = r12.getCount()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            if (r7 <= 0) goto La8
            r12.moveToFirst()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            long r0 = r12.getLong(r2)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La6
            goto La8
        La4:
            r7 = move-exception
            goto Lac
        La6:
            goto Lb2
        La8:
            r12.close()
            goto Lb5
        Lac:
            if (r12 == 0) goto Lb1
            r12.close()
        Lb1:
            throw r7
        Lb2:
            if (r12 == 0) goto Lb5
            goto La8
        Lb5:
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.tl4.z(long, long, java.lang.String, java.lang.String):java.lang.Long");
    }

    public Integer z0(long j) {
        long j2;
        SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
        Cursor query = writableDatabase.query("playlist_item", new String[]{"playlistId"}, "_id=?", new String[]{String.valueOf(j)}, null, null, null);
        try {
            if (query.moveToNext()) {
                j2 = query.getLong(0);
            } else {
                j2 = -1;
            }
            query.close();
            int delete = writableDatabase.delete("playlist_item", "_id=?", new String[]{String.valueOf(j)});
            if (j2 != -1) {
                RxBus.d().i(new RxBus.d(9, Long.valueOf(j2)));
            }
            return Integer.valueOf(delete);
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }
}
