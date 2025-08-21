package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.window.core.Version;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.player_guide.f;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.nf1;
import o.p92;
import o.v39;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 -2\u00020\u0001:\u0005\u0018\u001d.\u0013/B\u001d\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020(0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Landroidx/window/layout/SidecarCompat;", "Lo/p92;", "Landroidx/window/sidecar/SidecarInterface;", "sidecar", "Landroidx/window/layout/SidecarAdapter;", "sidecarAdapter", "<init>", "(Landroidx/window/sidecar/SidecarInterface;Landroidx/window/layout/SidecarAdapter;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Lo/dd8;", "j", "(Landroid/app/Activity;)V", CampaignEx.JSON_KEY_AD_K, "Lo/p92$a;", "extensionCallback", com.snaptube.player_guide.c.a, "(Lo/p92$a;)V", "Lo/v39;", h.a, "(Landroid/app/Activity;)Lo/v39;", "a", "Landroid/os/IBinder;", "windowToken", "i", "(Landroid/os/IBinder;Landroid/app/Activity;)V", "b", "", "l", "()Z", "Landroidx/window/sidecar/SidecarInterface;", "g", "()Landroidx/window/sidecar/SidecarInterface;", "Landroidx/window/layout/SidecarAdapter;", "", "Ljava/util/Map;", "windowListenerRegisteredContexts", "Landroid/content/ComponentCallbacks;", "d", "componentCallbackMap", "e", "Lo/p92$a;", f.c, "DistinctSidecarElementCallback", "TranslatingCallback", "window_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes.dex */
public final class SidecarCompat implements p92 {
    @NotNull
    public static final a f = new a(null);
    @Nullable
    private final SidecarInterface a;
    @NotNull
    private final SidecarAdapter b;
    @NotNull
    private final Map<IBinder, Activity> c;
    @NotNull
    private final Map<Activity, ComponentCallbacks> d;
    @Nullable
    private p92.a e;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/window/layout/SidecarCompat$DistinctSidecarElementCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/layout/SidecarAdapter;", "sidecarAdapter", "callbackInterface", "<init>", "(Landroidx/window/layout/SidecarAdapter;Landroidx/window/sidecar/SidecarInterface$SidecarCallback;)V", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lo/dd8;", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", BidResponsed.KEY_TOKEN, "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "a", "Landroidx/window/layout/SidecarAdapter;", "b", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Ljava/util/concurrent/locks/ReentrantLock;", com.snaptube.player_guide.c.a, "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "d", "Landroidx/window/sidecar/SidecarDeviceState;", "lastDeviceState", "Ljava/util/WeakHashMap;", "e", "Ljava/util/WeakHashMap;", "mActivityWindowLayoutInfo", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public static final class DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {
        @NotNull
        private final SidecarAdapter a;
        @NotNull
        private final SidecarInterface.SidecarCallback b;
        @NotNull
        private final ReentrantLock c;
        @GuardedBy("lock")
        @Nullable
        private SidecarDeviceState d;
        @GuardedBy("mLock")
        @NotNull
        private final WeakHashMap<IBinder, SidecarWindowLayoutInfo> e;

        public DistinctSidecarElementCallback(@NotNull SidecarAdapter sidecarAdapter, @NotNull SidecarInterface.SidecarCallback sidecarCallback) {
            cr3.f(sidecarAdapter, "sidecarAdapter");
            cr3.f(sidecarCallback, "callbackInterface");
            this.a = sidecarAdapter;
            this.b = sidecarCallback;
            this.c = new ReentrantLock();
            this.e = new WeakHashMap<>();
        }

        public void onDeviceStateChanged(@NotNull SidecarDeviceState sidecarDeviceState) {
            cr3.f(sidecarDeviceState, "newDeviceState");
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.a.a(this.d, sidecarDeviceState)) {
                    return;
                }
                this.d = sidecarDeviceState;
                this.b.onDeviceStateChanged(sidecarDeviceState);
                dd8 dd8Var = dd8.a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public void onWindowLayoutChanged(@NotNull IBinder iBinder, @NotNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            cr3.f(iBinder, BidResponsed.KEY_TOKEN);
            cr3.f(sidecarWindowLayoutInfo, "newLayout");
            synchronized (this.c) {
                if (this.a.d(this.e.get(iBinder), sidecarWindowLayoutInfo)) {
                    return;
                }
                this.e.put(iBinder, sidecarWindowLayoutInfo);
                this.b.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/window/layout/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "<init>", "(Landroidx/window/layout/SidecarCompat;)V", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lo/dd8;", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {
        final /* synthetic */ SidecarCompat a;

        public TranslatingCallback(SidecarCompat sidecarCompat) {
            cr3.f(sidecarCompat, "this$0");
            this.a = sidecarCompat;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDeviceStateChanged(@NotNull SidecarDeviceState sidecarDeviceState) {
            SidecarInterface g;
            cr3.f(sidecarDeviceState, "newDeviceState");
            Collection<Activity> values = this.a.c.values();
            SidecarCompat sidecarCompat = this.a;
            for (Activity activity : values) {
                IBinder a = SidecarCompat.f.a(activity);
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
                if (a != null && (g = sidecarCompat.g()) != null) {
                    sidecarWindowLayoutInfo = g.getWindowLayoutInfo(a);
                }
                p92.a aVar = sidecarCompat.e;
                if (aVar != null) {
                    aVar.a(activity, sidecarCompat.b.f(sidecarWindowLayoutInfo, sidecarDeviceState));
                }
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(@NotNull IBinder iBinder, @NotNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            SidecarDeviceState deviceState;
            cr3.f(iBinder, "windowToken");
            cr3.f(sidecarWindowLayoutInfo, "newLayout");
            Activity activity = (Activity) this.a.c.get(iBinder);
            if (activity != null) {
                SidecarAdapter sidecarAdapter = this.a.b;
                SidecarInterface g = this.a.g();
                if (g == null) {
                    deviceState = null;
                } else {
                    deviceState = g.getDeviceState();
                }
                if (deviceState == null) {
                    deviceState = new SidecarDeviceState();
                }
                v39 f = sidecarAdapter.f(sidecarWindowLayoutInfo, deviceState);
                p92.a aVar = this.a.e;
                if (aVar != null) {
                    aVar.a(activity, f);
                    return;
                }
                return;
            }
            Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/SidecarCompat$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/sidecar/SidecarInterface;", "b", "(Landroid/content/Context;)Landroidx/window/sidecar/SidecarInterface;", "Landroid/app/Activity;", "activity", "Landroid/os/IBinder;", "a", "(Landroid/app/Activity;)Landroid/os/IBinder;", "Landroidx/window/core/Version;", com.snaptube.player_guide.c.a, "()Landroidx/window/core/Version;", "sidecarVersion", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        @Nullable
        public final IBinder a(@Nullable Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        @Nullable
        public final SidecarInterface b(@NotNull Context context) {
            cr3.f(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        @Nullable
        public final Version c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                return Version.f.b(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/SidecarCompat$b;", "Lo/p92$a;", "callbackInterface", "<init>", "(Lo/p92$a;)V", "Landroid/app/Activity;", "activity", "Lo/v39;", "newLayout", "Lo/dd8;", "a", "(Landroid/app/Activity;Lo/v39;)V", "Lo/p92$a;", "Ljava/util/concurrent/locks/ReentrantLock;", "b", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/WeakHashMap;", com.snaptube.player_guide.c.a, "Ljava/util/WeakHashMap;", "activityWindowLayoutInfo", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public static final class b implements p92.a {
        @NotNull
        private final p92.a a;
        @NotNull
        private final ReentrantLock b;
        @GuardedBy("mLock")
        @NotNull
        private final WeakHashMap<Activity, v39> c;

        public b(@NotNull p92.a aVar) {
            cr3.f(aVar, "callbackInterface");
            this.a = aVar;
            this.b = new ReentrantLock();
            this.c = new WeakHashMap<>();
        }

        @Override // o.p92.a
        public void a(@NotNull Activity activity, @NotNull v39 v39Var) {
            cr3.f(activity, "activity");
            cr3.f(v39Var, "newLayout");
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                if (cr3.a(v39Var, this.c.get(activity))) {
                    return;
                }
                this.c.put(activity, v39Var);
                reentrantLock.unlock();
                this.a.a(activity, v39Var);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00040\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/SidecarCompat$c;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/window/layout/SidecarCompat;", "sidecarCompat", "Landroid/app/Activity;", "activity", "<init>", "(Landroidx/window/layout/SidecarCompat;Landroid/app/Activity;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "a", "Landroidx/window/layout/SidecarCompat;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ref/WeakReference;", "activityWeakReference", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public static final class c implements View.OnAttachStateChangeListener {
        @NotNull
        private final SidecarCompat a;
        @NotNull
        private final WeakReference<Activity> b;

        public c(@NotNull SidecarCompat sidecarCompat, @NotNull Activity activity) {
            cr3.f(sidecarCompat, "sidecarCompat");
            cr3.f(activity, "activity");
            this.a = sidecarCompat;
            this.b = new WeakReference<>(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View view) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            view.removeOnAttachStateChangeListener(this);
            Activity activity = this.b.get();
            IBinder a = SidecarCompat.f.a(activity);
            if (activity == null || a == null) {
                return;
            }
            this.a.i(a, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View view) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/window/layout/SidecarCompat$d", "Landroid/content/ComponentCallbacks;", "Landroid/content/res/Configuration;", "newConfig", "Lo/dd8;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes.dex */
    public static final class d implements ComponentCallbacks {
        final /* synthetic */ Activity b;

        public d(Activity activity) {
            this.b = activity;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration configuration) {
            cr3.f(configuration, "newConfig");
            p92.a aVar = SidecarCompat.this.e;
            if (aVar != null) {
                Activity activity = this.b;
                aVar.a(activity, SidecarCompat.this.h(activity));
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    @VisibleForTesting
    public SidecarCompat(@VisibleForTesting @Nullable SidecarInterface sidecarInterface, @NotNull SidecarAdapter sidecarAdapter) {
        cr3.f(sidecarAdapter, "sidecarAdapter");
        this.a = sidecarInterface;
        this.b = sidecarAdapter;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    private final void j(Activity activity) {
        if (this.d.get(activity) == null) {
            d dVar = new d(activity);
            this.d.put(activity, dVar);
            activity.registerComponentCallbacks(dVar);
        }
    }

    private final void k(Activity activity) {
        activity.unregisterComponentCallbacks(this.d.get(activity));
        this.d.remove(activity);
    }

    @Override // o.p92
    public void a(@NotNull Activity activity) {
        cr3.f(activity, "activity");
        IBinder a2 = f.a(activity);
        if (a2 != null) {
            i(a2, activity);
            return;
        }
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, activity));
    }

    @Override // o.p92
    public void b(@NotNull Activity activity) {
        boolean z;
        SidecarInterface sidecarInterface;
        cr3.f(activity, "activity");
        IBinder a2 = f.a(activity);
        if (a2 == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(a2);
        }
        k(activity);
        if (this.c.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.c.remove(a2);
        if (z && (sidecarInterface = this.a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(true);
        }
    }

    @Override // o.p92
    public void c(@NotNull p92.a aVar) {
        cr3.f(aVar, "extensionCallback");
        this.e = new b(aVar);
        SidecarInterface sidecarInterface = this.a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctSidecarElementCallback(this.b, new TranslatingCallback(this)));
        }
    }

    @Nullable
    public final SidecarInterface g() {
        return this.a;
    }

    @VisibleForTesting
    @NotNull
    public final v39 h(@NotNull Activity activity) {
        SidecarWindowLayoutInfo windowLayoutInfo;
        cr3.f(activity, "activity");
        IBinder a2 = f.a(activity);
        if (a2 == null) {
            return new v39(vu0.j());
        }
        SidecarInterface sidecarInterface = this.a;
        SidecarDeviceState sidecarDeviceState = null;
        if (sidecarInterface == null) {
            windowLayoutInfo = null;
        } else {
            windowLayoutInfo = sidecarInterface.getWindowLayoutInfo(a2);
        }
        SidecarAdapter sidecarAdapter = this.b;
        SidecarInterface sidecarInterface2 = this.a;
        if (sidecarInterface2 != null) {
            sidecarDeviceState = sidecarInterface2.getDeviceState();
        }
        if (sidecarDeviceState == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return sidecarAdapter.f(windowLayoutInfo, sidecarDeviceState);
    }

    public final void i(@NotNull IBinder iBinder, @NotNull Activity activity) {
        SidecarInterface sidecarInterface;
        cr3.f(iBinder, "windowToken");
        cr3.f(activity, "activity");
        this.c.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (this.c.size() == 1 && (sidecarInterface = this.a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        p92.a aVar = this.e;
        if (aVar != null) {
            aVar.a(activity, h(activity));
        }
        j(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af A[Catch: all -> 0x018b, TRY_LEAVE, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0173 A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f A[Catch: all -> 0x018b, TryCatch #2 {all -> 0x018b, blocks: (B:3:0x0002, B:13:0x0024, B:15:0x002c, B:19:0x0034, B:23:0x003c, B:34:0x005d, B:36:0x0065, B:46:0x0084, B:48:0x008a, B:58:0x00a9, B:60:0x00af, B:62:0x00b5, B:68:0x00e7, B:69:0x0103, B:71:0x0106, B:73:0x0131, B:76:0x013b, B:77:0x0142, B:78:0x0143, B:79:0x014a, B:64:0x00b8, B:66:0x00df, B:80:0x014b, B:81:0x0152, B:82:0x0153, B:83:0x015a, B:84:0x015b, B:85:0x0166, B:57:0x00a5, B:51:0x0090, B:54:0x0097, B:86:0x0167, B:87:0x0172, B:45:0x0080, B:39:0x006b, B:42:0x0072, B:88:0x0173, B:89:0x017e, B:33:0x0059, B:27:0x0044, B:30:0x004b, B:22:0x0039, B:18:0x0031, B:90:0x017f, B:91:0x018a, B:12:0x0020, B:6:0x0009, B:9:0x0010), top: B:98:0x0002, inners: #0, #1 }] */
    @android.annotation.SuppressLint({"BanUncheckedReflection"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean l() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.SidecarCompat.l():boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SidecarCompat(@NotNull Context context) {
        this(f.b(context), new SidecarAdapter(null, 1, null));
        cr3.f(context, "context");
    }
}
