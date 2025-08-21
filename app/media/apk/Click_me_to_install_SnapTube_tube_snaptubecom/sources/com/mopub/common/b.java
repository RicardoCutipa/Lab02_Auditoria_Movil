package com.mopub.common;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mopub.common.c;
import com.mopub.exceptions.IntentNotResolvableException;
import java.util.EnumSet;
import java.util.Iterator;
import o.b26;
import o.zu4;
/* loaded from: classes3.dex */
public class b {
    public static final f h = new a();
    public static final e i = new C0338b();
    public EnumSet a;
    public f b;
    public e c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* loaded from: classes3.dex */
    public class a implements f {
        @Override // com.mopub.common.b.f
        public void a(String str, UrlAction urlAction) {
        }

        @Override // com.mopub.common.b.f
        public void b(String str, UrlAction urlAction) {
        }
    }

    /* renamed from: com.mopub.common.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0338b implements e {
        @Override // com.mopub.common.b.e
        public void a() {
        }

        @Override // com.mopub.common.b.e
        public void b() {
        }

        @Override // com.mopub.common.b.e
        public void c() {
        }
    }

    /* loaded from: classes3.dex */
    public class c implements c.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Iterable c;
        public final /* synthetic */ String d;

        public c(Context context, boolean z, Iterable iterable, String str) {
            this.a = context;
            this.b = z;
            this.c = iterable;
            this.d = str;
        }

        @Override // com.mopub.common.c.a
        public void a(String str, Throwable th) {
            b.this.g = false;
            b.this.e(this.d, null, str, th);
        }

        @Override // com.mopub.common.c.a
        public void onSuccess(String str) {
            b.this.g = false;
            b.this.g(this.a, str, this.b, this.c);
        }
    }

    /* loaded from: classes3.dex */
    public static class d {
        public EnumSet a = EnumSet.of(UrlAction.NOOP);
        public f b = b.h;
        public e c = b.i;
        public boolean d = false;
        public String e;

        public b a() {
            return new b(this.a, this.b, this.c, this.d, this.e);
        }

        public d b(f fVar) {
            this.b = fVar;
            return this;
        }

        public d c(EnumSet enumSet) {
            this.a = EnumSet.copyOf(enumSet);
            return this;
        }

        public d d() {
            this.d = true;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a();

        void b();

        void c();
    }

    /* loaded from: classes3.dex */
    public interface f {
        void a(String str, UrlAction urlAction);

        void b(String str, UrlAction urlAction);
    }

    public final void e(String str, UrlAction urlAction, String str2, Throwable th) {
        b26.b(str2);
        if (urlAction == null) {
            urlAction = UrlAction.NOOP;
        }
        zu4.b(str2, th);
        this.b.b(str, urlAction);
    }

    public e f() {
        return this.c;
    }

    public boolean g(Context context, String str, boolean z, Iterable iterable) {
        if (TextUtils.isEmpty(str)) {
            e(str, null, "Attempted to handle empty url.", null);
            return false;
        }
        UrlAction urlAction = UrlAction.NOOP;
        Uri parse = Uri.parse(str);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            UrlAction urlAction2 = (UrlAction) it2.next();
            if (urlAction2.shouldTryHandlingUrl(parse)) {
                try {
                    urlAction2.handleUrl(this, context, parse, z, this.d);
                    if (!this.f && !this.g && !UrlAction.IGNORE_ABOUT_SCHEME.equals(urlAction2) && !UrlAction.HANDLE_MOPUB_SCHEME.equals(urlAction2)) {
                        this.b.a(parse.toString(), urlAction2);
                        this.f = true;
                    }
                    return true;
                } catch (IntentNotResolvableException e2) {
                    zu4.b(e2.getMessage(), e2);
                    urlAction = urlAction2;
                }
            }
        }
        e(str, urlAction, "Link ignored. Unable to handle url: " + str, null);
        return false;
    }

    public void h(Context context, String str, boolean z, Iterable iterable) {
        b26.b(context);
        if (TextUtils.isEmpty(str)) {
            e(str, null, "Attempted to handle empty url.", null);
            return;
        }
        com.mopub.common.c.c(str, new c(context, z, iterable, str));
        this.g = true;
    }

    public boolean i() {
        return this.e;
    }

    public b(EnumSet enumSet, f fVar, e eVar, boolean z, String str) {
        this.a = EnumSet.copyOf(enumSet);
        this.b = fVar;
        this.c = eVar;
        this.e = z;
        this.d = str;
        this.f = false;
        this.g = false;
    }
}
