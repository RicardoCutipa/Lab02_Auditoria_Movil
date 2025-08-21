package p1;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.boost_multidex.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import n1.s8;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class c7 extends x4 {

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f3477h = {"firebase_", "google_", "ga_"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f3478i = {"_err"};

    /* renamed from: d  reason: collision with root package name */
    public SecureRandom f3479d;
    public final AtomicLong e;

    /* renamed from: f  reason: collision with root package name */
    public int f3480f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f3481g;

    public c7(m4 m4Var) {
        super(m4Var);
        this.f3481g = null;
        this.e = new AtomicLong(0L);
    }

    public static Bundle C(List<y6> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (y6 y6Var : list) {
            String str = y6Var.e;
            if (str != null) {
                bundle.putString(y6Var.f4071b, str);
            } else {
                Long l6 = y6Var.f4073d;
                if (l6 != null) {
                    bundle.putLong(y6Var.f4071b, l6.longValue());
                } else {
                    Double d2 = y6Var.f4075g;
                    if (d2 != null) {
                        bundle.putDouble(y6Var.f4071b, d2.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    public static String E(int i6, String str, boolean z5) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) > i6) {
            if (!z5) {
                return null;
            }
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i6))).concat("...");
        }
        return str;
    }

    public static void H(Bundle bundle, int i6, String str, Object obj) {
        if (j0(i6, bundle)) {
            bundle.putString("_ev", E(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static boolean T(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (!"android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) && !"https://www.google.com".equals(stringExtra) && !"android-app://com.google.appcrawler".equals(stringExtra)) {
            return false;
        }
        return true;
    }

    public static boolean U(Object obj) {
        if (!(obj instanceof Parcelable[]) && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
            return false;
        }
        return true;
    }

    public static boolean V(String str) {
        a1.n.d(str);
        if (str.charAt(0) == '_' && !str.equals("_ep")) {
            return false;
        }
        return true;
    }

    public static boolean a0(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            if (!str.equals(str2)) {
                return true;
            }
            return false;
        } else if (isEmpty && isEmpty2) {
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                if (!str3.equals(str4)) {
                    return true;
                }
                return false;
            } else if (!TextUtils.isEmpty(str4)) {
                return true;
            } else {
                return false;
            }
        } else if (!isEmpty && isEmpty2) {
            if (TextUtils.isEmpty(str4)) {
                return false;
            }
            if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
                return true;
            }
            return false;
        } else if (TextUtils.isEmpty(str3) || !str3.equals(str4)) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean b0(String str, String[] strArr) {
        a1.n.g(strArr);
        for (String str2 : strArr) {
            if (q0(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] d0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static boolean f0(Context context) {
        ServiceInfo serviceInfo;
        ServiceInfo serviceInfo2;
        a1.n.g(context);
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (serviceInfo2 = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                    if (serviceInfo2.enabled) {
                        return true;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        }
        try {
            PackageManager packageManager2 = context.getPackageManager();
            if (packageManager2 != null && (serviceInfo = packageManager2.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return false;
    }

    public static ArrayList<Bundle> i0(List<n7> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (n7 n7Var : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", n7Var.f3829a);
            bundle.putString("origin", n7Var.f3830b);
            bundle.putLong("creation_timestamp", n7Var.f3832d);
            bundle.putString("name", n7Var.f3831c.f4071b);
            u1.a.K(bundle, n7Var.f3831c.h());
            bundle.putBoolean("active", n7Var.e);
            String str = n7Var.f3833f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            k kVar = n7Var.f3834g;
            if (kVar != null) {
                bundle.putString("timed_out_event_name", kVar.f3670a);
                j jVar = n7Var.f3834g.f3671b;
                if (jVar != null) {
                    bundle.putBundle("timed_out_event_params", jVar.h());
                }
            }
            bundle.putLong("trigger_timeout", n7Var.f3835h);
            k kVar2 = n7Var.f3836i;
            if (kVar2 != null) {
                bundle.putString("triggered_event_name", kVar2.f3670a);
                j jVar2 = n7Var.f3836i.f3671b;
                if (jVar2 != null) {
                    bundle.putBundle("triggered_event_params", jVar2.h());
                }
            }
            bundle.putLong("triggered_timestamp", n7Var.f3831c.f4072c);
            bundle.putLong("time_to_live", n7Var.f3837j);
            k kVar3 = n7Var.f3838k;
            if (kVar3 != null) {
                bundle.putString("expired_event_name", kVar3.f3670a);
                j jVar3 = n7Var.f3838k.f3671b;
                if (jVar3 != null) {
                    bundle.putBundle("expired_event_params", jVar3.h());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean j0(int i6, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i6);
        return true;
    }

    public static Bundle[] m0(Object obj) {
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            return (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        } else if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
        } else {
            return null;
        }
    }

    public static boolean q0(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static boolean s0(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("_")) {
            return true;
        }
        return false;
    }

    public static long x(j jVar) {
        long j6 = 0;
        if (jVar == null) {
            return 0L;
        }
        for (String str : jVar.f3637a.keySet()) {
            Object obj = jVar.f3637a.get(str);
            if (obj instanceof Parcelable[]) {
                j6 += ((Parcelable[]) obj).length;
            }
        }
        return j6;
    }

    public static MessageDigest x0() {
        MessageDigest messageDigest;
        for (int i6 = 0; i6 < 2; i6++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static long y(byte[] bArr) {
        boolean z5;
        a1.n.g(bArr);
        int i6 = 0;
        if (bArr.length > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            long j6 = 0;
            for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
                j6 += (bArr[length] & 255) << i6;
                i6 += 8;
            }
            return j6;
        }
        throw new IllegalStateException();
    }

    public final Bundle A(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object e02 = e0(bundle.get(str), str);
                if (e02 == null) {
                    k().f3772l.a(o().A(str), "Param value can't be null");
                } else {
                    J(bundle2, str, e02);
                }
            }
        }
        return bundle2;
    }

    public final String A0() {
        byte[] bArr = new byte[16];
        v0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Bundle B(String str, String str2, Bundle bundle, List<String> list, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        Set<String> keySet;
        int i6;
        int i7;
        Bundle bundle2;
        String str3;
        String str4;
        c7 c7Var = this;
        n1.b7.b();
        String str5 = null;
        if (r().x(null, m.I0)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            z8 = b0(str2, u1.a.f4475m);
        } else {
            z8 = z6;
        }
        if (bundle != null) {
            Bundle bundle3 = new Bundle(bundle);
            int y5 = r().y();
            if (r().x(str, m.f3714b0)) {
                keySet = new TreeSet<>(bundle.keySet());
            } else {
                keySet = bundle.keySet();
            }
            int i8 = 0;
            for (String str6 : keySet) {
                if (list != null && list.contains(str6)) {
                    i6 = 0;
                } else {
                    if (z5) {
                        i6 = c7Var.u0(str6);
                    } else {
                        i6 = 0;
                    }
                    if (i6 == 0) {
                        i6 = c7Var.w0(str6);
                    }
                }
                if (i6 != 0) {
                    if (i6 == 3) {
                        str4 = str6;
                    } else {
                        str4 = str5;
                    }
                    H(bundle3, i6, str6, str4);
                    bundle3.remove(str6);
                    i7 = y5;
                    bundle2 = bundle3;
                } else {
                    i7 = y5;
                    bundle2 = bundle3;
                    int w5 = w(str, str2, str6, bundle.get(str6), bundle3, list, z5, z8);
                    if (z7 && w5 == 17) {
                        H(bundle2, w5, str6, Boolean.FALSE);
                    } else if (w5 != 0 && !"_ev".equals(str6)) {
                        if (w5 == 21) {
                            str3 = str2;
                        } else {
                            str3 = str6;
                        }
                        H(bundle2, w5, str3, bundle.get(str6));
                        bundle2.remove(str6);
                    }
                    if (V(str6)) {
                        int i9 = i8 + 1;
                        if (i9 > i7) {
                            StringBuilder sb = new StringBuilder(48);
                            sb.append("Event can't contain more than ");
                            sb.append(i7);
                            sb.append(" params");
                            k().f3769i.c(sb.toString(), o().w(str2), o().v(bundle));
                            j0(5, bundle2);
                            bundle2.remove(str6);
                        }
                        i8 = i9;
                    }
                }
                bundle3 = bundle2;
                y5 = i7;
                str5 = null;
                c7Var = this;
            }
            return bundle3;
        }
        return null;
    }

    public final Object D(int i6, Object obj, boolean z5, boolean z6) {
        Parcelable[] parcelableArr;
        long j6;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).intValue());
            }
            if (obj instanceof Byte) {
                return Long.valueOf(((Byte) obj).byteValue());
            }
            if (obj instanceof Short) {
                return Long.valueOf(((Short) obj).shortValue());
            }
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    j6 = 1;
                } else {
                    j6 = 0;
                }
                return Long.valueOf(j6);
            } else if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).doubleValue());
            } else {
                if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                    if (!n1.b7.b() || !r().x(null, m.H0) || !r().x(null, m.G0) || !z6 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Parcelable parcelable : (Parcelable[]) obj) {
                        if (parcelable instanceof Bundle) {
                            Bundle A = A((Bundle) parcelable);
                            if (!A.isEmpty()) {
                                arrayList.add(A);
                            }
                        }
                    }
                    return arrayList.toArray(new Bundle[arrayList.size()]);
                }
                return E(i6, String.valueOf(obj), z5);
            }
        }
        return obj;
    }

    public final k F(String str, String str2, Bundle bundle, String str3, long j6) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (h0(str2) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putString("_o", str3);
            return new k(str2, new j(A(B(str, str2, bundle2, Collections.singletonList("_o"), false, false))), str3, j6);
        }
        k().f3767g.a(o().B(str2), "Invalid conditional property event name");
        throw new IllegalArgumentException();
    }

    public final void G(int i6, String str, String str2, int i7) {
        Bundle bundle = new Bundle();
        j0(i6, bundle);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            bundle.putString(str, str2);
        }
        if (i6 == 6 || i6 == 7 || i6 == 2) {
            bundle.putLong("_el", i7);
        }
        ((m4) this.f98b).getClass();
        ((m4) this.f98b).n().D("auto", "_err", bundle);
    }

    public final void I(Bundle bundle, long j6) {
        long j7 = bundle.getLong("_et");
        if (j7 != 0) {
            k().f3770j.a(Long.valueOf(j7), "Params already contained engagement");
        }
        bundle.putLong("_et", j6 + j7);
    }

    public final void J(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else {
            String str2 = null;
            if (n1.b7.b() && r().x(null, m.H0) && r().x(null, m.G0) && (obj instanceof Bundle[])) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                if (obj != null) {
                    str2 = obj.getClass().getSimpleName();
                }
                k().f3772l.c("Not putting event parameter. Invalid value type. name, type", o().A(str), str2);
            }
        }
    }

    public final void K(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z5) {
        int y5;
        int i6;
        String str4;
        int i7;
        int w5;
        String sb;
        int i8;
        String str5;
        if (bundle == null) {
            return;
        }
        String str6 = null;
        boolean x5 = r().x(null, m.I0);
        if (x5) {
            y5 = 0;
        } else {
            y5 = r().y();
        }
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i9 = 0;
        while (it.hasNext()) {
            String str7 = (String) it.next();
            if (list != null && list.contains(str7)) {
                i6 = 0;
            } else {
                if (z5) {
                    i6 = u0(str7);
                } else {
                    i6 = 0;
                }
                if (i6 == 0) {
                    i6 = w0(str7);
                }
            }
            if (i6 != 0) {
                if (i6 == 3) {
                    str5 = str7;
                } else {
                    str5 = str6;
                }
                H(bundle, i6, str7, str5);
                bundle.remove(str7);
                i7 = y5;
            } else {
                if (U(bundle.get(str7))) {
                    k().f3772l.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str7);
                    w5 = 22;
                    str4 = str7;
                    i7 = y5;
                } else {
                    str4 = str7;
                    i7 = y5;
                    w5 = w(str, str2, str7, bundle.get(str7), bundle, list, z5, false);
                }
                if (w5 != 0 && !"_ev".equals(str4)) {
                    H(bundle, w5, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (V(str4) && (!x5 || !b0(str4, c1.a.f368q))) {
                    int i10 = i9 + 1;
                    if (i10 > i7) {
                        if (x5) {
                            sb = "Item cannot contain custom parameters";
                        } else {
                            StringBuilder sb2 = new StringBuilder(63);
                            sb2.append("Child bundles can't contain more than ");
                            sb2.append(i7);
                            sb2.append(" custom params");
                            sb = sb2.toString();
                        }
                        k().f3769i.c(sb, o().w(str2), o().v(bundle));
                        if (x5) {
                            i8 = 23;
                        } else {
                            i8 = 5;
                        }
                        j0(i8, bundle);
                        bundle.remove(str4);
                    }
                    i9 = i10;
                }
            }
            y5 = i7;
            str6 = null;
        }
    }

    public final void L(String str, za zaVar) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning string value to wrapper");
        }
    }

    public final void M(za zaVar, int i6) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i6);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning int value to wrapper");
        }
    }

    public final void N(za zaVar, long j6) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j6);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning long value to wrapper");
        }
    }

    public final void O(za zaVar, Bundle bundle) {
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning bundle value to wrapper");
        }
    }

    public final void P(za zaVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning bundle list to wrapper");
        }
    }

    public final void Q(za zaVar, boolean z5) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z5);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning boolean value to wrapper");
        }
    }

    public final void R(za zaVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            ((m4) this.f98b).k().f3770j.a(e, "Error returning byte array to wrapper");
        }
    }

    public final boolean S(int i6, String str, String str2) {
        if (str2 == null) {
            k().f3769i.a(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.codePointCount(0, str2.length()) > i6) {
            k().f3769i.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i6), str2);
            return false;
        } else {
            return true;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public final boolean W(String str, double d2) {
        try {
            SharedPreferences.Editor edit = l().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong(Constants.KEY_TIME_STAMP, Double.doubleToRawLongBits(d2));
            return edit.commit();
        } catch (Exception e) {
            k().f3767g.a(e, "Failed to persist Deferred Deep Link. exception");
            return false;
        }
    }

    public final boolean X(String str, String str2) {
        if (str2 == null) {
            k().f3769i.a(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.length() == 0) {
            k().f3769i.a(str, "Name is required and can't be empty. Type");
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                k().f3769i.c("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                    k().f3769i.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
                charCount += Character.charCount(codePointAt2);
            }
            return true;
        }
    }

    public final boolean Y(String str, String str2, int i6, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) > i6) {
                k().f3772l.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean Z(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            a1.n.g(str);
            if (!str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                if (TextUtils.isEmpty(((m4) this.f98b).f3777b)) {
                    k().f3769i.a(m3.x(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                }
                return false;
            }
            return true;
        }
        s8.b();
        if (!r().x(null, m.f3739o0) || TextUtils.isEmpty(str3)) {
            if (!TextUtils.isEmpty(str2)) {
                a1.n.g(str2);
                if (!str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    k().f3769i.a(m3.x(str2), "Invalid admob_app_id. Analytics disabled.");
                    return false;
                }
                return true;
            }
            if (TextUtils.isEmpty(((m4) this.f98b).f3777b)) {
                k().f3769i.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        return true;
    }

    public final boolean c0(String str, String[] strArr, String str2) {
        boolean z5;
        if (str2 == null) {
            k().f3769i.a(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr2 = f3477h;
        int i6 = 0;
        while (true) {
            if (i6 < 3) {
                if (str2.startsWith(strArr2[i6])) {
                    z5 = true;
                    break;
                }
                i6++;
            } else {
                z5 = false;
                break;
            }
        }
        if (z5) {
            k().f3769i.c("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        } else if (strArr == null || !b0(str2, strArr)) {
            return true;
        } else {
            k().f3769i.c("Name is reserved. Type, name", str, str2);
            return false;
        }
    }

    public final Object e0(Object obj, String str) {
        int i6 = 256;
        if ("_ev".equals(str)) {
            return D(256, obj, true, true);
        }
        if (!s0(str)) {
            i6 = 100;
        }
        return D(i6, obj, false, true);
    }

    public final int g0(Object obj, String str) {
        boolean Y;
        if ("_ldl".equals(str)) {
            Y = Y("user property referrer", str, z0(str), obj);
        } else {
            Y = Y("user property", str, z0(str), obj);
        }
        if (Y) {
            return 0;
        }
        return 7;
    }

    public final int h0(String str) {
        if (!l0("event", str)) {
            return 2;
        }
        if (!c0("event", u1.a.f4473k, str)) {
            return 13;
        }
        if (!S(40, "event", str)) {
            return 2;
        }
        return 0;
    }

    public final boolean k0(String str, int i6, Object obj) {
        int size;
        if (obj instanceof Parcelable[]) {
            size = ((Parcelable[]) obj).length;
        } else if (obj instanceof ArrayList) {
            size = ((ArrayList) obj).size();
        } else {
            return true;
        }
        if (size > i6) {
            k().f3772l.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str, Integer.valueOf(size));
            return false;
        }
        return true;
    }

    public final boolean l0(String str, String str2) {
        if (str2 == null) {
            k().f3769i.a(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.length() == 0) {
            k().f3769i.a(str, "Name is required and can't be empty. Type");
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt) && codePointAt != 95) {
                k().f3769i.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                    k().f3769i.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
                charCount += Character.charCount(codePointAt2);
            }
            return true;
        }
    }

    public final int n0(String str) {
        if (!l0("user property", str)) {
            return 6;
        }
        if (!c0("user property", c1.a.f369r, str)) {
            return 15;
        }
        if (!S(24, "user property", str)) {
            return 6;
        }
        return 0;
    }

    public final Object o0(Object obj, String str) {
        if ("_ldl".equals(str)) {
            return D(z0(str), obj, true, false);
        }
        return D(z0(str), obj, false, false);
    }

    public final boolean p0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b6 = g1.c.a(context).b(str, 64);
            if (b6 != null && (signatureArr = b6.signatures) != null && signatureArr.length > 0) {
                return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            k().f3767g.a(e, "Package name not found");
            return true;
        } catch (CertificateException e6) {
            k().f3767g.a(e6, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean r0(String str) {
        n();
        if (g1.c.a(l()).f1484a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        k().f3774n.a(str, "Permission not granted");
        return false;
    }

    public final long t0() {
        long andIncrement;
        long j6;
        if (this.e.get() == 0) {
            synchronized (this.e) {
                long nanoTime = System.nanoTime();
                ((u1.a) j()).getClass();
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i6 = this.f3480f + 1;
                this.f3480f = i6;
                j6 = nextLong + i6;
            }
            return j6;
        }
        synchronized (this.e) {
            this.e.compareAndSet(-1L, 1L);
            andIncrement = this.e.getAndIncrement();
        }
        return andIncrement;
    }

    @Override // p1.x4
    public final boolean u() {
        return true;
    }

    public final int u0(String str) {
        if (!X("event param", str)) {
            return 3;
        }
        if (!c0("event param", null, str)) {
            return 14;
        }
        if (!S(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final void v() {
        n();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                k().f3770j.b("Utils falling back to Random for random id");
            }
        }
        this.e.set(nextLong);
    }

    public final SecureRandom v0() {
        n();
        if (this.f3479d == null) {
            this.f3479d = new SecureRandom();
        }
        return this.f3479d;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int w(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Object r21, android.os.Bundle r22, java.util.List<java.lang.String> r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c7.w(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final int w0(String str) {
        if (!l0("event param", str)) {
            return 3;
        }
        if (!c0("event param", null, str)) {
            return 14;
        }
        if (!S(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final int y0() {
        if (this.f3481g == null) {
            x0.f fVar = x0.f.f4649b;
            Context l6 = l();
            fVar.getClass();
            boolean z5 = x0.i.f4650a;
            int i6 = 0;
            try {
                i6 = l6.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f3481g = Integer.valueOf(i6 / 1000);
        }
        return this.f3481g.intValue();
    }

    public final Bundle z(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str = uri.getQueryParameter("utm_campaign");
                str2 = uri.getQueryParameter("utm_source");
                str3 = uri.getQueryParameter("utm_medium");
                str4 = uri.getQueryParameter("gclid");
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("campaign", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("source", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("medium", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("gclid", str4);
            }
            String queryParameter = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("term", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("content", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("aclid", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("cp1", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("anid", queryParameter5);
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            k().f3770j.a(e, "Install referrer url isn't a hierarchical URI");
            return null;
        }
    }

    public final int z0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        if (r().x(null, m.f3733l0) && "_lgclid".equals(str)) {
            return 100;
        }
        return 36;
    }
}
