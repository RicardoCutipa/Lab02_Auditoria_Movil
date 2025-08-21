package com.dywx.dyframework.storage.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.b;
import o.cr3;
import o.i14;
import o.qg4;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes2.dex */
public final class SharedPreferencesLazyProxy implements SharedPreferences {
    public final Context a;
    public final String b;
    public final boolean c;
    public final i14 d;

    public SharedPreferencesLazyProxy(Context context, String str, boolean z) {
        cr3.f(context, "context");
        cr3.f(str, "name");
        this.a = context;
        this.b = str;
        this.c = z;
        this.d = b.b(new tu2() { // from class: com.dywx.dyframework.storage.mmkv.SharedPreferencesLazyProxy$mmkVPreferences$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final qg4 invoke() {
                Context context2;
                String str2;
                boolean z2;
                context2 = SharedPreferencesLazyProxy.this.a;
                str2 = SharedPreferencesLazyProxy.this.b;
                z2 = SharedPreferencesLazyProxy.this.c;
                return new qg4(context2, str2, z2);
            }
        });
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return e().contains(str);
    }

    public final qg4 d() {
        return (qg4) this.d.getValue();
    }

    public final SharedPreferences e() {
        return d();
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor edit = e().edit();
        cr3.e(edit, "getSharedPreferencesLazy().edit()");
        return edit;
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        Map<String, ?> all = e().getAll();
        cr3.e(all, "getSharedPreferencesLazy().all");
        return all;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return e().getBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return e().getFloat(str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return e().getInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return e().getLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return e().getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        return e().getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        e().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        e().unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
