package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import o.av3;
import o.b03;
import o.ja8;
import o.ka8;
import o.lv3;
import o.lw3;
import o.nv3;
import o.ou3;
import o.sv3;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public abstract class TypeAdapters {
    public static final ja8 A;
    public static final ja8 B;
    public static final ka8 C;
    public static final ja8 D;
    public static final ka8 E;
    public static final ja8 F;
    public static final ka8 G;
    public static final ja8 H;
    public static final ka8 I;
    public static final ja8 J;
    public static final ka8 K;
    public static final ja8 L;
    public static final ka8 M;
    public static final ja8 N;
    public static final ka8 O;
    public static final ja8 P;
    public static final ka8 Q;
    public static final ja8 R;
    public static final ka8 S;
    public static final ja8 T;
    public static final ka8 U;
    public static final ja8 V;
    public static final ka8 W;
    public static final ka8 X;
    public static final ja8 a;
    public static final ka8 b;
    public static final ja8 c;
    public static final ka8 d;
    public static final ja8 e;
    public static final ja8 f;
    public static final ka8 g;
    public static final ja8 h;
    public static final ka8 i;
    public static final ja8 j;
    public static final ka8 k;
    public static final ja8 l;
    public static final ka8 m;
    public static final ja8 n;

    /* renamed from: o  reason: collision with root package name */
    public static final ka8 f267o;
    public static final ja8 p;
    public static final ka8 q;
    public static final ja8 r;
    public static final ka8 s;
    public static final ja8 t;
    public static final ja8 u;
    public static final ja8 v;
    public static final ja8 w;
    public static final ka8 x;
    public static final ja8 y;
    public static final ja8 z;

    /* loaded from: classes2.dex */
    public class a extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public AtomicIntegerArray b(wv3 wv3Var) {
            ArrayList arrayList = new ArrayList();
            wv3Var.a();
            while (wv3Var.r()) {
                try {
                    arrayList.add(Integer.valueOf(wv3Var.y()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            wv3Var.g();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, AtomicIntegerArray atomicIntegerArray) {
            sw3Var.c();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                sw3Var.n0(atomicIntegerArray.get(i));
            }
            sw3Var.g();
        }
    }

    /* loaded from: classes2.dex */
    public class a0 extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            try {
                return Integer.valueOf(wv3Var.y());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.n0(number.intValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            try {
                return Long.valueOf(wv3Var.U());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.n0(number.longValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b0 extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public AtomicInteger b(wv3 wv3Var) {
            try {
                return new AtomicInteger(wv3Var.y());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, AtomicInteger atomicInteger) {
            sw3Var.n0(atomicInteger.get());
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Float.valueOf((float) wv3Var.x());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            sw3Var.q0(number);
        }
    }

    /* loaded from: classes2.dex */
    public class c0 extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public AtomicBoolean b(wv3 wv3Var) {
            return new AtomicBoolean(wv3Var.w());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, AtomicBoolean atomicBoolean) {
            sw3Var.w0(atomicBoolean.get());
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Double.valueOf(wv3Var.x());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.l0(number.doubleValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d0 extends ja8 {
        public final Map a = new HashMap();
        public final Map b = new HashMap();
        public final Map c = new HashMap();

        /* loaded from: classes2.dex */
        public class a implements PrivilegedAction {
            public final /* synthetic */ Class a;

            public a(Class cls) {
                this.a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a */
            public Field[] run() {
                Field[] declaredFields = this.a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public d0(Class cls) {
            Field[] fieldArr;
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r4 = (Enum) field.get(null);
                    String name = r4.name();
                    String str = r4.toString();
                    SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String str2 : serializedName.alternate()) {
                            this.a.put(str2, r4);
                        }
                    }
                    this.a.put(name, r4);
                    this.b.put(str, r4);
                    this.c.put(r4, name);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // o.ja8
        /* renamed from: e */
        public Enum b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            Enum r0 = (Enum) this.a.get(g0);
            if (r0 == null) {
                return (Enum) this.b.get(g0);
            }
            return r0;
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Enum r3) {
            String str;
            if (r3 == null) {
                str = null;
            } else {
                str = (String) this.c.get(r3);
            }
            sw3Var.r0(str);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Character b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            if (g0.length() == 1) {
                return Character.valueOf(g0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + g0 + "; at " + wv3Var.o());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Character ch) {
            String valueOf;
            if (ch == null) {
                valueOf = null;
            } else {
                valueOf = String.valueOf(ch);
            }
            sw3Var.r0(valueOf);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public String b(wv3 wv3Var) {
            JsonToken n0 = wv3Var.n0();
            if (n0 == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            } else if (n0 == JsonToken.BOOLEAN) {
                return Boolean.toString(wv3Var.w());
            } else {
                return wv3Var.g0();
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, String str) {
            sw3Var.r0(str);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public BigDecimal b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            try {
                return new BigDecimal(g0);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + g0 + "' as BigDecimal; at path " + wv3Var.o(), e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, BigDecimal bigDecimal) {
            sw3Var.q0(bigDecimal);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public BigInteger b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            try {
                return new BigInteger(g0);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + g0 + "' as BigInteger; at path " + wv3Var.o(), e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, BigInteger bigInteger) {
            sw3Var.q0(bigInteger);
        }
    }

    /* loaded from: classes2.dex */
    public class i extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public LazilyParsedNumber b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return new LazilyParsedNumber(wv3Var.g0());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, LazilyParsedNumber lazilyParsedNumber) {
            sw3Var.q0(lazilyParsedNumber);
        }
    }

    /* loaded from: classes2.dex */
    public class j extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public StringBuilder b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return new StringBuilder(wv3Var.g0());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, StringBuilder sb) {
            String sb2;
            if (sb == null) {
                sb2 = null;
            } else {
                sb2 = sb.toString();
            }
            sw3Var.r0(sb2);
        }
    }

    /* loaded from: classes2.dex */
    public class k extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Class b(wv3 wv3Var) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* loaded from: classes2.dex */
    public class l extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public StringBuffer b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return new StringBuffer(wv3Var.g0());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, StringBuffer stringBuffer) {
            String stringBuffer2;
            if (stringBuffer == null) {
                stringBuffer2 = null;
            } else {
                stringBuffer2 = stringBuffer.toString();
            }
            sw3Var.r0(stringBuffer2);
        }
    }

    /* loaded from: classes2.dex */
    public class m extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public URL b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            if ("null".equals(g0)) {
                return null;
            }
            return new URL(g0);
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, URL url) {
            String externalForm;
            if (url == null) {
                externalForm = null;
            } else {
                externalForm = url.toExternalForm();
            }
            sw3Var.r0(externalForm);
        }
    }

    /* loaded from: classes2.dex */
    public class n extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public URI b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            try {
                String g0 = wv3Var.g0();
                if ("null".equals(g0)) {
                    return null;
                }
                return new URI(g0);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, URI uri) {
            String aSCIIString;
            if (uri == null) {
                aSCIIString = null;
            } else {
                aSCIIString = uri.toASCIIString();
            }
            sw3Var.r0(aSCIIString);
        }
    }

    /* loaded from: classes2.dex */
    public class o extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public InetAddress b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return InetAddress.getByName(wv3Var.g0());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, InetAddress inetAddress) {
            String hostAddress;
            if (inetAddress == null) {
                hostAddress = null;
            } else {
                hostAddress = inetAddress.getHostAddress();
            }
            sw3Var.r0(hostAddress);
        }
    }

    /* loaded from: classes2.dex */
    public class p extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public UUID b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            String g0 = wv3Var.g0();
            try {
                return UUID.fromString(g0);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + g0 + "' as UUID; at path " + wv3Var.o(), e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, UUID uuid) {
            String uuid2;
            if (uuid == null) {
                uuid2 = null;
            } else {
                uuid2 = uuid.toString();
            }
            sw3Var.r0(uuid2);
        }
    }

    /* loaded from: classes2.dex */
    public class q extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Currency b(wv3 wv3Var) {
            String g0 = wv3Var.g0();
            try {
                return Currency.getInstance(g0);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + g0 + "' as Currency; at path " + wv3Var.o(), e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Currency currency) {
            sw3Var.r0(currency.getCurrencyCode());
        }
    }

    /* loaded from: classes2.dex */
    public class r extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Calendar b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            wv3Var.b();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (wv3Var.n0() != JsonToken.END_OBJECT) {
                String Y = wv3Var.Y();
                int y = wv3Var.y();
                if ("year".equals(Y)) {
                    i = y;
                } else if ("month".equals(Y)) {
                    i2 = y;
                } else if ("dayOfMonth".equals(Y)) {
                    i3 = y;
                } else if ("hourOfDay".equals(Y)) {
                    i4 = y;
                } else if ("minute".equals(Y)) {
                    i5 = y;
                } else if ("second".equals(Y)) {
                    i6 = y;
                }
            }
            wv3Var.k();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Calendar calendar) {
            if (calendar == null) {
                sw3Var.v();
                return;
            }
            sw3Var.d();
            sw3Var.t("year");
            sw3Var.n0(calendar.get(1));
            sw3Var.t("month");
            sw3Var.n0(calendar.get(2));
            sw3Var.t("dayOfMonth");
            sw3Var.n0(calendar.get(5));
            sw3Var.t("hourOfDay");
            sw3Var.n0(calendar.get(11));
            sw3Var.t("minute");
            sw3Var.n0(calendar.get(12));
            sw3Var.t("second");
            sw3Var.n0(calendar.get(13));
            sw3Var.k();
        }
    }

    /* loaded from: classes2.dex */
    public class s extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Locale b(wv3 wv3Var) {
            String str;
            String str2;
            String str3 = null;
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(wv3Var.g0(), "_");
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str2 = stringTokenizer.nextToken();
            } else {
                str2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str3 = stringTokenizer.nextToken();
            }
            if (str2 == null && str3 == null) {
                return new Locale(str);
            }
            if (str3 == null) {
                return new Locale(str, str2);
            }
            return new Locale(str, str2, str3);
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Locale locale) {
            String locale2;
            if (locale == null) {
                locale2 = null;
            } else {
                locale2 = locale.toString();
            }
            sw3Var.r0(locale2);
        }
    }

    /* loaded from: classes2.dex */
    public class t extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public av3 b(wv3 wv3Var) {
            String str;
            boolean z;
            if (wv3Var instanceof lw3) {
                return ((lw3) wv3Var).F0();
            }
            JsonToken n0 = wv3Var.n0();
            av3 g = g(wv3Var, n0);
            if (g == null) {
                return f(wv3Var, n0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (wv3Var.r()) {
                    if (g instanceof nv3) {
                        str = wv3Var.Y();
                    } else {
                        str = null;
                    }
                    JsonToken n02 = wv3Var.n0();
                    av3 g2 = g(wv3Var, n02);
                    if (g2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (g2 == null) {
                        g2 = f(wv3Var, n02);
                    }
                    if (g instanceof ou3) {
                        ((ou3) g).p(g2);
                    } else {
                        ((nv3) g).p(str, g2);
                    }
                    if (z) {
                        arrayDeque.addLast(g);
                        g = g2;
                    }
                } else {
                    if (g instanceof ou3) {
                        wv3Var.g();
                    } else {
                        wv3Var.k();
                    }
                    if (arrayDeque.isEmpty()) {
                        return g;
                    }
                    g = (av3) arrayDeque.removeLast();
                }
            }
        }

        public final av3 f(wv3 wv3Var, JsonToken jsonToken) {
            int i = v.a[jsonToken.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6) {
                            wv3Var.d0();
                            return lv3.a;
                        }
                        throw new IllegalStateException("Unexpected token: " + jsonToken);
                    }
                    return new sv3(Boolean.valueOf(wv3Var.w()));
                }
                return new sv3(wv3Var.g0());
            }
            return new sv3(new LazilyParsedNumber(wv3Var.g0()));
        }

        public final av3 g(wv3 wv3Var, JsonToken jsonToken) {
            int i = v.a[jsonToken.ordinal()];
            if (i != 4) {
                if (i != 5) {
                    return null;
                }
                wv3Var.b();
                return new nv3();
            }
            wv3Var.a();
            return new ou3();
        }

        @Override // o.ja8
        /* renamed from: h */
        public void d(sw3 sw3Var, av3 av3Var) {
            if (av3Var != null && !av3Var.m()) {
                if (av3Var.o()) {
                    sv3 h = av3Var.h();
                    if (h.s()) {
                        sw3Var.q0(h.p());
                        return;
                    } else if (h.q()) {
                        sw3Var.w0(h.a());
                        return;
                    } else {
                        sw3Var.r0(h.k());
                        return;
                    }
                } else if (av3Var.l()) {
                    sw3Var.c();
                    Iterator it2 = av3Var.f().iterator();
                    while (it2.hasNext()) {
                        d(sw3Var, (av3) it2.next());
                    }
                    sw3Var.g();
                    return;
                } else if (av3Var.n()) {
                    sw3Var.d();
                    for (Map.Entry entry : av3Var.g().u()) {
                        sw3Var.t((String) entry.getKey());
                        d(sw3Var, (av3) entry.getValue());
                    }
                    sw3Var.k();
                    return;
                } else {
                    throw new IllegalArgumentException("Couldn't write " + av3Var.getClass());
                }
            }
            sw3Var.v();
        }
    }

    /* loaded from: classes2.dex */
    public class u extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public BitSet b(wv3 wv3Var) {
            BitSet bitSet = new BitSet();
            wv3Var.a();
            JsonToken n0 = wv3Var.n0();
            int i = 0;
            while (n0 != JsonToken.END_ARRAY) {
                int i2 = v.a[n0.ordinal()];
                boolean z = true;
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        z = wv3Var.w();
                    } else {
                        throw new JsonSyntaxException("Invalid bitset value type: " + n0 + "; at path " + wv3Var.z());
                    }
                } else {
                    int y = wv3Var.y();
                    if (y == 0) {
                        z = false;
                    } else if (y != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + y + ", expected 0 or 1; at path " + wv3Var.o());
                    }
                }
                if (z) {
                    bitSet.set(i);
                }
                i++;
                n0 = wv3Var.n0();
            }
            wv3Var.g();
            return bitSet;
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, BitSet bitSet) {
            sw3Var.c();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                sw3Var.n0(bitSet.get(i) ? 1L : 0L);
            }
            sw3Var.g();
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class v {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class w extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Boolean b(wv3 wv3Var) {
            JsonToken n0 = wv3Var.n0();
            if (n0 == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            } else if (n0 == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(wv3Var.g0()));
            } else {
                return Boolean.valueOf(wv3Var.w());
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Boolean bool) {
            sw3Var.o0(bool);
        }
    }

    /* loaded from: classes2.dex */
    public class x extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Boolean b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Boolean.valueOf(wv3Var.g0());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Boolean bool) {
            String bool2;
            if (bool == null) {
                bool2 = "null";
            } else {
                bool2 = bool.toString();
            }
            sw3Var.r0(bool2);
        }
    }

    /* loaded from: classes2.dex */
    public class y extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            try {
                int y = wv3Var.y();
                if (y <= 255 && y >= -128) {
                    return Byte.valueOf((byte) y);
                }
                throw new JsonSyntaxException("Lossy conversion from " + y + " to byte; at path " + wv3Var.o());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.n0(number.byteValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class z extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            try {
                int y = wv3Var.y();
                if (y <= 65535 && y >= -32768) {
                    return Short.valueOf((short) y);
                }
                throw new JsonSyntaxException("Lossy conversion from " + y + " to short; at path " + wv3Var.o());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.n0(number.shortValue());
            }
        }
    }

    static {
        ja8 a2 = new k().a();
        a = a2;
        b = c(Class.class, a2);
        ja8 a3 = new u().a();
        c = a3;
        d = c(BitSet.class, a3);
        w wVar = new w();
        e = wVar;
        f = new x();
        g = b(Boolean.TYPE, Boolean.class, wVar);
        y yVar = new y();
        h = yVar;
        i = b(Byte.TYPE, Byte.class, yVar);
        z zVar = new z();
        j = zVar;
        k = b(Short.TYPE, Short.class, zVar);
        a0 a0Var = new a0();
        l = a0Var;
        m = b(Integer.TYPE, Integer.class, a0Var);
        ja8 a4 = new b0().a();
        n = a4;
        f267o = c(AtomicInteger.class, a4);
        ja8 a5 = new c0().a();
        p = a5;
        q = c(AtomicBoolean.class, a5);
        ja8 a6 = new a().a();
        r = a6;
        s = c(AtomicIntegerArray.class, a6);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new g();
        A = new h();
        B = new i();
        C = c(String.class, fVar);
        j jVar = new j();
        D = jVar;
        E = c(StringBuilder.class, jVar);
        l lVar = new l();
        F = lVar;
        G = c(StringBuffer.class, lVar);
        m mVar = new m();
        H = mVar;
        I = c(URL.class, mVar);
        n nVar = new n();
        J = nVar;
        K = c(URI.class, nVar);
        o oVar = new o();
        L = oVar;
        M = e(InetAddress.class, oVar);
        p pVar = new p();
        N = pVar;
        O = c(UUID.class, pVar);
        ja8 a7 = new q().a();
        P = a7;
        Q = c(Currency.class, a7);
        r rVar = new r();
        R = rVar;
        S = d(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        T = sVar;
        U = c(Locale.class, sVar);
        t tVar = new t();
        V = tVar;
        W = e(av3.class, tVar);
        X = new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                Class rawType = typeToken.getRawType();
                if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                    if (!rawType.isEnum()) {
                        rawType = rawType.getSuperclass();
                    }
                    return new d0(rawType);
                }
                return null;
            }
        };
    }

    public static ka8 a(final TypeToken typeToken, final ja8 ja8Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken2) {
                if (typeToken2.equals(TypeToken.this)) {
                    return ja8Var;
                }
                return null;
            }
        };
    }

    public static ka8 b(final Class cls, final Class cls2, final ja8 ja8Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                Class rawType = typeToken.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return ja8Var;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + ja8Var + "]";
            }
        };
    }

    public static ka8 c(final Class cls, final ja8 ja8Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                if (typeToken.getRawType() == cls) {
                    return ja8Var;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + ja8Var + "]";
            }
        };
    }

    public static ka8 d(final Class cls, final Class cls2, final ja8 ja8Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                Class rawType = typeToken.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return ja8Var;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + ja8Var + "]";
            }
        };
    }

    public static ka8 e(final Class cls, final ja8 ja8Var) {
        return new ka8() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* renamed from: com.google.gson.internal.bind.TypeAdapters$34$a */
            /* loaded from: classes2.dex */
            public class a extends ja8 {
                public final /* synthetic */ Class a;

                public a(Class cls) {
                    this.a = cls;
                }

                @Override // o.ja8
                public Object b(wv3 wv3Var) {
                    Object b = ja8Var.b(wv3Var);
                    if (b != null && !this.a.isInstance(b)) {
                        throw new JsonSyntaxException("Expected a " + this.a.getName() + " but was " + b.getClass().getName() + "; at path " + wv3Var.o());
                    }
                    return b;
                }

                @Override // o.ja8
                public void d(sw3 sw3Var, Object obj) {
                    ja8Var.d(sw3Var, obj);
                }
            }

            @Override // o.ka8
            public ja8 a(b03 b03Var, TypeToken typeToken) {
                Class<?> rawType = typeToken.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return new a(rawType);
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + ja8Var + "]";
            }
        };
    }
}
