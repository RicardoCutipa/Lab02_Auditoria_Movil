package com.snaptube.ads.base.network;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.PropertyReference1Impl;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.ee5;
import o.lv2;
import o.nf1;
import o.o26;
import o.oa;
import o.qo1;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class DoHEnabledAdNetworkConfig implements oa {
    public final o26 a;
    public static final /* synthetic */ rx3[] c = {ve6.i(new PropertyReference1Impl(DoHEnabledAdNetworkConfig.class, "isDoHEnable", "isDoHEnable()Z", 0))};
    public static final a b = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public DoHEnabledAdNetworkConfig(Context context) {
        cr3.f(context, "context");
        Boolean bool = Boolean.TRUE;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.a = new o26(sharedPreferences, "/snaptube/is_DoH_enable", bool, new lv2() { // from class: com.snaptube.ads.base.network.DoHEnabledAdNetworkConfig$special$$inlined$preference$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Boolean) obj3);
            }

            public final Boolean invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str, Boolean bool2) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str, "key");
                if (cr3.a(Boolean.class, Boolean.class) ? true : cr3.a(Boolean.class, Boolean.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Boolean");
                    return Boolean.valueOf(sharedPreferences2.getBoolean(str, bool2.booleanValue()));
                }
                if (cr3.a(Boolean.class, Integer.class) ? true : cr3.a(Boolean.class, Integer.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Int");
                    return (Boolean) Integer.valueOf(sharedPreferences2.getInt(str, ((Integer) bool2).intValue()));
                }
                if (cr3.a(Boolean.class, String.class) ? true : cr3.a(Boolean.class, String.class)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str, (String) bool2);
                    if (string != null) {
                        return (Boolean) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
                if (cr3.a(Boolean.class, Float.class) ? true : cr3.a(Boolean.class, Float.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Float");
                    return (Boolean) Float.valueOf(sharedPreferences2.getFloat(str, ((Float) bool2).floatValue()));
                }
                if (cr3.a(Boolean.class, Long.class) ? true : cr3.a(Boolean.class, Long.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Long");
                    return (Boolean) Long.valueOf(sharedPreferences2.getLong(str, ((Long) bool2).longValue()));
                }
                if (cr3.a(Boolean.class, Long.class) ? true : cr3.a(Boolean.class, Long.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Long");
                    return (Boolean) Long.valueOf(sharedPreferences2.getLong(str, ((Long) bool2).longValue()));
                }
                return bool2;
            }
        }, new lv2() { // from class: com.snaptube.ads.base.network.DoHEnabledAdNetworkConfig$special$$inlined$preference$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Boolean) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Boolean bool2) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Boolean.class, Boolean.class) ? true : cr3.a(Boolean.class, Boolean.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, bool2.booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Boolean.class, Integer.class) ? true : cr3.a(Boolean.class, Integer.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) bool2).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Boolean.class, String.class) ? true : cr3.a(Boolean.class, String.class)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) bool2);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Boolean.class, Float.class) ? true : cr3.a(Boolean.class, Float.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) bool2).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Boolean.class, Long.class) ? true : cr3.a(Boolean.class, Long.TYPE)) {
                    cr3.d(bool2, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, ((Long) bool2).longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
    }

    @Override // o.oa
    public boolean a() {
        return g();
    }

    @Override // o.oa
    public ee5.a b(ee5.a aVar) {
        cr3.f(aVar, "builder");
        return aVar;
    }

    @Override // o.oa
    public long c() {
        return 10L;
    }

    @Override // o.oa
    public long d() {
        return 10L;
    }

    @Override // o.oa
    public long e() {
        return 30L;
    }

    @Override // o.oa
    public qo1 f() {
        return com.snaptube.base.http.a.a();
    }

    public final boolean g() {
        return ((Boolean) this.a.a(this, c[0])).booleanValue();
    }
}
