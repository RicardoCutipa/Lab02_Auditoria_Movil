package com.dywx.dyframework.base;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.snaptube.player_guide.c;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.c08;
import o.cr3;
import o.gc3;
import o.qb3;
import o.qg4;
import o.ug4;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010&¨\u0006+"}, d2 = {"Lcom/dywx/dyframework/base/DyApplication;", "Landroid/app/Application;", "Lo/gc3;", "Lo/qb3;", "<init>", "()V", "Landroid/content/Context;", "base", "Lo/dd8;", "attachBaseContext", "(Landroid/content/Context;)V", "", "name", "", SnaptubeNetworkAdapter.MODE, "Landroid/content/SharedPreferences;", "getSuperSharedPreferences", "(Ljava/lang/String;I)Landroid/content/SharedPreferences;", "getSharedPreferences", "type", "Ljava/io/File;", "getExternalFilesDir", "(Ljava/lang/String;)Ljava/io/File;", "", "getExternalFilesDirs", "(Ljava/lang/String;)[Ljava/io/File;", "getExternalCacheDir", "()Ljava/io/File;", "getExternalCacheDirs", "()[Ljava/io/File;", c.a, "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "a", "Ljava/io/File;", "externalFilesDir", "b", "[Ljava/io/File;", "externalFilesDirs", "externalCacheDir", "d", "externalCacheDirs", "lib-dyframework_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes2.dex */
public abstract class DyApplication extends Application implements gc3, qb3 {
    public File a;
    public File[] b;
    public File c;
    public File[] d;

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        cr3.f(context, "base");
        super.attachBaseContext(context);
        qg4.c.b(this);
    }

    public final void c() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        if (this.c == null) {
            this.c = super.getExternalCacheDir();
        }
        return this.c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalCacheDirs() {
        if (this.d == null) {
            this.d = super.getExternalCacheDirs();
        }
        return this.d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        if (this.a == null) {
            this.a = super.getExternalFilesDir(str);
        }
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalFilesDirs(String str) {
        if (this.b == null) {
            this.b = super.getExternalFilesDirs(str);
        }
        return this.b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        cr3.e(resources, "originResource");
        return c08.a(resources, new WeakReference(this));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        cr3.f(str, "name");
        return ug4.a.c(this, str, i);
    }

    @Override // o.gc3
    public SharedPreferences getSuperSharedPreferences(String str, int i) {
        cr3.f(str, "name");
        SharedPreferences sharedPreferences = super.getSharedPreferences(str, i);
        cr3.e(sharedPreferences, "super.getSharedPreferences(name, mode)");
        return sharedPreferences;
    }
}
