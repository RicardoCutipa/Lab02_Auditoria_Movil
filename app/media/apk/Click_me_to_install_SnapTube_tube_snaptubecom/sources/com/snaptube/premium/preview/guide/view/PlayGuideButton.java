package com.snaptube.premium.preview.guide.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ViewExtKt;
import com.trello.rxlifecycle.components.RxFragment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.g14;
import o.k24;
import o.nn1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004*\u00016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0018R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00101R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00104R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00105R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00107¨\u00069"}, d2 = {"Lcom/snaptube/premium/preview/guide/view/PlayGuideButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "playerGuideAdPos", "Lcom/trello/rxlifecycle/components/RxFragment;", "fragment", "", "triggerPos", "Lo/dd8;", c.a, "(Lcom/snaptube/player_guide/IPlayerGuide;Lcom/snaptube/player_guide/PlayerGuideAdPos;Lcom/trello/rxlifecycle/components/RxFragment;Ljava/lang/String;)V", "", "", "e", "()Ljava/util/Map;", f.c, "()V", "onAttachedToWindow", "onDetachedFromWindow", h.a, "Lcom/snaptube/taskManager/datasets/TaskInfo;", "taskInfo", CampaignEx.JSON_KEY_AD_K, "(Lcom/snaptube/taskManager/datasets/TaskInfo;)V", "l", "", "i", "(Lcom/snaptube/taskManager/datasets/TaskInfo;)Z", "g", "j", "Lo/g14;", "a", "Lo/g14;", "binding", "b", "Lcom/snaptube/player_guide/IPlayerGuide;", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "Lcom/snaptube/player_guide/IPlayerGuideConfig$a;", "d", "Lcom/snaptube/player_guide/IPlayerGuideConfig$a;", "configEntry", "Ljava/lang/String;", "packageName", "ctaName", "Lcom/trello/rxlifecycle/components/RxFragment;", "Lcom/snaptube/taskManager/datasets/TaskInfo;", "com/snaptube/premium/preview/guide/view/PlayGuideButton$a", "Lcom/snaptube/premium/preview/guide/view/PlayGuideButton$a;", "downloadingTaskListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PlayGuideButton extends FrameLayout {
    public g14 a;
    public IPlayerGuide b;
    public PlayerGuideAdPos c;
    public IPlayerGuideConfig.a d;
    public String e;
    public String f;
    public String g;
    public RxFragment h;
    public TaskInfo i;
    public final a j;

    /* loaded from: classes4.dex */
    public static final class a extends TaskMessageCenter.c {
        public a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            super.h(taskInfo);
            PlayGuideButton.this.k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            super.i(taskInfo);
            PlayGuideButton.this.k(taskInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayGuideButton(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attributeSet");
        this.j = new a();
        g14 b = g14.b(LayoutInflater.from(context), this, true);
        cr3.e(b, "inflate(LayoutInflater.from(context), this, true)");
        this.a = b;
    }

    public static /* synthetic */ void d(PlayGuideButton playGuideButton, IPlayerGuide iPlayerGuide, PlayerGuideAdPos playerGuideAdPos, RxFragment rxFragment, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        playGuideButton.c(iPlayerGuide, playerGuideAdPos, rxFragment, str);
    }

    public final void c(IPlayerGuide iPlayerGuide, PlayerGuideAdPos playerGuideAdPos, RxFragment rxFragment, String str) {
        cr3.f(iPlayerGuide, "playerGuide");
        cr3.f(playerGuideAdPos, "playerGuideAdPos");
        cr3.f(rxFragment, "fragment");
        this.b = iPlayerGuide;
        this.c = playerGuideAdPos;
        IPlayerGuideConfig.a g = iPlayerGuide.c().g(playerGuideAdPos);
        this.d = g;
        this.e = com.snaptube.player_guide.h.f(g, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
        this.f = com.snaptube.player_guide.h.f(this.d, IPlayerGuideConfig.Key.CTA.getName());
        if (str == null) {
            str = playerGuideAdPos.getName();
        }
        this.g = str;
        this.h = rxFragment;
        h();
    }

    public final Map e() {
        boolean z;
        HashMap hashMap = new HashMap();
        hashMap.put(CampaignEx.JSON_KEY_PACKAGE_NAME, this.e);
        hashMap.put("jump_type", com.snaptube.player_guide.h.f(this.d, IPlayerGuideConfig.Key.TYPE.getName()));
        TaskInfo taskInfo = this.i;
        if (taskInfo != null) {
            cr3.c(taskInfo);
            if (taskInfo.i == TaskInfo.TaskStatus.FINISH) {
                z = true;
                hashMap.put("is_downloaded", Boolean.valueOf(z));
                hashMap.put("trigger_pos", this.g);
                return hashMap;
            }
        }
        z = false;
        hashMap.put("is_downloaded", Boolean.valueOf(z));
        hashMap.put("trigger_pos", this.g);
        return hashMap;
    }

    public final void f() {
        j();
    }

    public final void g() {
        PhoenixApplication.J().y(this.j);
        PhoenixApplication.J().x(this.j);
    }

    public final void h() {
        LifecycleCoroutineScope a2;
        RxFragment rxFragment = this.h;
        if (rxFragment != null && (a2 = k24.a(rxFragment)) != null) {
            zd0.d(a2, nn1.b(), null, new PlayGuideButton$initGuideAppTaskInfo$1(this, null), 2, null);
        }
    }

    public final boolean i(TaskInfo taskInfo) {
        if ((taskInfo instanceof com.snaptube.taskManager.datasets.a) && cr3.a(((com.snaptube.taskManager.datasets.a) taskInfo).r0, this.e)) {
            return true;
        }
        return false;
    }

    public final void j() {
        PhoenixApplication.J().y(this.j);
    }

    public final void k(TaskInfo taskInfo) {
        if (taskInfo != null && i(taskInfo)) {
            this.i = taskInfo;
            l(taskInfo);
        }
    }

    public final void l(TaskInfo taskInfo) {
        int i;
        if (taskInfo == null) {
            return;
        }
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus != TaskInfo.TaskStatus.PENDING && taskStatus != TaskInfo.TaskStatus.RUNNING && taskStatus != TaskInfo.TaskStatus.PAUSED) {
            AppCompatImageView appCompatImageView = this.a.c;
            cr3.e(appCompatImageView, "binding.icAdSign");
            ViewExtKt.g(appCompatImageView, false);
            this.a.e.setProgress(100);
            this.a.b.setText(this.f);
            this.a.b.setTextColor(ContextCompat.getColor(getContext(), R.color.gray00_opacity100));
            setEnabled(true);
            return;
        }
        long j = taskInfo.d;
        if (j == 0) {
            i = 0;
        } else {
            i = (int) ((taskInfo.e / j) * 100);
        }
        this.a.e.setProgress(i);
        AppCompatImageView appCompatImageView2 = this.a.c;
        cr3.e(appCompatImageView2, "binding.icAdSign");
        ViewExtKt.g(appCompatImageView2, false);
        TextView textView = this.a.b;
        String string = getContext().getString(R.string.downloading);
        textView.setText(string + " " + i + "%..");
        this.a.b.setTextColor(ContextCompat.getColor(getContext(), R.color.content_main));
        setEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }
}
