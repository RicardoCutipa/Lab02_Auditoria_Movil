package o;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o.rx;
/* loaded from: classes.dex */
public final class rx implements jt7, dj1 {
    public final jt7 a;
    public final a b;
    public final gx c;

    /* loaded from: classes.dex */
    public static final class a implements it7 {
        public final gx a;

        public a(gx gxVar) {
            this.a = gxVar;
        }

        public static /* synthetic */ Object k(String str, it7 it7Var) {
            it7Var.G(str);
            return null;
        }

        public static /* synthetic */ Object l(String str, Object[] objArr, it7 it7Var) {
            it7Var.K(str, objArr);
            return null;
        }

        public static /* synthetic */ Long m(String str, int i, ContentValues contentValues, it7 it7Var) {
            return Long.valueOf(it7Var.j0(str, i, contentValues));
        }

        public static /* synthetic */ Boolean o(it7 it7Var) {
            return Boolean.valueOf(it7Var.t0());
        }

        public static /* synthetic */ Object r(it7 it7Var) {
            return null;
        }

        public static /* synthetic */ Object t(int i, it7 it7Var) {
            it7Var.W(i);
            return null;
        }

        @Override // o.it7
        public void B() {
            try {
                this.a.e().B();
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // o.it7
        public List F() {
            return (List) this.a.c(new tv2() { // from class: o.kx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return ((it7) obj).F();
                }
            });
        }

        @Override // o.it7
        public void G(final String str) {
            this.a.c(new tv2() { // from class: o.hx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object k;
                    k = rx.a.k(str, (it7) obj);
                    return k;
                }
            });
        }

        @Override // o.it7
        public void J() {
            it7 d = this.a.d();
            if (d != null) {
                d.J();
                return;
            }
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
        }

        @Override // o.it7
        public void K(final String str, final Object[] objArr) {
            this.a.c(new tv2() { // from class: o.lx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object l;
                    l = rx.a.l(str, objArr, (it7) obj);
                    return l;
                }
            });
        }

