package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.trackselection.c;
import com.google.android.exoplayer2.upstream.a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.a00;
import o.b78;
import o.bf1;
import o.c78;
import o.dg;
import o.jh6;
import o.ju;
import o.m70;
import o.ni8;
import o.r78;
import o.so4;
import o.vk4;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
/* loaded from: classes2.dex */
public final class DownloadHelper {
    @Nullable
    private static final Constructor<? extends so4> DASH_FACTORY_CONSTRUCTOR;
    @Deprecated
    public static final DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS;
    public static final DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT;
    @Deprecated
    public static final DefaultTrackSelector.Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT;
    @Nullable
    private static final Constructor<? extends so4> HLS_FACTORY_CONSTRUCTOR;
    @Nullable
    private static final Constructor<? extends so4> SS_FACTORY_CONSTRUCTOR;
    @Nullable
    private final String cacheKey;
    private Callback callback;
    private final Handler callbackHandler;
    private final String downloadType;
    private List<com.google.android.exoplayer2.trackselection.c>[][] immutableTrackSelectionsByPeriodAndRenderer;
    private boolean isPreparedWithMedia;
    private b.a[] mappedTrackInfos;
    private d mediaPreparer;
    @Nullable
    private final g mediaSource;
    private final RendererCapabilities[] rendererCapabilities;
    private final SparseIntArray scratchSet;
    private TrackGroupArray[] trackGroupArrays;
    private List<com.google.android.exoplayer2.trackselection.c>[][] trackSelectionsByPeriodAndRenderer;
    private final DefaultTrackSelector trackSelector;
    private final Uri uri;
    private final k.c window;

    /* loaded from: classes2.dex */
    public interface Callback {
        void onPrepareError(DownloadHelper downloadHelper, IOException iOException);

        void onPrepared(DownloadHelper downloadHelper);
    }

    /* loaded from: classes2.dex */
    public static class LiveContentUnsupportedException extends IOException {
    }

    /* loaded from: classes2.dex */
    public static final class d implements g.b, f.a, Handler.Callback {
        public final g a;
        public final DownloadHelper b;
        public final dg c = new bf1(true, 65536);
        public final ArrayList d = new ArrayList();
        public final Handler e = ni8.w(new Handler.Callback() { // from class: o.qq1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean c;
                c = DownloadHelper.d.this.c(message);
                return c;
            }
        });
        public final HandlerThread f;
        public final Handler g;
        public k h;
        public f[] i;
        public boolean j;

        public d(g gVar, DownloadHelper downloadHelper) {
            this.a = gVar;
            this.b = downloadHelper;
            HandlerThread handlerThread = new HandlerThread("DownloadHelper");
            this.f = handlerThread;
            handlerThread.start();
            Handler x = ni8.x(handlerThread.getLooper(), this);
            this.g = x;
            x.sendEmptyMessage(0);
        }

