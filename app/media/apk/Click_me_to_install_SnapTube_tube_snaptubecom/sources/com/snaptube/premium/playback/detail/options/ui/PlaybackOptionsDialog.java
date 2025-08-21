package com.snaptube.premium.playback.detail.options.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.f;
import com.snaptube.premium.playback.detail.options.PlaybackOption;
import com.snaptube.premium.playback.detail.options.ui.PlaybackOptionsDialog;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.et5;
import o.ge3;
import o.nf1;
import o.pe3;
import o.qr7;
import o.y22;
import o.yh;
import o.zr7;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/ui/PlaybackOptionsDialog;", "Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "()V", "onStop", CampaignEx.JSON_KEY_AD_R, "n", "Lcom/snaptube/premium/playback/detail/options/PlaybackOption;", "option", "s", "(Lcom/snaptube/premium/playback/detail/options/PlaybackOption;)V", "Lo/et5;", "b", "Lo/et5;", "optionsAdapter", "Lo/pe3;", com.snaptube.player_guide.c.a, "Lo/pe3;", "player", "Lo/ge3;", "d", "Lo/ge3;", "playbackOptionHandler", "Lo/qr7;", "e", "Lo/qr7;", "qualityChangedSubscription", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PlaybackOptionsDialog extends BaseOptionsDialog {
    public static final a f = new a(null);
    public et5 b;
    public pe3 c;
    public ge3 d;
    public qr7 e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Dialog a(Context context, pe3 pe3Var, ge3 ge3Var) {
            cr3.f(context, "context");
            cr3.f(pe3Var, "player");
            cr3.f(ge3Var, "playbackOptionHandler");
            PlaybackOptionsDialog playbackOptionsDialog = new PlaybackOptionsDialog(context);
            playbackOptionsDialog.c = pe3Var;
            playbackOptionsDialog.d = ge3Var;
            playbackOptionsDialog.show();
            return playbackOptionsDialog;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlaybackOption.values().length];
            try {
                iArr[PlaybackOption.QUALITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackOption.CAPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackOption.SPEED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaybackOption.AUTO_PLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaybackOption.LOOP_PLAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends y22 {
        public c() {
        }

        @Override // o.y22, o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            PlaybackOption playbackOption;
            List data;
            if (dVar == null) {
                return;
            }
            int i = dVar.a;
            Integer num = null;
            if (i != 1217) {
                if (i != 1218) {
                    playbackOption = null;
                } else {
                    playbackOption = PlaybackOption.CAPTIONS;
                }
            } else {
                playbackOption = PlaybackOption.QUALITY;
            }
            if (playbackOption != null) {
                PlaybackOptionsDialog playbackOptionsDialog = PlaybackOptionsDialog.this;
                et5 et5Var = playbackOptionsDialog.b;
                if (et5Var != null && (data = et5Var.getData()) != null) {
                    num = Integer.valueOf(data.indexOf(playbackOption));
                }
                if (num != null) {
                    int intValue = num.intValue();
                    et5 et5Var2 = playbackOptionsDialog.b;
                    if (et5Var2 != null) {
                        et5Var2.notifyItemChanged(intValue);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackOptionsDialog(Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public static final void o(PlaybackOptionsDialog playbackOptionsDialog, et5 et5Var, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(playbackOptionsDialog, "this$0");
        cr3.f(et5Var, "$this_apply");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        playbackOptionsDialog.s((PlaybackOption) et5Var.getItem(i));
    }

    public static final Dialog t(Context context, pe3 pe3Var, ge3 ge3Var) {
        return f.a(context, pe3Var, ge3Var);
    }

    public final void n() {
        PlaybackOption[] values;
        pe3 pe3Var = this.c;
        if (pe3Var != null) {
            ArrayList arrayList = new ArrayList(PlaybackOption.values().length);
            for (PlaybackOption playbackOption : PlaybackOption.values()) {
                if (playbackOption.isSupport(pe3Var)) {
                    arrayList.add(playbackOption);
                }
            }
            final et5 et5Var = new et5(pe3Var);
            et5Var.setList(arrayList);
            et5Var.setOnItemClickListener(new OnItemClickListener() { // from class: o.ft5
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    PlaybackOptionsDialog.o(PlaybackOptionsDialog.this, et5Var, baseQuickAdapter, view, i);
                }
            });
            this.b = et5Var;
            c().setAdapter(this.b);
        }
    }

    @Override // com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.c == null) {
            dismiss();
            dd8 dd8Var = dd8.a;
        }
        n();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        r();
    }

    @Override // android.app.Dialog
    public void onStop() {
        zr7.a(this.e);
        super.onStop();
    }

    public final void r() {
        this.e = RxBus.d().c(1217, 1218).W(yh.c()).v0(new c());
    }

    public final void s(PlaybackOption playbackOption) {
        ge3 ge3Var;
        if (this.c == null) {
            dismiss();
            dd8 dd8Var = dd8.a;
        }
        getContext();
        int i = b.a[playbackOption.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && (ge3Var = this.d) != null) {
                            ge3Var.Z0();
                        }
                    } else {
                        ge3 ge3Var2 = this.d;
                        if (ge3Var2 != null) {
                            ge3Var2.B0();
                        }
                    }
                } else {
                    ge3 ge3Var3 = this.d;
                    if (ge3Var3 != null) {
                        ge3Var3.n0("menu");
                    }
                }
            } else {
                ge3 ge3Var4 = this.d;
                if (ge3Var4 != null) {
                    ge3Var4.Q("menu");
                }
            }
        } else {
            ge3 ge3Var5 = this.d;
            if (ge3Var5 != null) {
                ge3Var5.Q1("menu");
            }
        }
        dismiss();
    }
}
