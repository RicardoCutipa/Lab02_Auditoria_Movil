package u1;

import a2.f;
import a2.t;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.remoteconfig.internal.a;
import com.nemo.vidmate.MyApplication;
import java.io.File;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import l0.h;
import n1.j1;
import n1.n1;
import n1.o2;
import n1.p3;
import n1.w1;
import org.json.JSONException;
import org.json.JSONObject;
import p1.m3;
import s1.g;
import s1.k;
import s2.f;
/* compiled from: DataCollectionDefaultChange.java */
/* loaded from: classes.dex */
public class a implements f, e1.c, s1.a, w1, u3.b, h, n3.e, p1.b, g, f.a, z2.c {

    /* renamed from: o  reason: collision with root package name */
    public static l1.d f4477o;

    /* renamed from: r  reason: collision with root package name */
    public static o3.e f4480r;

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f4464a = new int[0];

    /* renamed from: b  reason: collision with root package name */
    public static final Object[] f4465b = new Object[0];

    /* renamed from: c  reason: collision with root package name */
    public static final a f4466c = new a();

    /* renamed from: d  reason: collision with root package name */
    public static final a f4467d = new a();
    public static final a e = new a();

    /* renamed from: f  reason: collision with root package name */
    public static final a f4468f = new a();

    /* renamed from: g  reason: collision with root package name */
    public static final a f4469g = new a();

    /* renamed from: h  reason: collision with root package name */
    public static final a f4470h = new a();

    /* renamed from: i  reason: collision with root package name */
    public static final a f4471i = new a();

    /* renamed from: j  reason: collision with root package name */
    public static final a f4472j = new a();

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f4473k = {"app_background", "app_clear_data", "app_exception", "app_remove", "app_upgrade", "app_install", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "user_engagement", "ad_exposure", "adunit_exposure", "ad_query", "ad_activeview", "ad_impression", "ad_click", "ad_reward", "screen_view", "ga_extra_parameter", "session_start_with_rollout", "firebase_campaign"};

