package o;

import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
/* loaded from: classes2.dex */
public abstract class ja8 {

    /* loaded from: classes2.dex */
    public class a extends ja8 {
        public a() {
        }

        @Override // o.ja8
        public Object b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return ja8.this.b(wv3Var);
        }

        @Override // o.ja8
        public void d(sw3 sw3Var, Object obj) {
            if (obj == null) {
                sw3Var.v();
            } else {
                ja8.this.d(sw3Var, obj);
            }
        }
    }

    public final ja8 a() {
        return new a();
    }

    public abstract Object b(wv3 wv3Var);

    public final av3 c(Object obj) {
        try {
            mw3 mw3Var = new mw3();
            d(mw3Var, obj);
            return mw3Var.y0();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public abstract void d(sw3 sw3Var, Object obj);
}
