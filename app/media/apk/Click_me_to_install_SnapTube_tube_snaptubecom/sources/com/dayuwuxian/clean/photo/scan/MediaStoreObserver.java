package com.dayuwuxian.clean.photo.scan;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import com.snaptube.player_guide.c;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0010J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0007J!\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/dayuwuxian/clean/photo/scan/MediaStoreObserver;", "Lo/jg1;", "Landroid/database/ContentObserver;", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "", "selfChange", "Landroid/net/Uri;", "uri", "onChange", "(ZLandroid/net/Uri;)V", "Landroid/content/ContentResolver;", "a", "Landroid/content/ContentResolver;", "getContentResolver", "()Landroid/content/ContentResolver;", "contentResolver", "kotlin.jvm.PlatformType", "b", "Landroid/net/Uri;", "collection", c.a, "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class MediaStoreObserver extends ContentObserver implements jg1 {
    public static final a c = new a(null);
    public static final List d = new ArrayList();
    public final ContentResolver a;
    public final Uri b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final List a() {
            return MediaStoreObserver.d;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        if (uri != null && !d.contains(uri.toString())) {
            PhotoScanManager photoScanManager = PhotoScanManager.a;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            photoScanManager.a(appContext, "content_observer");
        }
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.b(this, j24Var);
        this.a.unregisterContentObserver(this);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.jg1
    public void u(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.a(this, j24Var);
        this.a.registerContentObserver(this.b, true, this);
    }
}
