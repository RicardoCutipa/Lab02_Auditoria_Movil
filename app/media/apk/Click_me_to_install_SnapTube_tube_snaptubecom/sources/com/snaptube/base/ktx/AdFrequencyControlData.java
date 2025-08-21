package com.snaptube.base.ktx;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.cr3;
import o.i9;
import o.lv2;
import o.m26;
import o.o26;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdFrequencyControlData {
    public static final /* synthetic */ rx3[] d = {ve6.g(new MutablePropertyReference1Impl(AdFrequencyControlData.class, "dayCount", "getDayCount()I", 0)), ve6.g(new MutablePropertyReference1Impl(AdFrequencyControlData.class, "timeStamp", "getTimeStamp()I", 0))};
    public final o26 a;
    public int b;
    public final o26 c;

    public AdFrequencyControlData(i9 i9Var) {
        cr3.f(i9Var, "key");
        m26 m26Var = m26.a;
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.a = new o26(sharedPreferences, i9Var + "/day_count", 0, new lv2() { // from class: com.snaptube.base.ktx.AdFrequencyControlData$special$$inlined$property$1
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
        }, new lv2() { // from class: com.snaptube.base.ktx.AdFrequencyControlData$special$$inlined$property$2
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
        SharedPreferences sharedPreferences2 = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences2, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.c = new o26(sharedPreferences2, i9Var + "/time_stamp", 0, new lv2() { // from class: com.snaptube.base.ktx.AdFrequencyControlData$special$$inlined$property$3
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Integer) obj3);
            }

            public final Integer invoke(@NotNull SharedPreferences sharedPreferences3, @NotNull String str, Integer num) {
                cr3.f(sharedPreferences3, "sp");
                cr3.f(str, "key");
                if (cr3.a(Integer.class, Boolean.class) ? true : cr3.a(Integer.class, Boolean.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Integer) Boolean.valueOf(sharedPreferences3.getBoolean(str, ((Boolean) num).booleanValue()));
                }
                if (cr3.a(Integer.class, Integer.class) ? true : cr3.a(Integer.class, Integer.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Int");
                    return Integer.valueOf(sharedPreferences3.getInt(str, num.intValue()));
                }
                if (cr3.a(Integer.class, String.class) ? true : cr3.a(Integer.class, String.class)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences3.getString(str, (String) num);
                    if (string != null) {
                        return (Integer) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                if (cr3.a(Integer.class, Float.class) ? true : cr3.a(Integer.class, Float.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Float");
                    return (Integer) Float.valueOf(sharedPreferences3.getFloat(str, ((Float) num).floatValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences3.getLong(str, ((Long) num).longValue()));
                }
                if (cr3.a(Integer.class, Long.class) ? true : cr3.a(Integer.class, Long.TYPE)) {
                    cr3.d(num, "null cannot be cast to non-null type kotlin.Long");
                    return (Integer) Long.valueOf(sharedPreferences3.getLong(str, ((Long) num).longValue()));
                }
                return num;
            }
        }, new lv2() { // from class: com.snaptube.base.ktx.AdFrequencyControlData$special$$inlined$property$4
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
        f();
    }

    public final int a() {
        return ((Number) this.a.a(this, d[0])).intValue();
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return ((Number) this.c.a(this, d[1])).intValue();
    }

    public final void d() {
        g(a() + 1);
        this.b++;
        h((int) (System.currentTimeMillis() / TimeUnit.SECONDS.toMillis(1L)));
    }

    public final boolean e(Calendar calendar, Calendar calendar2) {
        if (calendar.get(0) != calendar2.get(0) || calendar.get(1) != calendar2.get(1) || calendar.get(6) != calendar2.get(6)) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (a() != 0 && c() != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(c() * TimeUnit.SECONDS.toMillis(1L));
            cr3.e(calendar, AttributeType.DATE);
            Calendar calendar2 = Calendar.getInstance();
            cr3.e(calendar2, "getInstance()");
            if (!e(calendar, calendar2)) {
                g(0);
            }
        }
    }

    public final void g(int i) {
        this.a.b(this, d[0], Integer.valueOf(i));
    }

    public final void h(int i) {
        this.c.b(this, d[1], Integer.valueOf(i));
    }
}
