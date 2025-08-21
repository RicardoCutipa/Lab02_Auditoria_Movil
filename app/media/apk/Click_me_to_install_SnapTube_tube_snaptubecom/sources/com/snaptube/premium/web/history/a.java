package com.snaptube.premium.web.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.PropertyReference1Impl;
import o.b43;
import o.bu0;
import o.cr3;
import o.dc6;
import o.dd8;
import o.hd1;
import o.nf1;
import o.q18;
import o.rx3;
import o.s60;
import o.t33;
import o.v3;
import o.ve6;
import rx.b;
import rx.e;
/* loaded from: classes4.dex */
public final class a extends s60 implements b43 {
    public static volatile a d;
    public final dc6 a;
    public static final /* synthetic */ rx3[] c = {ve6.i(new PropertyReference1Impl(a.class, "database", "getDatabase()Landroid/database/sqlite/SQLiteDatabase;", 0))};
    public static final C0445a b = new C0445a(null);

    /* renamed from: com.snaptube.premium.web.history.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0445a {
        public C0445a() {
        }

        public final a a(Context context) {
            cr3.f(context, "context");
            a aVar = a.d;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.d;
                    if (aVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        cr3.e(applicationContext, "context.applicationContext");
                        aVar = new a(applicationContext, null);
                        a.d = aVar;
                    }
                }
            }
            return aVar;
        }

        public /* synthetic */ C0445a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ a(Context context, nf1 nf1Var) {
        this(context);
    }

    public static final void Y(a aVar, String str) {
        cr3.f(aVar, "this$0");
        cr3.f(str, "$url");
        aVar.e0().delete("history", "url = ?", new String[]{str});
        aVar.close();
    }

    public static final a g0(Context context) {
        return b.a(context);
    }

    public static final List l0(a aVar, int i) {
        cr3.f(aVar, "this$0");
        Cursor query = aVar.e0().query("history", null, null, null, null, null, "time DESC", String.valueOf(i));
        try {
            cr3.e(query, "it");
            List t = aVar.t(query);
            bu0.a(query, null);
            return t;
        } finally {
        }
    }

    public static final void o0(a aVar, String str, String str2) {
        String str3;
        String str4;
        cr3.f(aVar, "this$0");
        cr3.f(str, "$url");
        ContentValues contentValues = new ContentValues();
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        contentValues.put("title", str3);
        contentValues.put(SiteExtractLog.INFO_TIME, Long.valueOf(System.currentTimeMillis()));
        Cursor query = aVar.e0().query(false, "history", new String[]{"url"}, "url = ?", new String[]{str}, null, null, null, "1");
        try {
            if (query.getCount() > 0) {
                aVar.e0().update("history", contentValues, "url = ?", new String[]{str});
            } else {
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                aVar.r(new t33(str, str4, 0L, 4, null));
            }
            query.close();
            dd8 dd8Var = dd8.a;
            bu0.a(query, null);
        } finally {
        }
    }

    public static final void w(a aVar, int i) {
        cr3.f(aVar, "this$0");
        aVar.e0().delete("history", "time < ?", new String[]{String.valueOf(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(i))});
    }

    public static final void y(a aVar) {
        cr3.f(aVar, "this$0");
        SQLiteDatabase e0 = aVar.e0();
        e0.delete("history", null, null);
        e0.close();
    }

    public final void U(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE history( id INTEGER PRIMARY KEY, url TEXT, host TEXT, title TEXT, time INTEGER)");
    }

    public final void Z(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS history");
    }

    @Override // o.b43
    public b a(final String str, final String str2) {
        cr3.f(str, "url");
        b h = b.c(new v3() { // from class: o.o33
            @Override // o.v3
            public final void call() {
                com.snaptube.premium.web.history.a.o0(com.snaptube.premium.web.history.a.this, str, str2);
            }
        }).h(q18.e);
        cr3.e(h, "fromAction {\n        val…hreads.sequenceScheduler)");
        return h;
    }

