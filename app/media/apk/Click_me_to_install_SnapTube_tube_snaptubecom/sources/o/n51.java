package o;

import android.content.Context;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.inject.Inject;
import retrofit2.Converter;
import retrofit2.Retrofit;
/* loaded from: classes3.dex */
public final class n51 extends Converter.Factory {
    @Inject
    h93 a;
    @Inject
    zf3 b;

    /* loaded from: classes3.dex */
    public interface a {
        void P(n51 n51Var);
    }

    public n51(Context context) {
        ((a) fb1.a(context)).P(this);
    }

    public static n51 a(Context context) {
        return new n51(context);
    }

    @Override // retrofit2.Converter.Factory
    public Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!Message.class.isAssignableFrom(cls)) {
            return null;
        }
        return new gi6(ProtoAdapter.get(cls));
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!Message.class.isAssignableFrom(cls)) {
            return null;
        }
        ik6 ik6Var = new ik6(ProtoAdapter.get(cls), this.a, this.b);
        ik6Var.b(retrofit.baseUrl().y().toString());
        return ik6Var;
    }
}
