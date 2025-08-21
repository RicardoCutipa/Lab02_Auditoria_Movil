package o;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.util.ProductionEnv;
import rx.c;
/* loaded from: classes3.dex */
public class qr5 extends s60 {
    public static volatile qr5 b;
    public Context a;

    /* loaded from: classes3.dex */
    public class a implements pu2 {
        public a() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Long call(VideoPlayInfo videoPlayInfo) {
            gn6.g("insertItemAsync");
            return Long.valueOf(qr5.this.w(videoPlayInfo));
        }
    }

    /* loaded from: classes3.dex */
    public class b implements c.a {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            gn6.g("listInfosAsync");
            nr7Var.onNext(qr5.this.y());
            nr7Var.onCompleted();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements c.a {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            gn6.g("clearAsync");
            nr7Var.onNext(Integer.valueOf(qr5.this.m()));
            nr7Var.onCompleted();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements pu2 {
        public d() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(VideoPlayInfo videoPlayInfo) {
            boolean z;
            gn6.g("removeAsync");
            if (qr5.this.Z(videoPlayInfo) > 0) {
                z = true;
            } else {
                z = false;
            }
            return rx.c.O(Boolean.valueOf(z));
        }
    }

    public qr5(Context context) {
        super(context, "playEvent.db", null, 3);
        this.a = context;
    }

    public static void l(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3);
    }

    private void r(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS tbl_play_event (_id INTEGER PRIMARY KEY AUTOINCREMENT,video_url TEXT NOT NULL UNIQUE,pos TEXT,retryTime INTEGER,screenMode INTEGER,player_info TEXT,refer_url TEXT,search_query TEXT,card_pos TEXT,video_id TEXT,creator_id TEXT,backgroundPlayedTime INTEGER);");
    }

    private void t(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private void u(SQLiteDatabase sQLiteDatabase) {
        t(sQLiteDatabase, "tbl_play_event");
    }

    public static qr5 v(Context context) {
        if (b == null) {
            synchronized (qr5.class) {
                try {
                    if (b == null) {
                        b = new qr5(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public rx.c U() {
        return rx.c.m(new b()).x0(pu6.d());
    }

    public rx.c Y(VideoPlayInfo videoPlayInfo) {
        return rx.c.O(videoPlayInfo).x0(pu6.d()).F(new d());
    }

    public final int Z(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null || TextUtils.isEmpty(videoPlayInfo.videoUrl)) {
            return 0;
        }
        try {
            return getWritableDatabase().delete("tbl_play_event", "video_url=?", new String[]{String.valueOf(videoPlayInfo.videoUrl)});
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Exception e) {
            e.printStackTrace();
            return SQLiteDatabase.openDatabase(this.a.getDatabasePath("playEvent.db").toString(), null, 17);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Exception e) {
            e.printStackTrace();
            return SQLiteDatabase.openDatabase(this.a.getDatabasePath("playEvent.db").toString(), null, 16);
        }
    }

    public final int m() {
        try {
            return getWritableDatabase().delete("tbl_play_event", null, null);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public rx.c o() {
        return rx.c.m(new c()).x0(pu6.d());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        u(sQLiteDatabase);
        r(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ProductionEnv.debugLog("PlayEventDBHelper", "upgrade: " + i + "-->" + i2);
        if (i < 2 && i2 >= 2) {
            try {
                l(sQLiteDatabase, "tbl_play_event", "refer_url", "TEXT");
                l(sQLiteDatabase, "tbl_play_event", "search_query", "TEXT");
                l(sQLiteDatabase, "tbl_play_event", "card_pos", "TEXT");
                l(sQLiteDatabase, "tbl_play_event", "video_id", "TEXT");
                l(sQLiteDatabase, "tbl_play_event", "creator_id", "TEXT");
            } catch (Throwable unused) {
                onCreate(sQLiteDatabase);
                return;
            }
        }
        if (i < 3 && i2 >= 3) {
            l(sQLiteDatabase, "tbl_play_event", "backgroundPlayedTime", "INTEGER");
        }
    }

    public final long w(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null || TextUtils.isEmpty(videoPlayInfo.videoUrl)) {
            return 0L;
        }
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            videoPlayInfo.onAddToDatabase(contentValues);
            return writableDatabase.replace("tbl_play_event", null, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public rx.c x(VideoPlayInfo videoPlayInfo) {
        return rx.c.O(videoPlayInfo).x0(pu6.d()).S(new a());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List y() {
        /*
            r11 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r11.getReadableDatabase()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L36
            java.lang.String r2 = "tbl_play_event"
            r8 = 0
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L36
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r2.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
        L17:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            if (r3 == 0) goto L2d
            com.snaptube.exoplayer.impl.VideoPlayInfo r3 = new com.snaptube.exoplayer.impl.VideoPlayInfo     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r3.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r3.onReadFromDatabase(r1)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r2.add(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            goto L17
        L29:
            r0 = move-exception
            goto L41
        L2b:
            r2 = move-exception
            goto L38
        L2d:
            r1.close()
            return r2
        L31:
            r1 = move-exception
            r10 = r1
            r1 = r0
            r0 = r10
            goto L41
        L36:
            r2 = move-exception
            r1 = r0
        L38:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L40
            r1.close()
        L40:
            return r0
        L41:
            if (r1 == 0) goto L46
            r1.close()
        L46:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qr5.y():java.util.List");
    }
}
