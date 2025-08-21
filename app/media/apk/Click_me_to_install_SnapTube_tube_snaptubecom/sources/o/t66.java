package o;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import o.t66;
/* loaded from: classes2.dex */
public class t66 {
    public final Map a;
    public final Map b;
    public final qc5 c;

    /* loaded from: classes2.dex */
    public static final class a implements i32 {
        public static final qc5 d = new qc5() { // from class: o.s66
            @Override // o.f32
            public final void a(Object obj, Object obj2) {
                t66.a.e(obj, (rc5) obj2);
            }
        };
        public final Map a = new HashMap();
        public final Map b = new HashMap();
        public qc5 c = d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, rc5 rc5Var) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public t66 c() {
            return new t66(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a d(h21 h21Var) {
            h21Var.a(this);
            return this;
        }

        @Override // o.i32
        /* renamed from: f */
        public a a(Class cls, qc5 qc5Var) {
            this.a.put(cls, qc5Var);
            this.b.remove(cls);
            return this;
        }
    }

    public t66(Map map, Map map2, qc5 qc5Var) {
        this.a = map;
        this.b = map2;
        this.c = qc5Var;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new com.google.firebase.encoders.proto.a(outputStream, this.a, this.b, this.c).s(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
