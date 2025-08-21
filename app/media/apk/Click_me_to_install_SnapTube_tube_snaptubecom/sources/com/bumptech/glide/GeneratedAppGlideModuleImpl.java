package com.bumptech.glide;

import android.content.Context;
import com.snaptube.premium.MyAppGlideModule;
import kotlin.Metadata;
import o.cr3;
import o.he1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;", "Lcom/bumptech/glide/GeneratedAppGlideModule;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/bumptech/glide/a;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "Lo/dd8;", "a", "(Landroid/content/Context;Lcom/bumptech/glide/a;Lcom/bumptech/glide/Registry;)V", "Lcom/bumptech/glide/b;", "builder", "b", "(Landroid/content/Context;Lcom/bumptech/glide/b;)V", "", com.snaptube.player_guide.c.a, "()Z", "Lcom/snaptube/premium/MyAppGlideModule;", "Lcom/snaptube/premium/MyAppGlideModule;", "appGlideModule", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final MyAppGlideModule a;

    public GeneratedAppGlideModuleImpl(@NotNull Context context) {
        cr3.f(context, "context");
        this.a = new MyAppGlideModule();
    }

    @Override // o.v14
    public void a(Context context, a aVar, Registry registry) {
        cr3.f(context, "context");
        cr3.f(aVar, "glide");
        cr3.f(registry, "registry");
        new he1().a(context, aVar, registry);
        this.a.a(context, aVar, registry);
    }

    @Override // o.eo
    public void b(Context context, b bVar) {
        cr3.f(context, "context");
        cr3.f(bVar, "builder");
        this.a.b(context, bVar);
    }

    @Override // o.eo
    public boolean c() {
        return false;
    }
}
