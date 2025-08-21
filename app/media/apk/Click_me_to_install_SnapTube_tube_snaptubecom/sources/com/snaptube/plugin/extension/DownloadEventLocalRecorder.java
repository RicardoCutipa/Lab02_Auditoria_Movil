package com.snaptube.plugin.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.cn0;
import o.cr3;
import o.j78;
import o.lv2;
import o.o26;
import o.rx3;
import o.ve6;
import o.z06;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class DownloadEventLocalRecorder {
    public static final DownloadEventLocalRecorder a;
    public static final /* synthetic */ rx3[] b = {ve6.g(new MutablePropertyReference1Impl(DownloadEventLocalRecorder.class, "internalCount", "getInternalCount()J", 0)), ve6.g(new MutablePropertyReference1Impl(DownloadEventLocalRecorder.class, "externalCount", "getExternalCount()J", 0)), ve6.g(new MutablePropertyReference1Impl(DownloadEventLocalRecorder.class, "batchCount", "getBatchCount()J", 0))};
    public static final o26 c;
    public static final o26 d;
    public static final o26 e;

    static {
        DownloadEventLocalRecorder downloadEventLocalRecorder = new DownloadEventLocalRecorder();
        a = downloadEventLocalRecorder;
        Context a2 = j78.a();
        String a3 = downloadEventLocalRecorder.a("internal");
        SharedPreferences sharedPreferences = a2.getSharedPreferences("download.event.persistent", 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        c = new o26(sharedPreferences, a3, 0L, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Long) obj3);
            }

            public final Long invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str, Long l) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Long) Boolean.valueOf(sharedPreferences2.getBoolean(str, ((Boolean) l).booleanValue()));
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    return (Long) Integer.valueOf(sharedPreferences2.getInt(str, ((Integer) l).intValue()));
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str, (String) l);
                    if (string != null) {
                        return (Long) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    return (Long) Float.valueOf(sharedPreferences2.getFloat(str, ((Float) l).floatValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences2.getLong(str, l.longValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences2.getLong(str, l.longValue()));
                }
                return l;
            }
        }, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Long) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Long l) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) l).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) l).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) l);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) l).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, l.longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        Context a4 = j78.a();
        String a5 = downloadEventLocalRecorder.a("external");
        SharedPreferences sharedPreferences2 = a4.getSharedPreferences("download.event.persistent", 0);
        cr3.e(sharedPreferences2, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        d = new o26(sharedPreferences2, a5, 0L, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$3
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Long) obj3);
            }

            public final Long invoke(@NotNull SharedPreferences sharedPreferences3, @NotNull String str, Long l) {
                cr3.f(sharedPreferences3, "sp");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Long) Boolean.valueOf(sharedPreferences3.getBoolean(str, ((Boolean) l).booleanValue()));
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    return (Long) Integer.valueOf(sharedPreferences3.getInt(str, ((Integer) l).intValue()));
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences3.getString(str, (String) l);
                    if (string != null) {
                        return (Long) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    return (Long) Float.valueOf(sharedPreferences3.getFloat(str, ((Float) l).floatValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences3.getLong(str, l.longValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences3.getLong(str, l.longValue()));
                }
                return l;
            }
        }, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$4
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Long) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Long l) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) l).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) l).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) l);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) l).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, l.longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        Context a6 = j78.a();
        String a7 = downloadEventLocalRecorder.a("batch");
        SharedPreferences sharedPreferences3 = a6.getSharedPreferences("download.event.persistent", 0);
        cr3.e(sharedPreferences3, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        e = new o26(sharedPreferences3, a7, 0L, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$5
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Long) obj3);
            }

            public final Long invoke(@NotNull SharedPreferences sharedPreferences4, @NotNull String str, Long l) {
                cr3.f(sharedPreferences4, "sp");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Long) Boolean.valueOf(sharedPreferences4.getBoolean(str, ((Boolean) l).booleanValue()));
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    return (Long) Integer.valueOf(sharedPreferences4.getInt(str, ((Integer) l).intValue()));
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences4.getString(str, (String) l);
                    if (string != null) {
                        return (Long) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    return (Long) Float.valueOf(sharedPreferences4.getFloat(str, ((Float) l).floatValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences4.getLong(str, l.longValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences4.getLong(str, l.longValue()));
                }
                return l;
            }
        }, new lv2() { // from class: com.snaptube.plugin.extension.DownloadEventLocalRecorder$special$$inlined$preference$6
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Long) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Long l) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) l).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) l).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, (String) l);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) l).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, l.longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
    }

    public final String a(String str) {
        return str + "_download_count";
    }

    public final long b() {
        return ((Number) e.a(this, b[2])).longValue();
    }

    public final long c() {
        return ((Number) d.a(this, b[1])).longValue();
    }

    public final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            DownloadEventLocalRecorder downloadEventLocalRecorder = a;
            jSONObject.put("internal", downloadEventLocalRecorder.e());
            jSONObject.put("external", downloadEventLocalRecorder.c());
            jSONObject.put("batch", downloadEventLocalRecorder.b());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final long e() {
        return ((Number) c.a(this, b[0])).longValue();
    }

    public final long f() {
        return e() + c() + b();
    }

    public final long g(String str) {
        cr3.f(str, "position");
        int hashCode = str.hashCode();
        if (hashCode != -1820761141) {
            if (hashCode != 93509434) {
                if (hashCode == 570410685 && str.equals("internal")) {
                    return e();
                }
            } else if (str.equals("batch")) {
                return b();
            }
        } else if (str.equals("external")) {
            return c();
        }
        return 0L;
    }

    public final void h(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (cr3.a(cn0.p(bundle), Boolean.TRUE)) {
            i(b() + 1);
        } else if (z06.a(cn0.j(bundle))) {
            j(c() + 1);
        } else {
            k(e() + 1);
        }
    }

    public final void i(long j) {
        e.b(this, b[2], Long.valueOf(j));
    }

    public final void j(long j) {
        d.b(this, b[1], Long.valueOf(j));
    }

    public final void k(long j) {
        c.b(this, b[0], Long.valueOf(j));
    }
}
