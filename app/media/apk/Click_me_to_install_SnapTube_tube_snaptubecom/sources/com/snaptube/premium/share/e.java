package com.snaptube.premium.share;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.model.ShareParamsConfig;
import com.snaptube.premium.share.view.AbsShareDialogLayoutImpl;
import java.io.File;
import java.lang.ref.WeakReference;
import o.bg3;
import o.cg3;
import o.hq6;
import o.lk0;
import o.o77;
/* loaded from: classes4.dex */
public class e {
    public static final String[] k = {"downloaded_item", "myfiles_music", "myfiles_video", "myfiles_download"};
    public Context a;
    public b b;
    public a c;
    public cg3 d;
    public AbsShareDialogLayoutImpl e;
    public String f;
    public SharePopupFragment.ShareType g;
    public String h;
    public boolean i;
    public boolean j;

    /* loaded from: classes4.dex */
    public class a extends AsyncTask {
        public WeakReference a;
        public WeakReference b;
        public String c;

        public a(Context context, String str, bg3 bg3Var) {
            this.b = new WeakReference(context);
            this.c = str;
            this.a = new WeakReference(bg3Var);
        }

        @Override // android.os.AsyncTask
        /* renamed from: a */
        public String doInBackground(Void... voidArr) {
            File b;
            WeakReference weakReference = this.b;
            if (weakReference == null || weakReference.get() == null || (b = lk0.b((Context) this.b.get(), this.c)) == null) {
                return null;
            }
            return b.getPath();
        }

        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onPostExecute(String str) {
            WeakReference weakReference;
            if (str != null && (weakReference = this.a) != null && weakReference.get() != null) {
                ((bg3) this.a.get()).a(isCancelled(), str);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends AsyncTask {
        public WeakReference a;

        public b(Context context) {
            this.a = new WeakReference(context);
        }

        @Override // android.os.AsyncTask
        /* renamed from: a */
        public o77 doInBackground(Void... voidArr) {
            String str;
            File file;
            File file2;
            String path;
            WeakReference weakReference = this.a;
            String str2 = null;
            if (weakReference == null || weakReference.get() == null) {
                return null;
            }
            ShareParamsConfig shareParamsConfig = f.g;
            if (shareParamsConfig != null) {
                str = shareParamsConfig.getFileName();
            } else {
                str = null;
            }
            String c = c(shareParamsConfig);
            if (e.this.j) {
                file = lk0.d((Context) this.a.get(), str, b(), e.this.f);
            } else {
                file = null;
            }
            if (e.this.i) {
                file2 = lk0.b((Context) this.a.get(), c);
            } else {
                file2 = null;
            }
            if (file == null) {
                path = null;
            } else {
                path = file.getPath();
            }
            if (file2 != null) {
                str2 = file2.getPath();
            }
            return new o77(path, str2);
        }

        public final String b() {
            for (String str : e.k) {
                if (TextUtils.equals(str, e.this.f)) {
                    return "content_local";
                }
            }
            if (e.this.g == SharePopupFragment.ShareType.TYPE_SNAPTUBE) {
                return MBridgeConstans.DYNAMIC_VIEW_WX_APP;
            }
            return "content_online";
        }

        public final String c(ShareParamsConfig shareParamsConfig) {
            if (!Config.n4() && e.this.g != SharePopupFragment.ShareType.TYPE_SNAPTUBE && e.this.h != null) {
                return e.this.h;
            }
            if (shareParamsConfig != null) {
                return shareParamsConfig.getImageUrl();
            }
            return null;
        }

        @Override // android.os.AsyncTask
        /* renamed from: d */
        public void onPostExecute(o77 o77Var) {
            if (o77Var != null && e.this.d != null) {
                e.this.d.a(isCancelled(), o77Var);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public Context a;
        public AbsShareDialogLayoutImpl b;
        public String c;
        public SharePopupFragment.ShareType d;
        public String e;
        public boolean f;
        public boolean g;

        public e h() {
            return new e(this);
        }

        public c i(Context context) {
            this.a = context;
            return this;
        }

        public c j(String str) {
            this.c = str;
            return this;
        }

        public c k(String str) {
            this.e = str;
            return this;
        }

        public c l(boolean z) {
            this.g = z;
            return this;
        }

        public c m(boolean z) {
            this.f = z;
            return this;
        }

        public c n(AbsShareDialogLayoutImpl absShareDialogLayoutImpl) {
            this.b = absShareDialogLayoutImpl;
            return this;
        }

        public c o(SharePopupFragment.ShareType shareType) {
            this.d = shareType;
            return this;
        }
    }

    public void g(String str, bg3 bg3Var) {
        a aVar = this.c;
        if (aVar != null && !aVar.isCancelled()) {
            this.c.cancel(false);
        }
        a aVar2 = new a(this.a, str, bg3Var);
        this.c = aVar2;
        aVar2.execute(new Void[0]);
    }

    public void h(o77 o77Var, cg3 cg3Var) {
        this.d = cg3Var;
        if (o77Var == null && this.b == null) {
            b bVar = new b(this.a);
            this.b = bVar;
            bVar.execute(new Void[0]);
        }
    }

    public void i() {
        b bVar = this.b;
        if (bVar != null && !bVar.isCancelled()) {
            this.b.cancel(false);
            this.b = null;
        }
        a aVar = this.c;
        if (aVar != null && !aVar.isCancelled()) {
            this.c.cancel(false);
            this.c = null;
        }
    }

    public boolean j(String str, String str2, Intent intent, String str3) {
        String r;
        AbsShareDialogLayoutImpl absShareDialogLayoutImpl = this.e;
        if (absShareDialogLayoutImpl == null) {
            return false;
        }
        String x = absShareDialogLayoutImpl.x();
        if (TextUtils.equals(str, "com.facebook.katana")) {
            r = AbsShareDialogLayoutImpl.r(this.e.v(), x, hq6.d());
        } else if (TextUtils.equals(this.f, "change_log")) {
            r = this.e.v();
        } else {
            r = AbsShareDialogLayoutImpl.r(this.e.v(), x, str3);
        }
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", r);
        return true;
    }

    public e(c cVar) {
        this.a = cVar.a;
        this.e = cVar.b;
        this.f = cVar.c;
        this.g = cVar.d;
        this.h = cVar.e;
        this.i = cVar.f;
        this.j = cVar.g;
    }
}
