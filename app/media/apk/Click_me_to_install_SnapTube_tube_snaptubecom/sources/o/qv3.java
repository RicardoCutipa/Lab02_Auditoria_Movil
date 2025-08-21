package o;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
/* loaded from: classes2.dex */
public final class qv3 {
    public static av3 c(Reader reader) {
        try {
            wv3 wv3Var = new wv3(reader);
            av3 d = d(wv3Var);
            if (!d.m() && wv3Var.n0() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return d;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
        }
    }

    public static av3 d(wv3 wv3Var) {
        boolean t = wv3Var.t();
        wv3Var.x0(true);
        try {
            try {
                return wp7.a(wv3Var);
            } catch (OutOfMemoryError e) {
                throw new JsonParseException("Failed parsing JSON source: " + wv3Var + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + wv3Var + " to Json", e2);
            }
        } finally {
            wv3Var.x0(t);
        }
    }

    public static av3 e(String str) {
        return c(new StringReader(str));
    }

    public av3 a(Reader reader) {
        return c(reader);
    }

    public av3 b(String str) {
        return e(str);
    }
}
