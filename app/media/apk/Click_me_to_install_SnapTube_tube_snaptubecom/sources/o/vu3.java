package o;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
/* loaded from: classes2.dex */
public final class vu3 implements i32 {
    public static final qc5 e = new qc5() { // from class: o.su3
        @Override // o.f32
        public final void a(Object obj, Object obj2) {
            vu3.l(obj, (rc5) obj2);
        }
    };
    public static final yj8 f = new yj8() { // from class: o.tu3
        @Override // o.f32
        public final void a(Object obj, Object obj2) {
            ((zj8) obj2).a((String) obj);
        }
    };
    public static final yj8 g = new yj8() { // from class: o.uu3
        @Override // o.f32
        public final void a(Object obj, Object obj2) {
            vu3.n((Boolean) obj, (zj8) obj2);
        }
    };
    public static final b h = new b(null);
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public qc5 c = e;
    public boolean d = false;

    /* loaded from: classes2.dex */
    public class a implements oc1 {
        public a() {
        }

        @Override // o.oc1
        public void a(Object obj, Writer writer) {
            qw3 qw3Var = new qw3(writer, vu3.this.a, vu3.this.b, vu3.this.c, vu3.this.d);
            qw3Var.i(obj, false);
            qw3Var.r();
        }

        @Override // o.oc1
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements yj8 {
        public static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // o.f32
        /* renamed from: b */
        public void a(Date date, zj8 zj8Var) {
            zj8Var.a(a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public vu3() {
        p(String.class, f);
        p(Boolean.class, g);
        p(Date.class, h);
    }

    public static /* synthetic */ void l(Object obj, rc5 rc5Var) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public static /* synthetic */ void n(Boolean bool, zj8 zj8Var) {
        zj8Var.f(bool.booleanValue());
    }

    public oc1 i() {
        return new a();
    }

    public vu3 j(h21 h21Var) {
        h21Var.a(this);
        return this;
    }

    public vu3 k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // o.i32
    /* renamed from: o */
    public vu3 a(Class cls, qc5 qc5Var) {
        this.a.put(cls, qc5Var);
        this.b.remove(cls);
        return this;
    }

    public vu3 p(Class cls, yj8 yj8Var) {
        this.b.put(cls, yj8Var);
        this.a.remove(cls);
        return this;
    }
}