        @Override // o.it7
        public void L() {
            try {
                this.a.e().L();
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // o.it7
        public Cursor M(lt7 lt7Var) {
            try {
                return new c(this.a.e().M(lt7Var), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // o.it7
        public void P() {
            if (this.a.d() != null) {
                try {
                    this.a.d().P();
                    return;
                } finally {
                    this.a.b();
                }
            }
            throw new IllegalStateException("End transaction called but delegateDb is null");
        }

        @Override // o.it7
        public void W(final int i) {
            this.a.c(new tv2() { // from class: o.mx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object t;
                    t = rx.a.t(i, (it7) obj);
                    return t;
                }
            });
        }

        @Override // o.it7
        public Cursor a0(lt7 lt7Var, CancellationSignal cancellationSignal) {
            try {
                return new c(this.a.e().a0(lt7Var, cancellationSignal), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // o.it7
        public mt7 b0(String str) {
            return new b(str, this.a);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.a();
        }

        @Override // o.it7
        public int getVersion() {
            return ((Integer) this.a.c(new tv2() { // from class: o.qx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return Integer.valueOf(((it7) obj).getVersion());
                }
            })).intValue();
        }

        @Override // o.it7
        public Cursor i0(String str) {
            try {
                return new c(this.a.e().i0(str), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // o.it7
        public boolean isOpen() {
            it7 d = this.a.d();
            if (d == null) {
                return false;
            }
            return d.isOpen();
        }

        @Override // o.it7
        public long j0(final String str, final int i, final ContentValues contentValues) {
            return ((Long) this.a.c(new tv2() { // from class: o.jx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Long m;
                    m = rx.a.m(str, i, contentValues, (it7) obj);
                    return m;
                }
            })).longValue();
        }

        @Override // o.it7
        public boolean m0() {
            if (this.a.d() == null) {
                return false;
            }
            return ((Boolean) this.a.c(new tv2() { // from class: o.ix
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((it7) obj).m0());
                }
            })).booleanValue();
        }

        @Override // o.it7
        public boolean t0() {
            return ((Boolean) this.a.c(new tv2() { // from class: o.nx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Boolean o2;
                    o2 = rx.a.o((it7) obj);
                    return o2;
                }
            })).booleanValue();
        }

        public void u() {
            this.a.c(new tv2() { // from class: o.px
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object r;
                    r = rx.a.r((it7) obj);
                    return r;
                }
            });
        }

        @Override // o.it7
        public String z() {
            return (String) this.a.c(new tv2() { // from class: o.ox
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return ((it7) obj).z();
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements Cursor {
        public final Cursor a;
        public final gx b;

        public c(Cursor cursor, gx gxVar) {
            this.a = cursor;
            this.b = gxVar;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
            this.b.b();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.a.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.a.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.a.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.a.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.a.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.a.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.a.getLong(i);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return et7.a(this.a);
        }

        @Override // android.database.Cursor
        public List getNotificationUris() {
            return ht7.a(this.a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.a.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.a.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.a.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.a.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.a.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.a.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            gt7.a(this.a, bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver contentResolver, List list) {
            ht7.b(this.a, contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public rx(jt7 jt7Var, gx gxVar) {
        this.a = jt7Var;
        this.c = gxVar;
        gxVar.f(jt7Var);
        this.b = new a(gxVar);
    }

    public gx a() {
        return this.c;
    }

    @Override // o.jt7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.b.close();
        } catch (IOException e) {
            ug7.a(e);
        }
    }

    @Override // o.jt7
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // o.dj1
    public jt7 getDelegate() {
        return this.a;
    }

    @Override // o.jt7
    public it7 getReadableDatabase() {
        this.b.u();
        return this.b;
    }

    @Override // o.jt7
    public it7 getWritableDatabase() {
        this.b.u();
        return this.b;
    }

    @Override // o.jt7
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }

    /* loaded from: classes.dex */
    public static class b implements mt7 {
        public final String a;
        public final ArrayList b = new ArrayList();
        public final gx c;

        public b(String str, gx gxVar) {
            this.a = str;
            this.c = gxVar;
        }

        @Override // o.mt7
        public int H() {
            return ((Integer) c(new tv2() { // from class: o.tx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return Integer.valueOf(((mt7) obj).H());
                }
            })).intValue();
        }

        @Override // o.mt7
        public long T() {
            return ((Long) c(new tv2() { // from class: o.sx
                @Override // o.tv2
                public final Object apply(Object obj) {
                    return Long.valueOf(((mt7) obj).T());
                }
            })).longValue();
        }

        @Override // o.kt7
        public void X(int i, String str) {
            f(i, str);
        }

        public final void b(mt7 mt7Var) {
            int i = 0;
            while (i < this.b.size()) {
                int i2 = i + 1;
                Object obj = this.b.get(i);
                if (obj == null) {
                    mt7Var.k0(i2);
                } else if (obj instanceof Long) {
                    mt7Var.c0(i2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    mt7Var.i(i2, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    mt7Var.X(i2, (String) obj);
                } else if (obj instanceof byte[]) {
                    mt7Var.f0(i2, (byte[]) obj);
                }
                i = i2;
            }
        }

        public final Object c(final tv2 tv2Var) {
            return this.c.c(new tv2() { // from class: o.ux
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object d;
                    d = rx.b.this.d(tv2Var, (it7) obj);
                    return d;
                }
            });
        }

        @Override // o.kt7
        public void c0(int i, long j) {
            f(i, Long.valueOf(j));
        }

        public final /* synthetic */ Object d(tv2 tv2Var, it7 it7Var) {
            mt7 b0 = it7Var.b0(this.a);
            b(b0);
            return tv2Var.apply(b0);
        }

        public final void f(int i, Object obj) {
            int i2 = i - 1;
            if (i2 >= this.b.size()) {
                for (int size = this.b.size(); size <= i2; size++) {
                    this.b.add(null);
                }
            }
            this.b.set(i2, obj);
        }

        @Override // o.kt7
        public void f0(int i, byte[] bArr) {
            f(i, bArr);
        }

        @Override // o.kt7
        public void i(int i, double d) {
            f(i, Double.valueOf(d));
        }

        @Override // o.kt7
        public void k0(int i) {
            f(i, null);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
