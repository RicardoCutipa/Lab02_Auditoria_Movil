package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import androidx.lifecycle.LiveData;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import java.util.List;
import o.ab9;
import o.bb9;
import o.cr3;
import o.dd8;
import o.er1;
import o.j24;
import o.mv2;
import o.rd5;
import o.sp2;
import o.uv2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class YoutubeSingleChooseFormatViewModel extends ab9 {
    public final j24 g;
    public final LiveData h;
    public String i;
    public final bb9 j;
    public final int k;

    /* loaded from: classes3.dex */
    public static final class a implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public a(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubeSingleChooseFormatViewModel(j24 j24Var, LiveData liveData, String str, long j, bb9 bb9Var, int i) {
        super(j);
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(bb9Var, "updateListener");
        this.g = j24Var;
        this.h = liveData;
        this.i = str;
        this.j = bb9Var;
        this.k = i;
    }

    private final void p() {
        er1.c(this.i).i(this.g, new a(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel$queryDownloadedTask$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                bb9 bb9Var;
                bb9Var = YoutubeSingleChooseFormatViewModel.this.j;
                bb9Var.b();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(VideoInfo videoInfo) {
        this.i = videoInfo.getSource();
        m(sp2.e(videoInfo));
        l(r());
        this.j.a(videoInfo.isAllFormatsLoaded());
        p();
    }

    private final List r() {
        List list = null;
        if (this.k == 0) {
            YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
            VideoInfo j = j();
            VideoInfo j2 = j();
            if (j2 != null) {
                list = sp2.d(j2, this.i, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel$videoInfoToFormatViewModels$sampleFormatList$1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    @NotNull
                    public final FormatViewModel invoke(@NotNull Format format) {
                        cr3.f(format, "it");
                        return sp2.m(format, YoutubeSingleChooseFormatViewModel.this.j());
                    }
                });
            }
            return YoutubeFormatUtils.W(youtubeFormatUtils, j, list, false, 4, null);
        }
        YoutubeFormatUtils youtubeFormatUtils2 = YoutubeFormatUtils.a;
        VideoInfo j3 = j();
        VideoInfo j4 = j();
        if (j4 != null) {
            list = sp2.d(j4, this.i, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel$videoInfoToFormatViewModels$allFormatList$1
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final FormatViewModel invoke(@NotNull Format format) {
                    cr3.f(format, "it");
                    return sp2.m(format, YoutubeSingleChooseFormatViewModel.this.j());
                }
            });
        }
        return YoutubeFormatUtils.P(youtubeFormatUtils2, j3, list, false, 4, null);
    }

    @Override // o.o24
    public void g() {
        List k;
        super.g();
        if (this.k == 0) {
            k = YoutubeFormatUtils.a.q();
        } else {
            k = YoutubeFormatUtils.a.k();
        }
        l(k);
        LiveData liveData = this.h;
        if (liveData != null) {
            liveData.i(this.g, new a(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel$onViewCreated$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((VideoInfo) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable VideoInfo videoInfo) {
                    if (videoInfo != null) {
                        YoutubeSingleChooseFormatViewModel.this.q(videoInfo);
                    }
                }
            }));
        }
    }
}
