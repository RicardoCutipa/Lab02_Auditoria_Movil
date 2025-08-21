package com.snaptube.base.ktx;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.lv2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"<anonymous>", "T", "sp", "Landroid/content/SharedPreferences;", "key", "", "value", "invoke", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "com/snaptube/base/ktx/PreferencePropertyKt$getter$1", "com/snaptube/base/ktx/PreferencePropertyKt$preference$$inlined$getter$1"}, k = 3, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nPreferenceProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferencePropertyKt$getter$1\n*L\n1#1,80:1\n*E\n"})
/* loaded from: classes3.dex */
public final class PreferenceDelegates$property$$inlined$preference$default$1 extends Lambda implements lv2 {
    public static final PreferenceDelegates$property$$inlined$preference$default$1 INSTANCE = new PreferenceDelegates$property$$inlined$preference$default$1();

    public PreferenceDelegates$property$$inlined$preference$default$1() {
        super(3);
    }

    @Override // o.lv2
    public final Object invoke(@NotNull SharedPreferences sharedPreferences, @NotNull String str, Object obj) {
        cr3.f(sharedPreferences, "sp");
        cr3.f(str, "key");
        cr3.l(4, "T");
        if (cr3.a(Object.class, Boolean.class) ? true : cr3.a(Object.class, Boolean.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean valueOf = Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
            cr3.l(1, "T");
            return valueOf;
        }
        if (cr3.a(Object.class, Integer.class) ? true : cr3.a(Object.class, Integer.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Int");
            Integer valueOf2 = Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
            cr3.l(1, "T");
            return valueOf2;
        }
        if (cr3.a(Object.class, String.class) ? true : cr3.a(Object.class, String.class)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
            String string = sharedPreferences.getString(str, (String) obj);
            cr3.l(1, "T");
            return string;
        }
        if (cr3.a(Object.class, Float.class) ? true : cr3.a(Object.class, Float.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Float");
            Float valueOf3 = Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
            cr3.l(1, "T");
            return valueOf3;
        }
        if (cr3.a(Object.class, Long.class) ? true : cr3.a(Object.class, Long.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Long");
            Long valueOf4 = Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            cr3.l(1, "T");
            return valueOf4;
        }
        if (cr3.a(Object.class, Long.class) ? true : cr3.a(Object.class, Long.TYPE)) {
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Long");
            Long valueOf5 = Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            cr3.l(1, "T");
            return valueOf5;
        }
        return obj;
    }
}
