package com.dywx.dyframework.base;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.c08;
import o.cr3;
import o.gc3;
import o.nz3;
import o.qb3;
import o.ub3;
import o.ug4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/dywx/dyframework/base/DyAppCompatActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lo/gc3;", "Lo/qb3;", "Lo/ub3;", "<init>", "()V", "", "name", "", SnaptubeNetworkAdapter.MODE, "Landroid/content/SharedPreferences;", "getSuperSharedPreferences", "(Ljava/lang/String;I)Landroid/content/SharedPreferences;", "getSharedPreferences", "getPreferences", "(I)Landroid/content/SharedPreferences;", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "lib-dyframework_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes2.dex */
public abstract class DyAppCompatActivity extends AppCompatActivity implements gc3, qb3, ub3 {
    @Override // android.app.Activity
    @NotNull
    public SharedPreferences getPreferences(int i) {
        return ug4.a.a(this, i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    @NotNull
    public Resources getResources() {
        Resources resources = super.getResources();
        cr3.e(resources, "originResource");
        return c08.a(resources, new WeakReference(this));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @NotNull
    public SharedPreferences getSharedPreferences(@NotNull String str, int i) {
        cr3.f(str, "name");
        return ug4.a.c(this, str, i);
    }

    @Override // o.gc3
    @NotNull
    public SharedPreferences getSuperSharedPreferences(@NotNull String str, int i) {
        cr3.f(str, "name");
        SharedPreferences sharedPreferences = super.getSharedPreferences(str, i);
        cr3.e(sharedPreferences, "super.getSharedPreferences(name, mode)");
        return sharedPreferences;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(this);
        AppCompatDelegate delegate = getDelegate();
        cr3.e(delegate, "getDelegate()");
        from.setFactory2(new nz3(delegate, this));
        super.onCreate(bundle);
    }
}
