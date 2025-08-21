package com.snaptube.dataadapter.youtube;

import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;
import o.av3;
import o.nv3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public abstract class BaseModelExtractor implements ModelExtractor {
    protected final yu3 context;
    protected final av3 item;

    public BaseModelExtractor(yu3 yu3Var, av3 av3Var) {
        this.context = yu3Var;
        this.item = av3Var;
    }

    public static nv3 wrapModelJson(String str, av3 av3Var) {
        nv3 nv3Var = new nv3();
        nv3Var.t(ModelExtractor.ST_KEY, str);
        nv3Var.p(ModelExtractor.ST_VALUE, av3Var);
        return nv3Var;
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public yu3 getContext() {
        return this.context;
    }

    public <T> T parseItem(av3 av3Var, String str, Class<T> cls) {
        if (av3Var == null) {
            return null;
        }
        if (str != null) {
            av3Var = wrapModelJson(str, av3Var);
        }
        return (T) this.context.a(av3Var, cls);
    }

    public <T> List<T> parseList(ou3 ou3Var, String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (ou3Var == null) {
            return arrayList;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            av3 r = ou3Var.r(i);
            if (str != null) {
                r = JsonUtil.find(r, str);
            }
            if (r != null) {
                if (str != null) {
                    r = wrapModelJson(str, r);
                }
                try {
                    Object a = this.context.a(r, cls);
                    if (a != null) {
                        arrayList.add(a);
                    }
                } catch (JsonParseException e) {
                    e.printStackTrace();
                }
            }
        }
        return arrayList;
    }
}