    /* renamed from: l  reason: collision with root package name */
    public static final String[] f4474l = {"_ab", "_cd", "_ae", "_ui", "_ug", "_in", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_e", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "_ar", "_vs", "_ep", "_ssr", "_cmp"};

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f4475m = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    /* renamed from: n  reason: collision with root package name */
    public static final byte[] f4476n = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: p  reason: collision with root package name */
    public static final a f4478p = new a();

    /* renamed from: q  reason: collision with root package name */
    public static final a f4479q = new a();

    /* renamed from: s  reason: collision with root package name */
    public static final Object[] f4481s = new Object[0];

    /* renamed from: t  reason: collision with root package name */
    public static final a f4482t = new a();

    public static void A(Parcel parcel, int i6, Parcelable parcelable, int i7) {
        if (parcelable == null) {
            return;
        }
        int D = D(parcel, i6);
        parcelable.writeToParcel(parcel, i7);
        P(parcel, D);
    }

    public static void B(Parcel parcel, int i6, String str) {
        if (str == null) {
            return;
        }
        int D = D(parcel, i6);
        parcel.writeString(str);
        P(parcel, D);
    }

    public static void C(Parcel parcel, int i6, Parcelable[] parcelableArr, int i7) {
        if (parcelableArr == null) {
            return;
        }
        int D = D(parcel, i6);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                L(parcel, parcelable, i7);
            }
        }
        P(parcel, D);
    }

    public static int D(Parcel parcel, int i6) {
        parcel.writeInt(i6 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static long E(long j6) {
        return (-(j6 & 1)) ^ (j6 >>> 1);
    }

    public static Object F(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), obj2.getClass().getCanonicalName()));
    }

    public static String G(o2 o2Var) {
        StringBuilder sb = new StringBuilder(o2Var.n());
        for (int i6 = 0; i6 < o2Var.n(); i6++) {
            byte h6 = o2Var.h(i6);
            if (h6 != 34) {
                if (h6 != 39) {
                    if (h6 != 92) {
                        switch (h6) {
                            case 7:
                                sb.append("\\a");
                                continue;
                            case 8:
                                sb.append("\\b");
                                continue;
                            case 9:
                                sb.append("\\t");
                                continue;
                            case 10:
                                sb.append("\\n");
                                continue;
                            case 11:
                                sb.append("\\v");
                                continue;
                            case 12:
                                sb.append("\\f");
                                continue;
                            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                                sb.append("\\r");
                                continue;
                            default:
                                if (h6 >= 32 && h6 <= 126) {
                                    sb.append((char) h6);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((h6 >>> 6) & 3) + 48));
                                    sb.append((char) (((h6 >>> 3) & 7) + 48));
                                    sb.append((char) ((h6 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static HashSet H(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder(str.length() + 22);
        sb.append("SELECT * FROM ");
        sb.append(str);
        sb.append(" LIMIT 0");
        Cursor rawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
        try {
            Collections.addAll(hashSet, rawQuery.getColumnNames());
            return hashSet;
        } finally {
            rawQuery.close();
        }
    }

    public static void I(byte b6, byte b7, byte b8, byte b9, char[] cArr, int i6) {
        if (!S(b7)) {
            if ((((b7 + 112) + (b6 << 28)) >> 30) == 0 && !S(b8) && !S(b9)) {
                int i7 = ((b6 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
                cArr[i6] = (char) ((i7 >>> 10) + 55232);
                cArr[i6 + 1] = (char) ((i7 & 1023) + 56320);
                return;
            }
        }
        throw p3.d();
    }

    public static void J(byte b6, byte b7, byte b8, char[] cArr, int i6) {
        if (!S(b7) && ((b6 != -32 || b7 >= -96) && ((b6 != -19 || b7 < -96) && !S(b8)))) {
            cArr[i6] = (char) (((b6 & 15) << 12) | ((b7 & 63) << 6) | (b8 & 63));
            return;
        }
        throw p3.d();
    }

    public static void K(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static void L(Parcel parcel, Parcelable parcelable, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i6);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static void M(m3 m3Var, SQLiteDatabase sQLiteDatabase) {
        if (m3Var != null) {
            File file = new File(sQLiteDatabase.getPath());
            if (!file.setReadable(false, false)) {
                m3Var.f3770j.b("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                m3Var.f3770j.b("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                m3Var.f3770j.b("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                m3Var.f3770j.b("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    public static void N(m3 m3Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean z5;
        String[] split;
        if (m3Var != null) {
            Cursor cursor = null;
            try {
                try {
                    cursor = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                    z5 = cursor.moveToFirst();
                    cursor.close();
                } catch (SQLiteException e6) {
                    m3Var.f3770j.c("Error querying for table", str, e6);
                    if (cursor != null) {
                        cursor.close();
                    }
                    z5 = false;
                }
                if (!z5) {
                    sQLiteDatabase.execSQL(str2);
                }
                try {
                    HashSet H = H(sQLiteDatabase, str);
                    for (String str4 : str3.split(",")) {
                        if (!H.remove(str4)) {
                            StringBuilder sb = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                            sb.append("Table ");
                            sb.append(str);
                            sb.append(" is missing required column: ");
                            sb.append(str4);
                            throw new SQLiteException(sb.toString());
                        }
                    }
                    if (strArr != null) {
                        for (int i6 = 0; i6 < strArr.length; i6 += 2) {
                            if (!H.remove(strArr[i6])) {
                                sQLiteDatabase.execSQL(strArr[i6 + 1]);
                            }
                        }
                    }
                    if (!H.isEmpty()) {
                        m3Var.f3770j.c("Table has extra columns. table, columns", str, TextUtils.join(", ", H));
                        return;
                    }
                    return;
                } catch (SQLiteException e7) {
                    m3Var.f3767g.a(str, "Failed to verify columns on table that was just created");
                    throw e7;
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    public static boolean O() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void P(Parcel parcel, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(dataPosition - i6);
        parcel.setDataPosition(dataPosition);
    }

    public static void Q(Parcel parcel, int i6, int i7) {
        if (i7 >= 65535) {
            parcel.writeInt(i6 | (-65536));
            parcel.writeInt(i7);
            return;
        }
        parcel.writeInt(i6 | (i7 << 16));
    }

    public static int R(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static boolean S(byte b6) {
        return b6 > -65;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final e3.c i(java.lang.String r9, java.lang.Object[] r10) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.a.i(java.lang.String, java.lang.Object[]):e3.c");
    }

    public static int j(int[] iArr, int i6, int i7) {
        int i8 = i6 - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i7) {
                i9 = i10 + 1;
            } else if (i11 > i7) {
                i8 = i10 - 1;
            } else {
                return i10;
            }
        }
        return ~i9;
    }

    public static void k(Object obj, StringBuilder sb) {
        int lastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(lastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static o3.c l(String str) {
        p3.a aVar;
        y4.f.f(str, "url");
        o3.c cVar = new o3.c();
        cVar.f3210f = str;
        cVar.f3209d = f4471i;
        cVar.e = c1.a.f362k;
        if (f4480r == null) {
            MyApplication myApplication = MyApplication.f1031g;
            y4.f.e(myApplication, "getApp(...)");
            f4480r = new o3.e(myApplication);
        }
        if (f4480r != null) {
            for (Map.Entry entry : new HashMap(o3.e.f3313a).entrySet()) {
                p3.b bVar = cVar.f3206a;
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                Iterator<p3.a> it = bVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        aVar = it.next();
                        if (aVar.f4088a.equals(str2)) {
                            break;
                        }
                    } else {
                        aVar = null;
                        break;
                    }
                }
                if (aVar != null) {
                    aVar.f4089b = str3;
                } else {
                    bVar.add(new p3.a(str2, str3));
                }
            }
        }
        return cVar;
    }

    public static void n(StringBuilder sb, Object obj, HashMap hashMap) {
        if (obj == null) {
            sb.append("null");
        } else if (!obj.getClass().isArray()) {
            try {
                sb.append(obj.toString());
            } catch (Throwable unused) {
                sb.append("[FAILED toString()]");
            }
        } else {
            int i6 = 0;
            if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                sb.append('[');
                int length = zArr.length;
                while (i6 < length) {
                    sb.append(zArr[i6]);
                    if (i6 != length - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                sb.append('[');
                int length2 = bArr.length;
                while (i6 < length2) {
                    sb.append((int) bArr[i6]);
                    if (i6 != length2 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                sb.append('[');
                int length3 = cArr.length;
                while (i6 < length3) {
                    sb.append(cArr[i6]);
                    if (i6 != length3 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                sb.append('[');
                int length4 = sArr.length;
                while (i6 < length4) {
                    sb.append((int) sArr[i6]);
                    if (i6 != length4 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                sb.append('[');
                int length5 = iArr.length;
                while (i6 < length5) {
                    sb.append(iArr[i6]);
                    if (i6 != length5 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                sb.append('[');
                int length6 = jArr.length;
                while (i6 < length6) {
                    sb.append(jArr[i6]);
                    if (i6 != length6 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                sb.append('[');
                int length7 = fArr.length;
                while (i6 < length7) {
                    sb.append(fArr[i6]);
                    if (i6 != length7 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                sb.append('[');
                int length8 = dArr.length;
                while (i6 < length8) {
                    sb.append(dArr[i6]);
                    if (i6 != length8 - 1) {
                        sb.append(", ");
                    }
                    i6++;
                }
                sb.append(']');
            } else {
                Object[] objArr = (Object[]) obj;
                sb.append('[');
                if (!hashMap.containsKey(objArr)) {
                    hashMap.put(objArr, null);
                    int length9 = objArr.length;
                    while (i6 < length9) {
                        n(sb, objArr[i6], hashMap);
                        if (i6 != length9 - 1) {
                            sb.append(", ");
                        }
                        i6++;
                    }
                    hashMap.remove(objArr);
                } else {
                    sb.append("...");
                }
                sb.append(']');
            }
        }
    }

    public static final e3.c o(Object obj, String str) {
        return i(str, new Object[]{obj});
    }

    public static final e3.c p(String str, Object obj, Object obj2) {
        return i(str, new Object[]{obj, obj2});
    }

    public static int q(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        return cursor.getColumnIndexOrThrow("`" + str + "`");
    }

    public static final Class r(c5.c cVar) {
        y4.f.f(cVar, "<this>");
        Class<?> a6 = ((y4.c) cVar).a();
        if (!a6.isPrimitive()) {
            return a6;
        }
        String name = a6.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.class;
                }
                return a6;
            case 104431:
                if (name.equals("int")) {
                    return Integer.class;
                }
                return a6;
            case 3039496:
                if (name.equals("byte")) {
                    return Byte.class;
                }
                return a6;
            case 3052374:
                if (name.equals("char")) {
                    return Character.class;
                }
                return a6;
            case 3327612:
                if (name.equals("long")) {
                    return Long.class;
                }
                return a6;
            case 3625364:
                if (name.equals("void")) {
                    return Void.class;
                }
                return a6;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.class;
                }
                return a6;
            case 97526364:
                if (name.equals("float")) {
                    return Float.class;
                }
                return a6;
            case 109413500:
                if (name.equals("short")) {
                    return Short.class;
                }
                return a6;
            default:
                return a6;
        }
    }

    public static final List t(Object obj) {
        List singletonList = Collections.singletonList(obj);
        y4.f.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static long u(String str) {
        int i6;
        char c6;
        boolean z5;
        try {
            int length = str.length() - 1;
            int i7 = 0;
            boolean z6 = false;
            while (i7 <= length) {
                if (!z6) {
                    i6 = i7;
                } else {
                    i6 = length;
                }
                char charAt = str.charAt(i6);
                if (charAt < ' ') {
                    c6 = 65535;
                } else if (charAt == ' ') {
                    c6 = 0;
                } else {
                    c6 = 1;
                }
                if (c6 <= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z6) {
                    if (!z5) {
                        z6 = true;
                    } else {
                        i7++;
                    }
                } else if (!z5) {
                    break;
                } else {
                    length--;
                }
            }
            return Long.parseLong(str.subSequence(i7, length + 1).toString());
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static boolean v(String str) {
        if (!str.equals("GET") && !str.equals("HEAD")) {
            return true;
        }
        return false;
    }

    public static final Object[] w(Collection collection) {
        y4.f.f(collection, "collection");
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    objArr[i6] = it.next();
                    if (i7 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i8 = ((i7 * 3) + 1) >>> 1;
                        if (i8 <= i7) {
                            if (i7 < 2147483645) {
                                i8 = 2147483645;
                            } else {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i8);
                        y4.f.e(objArr, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        Object[] copyOf = Arrays.copyOf(objArr, i7);
                        y4.f.e(copyOf, "copyOf(...)");
                        return copyOf;
                    }
                    i6 = i7;
                }
            }
        }
        return f4481s;
    }

    public static final Object[] x(Collection collection, Object[] objArr) {
        Object[] objArr2;
        y4.f.f(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i6 = 0;
        if (size == 0) {
            if (objArr.length > 0) {
                objArr[0] = null;
                return objArr;
            }
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length > 0) {
                objArr[0] = null;
                return objArr;
            }
            return objArr;
        }
        if (size <= objArr.length) {
            objArr2 = objArr;
        } else {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            y4.f.d(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr2 = (Object[]) newInstance;
        }
        while (true) {
            int i7 = i6 + 1;
            objArr2[i6] = it.next();
            if (i7 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i8 = ((i7 * 3) + 1) >>> 1;
                if (i8 <= i7) {
                    if (i7 < 2147483645) {
                        i8 = 2147483645;
                    } else {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i8);
                y4.f.e(objArr2, "copyOf(...)");
            } else if (!it.hasNext()) {
                if (objArr2 == objArr) {
                    objArr[i7] = null;
                    return objArr;
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i7);
                y4.f.e(copyOf, "copyOf(...)");
                return copyOf;
            }
            i6 = i7;
        }
    }

    public static void y(Parcel parcel, int i6, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int D = D(parcel, i6);
        parcel.writeBundle(bundle);
        P(parcel, D);
    }

    public static void z(Parcel parcel, int i6, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int D = D(parcel, i6);
        parcel.writeStrongBinder(iBinder);
        P(parcel, D);
    }

    @Override // n1.w1
    public Object a() {
        return j1.a(n1.f2958g);
    }

    @Override // z2.c
    public void b(String... strArr) {
        y4.f.f(strArr, "params");
    }

    @Override // a2.f
    public Object c(t tVar) {
        return TransportRegistrar.lambda$getComponents$0(tVar);
    }

    @Override // z2.c
    public void d(String str) {
    }

    @Override // s2.f.a
    public String e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.targetSdkVersion);
        }
        return "";
    }

    @Override // z2.c
    public void f(Throwable th) {
    }

    @Override // p1.b
    public String g(String str, String str2) {
        return null;
    }

    @Override // p4.a
    public Object get() {
        return new o0.h(Executors.newSingleThreadExecutor());
    }

    @Override // z2.c
    public void h(Context context, boolean z5) {
        y4.f.f(context, "ctx");
    }

    public long m() {
        return System.currentTimeMillis();
    }

    @Override // l0.h
    public void onSchedule(Exception exc) {
    }

    @Override // n3.e
    public o3.g parse(String str) {
        boolean z5;
        o3.g gVar = new o3.g();
        boolean z6 = false;
        if (str != null && str.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    gVar.f3314a = jSONObject.getInt("status");
                }
                if (jSONObject.has("data")) {
                    gVar.f3315b = jSONObject.getString("data");
                }
                if (jSONObject.has("msg")) {
                    jSONObject.getString("msg");
                }
                if (jSONObject.has("noEncrypt")) {
                    if (jSONObject.getInt("noEncrypt") == 1) {
                        z6 = true;
                    }
                    gVar.f3316c = z6;
                }
            } catch (JSONException unused) {
            }
        }
        return gVar;
    }

    public void s(int i6) {
        throw null;
    }

    @Override // s1.a
    public Object then(s1.h hVar) {
        Object obj = j2.b.f1993c;
        return 403;
    }

    @Override // s1.g
    public s1.h then(Object obj) {
        a.C0014a c0014a = (a.C0014a) obj;
        return k.e(null);
    }
}
