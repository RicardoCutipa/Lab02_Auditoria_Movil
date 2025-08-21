package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import o.fi6;
import o.hk6;
import retrofit2.Converter;
import retrofit2.Retrofit;
/* loaded from: classes5.dex */
public final class WireConverterFactory extends Converter.Factory {
    private WireConverterFactory() {
    }

    public static WireConverterFactory create() {
        return new WireConverterFactory();
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public Converter<?, fi6> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!Message.class.isAssignableFrom(cls)) {
            return null;
        }
        return new WireRequestBodyConverter(ProtoAdapter.get(cls));
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public Converter<hk6, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!Message.class.isAssignableFrom(cls)) {
            return null;
        }
        return new WireResponseBodyConverter(ProtoAdapter.get(cls));
    }
}
