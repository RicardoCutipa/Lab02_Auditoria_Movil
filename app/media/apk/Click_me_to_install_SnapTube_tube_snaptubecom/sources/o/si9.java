package o;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.dZO.seu;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class si9 {
    public static volatile si9 e;
    public final SparseArray a;
    public final ld9 b;
    public final Executor c;
    public volatile SQLiteStatement d;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ yz1 a;

        public a(yz1 yz1Var) {
            this.a = yz1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (si9.this.d == null) {
                    si9 si9Var = si9.this;
                    si9Var.d = si9Var.b.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                } else {
                    si9.this.d.clearBindings();
                }
                si9.this.d.bindString(1, this.a.a);
                si9.this.d.bindString(2, this.a.b);
                si9.this.d.bindLong(3, this.a.c);
                si9.this.d.bindLong(4, this.a.d);
                si9.this.d.bindString(5, this.a.e);
                si9.this.d.executeInsert();
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                si9.this.b.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(this.a)});
            } catch (Throwable unused) {
            }
        }
    }

    public si9(Context context) {
        SparseArray sparseArray = new SparseArray(2);
        this.a = sparseArray;
        this.c = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new seu(5, "video_proxy_db"));
        this.b = new ld9(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    public static si9 d(Context context) {
        if (e == null) {
            synchronized (si9.class) {
                try {
                    if (e == null) {
                        e = new si9(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public yz1 c(String str, int i) {
        yz1 yz1Var;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map map = (Map) this.a.get(i);
        if (map == null) {
            yz1Var = null;
        } else {
            yz1Var = (yz1) map.get(str);
        }
        if (yz1Var != null) {
            return yz1Var;
        }
        try {
            Cursor query = this.b.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i)}, null, null, null, "1");
            if (query != null) {
                if (query.getCount() > 0 && query.moveToNext()) {
                    yz1Var = new yz1(query.getString(query.getColumnIndex("key")), query.getString(query.getColumnIndex(Format.Fields.MIME)), query.getInt(query.getColumnIndex("contentLength")), i, query.getString(query.getColumnIndex("extra")));
                }
                query.close();
            }
            if (yz1Var != null && map != null) {
                map.put(str, yz1Var);
            }
            return yz1Var;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void e(int i) {
        Map map = (Map) this.a.get(i);
        if (map != null) {
            map.clear();
        }
        this.c.execute(new b(i));
    }

    public void f(Collection collection, int i) {
        if (collection != null && !collection.isEmpty()) {
            int size = collection.size() + 1;
            String[] strArr = new String[size];
            Map map = (Map) this.a.get(i);
            Iterator it2 = collection.iterator();
            int i2 = -1;
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (map != null) {
                    map.remove(str);
                }
                i2++;
                strArr[i2] = str;
            }
            strArr[i2 + 1] = String.valueOf(i);
            try {
                SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                writableDatabase.delete("video_http_header_t", "key IN(" + h(size) + ") AND flag=?", strArr);
            } catch (Throwable unused) {
            }
        }
    }

    public void g(yz1 yz1Var) {
        if (yz1Var != null) {
            Map map = (Map) this.a.get(yz1Var.d);
            if (map != null) {
                map.put(yz1Var.a, yz1Var);
            }
            this.c.execute(new a(yz1Var));
        }
    }

    public final String h(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i << 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }
}
