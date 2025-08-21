package com.snaptube.premium;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.a;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.b;
import com.bumptech.glide.load.DecodeFormat;
import com.dayuwuxian.clean.glide.appicon.AppIconGlideModule;
import kotlin.Metadata;
import o.cr3;
import o.eo;
import o.gq4;
import o.he1;
import o.he4;
import o.je5;
import o.le4;
import o.lm4;
import o.xi6;
@GlideModule
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/MyAppGlideModule;", "Lo/eo;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/a;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "Lo/dd8;", "a", "(Landroid/content/Context;Lcom/bumptech/glide/a;Lcom/bumptech/glide/Registry;)V", "Lcom/bumptech/glide/b;", "builder", "b", "(Landroid/content/Context;Lcom/bumptech/glide/b;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class MyAppGlideModule extends eo {
    @Override // o.v14
    public void a(Context context, a aVar, Registry registry) {
        cr3.f(context, "context");
        cr3.f(aVar, "glide");
        cr3.f(registry, "registry");
        new je5().a(context, aVar, registry);
        new lm4().a(context, aVar, registry);
        new AppIconGlideModule().a(context, aVar, registry);
        new he1().a(context, aVar, registry);
    }

    @Override // o.eo
    public void b(Context context, b bVar) {
        cr3.f(context, "context");
        cr3.f(bVar, "builder");
        bVar.d((xi6) new xi6().r(DecodeFormat.PREFER_RGB_565));
        gq4 a = new gq4.a(context).c(1.0f).b(1.0f).a();
        bVar.e(new le4(a.d()));
        bVar.b(new he4(a.b()));
    }
}
