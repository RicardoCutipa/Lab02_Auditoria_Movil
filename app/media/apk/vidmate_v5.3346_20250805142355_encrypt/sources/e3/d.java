package e3;

import android.content.SharedPreferences;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: PluginHelper.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static File f1199a = null;

    /* renamed from: b  reason: collision with root package name */
    public static File f1200b = null;

    /* renamed from: c  reason: collision with root package name */
    public static File f1201c = null;

    /* renamed from: d  reason: collision with root package name */
    public static File f1202d = null;
    public static File e = null;

    /* renamed from: f  reason: collision with root package name */
    public static volatile boolean f1203f = false;

    /* renamed from: g  reason: collision with root package name */
    public static SharedPreferences f1204g;

    /* renamed from: h  reason: collision with root package name */
    public static SharedPreferences f1205h;

    /* renamed from: i  reason: collision with root package name */
    public static ExecutorService f1206i = Executors.newSingleThreadExecutor();

    /* renamed from: j  reason: collision with root package name */
    public static boolean f1207j = false;

    /* renamed from: k  reason: collision with root package name */
    public static final List<String> f1208k = Arrays.asList("libcrashlytics.so", "libdaemon.so", "libdecrypter.so", "libucinflator.so", "libun7z.so", "libvidmatecodec.so", "libboost_multidex.so", "libitqvhiwe.so", "libapkpatch.so", "libResourcePatchLibrary.so");

    public static ExecutorService a() {
        if (!f1207j) {
            f1207j = true;
            f1206i.execute(new y2.a(1));
        }
        return f1206i;
    }
}
