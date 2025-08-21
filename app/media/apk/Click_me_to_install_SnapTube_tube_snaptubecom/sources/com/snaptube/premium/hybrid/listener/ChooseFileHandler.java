package com.snaptube.premium.hybrid.listener;

import android.content.ClipData;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.snaptube.premium.hybrid.listener.ChooseFileHandler;
import com.snaptube.premium.hybrid.listener.b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.n6;
import o.r6;
import o.t6;
/* loaded from: classes4.dex */
public final class ChooseFileHandler implements b {
    public final Fragment a;
    public t6 b;
    public ValueCallback c;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/snaptube/premium/hybrid/listener/ChooseFileHandler$1", "Lo/jg1;", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.snaptube.premium.hybrid.listener.ChooseFileHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 implements jg1 {
        public AnonymousClass1() {
        }

        public static final void c(ChooseFileHandler chooseFileHandler, ActivityResult activityResult) {
            cr3.f(chooseFileHandler, "this$0");
            ValueCallback valueCallback = chooseFileHandler.c;
            if (valueCallback == null) {
                return;
            }
            cr3.e(activityResult, "it");
            valueCallback.onReceiveValue(chooseFileHandler.g(activityResult));
        }

        @Override // o.jg1
        public /* synthetic */ void F(j24 j24Var) {
            ig1.c(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void M(j24 j24Var) {
            ig1.d(this, j24Var);
        }

        @Override // o.jg1
        public void onDestroy(j24 j24Var) {
            cr3.f(j24Var, "owner");
            t6 t6Var = ChooseFileHandler.this.b;
            if (t6Var != null) {
                t6Var.unregister();
            }
            ChooseFileHandler.this.b = null;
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
            ChooseFileHandler chooseFileHandler = ChooseFileHandler.this;
            Fragment fragment = chooseFileHandler.a;
            r6 r6Var = new r6();
            final ChooseFileHandler chooseFileHandler2 = ChooseFileHandler.this;
            chooseFileHandler.b = fragment.registerForActivityResult(r6Var, new n6() { // from class: o.um0
                @Override // o.n6
                public final void onActivityResult(Object obj) {
                    ChooseFileHandler.AnonymousClass1.c(ChooseFileHandler.this, (ActivityResult) obj);
                }
            });
        }
    }

    public ChooseFileHandler(Fragment fragment) {
        cr3.f(fragment, "mFragment");
        this.a = fragment;
        fragment.getLifecycle().a(new AnonymousClass1());
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void e(WebView webView, String str) {
        b.a.a(this, webView, str);
    }

    public final Uri[] g(ActivityResult activityResult) {
        Intent a = activityResult.a();
        if (activityResult.b() == -1 && a != null) {
            String dataString = a.getDataString();
            if (dataString != null && dataString.length() != 0) {
                Uri parse = Uri.parse(dataString);
                cr3.e(parse, "parse(dataString)");
                return new Uri[]{parse};
            }
            ClipData clipData = a.getClipData();
            if (clipData != null && clipData.getItemCount() > 0) {
                ArrayList arrayList = new ArrayList();
                int itemCount = clipData.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    Uri uri = clipData.getItemAt(i).getUri();
                    if (uri != null) {
                        arrayList.add(uri);
                    }
                }
                arrayList.toArray();
            }
            return new Uri[0];
        }
        return new Uri[0];
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean n(WebView webView, String str) {
        return b.a.g(this, webView, str);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void s(WebView webView, int i, String str, String str2) {
        b.a.e(this, webView, i, str, str2);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void u(WebView webView, int i) {
        b.a.c(this, webView, i);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void v(WebView webView, String str, Bitmap bitmap) {
        b.a.b(this, webView, str, bitmap);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void w(WebView webView, String str) {
        b.a.d(this, webView, str);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        String str;
        String[] acceptTypes;
        String str2;
        if (valueCallback == null) {
            return false;
        }
        if (fileChooserParams != null && (acceptTypes = fileChooserParams.getAcceptTypes()) != null && (str2 = (String) ArraysKt___ArraysKt.B(acceptTypes, 0)) != null) {
            str = str2.toLowerCase();
            cr3.e(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        str = (str == null || str.length() == 0) ? "*/*" : "*/*";
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(str);
        intent.addCategory("android.intent.category.OPENABLE");
        this.c = valueCallback;
        t6 t6Var = this.b;
        if (t6Var != null) {
            t6Var.launch(intent);
            return true;
        }
        return true;
    }
}
