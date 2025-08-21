package t;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.io.File;
import p.j;
import s.c;
/* compiled from: FrameworkSQLiteOpenHelper.java */
/* loaded from: classes.dex */
public final class b implements s.c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4425a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4426b;

    /* renamed from: c  reason: collision with root package name */
    public final c.a f4427c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4428d;
    public final Object e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public a f4429f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4430g;

    /* compiled from: FrameworkSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {

        /* renamed from: a  reason: collision with root package name */
        public final t.a[] f4431a;

        /* renamed from: b  reason: collision with root package name */
        public final c.a f4432b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4433c;

        /* compiled from: FrameworkSQLiteOpenHelper.java */
        /* renamed from: t.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0057a implements DatabaseErrorHandler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ c.a f4434a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ t.a[] f4435b;

            public C0057a(c.a aVar, t.a[] aVarArr) {
                this.f4434a = aVar;
                this.f4435b = aVarArr;
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
                if (r3 == false) goto L40;
             */
            @Override // android.database.DatabaseErrorHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCorruption(android.database.sqlite.SQLiteDatabase r5) {
                /*
                    r4 = this;
                    s.c$a r0 = r4.f4434a
                    t.a[] r1 = r4.f4435b
                    r2 = 0
                    r3 = r1[r2]
                    if (r3 == 0) goto L12
                    android.database.sqlite.SQLiteDatabase r3 = r3.f4423a
                    if (r3 != r5) goto Lf
                    r3 = 1
                    goto L10
                Lf:
                    r3 = 0
                L10:
                    if (r3 != 0) goto L19
                L12:
                    t.a r3 = new t.a
                    r3.<init>(r5)
                    r1[r2] = r3
                L19:
                    r5 = r1[r2]
                    r0.getClass()
                    android.database.sqlite.SQLiteDatabase r0 = r5.f4423a
                    boolean r0 = r0.isOpen()
                    if (r0 != 0) goto L30
                    android.database.sqlite.SQLiteDatabase r5 = r5.f4423a
                    java.lang.String r5 = r5.getPath()
                    s.c.a.a(r5)
                    goto L86
                L30:
                    r0 = 0
                    android.database.sqlite.SQLiteDatabase r1 = r5.f4423a     // Catch: java.lang.Throwable -> L38 android.database.sqlite.SQLiteException -> L3a
                    java.util.List r0 = r1.getAttachedDbs()     // Catch: java.lang.Throwable -> L38 android.database.sqlite.SQLiteException -> L3a
                    goto L3a
                L38:
                    r1 = move-exception
                    goto L3e
                L3a:
                    r5.close()     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L62
                    goto L63
                L3e:
                    if (r0 == 0) goto L58
                    java.util.Iterator r5 = r0.iterator()
                L44:
                    boolean r0 = r5.hasNext()
                    if (r0 == 0) goto L61
                    java.lang.Object r0 = r5.next()
                    android.util.Pair r0 = (android.util.Pair) r0
                    java.lang.Object r0 = r0.second
                    java.lang.String r0 = (java.lang.String) r0
                    s.c.a.a(r0)
                    goto L44
                L58:
                    android.database.sqlite.SQLiteDatabase r5 = r5.f4423a
                    java.lang.String r5 = r5.getPath()
                    s.c.a.a(r5)
                L61:
                    throw r1
                L62:
                L63:
                    if (r0 == 0) goto L7d
                    java.util.Iterator r5 = r0.iterator()
                L69:
                    boolean r0 = r5.hasNext()
                    if (r0 == 0) goto L86
                    java.lang.Object r0 = r5.next()
                    android.util.Pair r0 = (android.util.Pair) r0
                    java.lang.Object r0 = r0.second
                    java.lang.String r0 = (java.lang.String) r0
                    s.c.a.a(r0)
                    goto L69
                L7d:
                    android.database.sqlite.SQLiteDatabase r5 = r5.f4423a
                    java.lang.String r5 = r5.getPath()
                    s.c.a.a(r5)
                L86:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: t.b.a.C0057a.onCorruption(android.database.sqlite.SQLiteDatabase):void");
            }
        }

        public a(Context context, String str, t.a[] aVarArr, c.a aVar) {
            super(context, str, null, aVar.f4327a, new C0057a(aVar, aVarArr));
            this.f4432b = aVar;
            this.f4431a = aVarArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
            if (r2 == false) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final t.a a(android.database.sqlite.SQLiteDatabase r4) {
            /*
                r3 = this;
                t.a[] r0 = r3.f4431a
                r1 = 0
                r2 = r0[r1]
                if (r2 == 0) goto L10
                android.database.sqlite.SQLiteDatabase r2 = r2.f4423a
                if (r2 != r4) goto Ld
                r2 = 1
                goto Le
            Ld:
                r2 = 0
            Le:
                if (r2 != 0) goto L17
            L10:
                t.a r2 = new t.a
                r2.<init>(r4)
                r0[r1] = r2
            L17:
                r4 = r0[r1]
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: t.b.a.a(android.database.sqlite.SQLiteDatabase):t.a");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final synchronized void close() {
            super.close();
            this.f4431a[0] = null;
        }

        public final synchronized s.b m() {
            this.f4433c = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (this.f4433c) {
                close();
                return m();
            }
            return a(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            c.a aVar = this.f4432b;
            a(sQLiteDatabase);
            aVar.getClass();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0070 A[ORIG_RETURN, RETURN] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onCreate(android.database.sqlite.SQLiteDatabase r5) {
            /*
                r4 = this;
                s.c$a r0 = r4.f4432b
                t.a r5 = r4.a(r5)
                p.j r0 = (p.j) r0
                r0.getClass()
                java.lang.String r1 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
                android.database.Cursor r1 = r5.F(r1)
                boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L71
                r3 = 0
                if (r2 == 0) goto L20
                int r2 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L71
                if (r2 != 0) goto L20
                r2 = 1
                goto L21
            L20:
                r2 = 0
            L21:
                r1.close()
                p.j$a r1 = r0.f3385c
                r1.a(r5)
                if (r2 != 0) goto L4b
                p.j$a r1 = r0.f3385c
                p.j$b r1 = r1.b(r5)
                boolean r2 = r1.f3387a
                if (r2 == 0) goto L36
                goto L4b
            L36:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "Pre-packaged database has an invalid schema: "
                java.lang.StringBuilder r0 = c.b.c(r0)
                java.lang.String r1 = r1.f3388b
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            L4b:
                r0.c(r5)
                p.j$a r5 = r0.f3385c
                androidx.work.impl.WorkDatabase_Impl$a r5 = (androidx.work.impl.WorkDatabase_Impl.a) r5
                androidx.work.impl.WorkDatabase_Impl r0 = androidx.work.impl.WorkDatabase_Impl.this
                int r1 = androidx.work.impl.WorkDatabase_Impl.f228s
                java.util.List<p.h$b> r0 = r0.f3368g
                if (r0 == 0) goto L70
                int r0 = r0.size()
            L5e:
                if (r3 >= r0) goto L70
                androidx.work.impl.WorkDatabase_Impl r1 = androidx.work.impl.WorkDatabase_Impl.this
                java.util.List<p.h$b> r1 = r1.f3368g
                java.lang.Object r1 = r1.get(r3)
                p.h$b r1 = (p.h.b) r1
                r1.getClass()
                int r3 = r3 + 1
                goto L5e
            L70:
                return
            L71:
                r5 = move-exception
                r1.close()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: t.b.a.onCreate(android.database.sqlite.SQLiteDatabase):void");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f4433c = true;
            ((j) this.f4432b).b(a(sQLiteDatabase), i6, i7);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onOpen(android.database.sqlite.SQLiteDatabase r10) {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: t.b.a.onOpen(android.database.sqlite.SQLiteDatabase):void");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f4433c = true;
            this.f4432b.b(a(sQLiteDatabase), i6, i7);
        }
    }

    public b(Context context, String str, c.a aVar, boolean z5) {
        this.f4425a = context;
        this.f4426b = str;
        this.f4427c = aVar;
        this.f4428d = z5;
    }

    @Override // s.c
    public final s.b B() {
        return a().m();
    }

    public final a a() {
        a aVar;
        synchronized (this.e) {
            if (this.f4429f == null) {
                t.a[] aVarArr = new t.a[1];
                if (Build.VERSION.SDK_INT >= 23 && this.f4426b != null && this.f4428d) {
                    this.f4429f = new a(this.f4425a, new File(this.f4425a.getNoBackupFilesDir(), this.f4426b).getAbsolutePath(), aVarArr, this.f4427c);
                } else {
                    this.f4429f = new a(this.f4425a, this.f4426b, aVarArr, this.f4427c);
                }
                this.f4429f.setWriteAheadLoggingEnabled(this.f4430g);
            }
            aVar = this.f4429f;
        }
        return aVar;
    }

    @Override // s.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a().close();
    }

    @Override // s.c
    public final String getDatabaseName() {
        return this.f4426b;
    }

    @Override // s.c
    public final void setWriteAheadLoggingEnabled(boolean z5) {
        synchronized (this.e) {
            a aVar = this.f4429f;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z5);
            }
            this.f4430g = z5;
        }
    }
}
