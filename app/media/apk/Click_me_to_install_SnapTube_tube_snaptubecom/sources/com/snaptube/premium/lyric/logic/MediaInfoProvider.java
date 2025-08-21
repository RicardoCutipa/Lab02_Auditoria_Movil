package com.snaptube.premium.lyric.logic;

import android.net.Uri;
import android.util.LruCache;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.lyric.model.LyricsInfo;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.b;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.bu0;
import o.fc3;
import o.fe4;
import o.i14;
import o.ia8;
import o.nf1;
import o.nn1;
import o.no5;
import o.tu2;
import o.vu0;
import o.wq7;
import o.xd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class MediaInfoProvider {
    public static final a c = new a(null);
    public static final i14 d = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.premium.lyric.logic.MediaInfoProvider$Companion$INSTANCE$2
        @Override // o.tu2
        @NotNull
        public final MediaInfoProvider invoke() {
            return new MediaInfoProvider(null);
        }
    });
    public LruCache a;
    public List b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final MediaInfoProvider a() {
            return (MediaInfoProvider) MediaInfoProvider.d.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ MediaInfoProvider(nf1 nf1Var) {
        this();
    }

    public final Object b(String str, Continuation continuation) {
        if (!no5.d()) {
            return null;
        }
        return xd0.g(nn1.b(), new MediaInfoProvider$findLocalLyricsByFileName$2(str, this, null), continuation);
    }

    public final LyricsInfo c(InputStream inputStream, fc3 fc3Var, String str) {
        LyricsInfo lyricsInfo = null;
        try {
            Result.a aVar = Result.Companion;
            LyricsInfo a2 = fc3Var.a(inputStream);
            List c2 = a2.c();
            if (c2 == null || !(!c2.isEmpty())) {
                return null;
            }
            a2.g(str);
            this.a.put(str, a2);
            return a2;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Object m508constructorimpl = Result.m508constructorimpl(c.a(th));
            if (!Result.m513isFailureimpl(m508constructorimpl)) {
                lyricsInfo = m508constructorimpl;
            }
            return lyricsInfo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LyricsInfo d(String str) {
        T t;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (!wq7.A(str)) {
            LyricsInfo lyricsInfo = (LyricsInfo) this.a.get(str);
            if (lyricsInfo != null) {
                return lyricsInfo;
            }
            for (fc3 fc3Var : this.b) {
                if (ref$ObjectRef.element == 0) {
                    InputStream openInputStream = PhoenixApplication.y().getContentResolver().openInputStream(Uri.parse(Uri.fromFile(file).toString()));
                    if (openInputStream != null) {
                        try {
                            LyricsInfo c2 = c(openInputStream, fc3Var, str);
                            bu0.a(openInputStream, null);
                            t = c2;
                        } finally {
                        }
                    } else {
                        t = 0;
                    }
                    ref$ObjectRef.element = t;
                }
            }
        }
        return (LyricsInfo) ref$ObjectRef.element;
    }

    public MediaInfoProvider() {
        this.a = new LruCache(20);
        this.b = vu0.f(new fe4(), new ia8());
    }
}
