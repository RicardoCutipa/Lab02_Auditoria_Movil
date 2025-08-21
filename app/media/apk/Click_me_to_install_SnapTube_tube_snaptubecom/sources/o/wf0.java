package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class wf0 {
    public final HashMap a;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final SparseBooleanArray d;
    public c e;
    public c f;

    /* loaded from: classes2.dex */
    public static final class a implements c {
        public static final String[] e = {"id", "key", TtmlNode.TAG_METADATA};
        public final id1 a;
        public final SparseArray b = new SparseArray();
        public String c;
        public String d;

        public a(id1 id1Var) {
            this.a = id1Var;
        }

        public static void j(id1 id1Var, String str) {
            try {
                String n = n(str);
                SQLiteDatabase writableDatabase = id1Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                nl8.c(writableDatabase, 1, str);
                l(writableDatabase, n);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        public static void l(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        public static String n(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        @Override // o.wf0.c
        public void a(vf0 vf0Var) {
            this.b.put(vf0Var.a, vf0Var);
        }

        @Override // o.wf0.c
        public boolean b() {
            if (nl8.b(this.a.getReadableDatabase(), 1, this.c) != -1) {
                return true;
            }
            return false;
        }

        @Override // o.wf0.c
        public void c(HashMap hashMap) {
            if (this.b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.b.size(); i++) {
                    vf0 vf0Var = (vf0) this.b.valueAt(i);
                    if (vf0Var == null) {
                        k(writableDatabase, this.b.keyAt(i));
                    } else {
                        i(writableDatabase, vf0Var);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        @Override // o.wf0.c
        public void d(long j) {
            String hexString = Long.toHexString(j);
            this.c = hexString;
            this.d = n(hexString);
        }

        @Override // o.wf0.c
        public void e(HashMap hashMap) {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                o(writableDatabase);
                for (vf0 vf0Var : hashMap.values()) {
                    i(writableDatabase, vf0Var);
                }
                writableDatabase.setTransactionSuccessful();
                this.b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        @Override // o.wf0.c
        public void f(HashMap hashMap, SparseArray sparseArray) {
            boolean z;
            if (this.b.size() == 0) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            try {
                if (nl8.b(this.a.getReadableDatabase(), 1, this.c) != 1) {
                    SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    o(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                }
                Cursor m = m();
                while (m.moveToNext()) {
                    vf0 vf0Var = new vf0(m.getInt(0), m.getString(1), wf0.q(new DataInputStream(new ByteArrayInputStream(m.getBlob(2)))));
                    hashMap.put(vf0Var.b, vf0Var);
                    sparseArray.put(vf0Var.a, vf0Var.b);
                }
                m.close();
            } catch (SQLiteException e2) {
                hashMap.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e2);
            }
        }

        @Override // o.wf0.c
        public void g() {
            j(this.a, this.c);
        }

        @Override // o.wf0.c
        public void h(vf0 vf0Var, boolean z) {
            if (z) {
                this.b.delete(vf0Var.a);
            } else {
                this.b.put(vf0Var.a, null);
            }
        }

        public final void i(SQLiteDatabase sQLiteDatabase, vf0 vf0Var) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            wf0.t(vf0Var.d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(vf0Var.a));
            contentValues.put("key", vf0Var.b);
            contentValues.put(TtmlNode.TAG_METADATA, byteArray);
            sQLiteDatabase.replaceOrThrow(this.d, null, contentValues);
        }

        public final void k(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete(this.d, "id = ?", new String[]{Integer.toString(i)});
        }

        public final Cursor m() {
            return this.a.getReadableDatabase().query(this.d, e, null, null, null, null, null);
        }

        public final void o(SQLiteDatabase sQLiteDatabase) {
            nl8.d(sQLiteDatabase, 1, this.c, 1);
            l(sQLiteDatabase, this.d);
            sQLiteDatabase.execSQL("CREATE TABLE " + this.d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(vf0 vf0Var);

        boolean b();

        void c(HashMap hashMap);

        void d(long j);

        void e(HashMap hashMap);

        void f(HashMap hashMap, SparseArray sparseArray);

        void g();

        void h(vf0 vf0Var, boolean z);
    }

    public wf0(id1 id1Var, File file, byte[] bArr, boolean z, boolean z2) {
        boolean z3;
        a aVar;
        if (id1Var == null && file == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        ju.g(z3);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        if (id1Var != null) {
            aVar = new a(id1Var);
        } else {
            aVar = null;
        }
        b bVar = file != null ? new b(new File(file, CachedContentIndex.FILE_NAME), bArr, z) : null;
        if (aVar != null && (bVar == null || !z2)) {
            this.e = aVar;
            this.f = bVar;
            return;
        }
        this.e = bVar;
        this.f = aVar;
    }

    public static /* synthetic */ Cipher a() {
        return i();
    }

    public static Cipher i() {
        if (ni8.a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public static int l(SparseArray sparseArray) {
        int keyAt;
        int size = sparseArray.size();
        int i = 0;
        if (size == 0) {
            keyAt = 0;
        } else {
            keyAt = sparseArray.keyAt(size - 1) + 1;
        }
        if (keyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            return i;
        }
        return keyAt;
    }

    public static boolean o(String str) {
        return str.startsWith(CachedContentIndex.FILE_NAME);
    }

    public static of1 q(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 >= 0) {
                int min = Math.min(readInt2, 10485760);
                byte[] bArr = ni8.f;
                int i2 = 0;
                while (i2 != readInt2) {
                    int i3 = i2 + min;
                    bArr = Arrays.copyOf(bArr, i3);
                    dataInputStream.readFully(bArr, i2, min);
                    min = Math.min(readInt2 - i3, 10485760);
                    i2 = i3;
                }
                hashMap.put(readUTF, bArr);
            } else {
                throw new IOException("Invalid value size: " + readInt2);
            }
        }
        return new of1(hashMap);
    }

    public static void t(of1 of1Var, DataOutputStream dataOutputStream) {
        Set<Map.Entry> d = of1Var.d();
        dataOutputStream.writeInt(d.size());
        for (Map.Entry entry : d) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public final vf0 d(String str) {
        int l = l(this.b);
        vf0 vf0Var = new vf0(l, str);
        this.a.put(str, vf0Var);
        this.b.put(l, str);
        this.d.put(l, true);
        this.e.a(vf0Var);
        return vf0Var;
    }

    public void e(String str, h41 h41Var) {
        vf0 m = m(str);
        if (m.b(h41Var)) {
            this.e.a(m);
        }
    }

    public int f(String str) {
        return m(str).a;
    }

    public vf0 g(String str) {
        return (vf0) this.a.get(str);
    }

    public Collection h() {
        return this.a.values();
    }

    public g41 j(String str) {
        vf0 g = g(str);
        if (g != null) {
            return g.d();
        }
        return of1.c;
    }

    public String k(int i) {
        return (String) this.b.get(i);
    }

    public vf0 m(String str) {
        vf0 vf0Var = (vf0) this.a.get(str);
        if (vf0Var == null) {
            return d(str);
        }
        return vf0Var;
    }

    public void n(long j) {
        c cVar;
        this.e.d(j);
        c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.d(j);
        }
        if (!this.e.b() && (cVar = this.f) != null && cVar.b()) {
            this.f.f(this.a, this.b);
            this.e.e(this.a);
        } else {
            this.e.f(this.a, this.b);
        }
        c cVar3 = this.f;
        if (cVar3 != null) {
            cVar3.g();
            this.f = null;
        }
    }

    public void p(String str) {
        vf0 vf0Var = (vf0) this.a.get(str);
        if (vf0Var != null && vf0Var.g() && !vf0Var.h()) {
            this.a.remove(str);
            int i = vf0Var.a;
            boolean z = this.d.get(i);
            this.e.h(vf0Var, z);
            if (z) {
                this.b.remove(i);
                this.d.delete(i);
                return;
            }
            this.b.put(i, null);
            this.c.put(i, true);
        }
    }

    public void r() {
        int size = this.a.size();
        String[] strArr = new String[size];
        this.a.keySet().toArray(strArr);
        for (int i = 0; i < size; i++) {
            p(strArr[i]);
        }
    }

    public void s() {
        this.e.c(this.a);
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.b.remove(this.c.keyAt(i));
        }
        this.c.clear();
        this.d.clear();
    }

    /* loaded from: classes2.dex */
    public static class b implements c {
        public final boolean a;
        public final Cipher b;
        public final SecretKeySpec c;
        public final Random d;
        public final cv e;
        public boolean f;
        public jl6 g;

        public b(File file, byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            boolean z2;
            if (bArr != null) {
                if (bArr.length == 16) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ju.a(z2);
                try {
                    cipher = wf0.a();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                ju.a(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.a = z;
            this.b = cipher;
            this.c = secretKeySpec;
            this.d = z ? new Random() : null;
            this.e = new cv(file);
        }

        @Override // o.wf0.c
        public void a(vf0 vf0Var) {
            this.f = true;
        }

        @Override // o.wf0.c
        public boolean b() {
            return this.e.c();
        }

        @Override // o.wf0.c
        public void c(HashMap hashMap) {
            if (!this.f) {
                return;
            }
            e(hashMap);
        }

        @Override // o.wf0.c
        public void e(HashMap hashMap) {
            m(hashMap);
            this.f = false;
        }

        @Override // o.wf0.c
        public void f(HashMap hashMap, SparseArray sparseArray) {
            ju.g(!this.f);
            if (!k(hashMap, sparseArray)) {
                hashMap.clear();
                sparseArray.clear();
                this.e.a();
            }
        }

        @Override // o.wf0.c
        public void g() {
            this.e.a();
        }

        @Override // o.wf0.c
        public void h(vf0 vf0Var, boolean z) {
            this.f = true;
        }

        public final int i(vf0 vf0Var, int i) {
            int hashCode = (vf0Var.a * 31) + vf0Var.b.hashCode();
            if (i < 2) {
                long a = f41.a(vf0Var.d());
                return (hashCode * 31) + ((int) (a ^ (a >>> 32)));
            }
            return (hashCode * 31) + vf0Var.d().hashCode();
        }

        public final vf0 j(int i, DataInputStream dataInputStream) {
            of1 q;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i >= 2) {
                q = wf0.q(dataInputStream);
            } else {
                long readLong = dataInputStream.readLong();
                h41 h41Var = new h41();
                h41.g(h41Var, readLong);
                q = of1.c.c(h41Var);
            }
            return new vf0(readInt, readUTF, q);
        }

        public final boolean k(HashMap hashMap, SparseArray sparseArray) {
            boolean z;
            if (!this.e.c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int readInt = dataInputStream2.readInt();
                    if (readInt >= 0 && readInt <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.b == null) {
                                ni8.o(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.b.init(2, this.c, new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.b));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.a) {
                            this.f = true;
                        }
                        int readInt2 = dataInputStream2.readInt();
                        int i = 0;
                        for (int i2 = 0; i2 < readInt2; i2++) {
                            vf0 j = j(readInt, dataInputStream2);
                            hashMap.put(j.b, j);
                            sparseArray.put(j.a, j.b);
                            i += i(j, readInt);
                        }
                        int readInt3 = dataInputStream2.readInt();
                        if (dataInputStream2.read() == -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (readInt3 == i && z) {
                            ni8.o(dataInputStream2);
                            return true;
                        }
                        ni8.o(dataInputStream2);
                        return false;
                    }
                    ni8.o(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        ni8.o(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        ni8.o(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public final void l(vf0 vf0Var, DataOutputStream dataOutputStream) {
            dataOutputStream.writeInt(vf0Var.a);
            dataOutputStream.writeUTF(vf0Var.b);
            wf0.t(vf0Var.d(), dataOutputStream);
        }

        public final void m(HashMap hashMap) {
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                OutputStream f = this.e.f();
                jl6 jl6Var = this.g;
                if (jl6Var == null) {
                    this.g = new jl6(f);
                } else {
                    jl6Var.a(f);
                }
                dataOutputStream = new DataOutputStream(this.g);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                int i = 0;
                dataOutputStream.writeInt(this.a ? 1 : 0);
                if (this.a) {
                    byte[] bArr = new byte[16];
                    this.d.nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.b.init(1, this.c, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(this.g, this.b));
                    } catch (InvalidAlgorithmParameterException e) {
                        e = e;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(hashMap.size());
                for (vf0 vf0Var : hashMap.values()) {
                    l(vf0Var, dataOutputStream);
                    i += i(vf0Var, 2);
                }
                dataOutputStream.writeInt(i);
                this.e.b(dataOutputStream);
                ni8.o(null);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                ni8.o(dataOutputStream2);
                throw th;
            }
        }

        @Override // o.wf0.c
        public void d(long j) {
        }
    }
}
