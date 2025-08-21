package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.util.Logger;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import o.bu0;
import o.cr3;
import o.dd8;
import o.nf1;
import o.ve5;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\u000f\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00020\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/vungle/ads/internal/omsdk/OMInjector;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "lines", "Ljava/io/File;", "outputFile", "writeToFile", "(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "Lo/dd8;", "init", "()V", "dir", "", "injectJsFiles$vungle_ads_release", "(Ljava/io/File;)Ljava/util/List;", "injectJsFiles", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "contextRef", "Ljava/util/concurrent/atomic/AtomicReference;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class OMInjector {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String OM_SDK_JS = "omsdk.js";
    @NotNull
    private static final String OM_SESSION_JS = "omsdk-session.js";
    @NotNull
    private final AtomicReference<Context> contextRef;
    @NotNull
    private final Handler uiHandler;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/internal/omsdk/OMInjector$Companion;", "", "()V", "OM_SDK_JS", "", "OM_SESSION_JS", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public OMInjector(@NotNull Context context) {
        cr3.f(context, "context");
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.contextRef = new AtomicReference<>(context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: init$lambda-2  reason: not valid java name */
    public static final void m320init$lambda2(OMInjector oMInjector) {
        Object m508constructorimpl;
        cr3.f(oMInjector, "this$0");
        try {
            Result.a aVar = Result.Companion;
            if (!ve5.b()) {
                ve5.a(oMInjector.contextRef.get());
            }
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
        if (m511exceptionOrNullimpl != null) {
            Logger.Companion companion = Logger.Companion;
            companion.e("OMSDK", "error: " + m511exceptionOrNullimpl.getLocalizedMessage());
        }
    }

    private final File writeToFile(String str, File file) {
        if (str != null) {
            FileWriter fileWriter = new FileWriter(file);
            try {
                fileWriter.write(str);
                fileWriter.flush();
                bu0.a(fileWriter, null);
                return file;
            } finally {
            }
        } else {
            throw new IOException("omsdk js must not be null");
        }
    }

    public final void init() {
        this.uiHandler.post(new Runnable() { // from class: o.nc5
            @Override // java.lang.Runnable
            public final void run() {
                OMInjector.m320init$lambda2(OMInjector.this);
            }
        });
    }

    @WorkerThread
    @NotNull
    public final List<File> injectJsFiles$vungle_ads_release(@NotNull File file) {
        cr3.f(file, "dir");
        ArrayList arrayList = new ArrayList();
        Res res = Res.INSTANCE;
        arrayList.add(writeToFile(res.getOM_JS$vungle_ads_release(), new File(file, OM_SDK_JS)));
        arrayList.add(writeToFile(res.getOM_SESSION_JS$vungle_ads_release(), new File(file, OM_SESSION_JS)));
        return arrayList;
    }
}
