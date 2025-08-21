package com.snaptube.plugin.extension.chooseformat;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment;
import com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment;
import com.snaptube.plugin.extension.chooseformat.view.FormatSelectableView;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ViewExtKt;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bk6;
import o.cn0;
import o.cq1;
import o.cr3;
import o.dd8;
import o.e08;
import o.er1;
import o.hb7;
import o.i14;
import o.j24;
import o.kt8;
import o.lo5;
import o.mv2;
import o.nf1;
import o.no5;
import o.o24;
import o.q48;
import o.rd5;
import o.tu2;
import o.uu0;
import o.uv2;
import o.vn0;
import o.vp1;
import o.vu2;
import o.wn0;
import o.wr1;
import o.xp2;
import o.z06;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 U2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0003J\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010)\u001a\u00020\u00072\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0018\u00010$H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0003J/\u00103\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002002\u0006\u00105\u001a\u000200H\u0003¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u0003J\u001f\u0010:\u001a\u0012\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010$H\u0002¢\u0006\u0004\b:\u0010;J\u001d\u0010=\u001a\u00020\u00072\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/MediaTypeFormatFragment;", "Lcom/snaptube/plugin/extension/chooseformat/lifecycle/LifecycleFragment;", "<init>", "()V", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "I2", "()Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "Lo/dd8;", ActionType.DISMISS, "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/snaptube/extractor/pluginlib/models/VideoInfo;", "videoInfo", "", "P2", "(Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)Z", "onResume", "Lo/o24;", "B2", "()Lo/o24;", "M2", "O2", "W2", "(Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)V", "", "Lcom/snaptube/extractor/pluginlib/utils/MediaUtil$MediaType;", "", "Lcom/snaptube/extractor/pluginlib/models/Format;", "mediaTypeGroup", "T2", "(Ljava/util/Map;)V", "S2", "Lcom/snaptube/plugin/extension/chooseformat/view/FormatSelectableView;", "itemView", "", CampaignEx.JSON_KEY_DESC, "", GuardianManager.COUNT, "mediaType", "U2", "(Lcom/snaptube/plugin/extension/chooseformat/view/FormatSelectableView;Ljava/lang/String;II)V", "type", "J2", "(I)I", "Q2", "", "L2", "()Ljava/util/Map;", "selectedFormats", "R2", "(Ljava/util/List;)V", "K2", "()Ljava/util/List;", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", com.snaptube.player_guide.c.a, "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "downloadView", "d", "Lcom/snaptube/extractor/pluginlib/models/VideoInfo;", "originalVideoInfo", "Lo/vn0;", "e", "Lo/vn0;", "binding", f.c, "Z", "reportedExposure", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "g", "Lo/i14;", "H2", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "adRewardViewBinder", h.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediaTypeFormatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaTypeFormatFragment.kt\ncom/snaptube/plugin/extension/chooseformat/MediaTypeFormatFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1477#2:375\n1502#2,3:376\n1505#2,3:386\n1726#2,3:390\n1477#2:393\n1502#2,3:394\n1505#2,3:404\n766#2:407\n857#2,2:408\n766#2:410\n857#2,2:411\n766#2:413\n857#2,2:414\n372#3,7:379\n372#3,7:397\n1#4:389\n*S KotlinDebug\n*F\n+ 1 MediaTypeFormatFragment.kt\ncom/snaptube/plugin/extension/chooseformat/MediaTypeFormatFragment\n*L\n110#1:375\n110#1:376,3\n110#1:386,3\n145#1:390,3\n169#1:393\n169#1:394,3\n169#1:404,3\n347#1:407\n347#1:408,2\n350#1:410\n350#1:411,2\n353#1:413\n353#1:414,2\n110#1:379,7\n169#1:397,7\n*E\n"})
/* loaded from: classes3.dex */
public final class MediaTypeFormatFragment extends LifecycleFragment {
    public static final a h = new a(null);
    public DownloadButton c;
    public VideoInfo d;
    public vn0 e;
    public boolean f;
    public final i14 g = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment$adRewardViewBinder$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatAdRewardViewBinder invoke() {
            return new ChooseFormatAdRewardViewBinder(MediaTypeFormatFragment.this.getArguments());
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final int c() {
            return Config.c0().getInt("last_selected_tt_photo_media_type", -1);
        }

        public final void d(int i) {
            Config.c0().edit().putInt("last_selected_tt_photo_media_type", i).apply();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends lo5.a {
        public b() {
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            MediaTypeFormatFragment.this.M2();
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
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

    private final ChooseFormatViewModel I2() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof LifecycleFragment) {
            o24 a2 = kt8.a((LifecycleFragment) parentFragment);
            if (a2 instanceof ChooseFormatViewModel) {
                return (ChooseFormatViewModel) a2;
            }
        }
        return null;
    }

    public static final void N2(MediaTypeFormatFragment mediaTypeFormatFragment, List list, DialogInterface dialogInterface, int i) {
        cr3.f(mediaTypeFormatFragment, "this$0");
        cr3.f(list, "$selectedFormats");
        mediaTypeFormatFragment.R2(list);
    }

    public static final void V2(FormatSelectableView formatSelectableView, MediaTypeFormatFragment mediaTypeFormatFragment, View view) {
        cr3.f(formatSelectableView, "$itemView");
        cr3.f(mediaTypeFormatFragment, "this$0");
        boolean z = !formatSelectableView.isSelected();
        vn0 vn0Var = mediaTypeFormatFragment.e;
        vn0 vn0Var2 = null;
        if (vn0Var == null) {
            cr3.w("binding");
            vn0Var = null;
        }
        vn0Var.e.setSelected(false);
        vn0 vn0Var3 = mediaTypeFormatFragment.e;
        if (vn0Var3 == null) {
            cr3.w("binding");
            vn0Var3 = null;
        }
        vn0Var3.c.setSelected(false);
        vn0 vn0Var4 = mediaTypeFormatFragment.e;
        if (vn0Var4 == null) {
            cr3.w("binding");
        } else {
            vn0Var2 = vn0Var4;
        }
        vn0Var2.d.setSelected(false);
        formatSelectableView.setSelected(z);
        mediaTypeFormatFragment.S2();
    }

    private final void dismiss() {
        ChooseFormatViewModel I2 = I2();
        if (I2 != null) {
            I2.w();
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return hb7.d;
    }

    public final ChooseFormatAdRewardViewBinder H2() {
        return (ChooseFormatAdRewardViewBinder) this.g.getValue();
    }

    public final int J2(int i) {
        return i != 0 ? i != 1 ? R.plurals.choose_picture : R.plurals.choose_video : R.plurals.choose_audio;
    }

    public final List K2() {
        LiveData G;
        VideoInfo videoInfo;
        ChooseFormatViewModel I2 = I2();
        if (I2 != null && (G = I2.G()) != null && (videoInfo = (VideoInfo) G.f()) != null) {
            ArrayList arrayList = new ArrayList();
            vn0 vn0Var = this.e;
            vn0 vn0Var2 = null;
            if (vn0Var == null) {
                cr3.w("binding");
                vn0Var = null;
            }
            if (vn0Var.d.isSelected()) {
                List<Format> formats = videoInfo.getFormats();
                cr3.e(formats, "videoInfo.formats");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : formats) {
                    if (((Format) obj).isImage()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            vn0 vn0Var3 = this.e;
            if (vn0Var3 == null) {
                cr3.w("binding");
                vn0Var3 = null;
            }
            if (vn0Var3.e.isSelected()) {
                List<Format> formats2 = videoInfo.getFormats();
                cr3.e(formats2, "videoInfo.formats");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : formats2) {
                    if (((Format) obj2).isVideo()) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.addAll(arrayList3);
            }
            vn0 vn0Var4 = this.e;
            if (vn0Var4 == null) {
                cr3.w("binding");
            } else {
                vn0Var2 = vn0Var4;
            }
            if (vn0Var2.c.isSelected()) {
                List<Format> formats3 = videoInfo.getFormats();
                cr3.e(formats3, "videoInfo.formats");
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : formats3) {
                    if (((Format) obj3).isAudio()) {
                        arrayList4.add(obj3);
                    }
                }
                arrayList.addAll(arrayList4);
            }
            return arrayList;
        }
        List emptyList = Collections.emptyList();
        cr3.e(emptyList, "emptyList()");
        return emptyList;
    }

    public final Map L2() {
        return cn0.e(getArguments());
    }

    public final void M2() {
        String str;
        final List K2 = K2();
        if (K2.isEmpty()) {
            return;
        }
        if (K2.size() == 1) {
            VideoInfo videoInfo = this.d;
            if (videoInfo != null) {
                str = videoInfo.getSource();
            } else {
                str = null;
            }
            if (er1.m(str, (Format) K2.get(0))) {
                DialogHelper.Companion companion = DialogHelper.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                companion.n(requireContext, new DialogInterface.OnClickListener() { // from class: o.hp4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MediaTypeFormatFragment.N2(MediaTypeFormatFragment.this, K2, dialogInterface, i);
                    }
                });
                return;
            }
        }
        R2(K2);
    }

    public final void O2() {
        ChooseFormatAdRewardViewBinder H2 = H2();
        DownloadButton downloadButton = this.c;
        cr3.c(downloadButton);
        H2.m(this, downloadButton);
        ChooseFormatAdRewardViewBinder H22 = H2();
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        DownloadButton downloadButton2 = this.c;
        cr3.c(downloadButton2);
        H22.q(requireContext, this, downloadButton2).n(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment$initAdReward$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m110invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m110invoke() {
                MediaTypeFormatFragment.this.Q2();
            }
        }).j(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment$initAdReward$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final VideoInfo invoke() {
                VideoInfo videoInfo;
                videoInfo = MediaTypeFormatFragment.this.d;
                return videoInfo;
            }
        }).i(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment$initAdReward$3
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Format invoke() {
                VideoInfo videoInfo;
                videoInfo = MediaTypeFormatFragment.this.d;
                List<Format> formats = videoInfo != null ? videoInfo.getFormats() : null;
                if (formats == null || formats.isEmpty()) {
                    return null;
                }
                return formats.get(0);
            }
        });
    }

