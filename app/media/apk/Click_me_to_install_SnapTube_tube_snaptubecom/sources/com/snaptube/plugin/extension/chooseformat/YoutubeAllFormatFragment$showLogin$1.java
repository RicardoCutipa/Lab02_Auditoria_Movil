package com.snaptube.plugin.extension.chooseformat;

import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.tu2;
import o.vu2;
import o.w3;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class YoutubeAllFormatFragment$showLogin$1 extends Lambda implements tu2 {
    final /* synthetic */ YoutubeAllFormatFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubeAllFormatFragment$showLogin$1(YoutubeAllFormatFragment youtubeAllFormatFragment) {
        super(0);
        this.this$0 = youtubeAllFormatFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Throwable th) {
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m115invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m115invoke() {
        YoutubeAllFormatFragment youtubeAllFormatFragment = this.this$0;
        c g = RxBus.d().c(1050).g(RxBus.f);
        final YoutubeAllFormatFragment youtubeAllFormatFragment2 = this.this$0;
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$showLogin$1.1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                cr3.f(dVar, "<anonymous parameter 0>");
                YoutubeAllFormatFragment.this.l3();
            }
        };
        youtubeAllFormatFragment.r = g.s0(new w3() { // from class: com.snaptube.plugin.extension.chooseformat.a
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeAllFormatFragment$showLogin$1.c(vu2.this, obj);
            }
        }, new w3() { // from class: com.snaptube.plugin.extension.chooseformat.b
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeAllFormatFragment$showLogin$1.d((Throwable) obj);
            }
        });
    }
}
