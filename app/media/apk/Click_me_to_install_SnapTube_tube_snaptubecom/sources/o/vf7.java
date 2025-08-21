package o;

import com.snaptube.premium.http.protoapi.ApiErrorCodes;
import com.snaptube.premium.http.protoapi.ApiException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class vf7 implements z37 {
    public Map a = new HashMap();
    public f34 b = f34.a(131072);

    @Override // o.z37
    public Object a(Class cls, InputStream inputStream) {
        Object newInstance;
        synchronized (this.b) {
            try {
                this.b.b();
                vu6 c = c(cls);
                try {
                    newInstance = cls.newInstance();
                    y66.a(inputStream, newInstance, c, this.b);
                } catch (Exception e) {
                    int value = ApiErrorCodes.SYSTEM_ERROR.getValue();
                    throw new ApiException(value, "deserialize error:" + e.getMessage(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return newInstance;
    }

    @Override // o.z37
    public Object b(Class cls, byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            return a(cls, byteArrayInputStream);
        } finally {
            try {
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public final vu6 c(Class cls) {
        vu6 vu6Var = (vu6) this.a.get(cls);
        if (vu6Var == null) {
            if (vu6.class.isAssignableFrom(cls)) {
                try {
                    vu6Var = (vu6) cls.newInstance();
                    this.a.put(cls, vu6Var);
                } catch (Exception e) {
                    int value = ApiErrorCodes.SYSTEM_ERROR.getValue();
                    throw new ApiException(value, "instantiate class failed:" + e.getMessage(), e);
                }
            } else {
                int value2 = ApiErrorCodes.SYSTEM_ERROR.getValue();
                throw new ApiException(value2, "bad class:" + cls.getCanonicalName());
            }
        }
        return vu6Var;
    }
}
