package p1;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b1.b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import n1.i3;
import n1.q0;
import n1.s0;
import n1.u0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class z6 extends w6 {
    public z6(v6 v6Var) {
        super(v6Var);
    }

    public static String C(boolean z5, boolean z6, boolean z7) {
        StringBuilder sb = new StringBuilder();
        if (z5) {
            sb.append("Dynamic ");
        }
        if (z6) {
            sb.append("Sequence ");
        }
        if (z7) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static ArrayList D(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            long j6 = 0;
            for (int i7 = 0; i7 < 64; i7++) {
                int i8 = (i6 << 6) + i7;
                if (i8 < bitSet.length()) {
                    if (bitSet.get(i8)) {
                        j6 |= 1 << i7;
                    }
                }
            }
            arrayList.add(Long.valueOf(j6));
        }
        return arrayList;
    }

    public static ArrayList E(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                s0.a O = n1.s0.O();
                for (String str : bundle.keySet()) {
                    s0.a O2 = n1.s0.O();
                    O2.p(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        O2.o(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        O2.q((String) obj);
                    } else if (obj instanceof Double) {
                        O2.n(((Double) obj).doubleValue());
                    }
                    if (O.f2875c) {
                        O.k();
                        O.f2875c = false;
                    }
                    n1.s0.y((n1.s0) O.f2874b, (n1.s0) O2.m());
                }
                if (((n1.s0) O.f2874b).N() > 0) {
                    arrayList.add((n1.s0) O.m());
                }
            }
        }
        return arrayList;
    }

    public static n1.s0 G(n1.q0 q0Var, String str) {
        for (n1.s0 s0Var : q0Var.u()) {
            if (s0Var.B().equals(str)) {
                return s0Var;
            }
        }
        return null;
    }

    public static i3.a H(i3.a aVar, byte[] bArr) {
        n1.v2 v2Var = n1.v2.f3099c;
        if (v2Var == null) {
            synchronized (n1.v2.class) {
                v2Var = n1.v2.f3099c;
                if (v2Var == null) {
                    v2Var = n1.h3.a();
                    n1.v2.f3099c = v2Var;
                }
            }
        }
        if (v2Var != null) {
            aVar.getClass();
            aVar.j(bArr, bArr.length, v2Var);
            return aVar;
        }
        aVar.getClass();
        aVar.j(bArr, bArr.length, n1.v2.a());
        return aVar;
    }

    public static void I(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            sb.append("  ");
        }
    }

    public static void J(StringBuilder sb, int i6, String str, Object obj) {
        if (obj == null) {
            return;
        }
        I(sb, i6 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static void K(StringBuilder sb, int i6, String str, n1.e0 e0Var) {
        if (e0Var == null) {
            return;
        }
        I(sb, i6);
        sb.append(str);
        sb.append(" {\n");
        if (e0Var.u()) {
            J(sb, i6, "comparison_type", k3.e.g(e0Var.v()));
        }
        if (e0Var.w()) {
            J(sb, i6, "match_as_float", Boolean.valueOf(e0Var.x()));
        }
        if (e0Var.y()) {
            J(sb, i6, "comparison_value", e0Var.z());
        }
        if (e0Var.A()) {
            J(sb, i6, "min_comparison_value", e0Var.B());
        }
        if (e0Var.C()) {
            J(sb, i6, "max_comparison_value", e0Var.D());
        }
        I(sb, i6);
        sb.append("}\n");
    }

    public static void N(StringBuilder sb, String str, n1.w0 w0Var) {
        Integer num;
        Integer num2;
        Long l6;
        if (w0Var == null) {
            return;
        }
        I(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (w0Var.G() != 0) {
            I(sb, 4);
            sb.append("results: ");
            int i6 = 0;
            for (Long l7 : w0Var.E()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(l7);
                i6 = i7;
            }
            sb.append('\n');
        }
        if (w0Var.z() != 0) {
            I(sb, 4);
            sb.append("status: ");
            int i8 = 0;
            for (Long l8 : w0Var.u()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(l8);
                i8 = i9;
            }
            sb.append('\n');
        }
        if (w0Var.J() != 0) {
            I(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i10 = 0;
            for (n1.p0 p0Var : w0Var.I()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb.append(", ");
                }
                if (p0Var.w()) {
                    num2 = Integer.valueOf(p0Var.x());
                } else {
                    num2 = null;
                }
                sb.append(num2);
                sb.append(":");
                if (p0Var.y()) {
                    l6 = Long.valueOf(p0Var.z());
                } else {
                    l6 = null;
                }
                sb.append(l6);
                i10 = i11;
            }
            sb.append("}\n");
        }
        if (w0Var.L() != 0) {
            I(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i12 = 0;
            for (n1.x0 x0Var : w0Var.K()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb.append(", ");
                }
                if (x0Var.x()) {
                    num = Integer.valueOf(x0Var.y());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(": [");
                int i14 = 0;
                for (Long l9 : x0Var.z()) {
                    long longValue = l9.longValue();
                    int i15 = i14 + 1;
                    if (i14 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i14 = i15;
                }
                sb.append("]");
                i12 = i13;
            }
            sb.append("}\n");
        }
        I(sb, 3);
        sb.append("}\n");
    }

    public static boolean Q(String str) {
        if (str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310) {
            return true;
        }
        return false;
    }

    public static boolean R(n1.n3 n3Var, int i6) {
        if (i6 < (((n1.c4) n3Var).f2770c << 6)) {
            if (((1 << (i6 % 64)) & ((Long) ((n1.c4) n3Var).get(i6 / 64)).longValue()) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int x(u0.a aVar, String str) {
        for (int i6 = 0; i6 < ((n1.u0) aVar.f2874b).N0(); i6++) {
            if (str.equals(((n1.u0) aVar.f2874b).h0(i6).D())) {
                return i6;
            }
        }
        return -1;
    }

    public final String A(n1.f0 f0Var) {
        StringBuilder c6 = c.b.c("\nproperty_filter {\n");
        if (f0Var.v()) {
            J(c6, 0, "filter_id", Integer.valueOf(f0Var.w()));
        }
        J(c6, 0, "property_name", o().B(f0Var.x()));
        String C = C(f0Var.z(), f0Var.A(), f0Var.C());
        if (!C.isEmpty()) {
            J(c6, 0, "filter_type", C);
        }
        L(c6, 1, f0Var.y());
        c6.append("}\n");
        return c6.toString();
    }

    public final String B(n1.t0 t0Var) {
        Long l6;
        Long l7;
        Double d2;
        StringBuilder c6 = c.b.c("\nbatch {\n");
        for (n1.u0 u0Var : t0Var.u()) {
            if (u0Var != null) {
                I(c6, 1);
                c6.append("bundle {\n");
                if (u0Var.D()) {
                    J(c6, 1, "protocol_version", Integer.valueOf(u0Var.g0()));
                }
                J(c6, 1, "platform", u0Var.s1());
                if (u0Var.B1()) {
                    J(c6, 1, "gmp_version", Long.valueOf(u0Var.G()));
                }
                if (u0Var.H()) {
                    J(c6, 1, "uploading_gmp_version", Long.valueOf(u0Var.I()));
                }
                if (u0Var.p0()) {
                    J(c6, 1, "dynamite_version", Long.valueOf(u0Var.q0()));
                }
                if (u0Var.a0()) {
                    J(c6, 1, "config_version", Long.valueOf(u0Var.b0()));
                }
                J(c6, 1, "gmp_app_id", u0Var.S());
                J(c6, 1, "admob_app_id", u0Var.o0());
                J(c6, 1, "app_id", u0Var.z1());
                J(c6, 1, "app_version", u0Var.A1());
                if (u0Var.X()) {
                    J(c6, 1, "app_version_major", Integer.valueOf(u0Var.Y()));
                }
                J(c6, 1, "firebase_instance_id", u0Var.W());
                if (u0Var.N()) {
                    J(c6, 1, "dev_cert_hash", Long.valueOf(u0Var.O()));
                }
                J(c6, 1, "app_store", u0Var.y1());
                if (u0Var.V0()) {
                    J(c6, 1, "upload_timestamp_millis", Long.valueOf(u0Var.W0()));
                }
                if (u0Var.b1()) {
                    J(c6, 1, "start_timestamp_millis", Long.valueOf(u0Var.c1()));
                }
                if (u0Var.h1()) {
                    J(c6, 1, "end_timestamp_millis", Long.valueOf(u0Var.i1()));
                }
                if (u0Var.m1()) {
                    J(c6, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(u0Var.n1()));
                }
                if (u0Var.p1()) {
                    J(c6, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(u0Var.q1()));
                }
                J(c6, 1, "app_instance_id", u0Var.M());
                J(c6, 1, "resettable_device_id", u0Var.J());
                J(c6, 1, "device_id", u0Var.Z());
                J(c6, 1, "ds_id", u0Var.e0());
                if (u0Var.K()) {
                    J(c6, 1, "limited_ad_tracking", Boolean.valueOf(u0Var.L()));
                }
                J(c6, 1, "os_version", u0Var.t1());
                J(c6, 1, "device_model", u0Var.u1());
                J(c6, 1, "user_default_language", u0Var.v1());
                if (u0Var.w1()) {
                    J(c6, 1, "time_zone_offset_minutes", Integer.valueOf(u0Var.x1()));
                }
                if (u0Var.P()) {
                    J(c6, 1, "bundle_sequential_index", Integer.valueOf(u0Var.Q()));
                }
                if (u0Var.T()) {
                    J(c6, 1, "service_upload", Boolean.valueOf(u0Var.U()));
                }
                J(c6, 1, "health_monitor", u0Var.R());
                if (!r().x(null, m.M0) && u0Var.c0() && u0Var.d0() != 0) {
                    J(c6, 1, "android_id", Long.valueOf(u0Var.d0()));
                }
                if (u0Var.f0()) {
                    J(c6, 1, "retry_counter", Integer.valueOf(u0Var.n0()));
                }
                n1.q3<n1.y0> I0 = u0Var.I0();
                if (I0 != null) {
                    for (n1.y0 y0Var : I0) {
                        if (y0Var != null) {
                            I(c6, 2);
                            c6.append("user_property {\n");
                            if (y0Var.x()) {
                                l6 = Long.valueOf(y0Var.z());
                            } else {
                                l6 = null;
                            }
                            J(c6, 2, "set_timestamp_millis", l6);
                            J(c6, 2, "name", o().B(y0Var.D()));
                            J(c6, 2, "string_value", y0Var.G());
                            if (y0Var.H()) {
                                l7 = Long.valueOf(y0Var.I());
                            } else {
                                l7 = null;
                            }
                            J(c6, 2, "int_value", l7);
                            if (y0Var.J()) {
                                d2 = Double.valueOf(y0Var.K());
                            } else {
                                d2 = null;
                            }
                            J(c6, 2, "double_value", d2);
                            I(c6, 2);
                            c6.append("}\n");
                        }
                    }
                }
                n1.q3<n1.o0> V = u0Var.V();
                if (V != null) {
                    for (n1.o0 o0Var : V) {
                        if (o0Var != null) {
                            I(c6, 2);
                            c6.append("audience_membership {\n");
                            if (o0Var.x()) {
                                J(c6, 2, "audience_id", Integer.valueOf(o0Var.y()));
                            }
                            if (o0Var.D()) {
                                J(c6, 2, "new_audience", Boolean.valueOf(o0Var.E()));
                            }
                            N(c6, "current_data", o0Var.A());
                            if (o0Var.B()) {
                                N(c6, "previous_data", o0Var.C());
                            }
                            I(c6, 2);
                            c6.append("}\n");
                        }
                    }
                }
                List<n1.q0> w02 = u0Var.w0();
                if (w02 != null) {
                    for (n1.q0 q0Var : w02) {
                        if (q0Var != null) {
                            I(c6, 2);
                            c6.append("event {\n");
                            J(c6, 2, "name", o().w(q0Var.F()));
                            if (q0Var.G()) {
                                J(c6, 2, "timestamp_millis", Long.valueOf(q0Var.H()));
                            }
                            if (q0Var.I()) {
                                J(c6, 2, "previous_timestamp_millis", Long.valueOf(q0Var.J()));
                            }
                            if (q0Var.K()) {
                                J(c6, 2, "count", Integer.valueOf(q0Var.L()));
                            }
                            if (q0Var.D() != 0) {
                                M(c6, 2, (n1.q3) q0Var.u());
                            }
                            I(c6, 2);
                            c6.append("}\n");
                        }
                    }
                }
                I(c6, 1);
                c6.append("}\n");
            }
        }
        c6.append("}\n");
        return c6.toString();
    }

    public final List F(n1.n3 n3Var, List list) {
        int i6;
        ArrayList arrayList = new ArrayList(n3Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                k().f3770j.a(num, "Ignoring negative bit index to be cleared");
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    k().f3770j.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i7 = size2;
            i6 = size;
            size = i7;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i6);
    }

    public final void L(StringBuilder sb, int i6, n1.d0 d0Var) {
        if (d0Var == null) {
            return;
        }
        I(sb, i6);
        sb.append("filter {\n");
        if (d0Var.z()) {
            J(sb, i6, "complement", Boolean.valueOf(d0Var.A()));
        }
        if (d0Var.B()) {
            J(sb, i6, "param_name", o().A(d0Var.C()));
        }
        if (d0Var.v()) {
            int i7 = i6 + 1;
            n1.g0 w5 = d0Var.w();
            if (w5 != null) {
                I(sb, i7);
                sb.append("string_filter");
                sb.append(" {\n");
                if (w5.u()) {
                    J(sb, i7, "match_type", c.b.e(w5.v()));
                }
                if (w5.w()) {
                    J(sb, i7, "expression", w5.x());
                }
                if (w5.y()) {
                    J(sb, i7, "case_sensitive", Boolean.valueOf(w5.z()));
                }
                if (w5.B() > 0) {
                    I(sb, i7 + 1);
                    sb.append("expression_list {\n");
                    for (String str : w5.A()) {
                        I(sb, i7 + 2);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                I(sb, i7);
                sb.append("}\n");
            }
        }
        if (d0Var.x()) {
            K(sb, i6 + 1, "number_filter", d0Var.y());
        }
        I(sb, i6);
        sb.append("}\n");
    }

    public final void M(StringBuilder sb, int i6, n1.q3 q3Var) {
        Long l6;
        String str;
        String str2;
        Long l7;
        if (q3Var == null) {
            return;
        }
        int i7 = i6 + 1;
        Iterator<E> it = q3Var.iterator();
        while (it.hasNext()) {
            n1.s0 s0Var = (n1.s0) it.next();
            if (s0Var != null) {
                I(sb, i7);
                sb.append("param {\n");
                n1.b7.b();
                Double d2 = null;
                if (r().x(null, m.E0)) {
                    if (s0Var.z()) {
                        str = o().A(s0Var.B());
                    } else {
                        str = null;
                    }
                    J(sb, i7, "name", str);
                    if (s0Var.F()) {
                        str2 = s0Var.G();
                    } else {
                        str2 = null;
                    }
                    J(sb, i7, "string_value", str2);
                    if (s0Var.I()) {
                        l7 = Long.valueOf(s0Var.J());
                    } else {
                        l7 = null;
                    }
                    J(sb, i7, "int_value", l7);
                    if (s0Var.K()) {
                        d2 = Double.valueOf(s0Var.L());
                    }
                    J(sb, i7, "double_value", d2);
                    if (s0Var.N() > 0) {
                        M(sb, i7, s0Var.M());
                    }
                } else {
                    J(sb, i7, "name", o().A(s0Var.B()));
                    J(sb, i7, "string_value", s0Var.G());
                    if (s0Var.I()) {
                        l6 = Long.valueOf(s0Var.J());
                    } else {
                        l6 = null;
                    }
                    J(sb, i7, "int_value", l6);
                    if (s0Var.K()) {
                        d2 = Double.valueOf(s0Var.L());
                    }
                    J(sb, i7, "double_value", d2);
                }
                I(sb, i7);
                sb.append("}\n");
            }
        }
    }

    public final void O(q0.a aVar, String str, Object obj) {
        List<n1.s0> n6 = aVar.n();
        int i6 = 0;
        while (true) {
            if (i6 < n6.size()) {
                if (str.equals(n6.get(i6).B())) {
                    break;
                }
                i6++;
            } else {
                i6 = -1;
                break;
            }
        }
        s0.a O = n1.s0.O();
        O.p(str);
        if (obj instanceof Long) {
            O.o(((Long) obj).longValue());
        } else if (obj instanceof String) {
            O.q((String) obj);
        } else if (obj instanceof Double) {
            O.n(((Double) obj).doubleValue());
        } else {
            n1.b7.b();
            if (r().x(null, m.G0) && (obj instanceof Bundle[])) {
                ArrayList E = E((Bundle[]) obj);
                if (O.f2875c) {
                    O.k();
                    O.f2875c = false;
                }
                n1.s0.x((n1.s0) O.f2874b, E);
            }
        }
        if (i6 >= 0) {
            if (aVar.f2875c) {
                aVar.k();
                aVar.f2875c = false;
            }
            n1.q0.z((n1.q0) aVar.f2874b, i6, (n1.s0) O.m());
            return;
        }
        aVar.p(O);
    }

    public final boolean P(long j6, long j7) {
        if (j6 != 0 && j7 > 0) {
            ((u1.a) j()).getClass();
            if (Math.abs(System.currentTimeMillis() - j6) <= j7) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [android.os.Bundle[], java.io.Serializable] */
    public final Serializable S(n1.q0 q0Var, String str) {
        n1.s0 G = G(q0Var, str);
        if (G != null) {
            if (G.F()) {
                return G.G();
            }
            if (G.I()) {
                return Long.valueOf(G.J());
            }
            if (G.K()) {
                return Double.valueOf(G.L());
            }
            n1.b7.b();
            if (r().x(null, m.G0) && G.N() > 0) {
                n1.q3<n1.s0> M = G.M();
                ArrayList arrayList = new ArrayList();
                for (n1.s0 s0Var : M) {
                    if (s0Var != null) {
                        Bundle bundle = new Bundle();
                        for (n1.s0 s0Var2 : s0Var.M()) {
                            if (s0Var2.F()) {
                                bundle.putString(s0Var2.B(), s0Var2.G());
                            } else if (s0Var2.I()) {
                                bundle.putLong(s0Var2.B(), s0Var2.J());
                            } else if (s0Var2.K()) {
                                bundle.putDouble(s0Var2.B(), s0Var2.L());
                            }
                        }
                        if (!bundle.isEmpty()) {
                            arrayList.add(bundle);
                        }
                    }
                }
                return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
            }
        }
        return null;
    }

    public final byte[] T(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            k().f3767g.a(e, "Failed to ungzip content");
            throw e;
        }
    }

    public final byte[] U(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            k().f3767g.a(e, "Failed to gzip content");
            throw e;
        }
    }

    public final ArrayList V() {
        Map<String, String> a6;
        Context context = this.f4045c.f3994i.f3776a;
        List<f3<?>> list = m.f3711a;
        n1.d1 b6 = n1.d1.b(context.getContentResolver(), n1.l1.a());
        if (b6 == null) {
            a6 = Collections.emptyMap();
        } else {
            a6 = b6.a();
        }
        if (a6 == null || a6.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = m.P.a(null).intValue();
        for (Map.Entry<String, String> entry : a6.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            k().f3770j.a(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    k().f3770j.a(e, "Experiment ID NumberFormatException");
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    @Override // p1.w6
    public final boolean u() {
        return false;
    }

    public final long y(byte[] bArr) {
        p().n();
        MessageDigest x02 = c7.x0();
        if (x02 == null) {
            k().f3767g.b("Failed to get MD5");
            return 0L;
        }
        return c7.y(x02.digest(bArr));
    }

    public final <T extends Parcelable> T z(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (b.a unused) {
            k().f3767g.b("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }
}
