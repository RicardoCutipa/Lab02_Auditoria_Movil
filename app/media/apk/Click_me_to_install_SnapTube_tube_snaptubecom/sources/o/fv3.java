package o;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.intercom.android.sdk.metrics.MetricTracker;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;
/* loaded from: classes5.dex */
public abstract class fv3 {
    public static final JsonDecodingException a(Number number, String str, String str2) {
        cr3.f(number, "value");
        cr3.f(str, "key");
        cr3.f(str2, "output");
        return e(-1, k(number, str, str2));
    }

    public static final JsonEncodingException b(Number number, String str) {
        cr3.f(number, "value");
        cr3.f(str, "output");
        return new JsonEncodingException("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str, 0, 1, null)));
    }

    public static final JsonEncodingException c(Number number, String str, String str2) {
        cr3.f(number, "value");
        cr3.f(str, "key");
        cr3.f(str2, "output");
        return new JsonEncodingException(k(number, str, str2));
    }

    public static final JsonEncodingException d(j37 j37Var) {
        cr3.f(j37Var, "keyDescriptor");
        return new JsonEncodingException("Value of type '" + j37Var.i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + j37Var.d() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final JsonDecodingException e(int i, String str) {
        cr3.f(str, "message");
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new JsonDecodingException(str);
    }

    public static final JsonDecodingException f(int i, String str, CharSequence charSequence) {
        cr3.f(str, "message");
        cr3.f(charSequence, MetricTracker.Object.INPUT);
        return e(i, str + "\nJSON input: " + ((Object) h(charSequence, i)));
    }

    public static final JsonDecodingException g(String str, String str2) {
        cr3.f(str, "key");
        cr3.f(str2, MetricTracker.Object.INPUT);
        return e(-1, "Encountered unknown key '" + str + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) i(str2, 0, 1, null)));
    }

    public static final CharSequence h(CharSequence charSequence, int i) {
        String str;
        int length;
        if (charSequence.length() < 200) {
            return charSequence;
        }
        String str2 = ".....";
        if (i == -1) {
            if (charSequence.length() - 60 <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i2 = i - 30;
        int i3 = i + 30;
        if (i2 > 0) {
            str = ".....";
        } else {
            str = "";
        }
        if (i3 >= charSequence.length()) {
            str2 = "";
        }
        return str + charSequence.subSequence(tb6.c(i2, 0), tb6.g(i3, charSequence.length())).toString() + str2;
    }

    public static /* synthetic */ CharSequence i(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return h(charSequence, i);
    }

    public static final Void j(m0 m0Var, Number number) {
        cr3.f(m0Var, "<this>");
        cr3.f(number, DbParams.KEY_CHANNEL_RESULT);
        m0.y(m0Var, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }

    public static final String k(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str2, 0, 1, null));
    }
}
