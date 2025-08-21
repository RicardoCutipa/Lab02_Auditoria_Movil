package com.snaptube.adsbase;

import android.content.MutableContextWrapper;
import android.content.SharedPreferences;
import android.webkit.WebView;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.jvm.internal.PropertyReference1Impl;
import o.cr3;
import o.i14;
import o.lv2;
import o.m26;
import o.nf1;
import o.o26;
import o.rx3;
import o.tu2;
import o.ve6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdWebViewFactory {
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.adsbase.AdWebViewFactory$cacheWebView$2
        @Override // o.tu2
        @NotNull
        public final LinkedBlockingQueue<WebView> invoke() {
            return new LinkedBlockingQueue<>();
        }
    });
    public final o26 b;
    public static final /* synthetic */ rx3[] d = {ve6.i(new PropertyReference1Impl(AdWebViewFactory.class, "maxCacheSize", "getMaxCacheSize()I", 0))};
    public static final a c = new a(null);
    public static final i14 e = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.adsbase.AdWebViewFactory$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final AdWebViewFactory invoke() {
            return new AdWebViewFactory();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final AdWebViewFactory a() {
            return (AdWebViewFactory) AdWebViewFactory.e.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public AdWebViewFactory() {
        m26 m26Var = m26.a;
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.b = new o26(sharedPreferences, "webview_preload/max_cache", 2, new lv2() { // from class: com.snaptube.adsbase.AdWebViewFactory$special$$inlined$property$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Integer) obj3);
            }

            public final Integer invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str, Integer num) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str, "key");
                if (cr3.a(Integer.class, Boolean.class) ? true : cr3.a(Integer.class, Boolean.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Integer) Boolean.valueOf(sharedPreferences2.getBoolean(str, ((Boolean) num).booleanValue()));
                }
                if (cr3.a(Integer.class, Integer.class) ? true : cr3.a(Integer.class, Integer.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Int");
                    return Integer.valueOf(sharedPreferences2.getInt(str, num.intValue()));
                }
                if (cr3.a(Integer.class, String.class) ? true : cr3.a(Integer.class, String.class)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str, (String) num);
                    if (string != null) {
                        return (Integer) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                if (cr3.a(Integer.class, Float.class) ? true : cr3.a(Integer.class, Float.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Float");
                    return (Integer) Float.valueOf(sharedPreferences2.getFloat(str, ((Float) num).floatValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences2.getLong(str, ((Long) num).longValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences2.getLong(str, ((Long) num).longValue()));
                }
                return num;
            }
        }, new lv2() { // from class: com.snaptube.adsbase.AdWebViewFactory$special$$inlined$property$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Integer) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Integer num) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Integer.class, Boolean.class) ? true : cr3.a(Integer.class, Boolean.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) num).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Integer.class, Integer.class) ? true : cr3.a(Integer.class, Integer.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, num.intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Integer.class, String.class) ? true : cr3.a(Integer.class, String.class)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) num);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Integer.class, Float.class) ? true : cr3.a(Integer.class, Float.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) num).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, ((Long) num).longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
    }

    public final LinkedBlockingQueue c() {
        return (LinkedBlockingQueue) this.a.getValue();
    }

    public final int d() {
        return ((Number) this.b.a(this, d[0])).intValue();
    }

    public final void e() {
        if (c().size() < d()) {
            c().offer(new WebView(new MutableContextWrapper(GlobalConfig.getAppContext())));
        }
    }
}
