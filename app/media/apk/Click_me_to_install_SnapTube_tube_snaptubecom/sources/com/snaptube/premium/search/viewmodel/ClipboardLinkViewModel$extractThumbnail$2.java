package com.snaptube.premium.search.viewmodel;

import android.content.Context;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.extractor.a;
import com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel;
import com.snaptube.search.SearchResult;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.proto.Video;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.be1;
import o.c61;
import o.cr3;
import o.dd7;
import o.dd8;
import o.dr3;
import o.fb1;
import o.h28;
import o.hb9;
import o.jh0;
import o.jv2;
import o.k07;
import o.kh0;
import o.nr7;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel$extractThumbnail$2", f = "ClipboardLinkViewModel.kt", i = {0}, l = {179}, m = "invokeSuspend", n = {"extractMediaRequest"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nClipboardLinkViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardLinkViewModel.kt\ncom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel$extractThumbnail$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,177:1\n1#2:178\n314#3,11:179\n*S KotlinDebug\n*F\n+ 1 ClipboardLinkViewModel.kt\ncom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel$extractThumbnail$2\n*L\n118#1:179,11\n*E\n"})
/* loaded from: classes4.dex */
public final class ClipboardLinkViewModel$extractThumbnail$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $pos;
    final /* synthetic */ String $url;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipboardLinkViewModel$extractThumbnail$2(String str, Context context, String str2, Continuation<? super ClipboardLinkViewModel$extractThumbnail$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$context = context;
        this.$pos = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ClipboardLinkViewModel$extractThumbnail$2(this.$url, this.$context, this.$pos, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SearchResult.Entity entity;
        Video video;
        List<SearchResult.Entity> entities;
        Object obj2;
        String e;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                a aVar = (a) this.L$0;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            if (hb9.q(this.$url)) {
                try {
                    SearchResult listPlaylist = ((com.snaptube.premium.activity.a) fb1.a(this.$context)).w().listPlaylist(this.$url, null);
                    if (listPlaylist != null && (entities = listPlaylist.getEntities()) != null) {
                        Iterator<T> it2 = entities.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj2 = it2.next();
                                SearchResult.Entity entity2 = (SearchResult.Entity) obj2;
                                if (entity2.isVideo() && (e = k07.e.e(entity2.getVideo())) != null && e.length() != 0) {
                                    break;
                                }
                            } else {
                                obj2 = null;
                                break;
                            }
                        }
                        entity = (SearchResult.Entity) obj2;
                    } else {
                        entity = null;
                    }
                    k07.a aVar2 = k07.e;
                    if (entity != null) {
                        video = entity.getVideo();
                    } else {
                        video = null;
                    }
                    return aVar2.e(video);
                } catch (Exception e2) {
                    ProductionEnv.printStacktrace(e2);
                    return null;
                }
            } else if (!dd7.a(this.$url)) {
                return null;
            } else {
                a a = new a.C0405a(this.$url, this.$pos).b("EXTRACT_FROM_ASYNC").c(false).a();
                this.L$0 = a;
                this.label = 1;
                final kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(this), 1);
                kh0Var.y();
                PhoenixApplication.N().r(a).S(new ClipboardLinkViewModel.b(new vu2() { // from class: com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel$extractThumbnail$2$1$1
                    @Override // o.vu2
                    @Nullable
                    public final String invoke(VideoInfo videoInfo) {
                        if (videoInfo != null) {
                            return h28.b(videoInfo);
                        }
                        return null;
                    }
                })).v0(new nr7() { // from class: com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel$extractThumbnail$2$1$2
                    @Override // o.qd5
                    /* renamed from: c */
                    public void onNext(String str) {
                        jh0.this.resumeWith(Result.m508constructorimpl(str));
                    }

                    @Override // o.qd5
                    public void onCompleted() {
                        if (jh0.this.isActive()) {
                            jh0.this.resumeWith(Result.m508constructorimpl(null));
                        }
                    }

                    @Override // o.qd5
                    public void onError(Throwable th) {
                        cr3.f(th, "e");
                        if (jh0.this.isActive()) {
                            jh0.this.resumeWith(Result.m508constructorimpl(null));
                        }
                    }

                    @Override // o.nr7
                    public void onStart() {
                        super.onStart();
                        jh0.this.A(new vu2() { // from class: com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel$extractThumbnail$2$1$2$onStart$1
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                invoke((Throwable) obj3);
                                return dd8.a;
                            }

                            public final void invoke(@Nullable Throwable th) {
                                unsubscribe();
                            }
                        });
                    }
                });
                obj = kh0Var.u();
                if (obj == dr3.f()) {
                    be1.c(this);
                }
                if (obj == f) {
                    return f;
                }
            }
        }
        return (String) obj;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super String> continuation) {
        return ((ClipboardLinkViewModel$extractThumbnail$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
