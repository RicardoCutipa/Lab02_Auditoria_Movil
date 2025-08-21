package c1;

import a2.f;
import a2.t;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.Registrar;
import com.nemo.vidmate.MyApplication;
import com.tencent.shadow.core.host.EventHandler;
import e5.i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l0.e;
import l1.d;
import n1.i5;
import n1.j5;
import n1.t6;
import n1.u6;
import n1.w1;
import n1.x1;
import n1.y1;
import n3.c;
import o3.g;
import org.json.JSONObject;
import p1.d3;
import p1.f3;
import p1.m;
import s1.h;
import s2.f;
import u3.b;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public class a implements f, s1.a, c, d3, e, b, f.a, EventHandler {

    /* renamed from: a  reason: collision with root package name */
    public static u1.a f353a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f354b;

    /* renamed from: c  reason: collision with root package name */
    public static u1.a f355c;

    /* renamed from: w  reason: collision with root package name */
    public static final /* synthetic */ int f374w = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final char[] f356d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: f  reason: collision with root package name */
    public static final a f357f = new a();

    /* renamed from: g  reason: collision with root package name */
    public static final a f358g = new a();

    /* renamed from: h  reason: collision with root package name */
    public static final a f359h = new a();

    /* renamed from: i  reason: collision with root package name */
    public static final j5 f360i = new j5();

    /* renamed from: j  reason: collision with root package name */
    public static final i5 f361j = new i5();

    /* renamed from: k  reason: collision with root package name */
    public static final a f362k = new a();

    /* renamed from: l  reason: collision with root package name */
    public static final o3.f f363l = new Comparator() { // from class: o3.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            p3.a aVar = (p3.a) obj;
            p3.a aVar2 = (p3.a) obj2;
            if (aVar != null && aVar2 != null) {
                String str = aVar.f4088a;
                String str2 = aVar2.f4088a;
                y4.f.e(str2, "name");
                return str.compareTo(str2);
            }
            return 0;
        }
    };

    /* renamed from: m  reason: collision with root package name */
    public static final a f364m = new a();

    /* renamed from: n  reason: collision with root package name */
    public static final String[] f365n = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};

    /* renamed from: o  reason: collision with root package name */
    public static final String[] f366o = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};

    /* renamed from: p  reason: collision with root package name */
    public static final String[] f367p = {"items"};

    /* renamed from: q  reason: collision with root package name */
    public static final String[] f368q = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    /* renamed from: r  reason: collision with root package name */
    public static final String[] f369r = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* renamed from: s  reason: collision with root package name */
    public static final String[] f370s = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* renamed from: t  reason: collision with root package name */
    public static final a f371t = new a();

    /* renamed from: u  reason: collision with root package name */
    public static final a f372u = new a();

    /* renamed from: v  reason: collision with root package name */
    public static final a f373v = new a();

    /* renamed from: x  reason: collision with root package name */
    public static final a f375x = new a();

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            int blockSize = cipher.getBlockSize();
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            if (length % blockSize != 0) {
                length += blockSize - (length % blockSize);
            }
            byte[] bArr = new byte[length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            cipher.init(1, new SecretKeySpec("rz18efAXUbdiaO7k".getBytes(), "AES"), new IvParameterSpec("rz18efAXUbdiaO7k".getBytes()));
            return Base64.encodeToString(cipher.doFinal(bArr), 2);
        } catch (Exception e6) {
            e6.printStackTrace();
            return null;
        }
    }

    public static void f(AtomicLong atomicLong, long j6) {
        long j7;
        do {
            j7 = atomicLong.get();
            if (j7 == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j7, g(j7, j6)));
    }

    public static long g(long j6, long j7) {
        long j8 = j6 + j7;
        if (j8 < 0) {
            return Long.MAX_VALUE;
        }
        return j8;
    }

    public static String h(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length << 1);
        for (int i6 = 0; i6 < length; i6++) {
            char[] cArr = f356d;
            sb.append(cArr[(bArr[i6] & 240) >>> 4]);
            sb.append(cArr[bArr[i6] & 15]);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(android.content.Context r8, java.lang.String r9) {
        /*
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r8.getPackageName()
            int r0 = r8.checkPermission(r9, r0, r1)
            r3 = 0
            r4 = -1
            if (r0 != r4) goto L15
            goto L38
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 23
            if (r0 < r5) goto L20
            java.lang.String r9 = f.b.d(r9)
            goto L21
        L20:
            r9 = 0
        L21:
            if (r9 != 0) goto L25
            goto L8e
        L25:
            if (r2 != 0) goto L3a
            android.content.pm.PackageManager r2 = r8.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L38
            int r6 = r2.length
            if (r6 > 0) goto L35
            goto L38
        L35:
            r2 = r2[r3]
            goto L3a
        L38:
            r3 = -1
            goto L8e
        L3a:
            int r4 = android.os.Process.myUid()
            java.lang.String r6 = r8.getPackageName()
            r7 = 1
            if (r4 != r1) goto L4d
            boolean r4 = k.b.a(r6, r2)
            if (r4 == 0) goto L4d
            r4 = 1
            goto L4e
        L4d:
            r4 = 0
        L4e:
            if (r4 == 0) goto L7b
            r4 = 29
            if (r0 < r4) goto L6c
            android.app.AppOpsManager r0 = f.c.c(r8)
            int r4 = android.os.Binder.getCallingUid()
            int r2 = f.c.a(r0, r9, r4, r2)
            if (r2 == 0) goto L63
            goto L8a
        L63:
            java.lang.String r8 = f.c.b(r8)
            int r2 = f.c.a(r0, r9, r1, r8)
            goto L8a
        L6c:
            if (r0 < r5) goto L89
            java.lang.Class<android.app.AppOpsManager> r0 = android.app.AppOpsManager.class
            java.lang.Object r8 = f.b.a(r8, r0)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r7 = f.b.c(r8, r9, r2)
            goto L89
        L7b:
            if (r0 < r5) goto L89
            java.lang.Class<android.app.AppOpsManager> r0 = android.app.AppOpsManager.class
            java.lang.Object r8 = f.b.a(r8, r0)
            android.app.AppOpsManager r8 = (android.app.AppOpsManager) r8
            int r7 = f.b.c(r8, r9, r2)
        L89:
            r2 = r7
        L8a:
            if (r2 != 0) goto L8d
            goto L8e
        L8d:
            r3 = -2
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.i(android.content.Context, java.lang.String):int");
    }

    public static final void j(Closeable closeable, Throwable th) {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            if (th != th2) {
                t4.b.f4459a.a(th, th2);
            }
        }
    }

    public static final boolean k(char c6, char c7, boolean z5) {
        if (c6 == c7) {
            return true;
        }
        if (!z5) {
            return false;
        }
        char upperCase = Character.toUpperCase(c6);
        char upperCase2 = Character.toUpperCase(c7);
        if (upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return true;
        }
        return false;
    }

    public static String l() {
        new d(MyApplication.f1031g);
        ConnectivityManager connectivityManager = d.f2248c;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return "Disconnect";
                }
                switch (activeNetworkInfo.getType()) {
                    case 0:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                                return "GPRS";
                            case 2:
                                return "EDGE";
                            case 3:
                                return "UMTS";
                            case 4:
                                return "CDMA";
                            case 5:
                                return "EVDO0";
                            case 6:
                                return "EVDOA";
                            case 7:
                                return "1xRTT";
                            case 8:
                                return "HSDPA";
                            case 9:
                                return "HSUPA";
                            case 10:
                                return "HSPA";
                            case 11:
                                return "IDEN";
                            case 12:
                                return "EVDOB";
                            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                                return "LTE";
                            case Constants.MIN_SDK_VERSION /* 14 */:
                                return "EHRPD";
                            case 15:
                                return "HSPAP";
                            default:
                                return "UNKNOWN";
                        }
                    case 1:
                        return "WIFI";
                    case 6:
                        return "WIMAX";
                    case 7:
                        return "BLUETOOTH";
                    case 8:
                        return "DUMMY";
                    case 9:
                        return "ETHERNET";
                }
            } catch (RuntimeException unused) {
            }
        }
        return "OTHER";
    }

    public static final q4.f m(x4.a aVar) {
        y4.f.f(aVar, "initializer");
        return new q4.f(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void n(android.content.Context r21, java.lang.String r22, int r23, java.lang.String r24, java.lang.String r25, int r26, java.util.List r27, long r28) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.n(android.content.Context, java.lang.String, int, java.lang.String, java.lang.String, int, java.util.List, long):void");
    }

    public static void o(Throwable th) {
        if (!(th instanceof VirtualMachineError)) {
            if (!(th instanceof ThreadDeath)) {
                if (!(th instanceof LinkageError)) {
                    return;
                }
                throw ((LinkageError) th);
            }
            throw ((ThreadDeath) th);
        }
        throw ((VirtualMachineError) th);
    }

    public static Object q(Object obj) {
        ObjectInputStream objectInputStream;
        ObjectOutputStream objectOutputStream;
        try {
            if (obj == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    objectOutputStream.flush();
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    try {
                        Object readObject = objectInputStream.readObject();
                        objectOutputStream.close();
                        objectInputStream.close();
                        return readObject;
                    } catch (Throwable th) {
                        th = th;
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
                objectOutputStream = null;
            }
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public static String r(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str2.length() + str.length());
            for (int i6 = 0; i6 < str.length(); i6++) {
                sb.append(str.charAt(i6));
                if (str2.length() > i6) {
                    sb.append(str2.charAt(i6));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }

    public static String s(String str, String[] strArr, String[] strArr2) {
        boolean equals;
        int min = Math.min(strArr.length, strArr2.length);
        for (int i6 = 0; i6 < min; i6++) {
            String str2 = strArr[i6];
            if (str == null && str2 == null) {
                equals = true;
            } else if (str == null) {
                equals = false;
            } else {
                equals = str.equals(str2);
            }
            if (equals) {
                return strArr2[i6];
            }
        }
        return null;
    }

    public static w1 t(w1 w1Var) {
        if (!(w1Var instanceof x1) && !(w1Var instanceof y1)) {
            if (w1Var instanceof Serializable) {
                return new y1(w1Var);
            }
            return new x1(w1Var);
        }
        return w1Var;
    }

    public static ThreadPoolExecutor u() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new f1.a("firebase-iid-executor"));
    }

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = m.f3711a;
        return Long.valueOf(((t6) u6.f3088b.a()).o());
    }

    @Override // l0.e
    public Object apply(Object obj) {
        return ((String) obj).getBytes();
    }

    @Override // n3.c
    public p3.b b(p3.b bVar) {
        String str;
        y4.f.f(bVar, "params");
        Collections.sort(bVar, f363l);
        String bVar2 = bVar.toString();
        y4.f.e(bVar2, "toString(...)");
        String e6 = k3.e.e(bVar2, "&PM9GikcERfy2yi6f");
        int i6 = p3.c.f4090a;
        p3.a aVar = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(e6.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i7 = 0; i7 < digest.length; i7++) {
                int i8 = digest[i7];
                if (i8 < 0) {
                    i8 += 256;
                }
                if (i8 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i8));
            }
            str = stringBuffer.toString();
        } catch (Exception e7) {
            e7.printStackTrace();
            str = null;
        }
        try {
            Iterator<p3.a> it = bVar.iterator();
            while (it.hasNext()) {
                p3.a next = it.next();
                String str2 = next.f4089b;
                if (str2 != null && next.f4088a != null) {
                    next.f4089b = URLEncoder.encode(str2, "utf-8");
                }
            }
        } catch (UnsupportedEncodingException e8) {
            e8.printStackTrace();
        }
        Iterator<p3.a> it2 = bVar.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            p3.a next2 = it2.next();
            if (next2.f4088a.equals("sign")) {
                aVar = next2;
                break;
            }
        }
        if (aVar == null) {
            bVar.add(new p3.a("sign", str));
        } else {
            aVar.f4089b = str;
        }
        return bVar;
    }

    @Override // a2.f
    public Object c(t tVar) {
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) tVar.a(FirebaseInstanceId.class);
        return new Registrar.a();
    }

    @Override // s2.f.a
    public String e(Context context) {
        return FirebaseCommonRegistrar.a(context);
    }

    @Override // p4.a
    public /* bridge */ /* synthetic */ Object get() {
        return "com.google.android.datatransport.events";
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e0, code lost:
        if (r0 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f4, code lost:
        if (r9 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0200, code lost:
        if (y4.f.a(com.nemo.vidmate.MyApplication.getProcessName(), "com.video.fun.app") == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0202, code lost:
        r9 = o3.e.f3313a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0204, code lost:
        monitor-enter(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0205, code lost:
        r0 = com.nemo.vidmate.MyApplication.f1031g.getSharedPreferences(com.tencent.shadow.core.common.DeviceUuidFactory.PREFS_FILE, 0).edit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0211, code lost:
        if (r10 == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0217, code lost:
        if (r10.length() != 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x021a, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x021c, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x021d, code lost:
        if (r5 != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x021f, code lost:
        r0.putString("did", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0224, code lost:
        if (r1 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x022a, code lost:
        if (r1.length() != 0) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x022d, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x022e, code lost:
        if (r2 != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0230, code lost:
        r0.putString("clientid", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0235, code lost:
        r0.apply();
        android.util.Log.w("CommonParam", "update host clientId=" + r1 + ", did=" + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0256, code lost:
        monitor-exit(r9);
     */
    @Override // com.tencent.shadow.core.host.EventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onCall(java.lang.String r9, java.util.Map r10) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.onCall(java.lang.String, java.util.Map):java.lang.Object");
    }

    public d3.b p(g gVar) {
        if (gVar instanceof g) {
            int i6 = gVar.f3314a;
            if (i6 == 1) {
                String str = gVar.f3315b;
                boolean z5 = gVar.f3316c;
                d3.b bVar = new d3.b();
                if (!z5) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            byte[] decode = Base64.decode(str, 0);
                            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                            cipher.init(2, new SecretKeySpec("rz18efAXUbdiaO7k".getBytes(), "AES"), new IvParameterSpec("rz18efAXUbdiaO7k".getBytes()));
                            byte[] doFinal = cipher.doFinal(decode);
                            if (doFinal == null) {
                                str = "";
                            } else {
                                int length = doFinal.length;
                                int i7 = 0;
                                for (int i8 = 0; i8 < length && doFinal[i8] != 0; i8++) {
                                    i7++;
                                }
                                str = new String(doFinal, 0, i7);
                            }
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                    str = null;
                }
                JSONObject jSONObject = new JSONObject(str);
                bVar.f1137a = jSONObject.optString("appver");
                bVar.f1140d = jSONObject.optBoolean("isforce");
                bVar.f1143h = jSONObject.optLong("len");
                bVar.f1141f = jSONObject.optString("md5");
                bVar.f1139c = jSONObject.optString("content");
                bVar.f1142g = jSONObject.optLong("offset");
                bVar.f1138b = jSONObject.optString("promotion_title");
                bVar.f1147l = jSONObject.optString("extra");
                bVar.f1146k = jSONObject.optInt("last_host_ver");
                String optString = jSONObject.optString("url");
                y4.f.c(optString);
                int D = i.D(optString, "plugin_vidmate_", 0, false, 6);
                if (D > -1) {
                    StringBuilder sb = new StringBuilder();
                    String substring = optString.substring(0, D);
                    y4.f.e(substring, "substring(...)");
                    sb.append(substring);
                    String substring2 = optString.substring(D + 7, optString.length());
                    y4.f.e(substring2, "substring(...)");
                    sb.append(substring2);
                    optString = sb.toString();
                }
                bVar.e = optString;
                return bVar;
            }
            throw new IllegalStateException("response status error, status=" + i6);
        }
        throw new IllegalArgumentException("response wrong, resp=" + gVar);
    }

    @Override // s1.a
    public Object then(h hVar) {
        Object obj = j2.b.f1993c;
        return -1;
    }
}