        @Override // com.google.android.exoplayer2.source.g.b
        public void b(g gVar, k kVar) {
            f[] fVarArr;
            if (this.h != null) {
                return;
            }
            if (kVar.n(0, new k.c()).h) {
                this.e.obtainMessage(1, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.h = kVar;
            this.i = new f[kVar.i()];
            int i = 0;
            while (true) {
                fVarArr = this.i;
                if (i >= fVarArr.length) {
                    break;
                }
                f l = this.a.l(new g.a(kVar.m(i)), this.c, 0L);
                this.i[i] = l;
                this.d.add(l);
                i++;
            }
            for (f fVar : fVarArr) {
                fVar.f(this, 0L);
            }
        }

        public final boolean c(Message message) {
            if (this.j) {
                return false;
            }
            int i = message.what;
            if (i == 0) {
                this.b.onMediaPrepared();
                return true;
            } else if (i != 1) {
                return false;
            } else {
                f();
                this.b.onMediaPreparationFailed((IOException) ni8.j(message.obj));
                return true;
            }
        }

        @Override // com.google.android.exoplayer2.source.n.a
        /* renamed from: d */
        public void e(f fVar) {
            if (this.d.contains(fVar)) {
                this.g.obtainMessage(2, fVar).sendToTarget();
            }
        }

        public void f() {
            if (this.j) {
                return;
            }
            this.j = true;
            this.g.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                int i2 = 0;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        f[] fVarArr = this.i;
                        if (fVarArr != null) {
                            int length = fVarArr.length;
                            while (i2 < length) {
                                this.a.g(fVarArr[i2]);
                                i2++;
                            }
                        }
                        this.a.a(this);
                        this.g.removeCallbacksAndMessages(null);
                        this.f.quit();
                        return true;
                    }
                    f fVar = (f) message.obj;
                    if (this.d.contains(fVar)) {
                        fVar.continueLoading(0L);
                    }
                    return true;
                }
                try {
                    if (this.i == null) {
                        this.a.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i2 < this.d.size()) {
                            ((f) this.d.get(i2)).maybeThrowPrepareError();
                            i2++;
                        }
                    }
                    this.g.sendEmptyMessageDelayed(1, 100L);
                } catch (IOException e) {
                    this.e.obtainMessage(1, e).sendToTarget();
                }
                return true;
            }
            this.a.m(this, null);
            this.g.sendEmptyMessage(1);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.f.a
        public void i(f fVar) {
            this.d.remove(fVar);
            if (this.d.isEmpty()) {
                this.g.removeMessages(1);
                this.e.sendEmptyMessage(0);
            }
        }
    }

    static {
        DefaultTrackSelector.Parameters a2 = DefaultTrackSelector.Parameters.F.f().i(true).a();
        DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT = a2;
        DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT = a2;
        DEFAULT_TRACK_SELECTOR_PARAMETERS = a2;
        DASH_FACTORY_CONSTRUCTOR = getConstructor("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory");
        SS_FACTORY_CONSTRUCTOR = getConstructor("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory");
        HLS_FACTORY_CONSTRUCTOR = getConstructor("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory");
    }

    public DownloadHelper(String str, Uri uri, @Nullable String str2, @Nullable g gVar, DefaultTrackSelector.Parameters parameters, RendererCapabilities[] rendererCapabilitiesArr) {
        this.downloadType = str;
        this.uri = uri;
        this.cacheKey = str2;
        this.mediaSource = gVar;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(parameters, new b.a());
        this.trackSelector = defaultTrackSelector;
        this.rendererCapabilities = rendererCapabilitiesArr;
        this.scratchSet = new SparseIntArray();
        defaultTrackSelector.b(new b78.a() { // from class: o.mq1
            @Override // o.b78.a
            public final void onTrackSelectionsInvalidated() {
                DownloadHelper.lambda$new$0();
            }
        }, new c());
        this.callbackHandler = new Handler(ni8.P());
        this.window = new k.c();
    }

    @EnsuresNonNull({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void assertPreparedWithMedia() {
        ju.g(this.isPreparedWithMedia);
    }

    public static g createMediaSource(DownloadRequest downloadRequest, a.InterfaceC0227a interfaceC0227a) {
        return createMediaSource(downloadRequest, interfaceC0227a, null);
    }

    private static g createMediaSourceInternal(@Nullable Constructor<? extends so4> constructor, Uri uri, a.InterfaceC0227a interfaceC0227a, @Nullable com.google.android.exoplayer2.drm.a aVar, @Nullable List<StreamKey> list) {
        if (constructor != null) {
            try {
                so4 newInstance = constructor.newInstance(interfaceC0227a);
                if (aVar != null) {
                    newInstance.b(aVar);
                }
                if (list != null) {
                    newInstance.a(list);
                }
                return (g) ju.e(newInstance.createMediaSource(uri));
            } catch (Exception e) {
                throw new IllegalStateException("Failed to instantiate media source.", e);
            }
        }
        throw new IllegalStateException("Module missing to create media source.");
    }

    @Deprecated
    public static DownloadHelper forDash(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forDash(uri, interfaceC0227a, jh6Var, null, DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT);
    }

    @Deprecated
    public static DownloadHelper forHls(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forHls(uri, interfaceC0227a, jh6Var, null, DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT);
    }

    @Deprecated
    public static DownloadHelper forProgressive(Uri uri) {
        return forProgressive(uri, (String) null);
    }

    @Deprecated
    public static DownloadHelper forSmoothStreaming(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forSmoothStreaming(uri, interfaceC0227a, jh6Var, null, DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT);
    }

    @Nullable
    private static Constructor<? extends so4> getConstructor(String str) {
        try {
            return Class.forName(str).asSubclass(so4.class).getConstructor(a.InterfaceC0227a.class);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e);
        }
    }

    public static DefaultTrackSelector.Parameters getDefaultTrackSelectorParameters(Context context) {
        return DefaultTrackSelector.Parameters.h(context).f().i(true).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMediaPreparationFailed$3(IOException iOException) {
        ((Callback) ju.e(this.callback)).onPrepareError(this, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMediaPrepared$2() {
        ((Callback) ju.e(this.callback)).onPrepared(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$1(Callback callback) {
        callback.onPrepared(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaPreparationFailed(final IOException iOException) {
        ((Handler) ju.e(this.callbackHandler)).post(new Runnable() { // from class: o.nq1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadHelper.this.lambda$onMediaPreparationFailed$3(iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaPrepared() {
        ju.e(this.mediaPreparer);
        ju.e(this.mediaPreparer.i);
        ju.e(this.mediaPreparer.h);
        int length = this.mediaPreparer.i.length;
        int length2 = this.rendererCapabilities.length;
        this.trackSelectionsByPeriodAndRenderer = (List[][]) Array.newInstance(List.class, length, length2);
        this.immutableTrackSelectionsByPeriodAndRenderer = (List[][]) Array.newInstance(List.class, length, length2);
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < length2; i2++) {
                this.trackSelectionsByPeriodAndRenderer[i][i2] = new ArrayList();
                this.immutableTrackSelectionsByPeriodAndRenderer[i][i2] = Collections.unmodifiableList(this.trackSelectionsByPeriodAndRenderer[i][i2]);
            }
        }
        this.trackGroupArrays = new TrackGroupArray[length];
        this.mappedTrackInfos = new b.a[length];
        for (int i3 = 0; i3 < length; i3++) {
            this.trackGroupArrays[i3] = this.mediaPreparer.i[i3].getTrackGroups();
            this.trackSelector.d(runTrackSelection(i3).d);
            this.mappedTrackInfos[i3] = (b.a) ju.e(this.trackSelector.g());
        }
        setPreparedWithMedia();
        ((Handler) ju.e(this.callbackHandler)).post(new Runnable() { // from class: o.pq1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadHelper.this.lambda$onMediaPrepared$2();
            }
        });
    }

    @RequiresNonNull({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
    private c78 runTrackSelection(int i) {
        try {
            c78 e = this.trackSelector.e(this.rendererCapabilities, this.trackGroupArrays[i], new g.a(this.mediaPreparer.h.m(i)), this.mediaPreparer.h);
            for (int i2 = 0; i2 < e.a; i2++) {
                com.google.android.exoplayer2.trackselection.c a2 = e.c.a(i2);
                if (a2 != null) {
                    List<com.google.android.exoplayer2.trackselection.c> list = this.trackSelectionsByPeriodAndRenderer[i][i2];
                    int i3 = 0;
                    while (true) {
                        if (i3 < list.size()) {
                            com.google.android.exoplayer2.trackselection.c cVar = list.get(i3);
                            if (cVar.getTrackGroup() == a2.getTrackGroup()) {
                                this.scratchSet.clear();
                                for (int i4 = 0; i4 < cVar.length(); i4++) {
                                    this.scratchSet.put(cVar.getIndexInTrackGroup(i4), 0);
                                }
                                for (int i5 = 0; i5 < a2.length(); i5++) {
                                    this.scratchSet.put(a2.getIndexInTrackGroup(i5), 0);
                                }
                                int[] iArr = new int[this.scratchSet.size()];
                                for (int i6 = 0; i6 < this.scratchSet.size(); i6++) {
                                    iArr[i6] = this.scratchSet.keyAt(i6);
                                }
                                list.set(i3, new b(cVar.getTrackGroup(), iArr));
                            } else {
                                i3++;
                            }
                        } else {
                            list.add(a2);
                            break;
                        }
                    }
                }
            }
            return e;
        } catch (ExoPlaybackException e2) {
            throw new UnsupportedOperationException(e2);
        }
    }

    @RequiresNonNull({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void setPreparedWithMedia() {
        this.isPreparedWithMedia = true;
    }

    public void addAudioLanguagesToSelection(String... strArr) {
        assertPreparedWithMedia();
        for (int i = 0; i < this.mappedTrackInfos.length; i++) {
            DefaultTrackSelector.d f = DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT.f();
            b.a aVar = this.mappedTrackInfos[i];
            int c2 = aVar.c();
            for (int i2 = 0; i2 < c2; i2++) {
                if (aVar.d(i2) != 1) {
                    f.n(i2, true);
                }
            }
            for (String str : strArr) {
                f.k(str);
                addTrackSelection(i, f.a());
            }
        }
    }

    public void addTextLanguagesToSelection(boolean z, String... strArr) {
        assertPreparedWithMedia();
        for (int i = 0; i < this.mappedTrackInfos.length; i++) {
            DefaultTrackSelector.d f = DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT.f();
            b.a aVar = this.mappedTrackInfos[i];
            int c2 = aVar.c();
            for (int i2 = 0; i2 < c2; i2++) {
                if (aVar.d(i2) != 3) {
                    f.n(i2, true);
                }
            }
            f.o(z);
            for (String str : strArr) {
                f.l(str);
                addTrackSelection(i, f.a());
            }
        }
    }

    public void addTrackSelection(int i, DefaultTrackSelector.Parameters parameters) {
        assertPreparedWithMedia();
        this.trackSelector.L(parameters);
        runTrackSelection(i);
    }

    public void addTrackSelectionForSingleRenderer(int i, int i2, DefaultTrackSelector.Parameters parameters, List<DefaultTrackSelector.SelectionOverride> list) {
        boolean z;
        assertPreparedWithMedia();
        DefaultTrackSelector.d f = parameters.f();
        for (int i3 = 0; i3 < this.mappedTrackInfos[i].c(); i3++) {
            if (i3 != i2) {
                z = true;
            } else {
                z = false;
            }
            f.n(i3, z);
        }
        if (list.isEmpty()) {
            addTrackSelection(i, f.a());
            return;
        }
        TrackGroupArray e = this.mappedTrackInfos[i].e(i2);
        for (int i4 = 0; i4 < list.size(); i4++) {
            f.p(i2, e, list.get(i4));
            addTrackSelection(i, f.a());
        }
    }

    public void clearTrackSelections(int i) {
        assertPreparedWithMedia();
        for (int i2 = 0; i2 < this.rendererCapabilities.length; i2++) {
            this.trackSelectionsByPeriodAndRenderer[i][i2].clear();
        }
    }

    public DownloadRequest getDownloadRequest(@Nullable byte[] bArr) {
        return getDownloadRequest(this.uri.toString(), bArr);
    }

    @Nullable
    public Object getManifest() {
        if (this.mediaSource == null) {
            return null;
        }
        assertPreparedWithMedia();
        if (this.mediaPreparer.h.p() <= 0) {
            return null;
        }
        return this.mediaPreparer.h.n(0, this.window).c;
    }

    public b.a getMappedTrackInfo(int i) {
        assertPreparedWithMedia();
        return this.mappedTrackInfos[i];
    }

    public int getPeriodCount() {
        if (this.mediaSource == null) {
            return 0;
        }
        assertPreparedWithMedia();
        return this.trackGroupArrays.length;
    }

    public TrackGroupArray getTrackGroups(int i) {
        assertPreparedWithMedia();
        return this.trackGroupArrays[i];
    }

    public List<com.google.android.exoplayer2.trackselection.c> getTrackSelections(int i, int i2) {
        assertPreparedWithMedia();
        return this.immutableTrackSelectionsByPeriodAndRenderer[i][i2];
    }

    public void prepare(final Callback callback) {
        boolean z;
        if (this.callback == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.callback = callback;
        g gVar = this.mediaSource;
        if (gVar != null) {
            this.mediaPreparer = new d(gVar, this);
        } else {
            this.callbackHandler.post(new Runnable() { // from class: o.oq1
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadHelper.this.lambda$prepare$1(callback);
                }
            });
        }
    }

    public void release() {
        d dVar = this.mediaPreparer;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void replaceTrackSelections(int i, DefaultTrackSelector.Parameters parameters) {
        clearTrackSelections(i);
        addTrackSelection(i, parameters);
    }

    public static g createMediaSource(DownloadRequest downloadRequest, a.InterfaceC0227a interfaceC0227a, @Nullable com.google.android.exoplayer2.drm.a aVar) {
        Constructor<? extends so4> constructor;
        String str = downloadRequest.type;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3680:
                if (str.equals(DownloadRequest.TYPE_SS)) {
                    c2 = 0;
                    break;
                }
                break;
            case 103407:
                if (str.equals(DownloadRequest.TYPE_HLS)) {
                    c2 = 1;
                    break;
                }
                break;
            case 3075986:
                if (str.equals(DownloadRequest.TYPE_DASH)) {
                    c2 = 2;
                    break;
                }
                break;
            case 1131547531:
                if (str.equals(DownloadRequest.TYPE_PROGRESSIVE)) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                constructor = SS_FACTORY_CONSTRUCTOR;
                break;
            case 1:
                constructor = HLS_FACTORY_CONSTRUCTOR;
                break;
            case 2:
                constructor = DASH_FACTORY_CONSTRUCTOR;
                break;
            case 3:
                return new k.a(interfaceC0227a).e(downloadRequest.customCacheKey).createMediaSource(downloadRequest.uri);
            default:
                throw new IllegalStateException("Unsupported type: " + downloadRequest.type);
        }
        return createMediaSourceInternal(constructor, downloadRequest.uri, interfaceC0227a, aVar, downloadRequest.streamKeys);
    }

    public static DownloadHelper forDash(Context context, Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forDash(uri, interfaceC0227a, jh6Var, null, getDefaultTrackSelectorParameters(context));
    }

    public static DownloadHelper forHls(Context context, Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forHls(uri, interfaceC0227a, jh6Var, null, getDefaultTrackSelectorParameters(context));
    }

    public static DownloadHelper forProgressive(Context context, Uri uri) {
        return forProgressive(context, uri, null);
    }

    public static DownloadHelper forSmoothStreaming(Context context, Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var) {
        return forSmoothStreaming(uri, interfaceC0227a, jh6Var, null, getDefaultTrackSelectorParameters(context));
    }

    public DownloadRequest getDownloadRequest(String str, @Nullable byte[] bArr) {
        if (this.mediaSource == null) {
            return new DownloadRequest(str, this.downloadType, this.uri, Collections.emptyList(), this.cacheKey, bArr);
        }
        assertPreparedWithMedia();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = this.trackSelectionsByPeriodAndRenderer.length;
        for (int i = 0; i < length; i++) {
            arrayList2.clear();
            int length2 = this.trackSelectionsByPeriodAndRenderer[i].length;
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList2.addAll(this.trackSelectionsByPeriodAndRenderer[i][i2]);
            }
            arrayList.addAll(this.mediaPreparer.i[i].d(arrayList2));
        }
        return new DownloadRequest(str, this.downloadType, this.uri, arrayList, this.cacheKey, bArr);
    }

    @Deprecated
    public static DownloadHelper forProgressive(Uri uri, @Nullable String str) {
        return new DownloadHelper(DownloadRequest.TYPE_PROGRESSIVE, uri, str, null, DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT, new RendererCapabilities[0]);
    }

    public static DownloadHelper forDash(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var, @Nullable com.google.android.exoplayer2.drm.a aVar, DefaultTrackSelector.Parameters parameters) {
        return new DownloadHelper(DownloadRequest.TYPE_DASH, uri, null, createMediaSourceInternal(DASH_FACTORY_CONSTRUCTOR, uri, interfaceC0227a, aVar, null), parameters, ni8.W(jh6Var));
    }

    public static DownloadHelper forHls(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var, @Nullable com.google.android.exoplayer2.drm.a aVar, DefaultTrackSelector.Parameters parameters) {
        return new DownloadHelper(DownloadRequest.TYPE_HLS, uri, null, createMediaSourceInternal(HLS_FACTORY_CONSTRUCTOR, uri, interfaceC0227a, aVar, null), parameters, ni8.W(jh6Var));
    }

    public static DownloadHelper forProgressive(Context context, Uri uri, @Nullable String str) {
        return new DownloadHelper(DownloadRequest.TYPE_PROGRESSIVE, uri, str, null, getDefaultTrackSelectorParameters(context), new RendererCapabilities[0]);
    }

    public static DownloadHelper forSmoothStreaming(Uri uri, a.InterfaceC0227a interfaceC0227a, jh6 jh6Var, @Nullable com.google.android.exoplayer2.drm.a aVar, DefaultTrackSelector.Parameters parameters) {
        return new DownloadHelper(DownloadRequest.TYPE_SS, uri, null, createMediaSourceInternal(SS_FACTORY_CONSTRUCTOR, uri, interfaceC0227a, aVar, null), parameters, ni8.W(jh6Var));
    }

    /* loaded from: classes2.dex */
    public static final class c implements a00 {
        public c() {
        }

        @Override // o.a00
        public r78 d() {
            return null;
        }

        @Override // o.a00
        public long getBitrateEstimate() {
            return 0L;
        }

        @Override // o.a00
        public void c(a00.a aVar) {
        }

        @Override // o.a00
        public void a(Handler handler, a00.a aVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends m70 {

        /* loaded from: classes2.dex */
        public static final class a implements c.b {
            public a() {
            }

            @Override // com.google.android.exoplayer2.trackselection.c.b
            public com.google.android.exoplayer2.trackselection.c[] a(c.a[] aVarArr, a00 a00Var) {
                b bVar;
                com.google.android.exoplayer2.trackselection.c[] cVarArr = new com.google.android.exoplayer2.trackselection.c[aVarArr.length];
                for (int i = 0; i < aVarArr.length; i++) {
                    c.a aVar = aVarArr[i];
                    if (aVar == null) {
                        bVar = null;
                    } else {
                        bVar = new b(aVar.a, aVar.b);
                    }
                    cVarArr[i] = bVar;
                }
                return cVarArr;
            }
        }

        public b(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public int getSelectedIndex() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public int getSelectionReason() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public void b(long j, long j2, long j3, List list, vk4[] vk4VarArr) {
        }
    }
}
