package com.snaptube.premium.files.binder.viewholder;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.viewholder.multiselect.BaseSwappingHolder;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.view.button.StatefulImageView;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.mixed_list.view.ItemViewWrapper;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VaultActivity;
import com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.view.SpectrumView;
import com.snaptube.premium.views.ContentCardView;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.e08;
import o.e74;
import o.ey4;
import o.i14;
import o.it3;
import o.j24;
import o.km7;
import o.m40;
import o.mo8;
import o.pr3;
import o.st1;
import o.tt1;
import o.tu2;
import o.vv7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010\u001bJ\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010*2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010@\u001a\u00020;8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/snaptube/premium/files/binder/viewholder/DownloadedItemViewHolder;", "Lcom/chad/library/adapter/base/viewholder/multiselect/BaseSwappingHolder;", "Lo/ey4;", "Lo/st1$a;", "Landroid/view/View;", "itemView", "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "multiSelector", "<init>", "(Landroid/view/View;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;)V", "Lo/j24;", "d0", "()Lo/j24;", "", "L", "()Ljava/lang/Object;", "any", "Lo/dd8;", "t", "(Ljava/lang/Object;)V", "Lo/km7$a;", "callback", "Lcom/snaptube/premium/model/VideoMyThingsCardModel;", GuardianManager.MODEL, "W", "(Lo/km7$a;Lcom/snaptube/premium/model/VideoMyThingsCardModel;)V", "i0", "(Lcom/snaptube/premium/model/VideoMyThingsCardModel;)V", "", "enter", "A", "(Z)V", "visible", "setSpectrumVisible", "markPlaying", "()V", "clearPlaying", "markPausing", "Y", "Z", "a0", "X", "", "c0", "(Lcom/snaptube/premium/model/VideoMyThingsCardModel;)Ljava/lang/String;", "b0", "f0", "(Lo/km7$a;)V", "a", "Ljava/lang/Object;", "animateTag", "Lo/it3;", "b", "Lo/it3;", "job", "Lcom/snaptube/premium/views/ContentCardView;", c.a, "Lcom/snaptube/premium/views/ContentCardView;", "contentCardView", "Lo/pr3;", "d", "Lo/i14;", "getBinding", "()Lo/pr3;", "binding", "Lo/mo8;", "e", "Lo/mo8;", "downloadedController", "Lo/tt1;", f.c, "Lo/tt1;", "bindHelper", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadedItemViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadedItemViewHolder.kt\ncom/snaptube/premium/files/binder/viewholder/DownloadedItemViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,233:1\n262#2,2:234\n262#2,2:237\n262#2,2:239\n262#2,2:241\n262#2,2:243\n262#2,2:245\n8#3:236\n*S KotlinDebug\n*F\n+ 1 DownloadedItemViewHolder.kt\ncom/snaptube/premium/files/binder/viewholder/DownloadedItemViewHolder\n*L\n64#1:234,2\n127#1:237,2\n128#1:239,2\n135#1:241,2\n147#1:243,2\n154#1:245,2\n66#1:236\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadedItemViewHolder extends BaseSwappingHolder implements ey4, st1.a {
    public Object a;
    public it3 b;
    public ContentCardView c;
    public final i14 d;
    public mo8 e;
    public final tt1 f;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CardViewModel.MediaType.values().length];
            try {
                iArr[CardViewModel.MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardViewModel.MediaType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardViewModel.MediaType.AUDIO_WITH_META.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardViewModel.MediaType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CardViewModel.MediaType.APK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedItemViewHolder(View view, MultiSelector multiSelector) {
        super(view, multiSelector);
        ContentCardView contentCardView;
        cr3.f(view, "itemView");
        cr3.f(multiSelector, "multiSelector");
        if (view instanceof ItemViewWrapper) {
            View originView = ((ItemViewWrapper) view).getOriginView();
            cr3.d(originView, "null cannot be cast to non-null type com.snaptube.premium.views.ContentCardView");
            contentCardView = (ContentCardView) originView;
        } else {
            contentCardView = (ContentCardView) view;
        }
        this.c = contentCardView;
        this.d = b.b(new tu2() { // from class: com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$binding$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final pr3 invoke() {
                ContentCardView contentCardView2;
                contentCardView2 = DownloadedItemViewHolder.this.c;
                return pr3.a(contentCardView2);
            }
        });
        this.e = new mo8();
        this.f = new tt1(this);
    }

    private final j24 d0() {
        Context context = this.itemView.getContext();
        if (context instanceof j24) {
            return (j24) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof j24) {
                return (j24) baseContext;
            }
            return null;
        }
        return null;
    }

    public static final boolean g0(DownloadedItemViewHolder downloadedItemViewHolder, km7.a aVar, View view) {
        cr3.f(downloadedItemViewHolder, "this$0");
        cr3.f(aVar, "$callback");
        Activity i = vv7.i(view.getContext());
        if (!downloadedItemViewHolder.getMultiSelector().isSelectable() && !(i instanceof VaultActivity)) {
            downloadedItemViewHolder.getMultiSelector().setSelectable(true);
            downloadedItemViewHolder.getMultiSelector().setSelected(downloadedItemViewHolder, true);
            aVar.m1();
        }
        return true;
    }

    public static final void h0(DownloadedItemViewHolder downloadedItemViewHolder, km7.a aVar, View view) {
        cr3.f(downloadedItemViewHolder, "this$0");
        cr3.f(aVar, "$callback");
        if (downloadedItemViewHolder.getMultiSelector().isSelectable()) {
            downloadedItemViewHolder.getMultiSelector().tapSelection(downloadedItemViewHolder);
            aVar.p();
        }
    }

    @Override // o.ey4
    public void A(boolean z) {
        View view = this.itemView;
        if (view instanceof ItemViewWrapper) {
            cr3.d(view, "null cannot be cast to non-null type com.snaptube.mixed_list.view.ItemViewWrapper");
            ItemViewWrapper itemViewWrapper = (ItemViewWrapper) view;
            if (z) {
                itemViewWrapper.c();
            } else {
                itemViewWrapper.d();
            }
        }
    }

    @Override // o.st1.a
    public Object L() {
        return this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ba, code lost:
        r9 = o.zd0.d(r2, null, null, new com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$bind$1(r8, r10, null), 3, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(o.km7.a r9, com.snaptube.premium.model.VideoMyThingsCardModel r10) {
        /*
            r8 = this;
            java.lang.String r0 = "callback"
            o.cr3.f(r9, r0)
            java.lang.String r0 = "model"
            o.cr3.f(r10, r0)
            android.view.View r0 = r8.itemView
            java.lang.String r1 = "itemView"
            o.cr3.e(r0, r1)
            r2 = 0
            r0.setVisibility(r2)
            r8.f0(r9)
            android.view.View r9 = r8.itemView
            o.cr3.e(r9, r1)
            boolean r0 = r9 instanceof com.snaptube.mixed_list.view.ItemViewWrapper
            r1 = 0
            if (r0 == 0) goto L23
            goto L24
        L23:
            r9 = r1
        L24:
            com.snaptube.mixed_list.view.ItemViewWrapper r9 = (com.snaptube.mixed_list.view.ItemViewWrapper) r9
            if (r9 == 0) goto L33
            com.chad.library.adapter.base.viewholder.multiselect.MultiSelector r0 = r8.getMultiSelector()
            boolean r0 = r0.isSelectable()
            r9.setInterceptTouchEvent(r0)
        L33:
            o.mo8 r9 = r8.e
            com.snaptube.premium.views.ContentCardView r0 = r8.c
            r9.bind(r0, r10)
            o.tt1 r9 = r8.f
            com.phoenix.card.models.CardViewModel r0 = r10.B()
            if (r0 == 0) goto L4d
            java.lang.CharSequence r0 = r0.a(r1)
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.toString()
            goto L4e
        L4d:
            r0 = r1
        L4e:
            r9.f(r0)
            o.pr3 r9 = r8.getBinding()
            com.snaptube.premium.files.view.DownloadThumbView r9 = r9.d
            java.lang.String r0 = "binding.iconLayout"
            o.cr3.e(r9, r0)
            com.snaptube.premium.files.view.a.d(r9, r10)
            o.tt1 r9 = r8.f
            o.e74 r0 = r10.q()
            com.snaptube.premium.model.LocalVideoAlbumInfo r0 = r0.n()
            boolean r0 = r0.hasSubtitle()
            r9.e(r0)
            com.phoenix.card.models.CardViewModel r9 = r10.B()
            if (r9 == 0) goto L7b
            com.phoenix.card.models.CardViewModel$MediaType r9 = r9.getMediaType()
            goto L7c
        L7b:
            r9 = r1
        L7c:
            if (r9 != 0) goto L80
            r9 = -1
            goto L88
        L80:
            int[] r0 = com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder.a.a
            int r9 = r9.ordinal()
            r9 = r0[r9]
        L88:
            r0 = 1
            if (r9 == r0) goto La4
            r2 = 2
            if (r9 == r2) goto La0
            r2 = 3
            if (r9 == r2) goto La0
            r2 = 4
            if (r9 == r2) goto L9c
            r2 = 5
            if (r9 == r2) goto L98
            goto La7
        L98:
            r8.X(r10)
            goto La7
        L9c:
            r8.a0(r10)
            goto La7
        La0:
            r8.Z(r10)
            goto La7
        La4:
            r8.Y(r10)
        La7:
            o.it3 r9 = r8.b
            if (r9 == 0) goto Lae
            o.it3.a.a(r9, r1, r0, r1)
        Lae:
            o.j24 r9 = r8.d0()
            if (r9 == 0) goto Lcc
            androidx.lifecycle.LifecycleCoroutineScope r2 = o.k24.a(r9)
            if (r2 == 0) goto Lcc
            com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$bind$1 r5 = new com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$bind$1
            r5.<init>(r8, r10, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            o.it3 r9 = o.xd0.d(r2, r3, r4, r5, r6, r7)
            if (r9 != 0) goto Lca
            goto Lcc
        Lca:
            r1 = r9
            goto Ld5
        Lcc:
            o.tt1 r9 = r8.f
            java.lang.String r0 = r8.c0(r10)
            r9.c(r0)
        Ld5:
            r8.b = r1
            r8.i0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder.W(o.km7$a, com.snaptube.premium.model.VideoMyThingsCardModel):void");
    }

    public final void X(VideoMyThingsCardModel videoMyThingsCardModel) {
        String str;
        LocalVideoAlbumInfo n;
        this.f.g(CardViewModel.MediaType.APK);
        tt1 tt1Var = this.f;
        e74 q = videoMyThingsCardModel.q();
        if (q != null && (n = q.n()) != null) {
            str = n.getContentType();
        } else {
            str = null;
        }
        tt1Var.d(str);
    }

    public final void Y(VideoMyThingsCardModel videoMyThingsCardModel) {
        this.f.g(CardViewModel.MediaType.IMAGE);
        this.f.d(this.itemView.getContext().getString(R.string.image));
    }

    public final void Z(VideoMyThingsCardModel videoMyThingsCardModel) {
        this.f.g(CardViewModel.MediaType.AUDIO);
        this.f.d(b0(videoMyThingsCardModel));
    }

    public final void a0(VideoMyThingsCardModel videoMyThingsCardModel) {
        this.f.g(CardViewModel.MediaType.VIDEO);
        this.f.d(b0(videoMyThingsCardModel));
    }

    public final String b0(VideoMyThingsCardModel videoMyThingsCardModel) {
        Long l;
        LocalVideoAlbumInfo n;
        NetVideoInfo netVideoInfo;
        e74 q = videoMyThingsCardModel.q();
        if (q != null && (n = q.n()) != null && (netVideoInfo = n.getNetVideoInfo()) != null) {
            l = Long.valueOf(netVideoInfo.getDuration());
        } else {
            l = null;
        }
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return e08.q(l.longValue() * 1000);
    }

    public final String c0(VideoMyThingsCardModel videoMyThingsCardModel) {
        CardViewModel B = videoMyThingsCardModel.B();
        CharSequence charSequence = null;
        if (B != null) {
            charSequence = B.i(null);
        }
        return String.valueOf(charSequence);
    }

    public final void clearPlaying() {
        setSpectrumVisible(false);
        getBinding().f634o.setSelected(false);
        getBinding().n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.text_primary_color));
        LinearLayout linearLayout = getBinding().c;
        cr3.e(linearLayout, "binding.clMetaInfos");
        linearLayout.setVisibility(0);
    }

    public final void f0(final km7.a aVar) {
        StatefulImageView imageView;
        if (this.itemView instanceof ItemViewWrapper) {
            m40 imageView2 = this.c.getImageView();
            if (imageView2 != null && (imageView = imageView2.getImageView()) != null) {
                imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.vt1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        boolean g0;
                        g0 = DownloadedItemViewHolder.g0(DownloadedItemViewHolder.this, aVar, view);
                        return g0;
                    }
                });
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.wt1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadedItemViewHolder.h0(DownloadedItemViewHolder.this, aVar, view);
                }
            });
        }
        setSelectionModeBackgroundDrawable(null);
    }

    public final pr3 getBinding() {
        return (pr3) this.d.getValue();
    }

    public final void i0(VideoMyThingsCardModel videoMyThingsCardModel) {
        CardViewModel.MediaType mediaType;
        cr3.f(videoMyThingsCardModel, GuardianManager.MODEL);
        CardViewModel B = videoMyThingsCardModel.B();
        if (B != null) {
            mediaType = B.getMediaType();
        } else {
            mediaType = null;
        }
        if (mediaType != null && (mediaType == CardViewModel.MediaType.AUDIO || mediaType == CardViewModel.MediaType.AUDIO_WITH_META)) {
            int playbackState = videoMyThingsCardModel.getPlaybackState();
            if (playbackState != 2) {
                if (playbackState != 3) {
                    clearPlaying();
                    return;
                } else {
                    markPlaying();
                    return;
                }
            }
            markPausing();
            return;
        }
        clearPlaying();
    }

    public final void markPausing() {
        setSpectrumVisible(true);
        getBinding().f634o.setSelected(false);
        getBinding().n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.attention_main));
        LinearLayout linearLayout = getBinding().c;
        cr3.e(linearLayout, "binding.clMetaInfos");
        linearLayout.setVisibility(8);
    }

    public final void markPlaying() {
        setSpectrumVisible(true);
        getBinding().f634o.setSelected(true);
        getBinding().n.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.attention_main));
        LinearLayout linearLayout = getBinding().c;
        cr3.e(linearLayout, "binding.clMetaInfos");
        linearLayout.setVisibility(8);
    }

    public final void setSpectrumVisible(boolean z) {
        int i;
        ImageView imageView = getBinding().g;
        cr3.e(imageView, "binding.ivSpectrumShadow");
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        SpectrumView spectrumView = getBinding().f634o;
        cr3.e(spectrumView, "binding.vSpectrum");
        if (z) {
            i2 = 0;
        }
        spectrumView.setVisibility(i2);
    }

    @Override // o.st1.a
    public void t(Object obj) {
        this.a = obj;
    }
}
