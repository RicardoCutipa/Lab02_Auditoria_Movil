package com.snaptube.premium.whatsapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.WhatsAppHelpFragment;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.e7;
import o.io7;
import o.z19;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/snaptube/premium/whatsapp/WhatsAppDownloadFragment;", "Lcom/snaptube/premium/whatsapp/WhatsAppStatusFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "Landroid/content/Intent;", "intent", "", "g0", "(Landroid/content/Context;Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)Z", "emptyPage", "O5", "(Z)V", "F5", "()Z", "T5", "(Landroid/view/View;)V", "R5", "(Lcom/wandoujia/em/common/protomodel/Card;)Z", "S5", "(Landroid/content/Intent;Lcom/wandoujia/em/common/protomodel/Card;)Z", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWhatsAppDownloadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhatsAppDownloadFragment.kt\ncom/snaptube/premium/whatsapp/WhatsAppDownloadFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,98:1\n262#2,2:99\n*S KotlinDebug\n*F\n+ 1 WhatsAppDownloadFragment.kt\ncom/snaptube/premium/whatsapp/WhatsAppDownloadFragment\n*L\n37#1:99,2\n*E\n"})
/* loaded from: classes4.dex */
public final class WhatsAppDownloadFragment extends WhatsAppStatusFragment {
    @Override // com.snaptube.premium.whatsapp.WhatsAppStatusFragment
    public boolean F5() {
        return true;
    }

    @Override // com.snaptube.premium.whatsapp.WhatsAppStatusFragment
    public void O5(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            WhatsAppHelpFragment.a aVar = WhatsAppHelpFragment.i;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "it.supportFragmentManager");
            aVar.c(supportFragmentManager, z);
        }
    }

    public final boolean R5(Card card) {
        z19.a(getContext(), card, false, this.A0);
        new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "download whatsapp media from list").setProperty("card_id", 3002).reportEvent();
        return true;
    }

    public final boolean S5(Intent intent, Card card) {
        String str;
        ArrayList arrayList;
        if (Config.k2()) {
            Context context = getContext();
            List t = o3().t();
            if (t instanceof ArrayList) {
                arrayList = (ArrayList) t;
            } else {
                arrayList = null;
            }
            NavigationManager.g0(context, arrayList, this.A0, intent.getIntExtra("key_position", 0));
        } else {
            if (z19.k(card) == 2) {
                str = DownloadInfo.ContentType.VIDEO.name();
            } else if (z19.k(card) == 1) {
                str = DownloadInfo.ContentType.IMAGE.name();
            } else {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                e7.m(z19.l(card), z19.j(card), str);
            }
        }
        return true;
    }

    public final void T5(View view) {
        View findViewById = view.findViewById(R.id.iv_download);
        cr3.e(findViewById, "view.findViewById<View>(R.id.iv_download)");
        findViewById.setVisibility(8);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        String action = intent.getAction();
        if (cr3.a(action, "play")) {
            return S5(intent, card);
        }
        if (cr3.a(action, NativeAdPresenter.DOWNLOAD)) {
            return R5(card);
        }
        return super.g0(context, card, intent);
    }

    @Override // com.snaptube.premium.whatsapp.WhatsAppStatusFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        io7.f(view, true, true, false, 4, null);
        T5(view);
    }
}
