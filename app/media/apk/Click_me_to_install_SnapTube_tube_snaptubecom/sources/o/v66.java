package o;

import com.wandoujia.rpc.http.exception.ContentParseException;
import java.lang.reflect.ParameterizedType;
/* loaded from: classes4.dex */
public class v66 implements u46 {
    public static z37 a = new vf7();

    @Override // o.u46
    /* renamed from: a */
    public Object process(byte[] bArr) {
        try {
            return a.b((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0], bArr);
        } catch (Exception e) {
            throw new ContentParseException(e.getMessage(), new String(bArr));
        }
    }
}
