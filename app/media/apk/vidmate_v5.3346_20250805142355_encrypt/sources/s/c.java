package s;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
/* compiled from: SupportSQLiteOpenHelper.java */
/* loaded from: classes.dex */
public interface c extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4327a;

        public a(int i6) {
            this.f4327a = i6;
        }

        public static void a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: " + str);
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e) {
                    Log.w("SupportSQLite", "delete failed: ", e);
                }
            }
        }

        public abstract void b(t.a aVar, int i6, int i7);
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4328a;

        /* renamed from: b  reason: collision with root package name */
        public final String f4329b;

        /* renamed from: c  reason: collision with root package name */
        public final a f4330c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f4331d;

        public b(Context context, String str, a aVar, boolean z5) {
            this.f4328a = context;
            this.f4329b = str;
            this.f4330c = aVar;
            this.f4331d = z5;
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.java */
    /* renamed from: s.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0055c {
        c a(b bVar);
    }

    s.b B();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z5);
}
