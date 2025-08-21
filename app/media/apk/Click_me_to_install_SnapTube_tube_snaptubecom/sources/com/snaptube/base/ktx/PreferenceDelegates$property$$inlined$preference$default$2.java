package com.snaptube.base.ktx;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.lv2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences$Editor;", "T", "editor", "key", "", "value", "invoke", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Object;)Landroid/content/SharedPreferences$Editor;", "com/snaptube/base/ktx/PreferencePropertyKt$setter$1", "com/snaptube/base/ktx/PreferencePropertyKt$preference$$inlined$setter$1"}, k = 3, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nPreferenceProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferencePropertyKt$setter$1\n*L\n1#1,80:1\n*E\n"})
/* loaded from: classes3.dex */
public final class PreferenceDelegates$property$$inlined$preference$default$2 extends Lambda implements lv2 {
    public static final PreferenceDelegates$property$$inlined$preference$default$2 INSTANCE = new PreferenceDelegates$property$$inlined$preference$default$2();

    public PreferenceDelegates$property$$inlined$preference$default$2() {
        super(3);
    }

    @Override // o.lv2
    @NotNull
    public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, Object obj) {
        cr3.f(editor, "editor");
        cr3.f(str, "key");
        cr3.l(4, "T");
        if (cr3.a(Object.class, Boolean.class) ? true : cr3.a(Object.class, Boolean.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) obj).booleanValue());
            cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
            return putBoolean;
        }
        if (cr3.a(Object.class, Integer.class) ? true : cr3.a(Object.class, Integer.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Int");
            SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) obj).intValue());
            cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
            return putInt;
        }
        if (cr3.a(Object.class, String.class) ? true : cr3.a(Object.class, String.class)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
            SharedPreferences.Editor putString = editor.putString(str, (String) obj);
            cr3.e(putString, "editor::putString.invoke(key, value as String)");
            return putString;
        }
        if (cr3.a(Object.class, Float.class) ? true : cr3.a(Object.class, Float.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Float");
            SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) obj).floatValue());
            cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
            return putFloat;
        }
        if (cr3.a(Object.class, Long.class) ? true : cr3.a(Object.class, Long.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Long");
            SharedPreferences.Editor putLong = editor.putLong(str, ((Long) obj).longValue());
            cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
            return putLong;
        }
        return editor;
    }
}
