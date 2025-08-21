package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.model.JsonModel;
import com.snaptube.dataadapter.youtube.ModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import java.lang.reflect.Type;
import o.av3;
import o.nv3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
abstract class AbsJsonModelDeserializer<T extends JsonModel, E extends ModelExtractor> implements zu3 {
    public abstract T collect(E e) throws ParsingException;

    public abstract E createDefaultModelExtractor(av3 av3Var, yu3 yu3Var);

    public E createModelExtractorByName(av3 av3Var, String str, yu3 yu3Var) {
        return createDefaultModelExtractor(av3Var, yu3Var);
    }

    @Override // o.zu3
    public T deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
        E createDefaultModelExtractor;
        if (av3Var.n()) {
            nv3 nv3Var = (nv3) av3Var;
            av3 v = nv3Var.v(ModelExtractor.ST_KEY);
            av3 v2 = nv3Var.v(ModelExtractor.ST_VALUE);
            if (v != null && v2 != null) {
                createDefaultModelExtractor = createModelExtractorByName(v2, v.k(), yu3Var);
            } else {
                createDefaultModelExtractor = createDefaultModelExtractor(av3Var, yu3Var);
            }
            if (createDefaultModelExtractor != null) {
                try {
                    return collect(createDefaultModelExtractor);
                } catch (ParsingException e) {
                    throw new JsonParseException("collect data error", e);
                }
            }
            throw new JsonParseException("can`t find extractor for " + type);
        }
        throw new JsonParseException("json type error!");
    }
}
