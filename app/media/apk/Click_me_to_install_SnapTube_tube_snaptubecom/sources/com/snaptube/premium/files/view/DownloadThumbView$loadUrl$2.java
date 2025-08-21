package com.snaptube.premium.files.view;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.di2;
import o.dr3;
import o.hi6;
import o.jv2;
import o.rj0;
import o.ti6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/c61;", "Lo/hi6;", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lo/c61;)Lo/hi6;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.view.DownloadThumbView$loadUrl$2", f = "DownloadThumbView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadThumbView$loadUrl$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ ti6 $this_loadUrl;
    final /* synthetic */ int $type;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadThumbView$loadUrl$2(String str, ti6 ti6Var, int i, Drawable drawable, Continuation<? super DownloadThumbView$loadUrl$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$this_loadUrl = ti6Var;
        this.$type = i;
        this.$drawable = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadThumbView$loadUrl$2(this.$url, this.$this_loadUrl, this.$type, this.$drawable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String[] strArr;
        hi6 y;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            String str = this.$url;
            strArr = DownloadThumbView.v;
            if (di2.O(str, (String[]) Arrays.copyOf(strArr, strArr.length)) && !URLUtil.isValidUrl(this.$url)) {
                ti6 ti6Var = this.$this_loadUrl;
                int i = this.$type;
                String str2 = this.$url;
                cr3.c(str2);
                String a = MediaFirstFrameModel.a(this.$url);
                cr3.c(a);
                y = ti6Var.x(new MediaFirstFrameModel(i, str2, a));
            } else {
                y = this.$this_loadUrl.y(this.$url);
            }
            return ((hi6) ((hi6) y.r0(new rj0())).f0(this.$drawable)).n(this.$drawable);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super hi6> continuation) {
        return ((DownloadThumbView$loadUrl$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
