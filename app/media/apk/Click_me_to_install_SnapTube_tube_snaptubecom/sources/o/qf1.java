package o;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
/* loaded from: classes2.dex */
public final class qf1 extends ja8 {
    public final b a;
    public final List b;

    private Date e(wv3 wv3Var) {
        String g0 = wv3Var.g0();
        synchronized (this.b) {
            try {
                for (DateFormat dateFormat : this.b) {
                    try {
                        return dateFormat.parse(g0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return sf3.c(g0, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + g0 + "' as Date; at path " + wv3Var.o(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.ja8
    /* renamed from: f */
    public Date b(wv3 wv3Var) {
        if (wv3Var.n0() == JsonToken.NULL) {
            wv3Var.d0();
            return null;
        }
        return this.a.d(e(wv3Var));
    }

    @Override // o.ja8
    /* renamed from: g */
    public void d(sw3 sw3Var, Date date) {
        String format;
        if (date == null) {
            sw3Var.v();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        synchronized (this.b) {
            format = dateFormat.format(date);
        }
        sw3Var.r0(format);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public qf1(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Objects.requireNonNull(bVar);
        this.a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public qf1(b bVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        Objects.requireNonNull(bVar);
        this.a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (et3.d()) {
            arrayList.add(i16.c(i, i2));
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b {
        public static final b b = new a(Date.class);
        public final Class a;

        public b(Class cls) {
            this.a = cls;
        }

        public final ka8 a(int i, int i2) {
            return c(new qf1(this, i, i2));
        }

        public final ka8 b(String str) {
            return c(new qf1(this, str));
        }

        public final ka8 c(qf1 qf1Var) {
            return TypeAdapters.c(this.a, qf1Var);
        }

        public abstract Date d(Date date);

        /* loaded from: classes2.dex */
        public class a extends b {
            public a(Class cls) {
                super(cls);
            }

            @Override // o.qf1.b
            public Date d(Date date) {
                return date;
            }
        }
    }
}