    @Override // o.b43
    public b b(final String str) {
        cr3.f(str, "url");
        b h = b.c(new v3() { // from class: o.s33
            @Override // o.v3
            public final void call() {
                com.snaptube.premium.web.history.a.Y(com.snaptube.premium.web.history.a.this, str);
            }
        }).h(q18.e);
        cr3.e(h, "fromAction {\n        dat…hreads.sequenceScheduler)");
        return h;
    }

    @Override // o.b43
    public e c(final int i) {
        e g = e.b(new Callable() { // from class: o.q33
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List l0;
                l0 = com.snaptube.premium.web.history.a.l0(com.snaptube.premium.web.history.a.this, i);
                return l0;
            }
        }).g(q18.e);
        cr3.e(g, "fromCallable {\n         …hreads.sequenceScheduler)");
        return g;
    }

    public final List d0(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("history", null, null, null, null, null, "time DESC");
        try {
            cr3.e(query, "it");
            List t = t(query);
            bu0.a(query, null);
            return t;
        } finally {
        }
    }

    public final SQLiteDatabase e0() {
        return (SQLiteDatabase) this.a.a(this, c[0]);
    }

    public final ContentValues n0(t33 t33Var) {
        String host;
        ContentValues contentValues = new ContentValues();
        try {
            Uri parse = Uri.parse(t33Var.c());
            if (parse != null && (host = parse.getHost()) != null) {
                contentValues.put(SiteExtractLog.INFO_HOST, host);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        contentValues.put("url", t33Var.c());
        contentValues.put("title", t33Var.b());
        contentValues.put(SiteExtractLog.INFO_TIME, Long.valueOf(t33Var.a()));
        return contentValues;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        cr3.f(sQLiteDatabase, "db");
        U(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        cr3.f(sQLiteDatabase, "db");
        Z(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        cr3.f(sQLiteDatabase, "db");
        if (i < 2) {
            List<t33> d0 = d0(sQLiteDatabase);
            Z(sQLiteDatabase);
            onCreate(sQLiteDatabase);
            for (t33 t33Var : d0) {
                sQLiteDatabase.insert("history", null, n0(t33Var));
            }
        }
    }

    public final void r(t33 t33Var) {
        e0().insert("history", null, n0(t33Var));
    }

    public final List t(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.getCount() <= 0) {
            return arrayList;
        }
        cursor.moveToFirst();
        do {
            String string = cursor.getString(cursor.getColumnIndex("url"));
            cr3.e(string, "getString(getColumnIndex(COLUMN_URL))");
            String string2 = cursor.getString(cursor.getColumnIndex("title"));
            cr3.e(string2, "getString(getColumnIndex(COLUMN_TITLE))");
            arrayList.add(new t33(string, string2, cursor.getLong(cursor.getColumnIndex(SiteExtractLog.INFO_TIME))));
        } while (cursor.moveToNext());
        cursor.close();
        return arrayList;
    }

    public List u(String str, int i) {
        String str2;
        cr3.f(str, "filter");
        SQLiteDatabase e0 = e0();
        String[] strArr = {str + "%", "%." + str + "%"};
        if (i > 0) {
            str2 = String.valueOf(i);
        } else {
            str2 = null;
        }
        Cursor query = e0.query("history", null, "host LIKE ? OR host LIKE ?", strArr, null, null, "time DESC", str2);
        try {
            cr3.e(query, "it");
            List t = t(query);
            bu0.a(query, null);
            return t;
        } finally {
        }
    }

    public b v(final int i) {
        b h = b.c(new v3() { // from class: o.p33
            @Override // o.v3
            public final void call() {
                com.snaptube.premium.web.history.a.w(com.snaptube.premium.web.history.a.this, i);
            }
        }).h(q18.e);
        cr3.e(h, "fromAction {\n        dat…hreads.sequenceScheduler)");
        return h;
    }

    public b x() {
        b h = b.c(new v3() { // from class: o.r33
            @Override // o.v3
            public final void call() {
                com.snaptube.premium.web.history.a.y(com.snaptube.premium.web.history.a.this);
            }
        }).h(q18.e);
        cr3.e(h, "fromAction {\n        dat…hreads.sequenceScheduler)");
        return h;
    }

    public a(Context context) {
        super(context, "browser", null, 2);
        this.a = hd1.a();
    }
}
