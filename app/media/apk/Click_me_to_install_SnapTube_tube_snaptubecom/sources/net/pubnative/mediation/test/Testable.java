package net.pubnative.mediation.test;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.lv2;
import o.m26;
import o.o26;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/pubnative/mediation/test/Testable;", "", "<init>", "()V", "", "isTestMode$delegate", "Lo/o26;", "isTestMode", "()Z", "mediation_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTestable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Testable.kt\nnet/pubnative/mediation/test/Testable\n+ 2 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferenceDelegates\n+ 3 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferencePropertyKt\n*L\n1#1,18:1\n77#2:19\n27#3,15:20\n59#3:35\n*S KotlinDebug\n*F\n+ 1 Testable.kt\nnet/pubnative/mediation/test/Testable\n*L\n7#1:19\n7#1:20,15\n7#1:35\n*E\n"})
/* loaded from: classes5.dex */
public class Testable {
    static final /* synthetic */ rx3[] $$delegatedProperties = {ve6.i(new PropertyReference1Impl(Testable.class, "isTestMode", "isTestMode()Z", 0))};
    @NotNull
    private final o26 isTestMode$delegate;

    public Testable() {
        m26 m26Var = m26.a;
        Boolean bool = Boolean.FALSE;
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.isTestMode$delegate = new o26(sharedPreferences, TestConstants.IS_TEST_MODE_ON, bool, new lv2() { // from class: net.pubnative.mediation.test.Testable$special$$inlined$property$1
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
        }, new lv2() { // from class: net.pubnative.mediation.test.Testable$special$$inlined$property$2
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

    public final boolean isTestMode() {
        return ((Boolean) this.isTestMode$delegate.a(this, $$delegatedProperties[0])).booleanValue();
    }
}
