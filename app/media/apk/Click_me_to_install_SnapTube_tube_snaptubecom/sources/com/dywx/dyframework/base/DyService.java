package com.dywx.dyframework.base;

import android.app.Service;
import android.content.SharedPreferences;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.c08;
import o.cr3;
import o.gc3;
import o.qb3;
import o.ug4;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/dywx/dyframework/base/DyService;", "Landroid/app/Service;", "Lo/gc3;", "Lo/qb3;", "<init>", "()V", "", "name", "", SnaptubeNetworkAdapter.MODE, "Landroid/content/SharedPreferences;", "getSuperSharedPreferences", "(Ljava/lang/String;I)Landroid/content/SharedPreferences;", "getSharedPreferences", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "lib-dyframework_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes2.dex */
public abstract class DyService extends Service implements gc3, qb3 {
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
