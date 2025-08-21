package o;

import java.lang.reflect.Field;
import java.util.Objects;
/* loaded from: classes2.dex */
public final class yg2 {
    public final Field a;

    public yg2(Field field) {
        Objects.requireNonNull(field);
        this.a = field;
    }

    public String toString() {
        return this.a.toString();
    }
}