    public final boolean P2(VideoInfo videoInfo) {
        int c2;
        LinkedHashMap linkedHashMap;
        int i;
        List list;
        int i2;
        List list2;
        int i3;
        List list3;
        if (videoInfo == null || (c2 = h.c()) == -1) {
            return false;
        }
        List<Format> formats = videoInfo.getFormats();
        if (formats != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : formats) {
                MediaUtil.MediaType s = MediaUtil.s(((Format) obj).getMime());
                Object obj2 = linkedHashMap.get(s);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(s, obj2);
                }
                ((List) obj2).add(obj);
            }
        } else {
            linkedHashMap = null;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    return false;
                }
                if (linkedHashMap != null && (list3 = (List) linkedHashMap.get(MediaUtil.MediaType.IMAGE)) != null) {
                    i3 = list3.size();
                } else {
                    i3 = 0;
                }
                if (i3 <= 0) {
                    return false;
                }
            } else {
                if (linkedHashMap != null && (list2 = (List) linkedHashMap.get(MediaUtil.MediaType.VIDEO)) != null) {
                    i2 = list2.size();
                } else {
                    i2 = 0;
                }
                if (i2 <= 0) {
                    return false;
                }
            }
        } else {
            if (linkedHashMap != null && (list = (List) linkedHashMap.get(MediaUtil.MediaType.AUDIO)) != null) {
                i = list.size();
            } else {
                i = 0;
            }
            if (i <= 0) {
                return false;
            }
        }
        return true;
    }

    public final void Q2() {
        if (getActivity() == null) {
            return;
        }
        if (!no5.g()) {
            PermissionHelper.a.j(this, new a.C0382a().g(no5.e()).d(1).b(true).e(R.string.allow_files_access_to_save_downloaded_files).i(NativeAdPresenter.DOWNLOAD).a(), new b());
            return;
        }
        M2();
    }

    public final void R2(List list) {
        LiveData G;
        VideoInfo videoInfo;
        String str;
        String str2;
        String str3;
        Map L2 = L2();
        ArrayList arrayList = new ArrayList();
        ChooseFormatViewModel I2 = I2();
        if (I2 != null && (G = I2.G()) != null && (videoInfo = (VideoInfo) G.f()) != null) {
            int size = list.size();
            long j = 0;
            for (int i = 0; i < size; i++) {
                Format format = (Format) list.get(i);
                if (list.size() > 1) {
                    str3 = videoInfo.getTitle();
                } else {
                    str3 = videoInfo.getTitle() + "_" + i;
                }
                wr1 e = er1.k().j(videoInfo).g(format).f(cq1.a(str3, false, false, false, format)).h(L2).e();
                cr3.e(e, "getInstance().getDownloa…xtras)\n          .build()");
                arrayList.add(e);
                j += format.getSize();
                wn0.g(videoInfo, format, getArguments());
            }
            vn0 vn0Var = null;
            if (er1.k().f(requireActivity(), arrayList, j) == list.size()) {
                H2().o();
                StartDownloadAdViewModel.y(getArguments());
                vp1.g();
                ChooseFormatViewModel I22 = I2();
                String str4 = "";
                if (I22 == null) {
                    str = "";
                } else {
                    String D = I22.D();
                    if (D == null) {
                        D = "";
                    }
                    xp2.H(getArguments());
                    str = D;
                }
                RxBus d = RxBus.d();
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                j24 d2 = LifecycleKtxKt.d(requireContext);
                VideoInfo videoInfo2 = this.d;
                if (videoInfo2 != null) {
                    str2 = videoInfo2.getSource();
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    str4 = str2;
                }
                d.g(1134, new StartDownloadEvent(d2, uu0.d(str4), str, this.d, null, getArguments()));
                if (!z06.a(cn0.j(getArguments())) && getContext() != null) {
                    q48.n(getContext(), getString(R.string.new_toast_start_downloading), 1);
                }
            }
            vn0 vn0Var2 = this.e;
            if (vn0Var2 == null) {
                cr3.w("binding");
                vn0Var2 = null;
            }
            if (vn0Var2.c.isSelected()) {
                h.d(0);
            } else {
                vn0 vn0Var3 = this.e;
                if (vn0Var3 == null) {
                    cr3.w("binding");
                    vn0Var3 = null;
                }
                if (vn0Var3.e.isSelected()) {
                    h.d(1);
                } else {
                    vn0 vn0Var4 = this.e;
                    if (vn0Var4 == null) {
                        cr3.w("binding");
                    } else {
                        vn0Var = vn0Var4;
                    }
                    if (vn0Var.d.isSelected()) {
                        h.d(2);
                    }
                }
            }
            dismiss();
        }
    }

    public final void S2() {
        boolean z;
        DownloadButton downloadButton = this.c;
        if (downloadButton != null) {
            vn0 vn0Var = this.e;
            vn0 vn0Var2 = null;
            if (vn0Var == null) {
                cr3.w("binding");
                vn0Var = null;
            }
            if (!vn0Var.c.isSelected()) {
                vn0 vn0Var3 = this.e;
                if (vn0Var3 == null) {
                    cr3.w("binding");
                    vn0Var3 = null;
                }
                if (!vn0Var3.e.isSelected()) {
                    vn0 vn0Var4 = this.e;
                    if (vn0Var4 == null) {
                        cr3.w("binding");
                    } else {
                        vn0Var2 = vn0Var4;
                    }
                    if (!vn0Var2.d.isSelected()) {
                        z = false;
                        downloadButton.setEnabled(z);
                    }
                }
            }
            z = true;
            downloadButton.setEnabled(z);
        }
    }

    public final void T2(Map map) {
        Format format;
        Format format2;
        List<Format> list;
        if (map == null) {
            return;
        }
        List list2 = (List) map.get(MediaUtil.MediaType.AUDIO);
        vn0 vn0Var = null;
        List list3 = (List) ((list2 == null || list2.size() != 1) ? null : null);
        if (list3 != null && (format = (Format) list3.get(0)) != null) {
            long size = format.getSize();
            if (size <= 0) {
                return;
            }
            vn0 vn0Var2 = this.e;
            if (vn0Var2 == null) {
                cr3.w("binding");
                vn0Var2 = null;
            }
            FormatSelectableView formatSelectableView = vn0Var2.c;
            String m = e08.m(size);
            cr3.e(m, "formatSizeInfo(audioSize.toDouble())");
            formatSelectableView.setDesc(m);
            List list4 = (List) map.get(MediaUtil.MediaType.VIDEO);
            List list5 = (List) ((list4 == null || list4.size() != 1) ? null : null);
            if (list5 == null || (format2 = (Format) list5.get(0)) == null || !TextUtils.equals(format2.getTag(), TikTokCodec.PHOTO_VIDEO.getTag()) || (list = (List) map.get(MediaUtil.MediaType.IMAGE)) == null) {
                return;
            }
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((Format) it2.next()).getSize() <= 0) {
                        return;
                    }
                }
            }
            long j = 0;
            for (Format format3 : list) {
                j += format3.getSize();
            }
            if (j <= 0) {
                return;
            }
            vn0 vn0Var3 = this.e;
            if (vn0Var3 == null) {
                cr3.w("binding");
            } else {
                vn0Var = vn0Var3;
            }
            FormatSelectableView formatSelectableView2 = vn0Var.e;
            String m2 = e08.m(size + j);
            cr3.e(m2, "formatSizeInfo((audioSiz…allImageSize).toDouble())");
            formatSelectableView2.setDesc(m2);
        }
    }

    public final void U2(final FormatSelectableView formatSelectableView, String str, int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (i > 0 && h.c() == i2) {
            z = true;
        } else {
            z = false;
        }
        formatSelectableView.setSelected(z);
        if (i > 0) {
            z2 = true;
        }
        ViewExtKt.g(formatSelectableView, z2);
        formatSelectableView.setDesc(str);
        formatSelectableView.setOnClickListener(new View.OnClickListener() { // from class: o.gp4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaTypeFormatFragment.V2(FormatSelectableView.this, this, view);
            }
        });
    }

    public final void W2(VideoInfo videoInfo) {
        LinkedHashMap linkedHashMap;
        int i;
        int i2;
        int i3;
        List list;
        List list2;
        List list3;
        if (videoInfo == null) {
            return;
        }
        List<Format> formats = videoInfo.getFormats();
        vn0 vn0Var = null;
        if (formats != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : formats) {
                MediaUtil.MediaType s = MediaUtil.s(((Format) obj).getMime());
                Object obj2 = linkedHashMap.get(s);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(s, obj2);
                }
                ((List) obj2).add(obj);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            dismiss();
            dd8 dd8Var = dd8.a;
        }
        if (this.d != null) {
            T2(linkedHashMap);
            this.d = videoInfo;
            return;
        }
        this.d = videoInfo;
        if (linkedHashMap != null && (list3 = (List) linkedHashMap.get(MediaUtil.MediaType.IMAGE)) != null) {
            i = list3.size();
        } else {
            i = 0;
        }
        if (linkedHashMap != null && (list2 = (List) linkedHashMap.get(MediaUtil.MediaType.AUDIO)) != null) {
            i2 = list2.size();
        } else {
            i2 = 0;
        }
        if (linkedHashMap != null && (list = (List) linkedHashMap.get(MediaUtil.MediaType.VIDEO)) != null) {
            i3 = list.size();
        } else {
            i3 = 0;
        }
        vn0 vn0Var2 = this.e;
        if (vn0Var2 == null) {
            cr3.w("binding");
            vn0Var2 = null;
        }
        FormatSelectableView formatSelectableView = vn0Var2.c;
        cr3.e(formatSelectableView, "binding.itemAudio");
        U2(formatSelectableView, "", i2, 0);
        vn0 vn0Var3 = this.e;
        if (vn0Var3 == null) {
            cr3.w("binding");
            vn0Var3 = null;
        }
        FormatSelectableView formatSelectableView2 = vn0Var3.e;
        cr3.e(formatSelectableView2, "binding.itemVideo");
        U2(formatSelectableView2, "", i3, 1);
        vn0 vn0Var4 = this.e;
        if (vn0Var4 == null) {
            cr3.w("binding");
        } else {
            vn0Var = vn0Var4;
        }
        FormatSelectableView formatSelectableView3 = vn0Var.d;
        cr3.e(formatSelectableView3, "binding.itemImage");
        String b2 = bk6.b(getContext(), J2(2), i);
        cr3.e(b2, "getQuantityString(contex…(TYPE_IMAGE), imageCount)");
        U2(formatSelectableView3, b2, i, 2);
        T2(linkedHashMap);
        er1.c(videoInfo.getSource());
        S2();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(H2().h());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        vn0 c2 = vn0.c(layoutInflater);
        cr3.e(c2, "inflate(inflater)");
        this.e = c2;
        if (c2 == null) {
            cr3.w("binding");
            c2 = null;
        }
        LinearLayout b2 = c2.b();
        cr3.e(b2, "binding.getRoot()");
        return b2;
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        super.onResume();
        if (!this.f) {
            this.f = true;
            VideoInfo videoInfo = this.d;
            if (videoInfo != null) {
                str = videoInfo.getSource();
            } else {
                str = null;
            }
            wn0.k(str, getArguments(), this.d, Boolean.FALSE);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        DownloadButton downloadButton;
        LiveData G;
        View view2;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (view2 = parentFragment.getView()) != null) {
            downloadButton = (DownloadButton) view2.findViewById(R.id.download_button);
        } else {
            downloadButton = null;
        }
        this.c = downloadButton;
        ChooseFormatViewModel I2 = I2();
        if (I2 != null && (G = I2.G()) != null) {
            G.i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment$onViewCreated$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((VideoInfo) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable VideoInfo videoInfo) {
                    MediaTypeFormatFragment.this.W2(videoInfo);
                }
            }));
        }
        O2();
    }
}
