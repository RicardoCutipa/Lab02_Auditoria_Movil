package o;

import com.google.gson.internal.sql.SqlDateTypeAdapter;
import com.google.gson.internal.sql.SqlTimeTypeAdapter;
import com.google.gson.internal.sql.SqlTimestampTypeAdapter;
import java.sql.Date;
import java.sql.Timestamp;
import o.qf1;
/* loaded from: classes2.dex */
public abstract class dm7 {
    public static final boolean a;
    public static final qf1.b b;
    public static final qf1.b c;
    public static final ka8 d;
    public static final ka8 e;
    public static final ka8 f;

    /* loaded from: classes2.dex */
    public class a extends qf1.b {
        public a(Class cls) {
            super(cls);
        }

        @Override // o.qf1.b
        /* renamed from: e */
        public Date d(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* loaded from: classes2.dex */
    public class b extends qf1.b {
        public b(Class cls) {
            super(cls);
        }

        @Override // o.qf1.b
        /* renamed from: e */
        public Timestamp d(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (z) {
            b = new a(Date.class);
            c = new b(Timestamp.class);
            d = SqlDateTypeAdapter.b;
            e = SqlTimeTypeAdapter.b;
            f = SqlTimestampTypeAdapter.b;
            return;
        }
        b = null;
        c = null;
        d = null;
        e = null;
        f = null;
    }
}
