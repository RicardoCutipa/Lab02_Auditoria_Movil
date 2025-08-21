package n1;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: f  reason: collision with root package name */
    public static HashMap<String, String> f2705f;

    /* renamed from: k  reason: collision with root package name */
    public static Object f2710k;

    /* renamed from: l  reason: collision with root package name */
    public static boolean f2711l;

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f2701a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b  reason: collision with root package name */
    public static final Uri f2702b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f2703c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f2704d = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    public static final AtomicBoolean e = new AtomicBoolean();

    /* renamed from: g  reason: collision with root package name */
    public static final HashMap<String, Boolean> f2706g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    public static final HashMap<String, Integer> f2707h = new HashMap<>();

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap<String, Long> f2708i = new HashMap<>();

    /* renamed from: j  reason: collision with root package name */
    public static final HashMap<String, Float> f2709j = new HashMap<>();

    /* renamed from: m  reason: collision with root package name */
    public static String[] f2712m = new String[0];
}
