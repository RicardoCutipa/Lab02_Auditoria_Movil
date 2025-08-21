package com.snaptube.ad.test.suit;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import androidx.recyclerview.widget.k;
import com.mbridge.msdk.c.h;
import com.snaptube.ad.test.suit.WaterfallEditActivity;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.base.BaseActivity;
import com.snaptube.player_guide.f;
import com.snaptube.premium.base.ktx.CommonRecyclerAdapter;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativeNetworkModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.PubnativePriorityRuleModel;
import o.b03;
import o.cj1;
import o.cr3;
import o.dd8;
import o.ec6;
import o.i14;
import o.k24;
import o.kd5;
import o.lv2;
import o.m26;
import o.nn1;
import o.o26;
import o.pv2;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.wu0;
import o.zd0;
import o.zw0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u0004*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR+\u0010\"\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001bR!\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R7\u0010;\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010.\"\u0004\b:\u0010\u0010¨\u0006="}, d2 = {"Lcom/snaptube/ad/test/suit/WaterfallEditActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Lo/dd8;", "d1", "c1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", "Lnet/pubnative/mediation/config/model/PubnativePriorityRuleModel;", "new", "Q0", "(Ljava/util/List;)V", "Landroid/widget/TextView;", "", "isShrike", "l1", "(Landroid/widget/TextView;Z)V", "", "<set-?>", "b", "Lo/o26;", "X0", "()Ljava/lang/String;", "h1", "(Ljava/lang/String;)V", "configString", com.snaptube.player_guide.c.a, "a1", "j1", "defaultWaterfallConfig", "Lnet/pubnative/mediation/config/model/PubnativeConfigModel;", "d", "Lo/i14;", "W0", "()Lnet/pubnative/mediation/config/model/PubnativeConfigModel;", "config", "e", "T0", AdFbPostKey.AD_POS, f.c, "b1", "()Ljava/util/List;", "originalData", "g", "Landroid/widget/TextView;", "saveBtn", "Landroidx/recyclerview/widget/RecyclerView;", h.a, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "i", "Lo/ec6;", "Z0", "i1", "data", "a", "test_suit_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWaterfallEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaterfallEditActivity.kt\ncom/snaptube/ad/test/suit/WaterfallEditActivity\n+ 2 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferencePropertyKt\n+ 3 PreferenceProperty.kt\ncom/snaptube/base/ktx/PreferenceDelegates\n+ 4 Delegates.kt\nkotlin/properties/Delegates\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n32#2,10:162\n59#2:172\n27#2,15:174\n59#2:189\n77#3:173\n33#4,3:190\n1747#5,3:193\n*S KotlinDebug\n*F\n+ 1 WaterfallEditActivity.kt\ncom/snaptube/ad/test/suit/WaterfallEditActivity\n*L\n30#1:162,10\n30#1:172\n31#1:174,15\n31#1:189\n31#1:173\n37#1:190,3\n63#1:193,3\n*E\n"})
/* loaded from: classes3.dex */
public final class WaterfallEditActivity extends BaseActivity {
    public static final /* synthetic */ rx3[] j = {ve6.g(new MutablePropertyReference1Impl(WaterfallEditActivity.class, "configString", "getConfigString()Ljava/lang/String;", 0)), ve6.g(new MutablePropertyReference1Impl(WaterfallEditActivity.class, "defaultWaterfallConfig", "getDefaultWaterfallConfig()Ljava/lang/String;", 0)), ve6.g(new MutablePropertyReference1Impl(WaterfallEditActivity.class, "data", "getData()Ljava/util/List;", 0))};
    public final o26 b;
    public final o26 c;
    public final i14 d;
    public final i14 e;
    public final i14 f;
    public TextView g;
    public RecyclerView h;
    public final ec6 i;

    /* loaded from: classes3.dex */
    public static final class a {
    }

    /* loaded from: classes3.dex */
    public static final class b extends g.b {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;

        public b(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areContentsTheSame(int i, int i2) {
            if (cr3.a(((PubnativePriorityRuleModel) this.a.get(i)).network_code, ((PubnativePriorityRuleModel) this.b.get(i2)).network_code) && ((PubnativePriorityRuleModel) this.a.get(i)).is_active == ((PubnativePriorityRuleModel) this.b.get(i2)).is_active) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areItemsTheSame(int i, int i2) {
            if (((PubnativePriorityRuleModel) this.a.get(i)).id == ((PubnativePriorityRuleModel) this.b.get(i2)).id && cr3.a(((PubnativePriorityRuleModel) this.a.get(i)).network_code, ((PubnativePriorityRuleModel) this.b.get(i2)).network_code)) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.g.b
        public Object getChangePayload(int i, int i2) {
            a aVar = new a();
            if (((PubnativePriorityRuleModel) this.a.get(i)).is_active == ((PubnativePriorityRuleModel) this.b.get(i2)).is_active) {
                return null;
            }
            return aVar;
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getOldListSize() {
            return this.a.size();
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends k.h {
        public c() {
            super(15, 0);
        }

        @Override // androidx.recyclerview.widget.k.e
        public boolean onMove(RecyclerView recyclerView, RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2) {
            cr3.f(recyclerView, "recyclerView");
            cr3.f(a0Var, "viewHolder");
            cr3.f(a0Var2, "target");
            WaterfallEditActivity waterfallEditActivity = WaterfallEditActivity.this;
            List Z0 = waterfallEditActivity.Z0();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : Z0) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                PubnativePriorityRuleModel pubnativePriorityRuleModel = (PubnativePriorityRuleModel) obj;
                if (i != a0Var.getAdapterPosition()) {
                    arrayList.add(obj);
                }
                i = i2;
            }
            List M0 = CollectionsKt___CollectionsKt.M0(arrayList);
            M0.add(a0Var2.getAdapterPosition(), WaterfallEditActivity.this.Z0().get(a0Var.getAdapterPosition()));
            waterfallEditActivity.i1(M0);
            return true;
        }

        @Override // androidx.recyclerview.widget.k.e
        public void onSwiped(RecyclerView.a0 a0Var, int i) {
            cr3.f(a0Var, "viewHolder");
        }
    }

    /* loaded from: classes3.dex */
    public static final class d extends kd5 {
        public final /* synthetic */ WaterfallEditActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, WaterfallEditActivity waterfallEditActivity) {
            super(obj);
            this.b = waterfallEditActivity;
        }

        @Override // o.kd5
        public void c(rx3 rx3Var, Object obj, Object obj2) {
            cr3.f(rx3Var, "property");
            List list = (List) obj2;
            List list2 = (List) obj;
            RecyclerView recyclerView = this.b.h;
            if (recyclerView == null) {
                cr3.w("recyclerView");
                recyclerView = null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                g.b(new b(list2, list)).c(adapter);
            }
            this.b.Q0(list);
        }
    }

    public WaterfallEditActivity() {
        SharedPreferences sharedPreferences = getSharedPreferences("net.pubnative.mediation", 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.b = new o26(sharedPreferences, "config", "", new lv2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$special$$inlined$preference$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (String) obj3);
            }

            public final String invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str, String str2) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str, "key");
                if (cr3.a(String.class, Boolean.class) ? true : cr3.a(String.class, Boolean.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Boolean");
                    return (String) Boolean.valueOf(sharedPreferences2.getBoolean(str, ((Boolean) str2).booleanValue()));
                }
                if (cr3.a(String.class, Integer.class) ? true : cr3.a(String.class, Integer.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Int");
                    return (String) Integer.valueOf(sharedPreferences2.getInt(str, ((Integer) str2).intValue()));
                }
                if (cr3.a(String.class, String.class) ? true : cr3.a(String.class, String.class)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str, str2);
                    if (string != null) {
                        return string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                if (cr3.a(String.class, Float.class) ? true : cr3.a(String.class, Float.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Float");
                    return (String) Float.valueOf(sharedPreferences2.getFloat(str, ((Float) str2).floatValue()));
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    return (String) Long.valueOf(sharedPreferences2.getLong(str, ((Long) str2).longValue()));
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    return (String) Long.valueOf(sharedPreferences2.getLong(str, ((Long) str2).longValue()));
                }
                return str2;
            }
        }, new lv2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$special$$inlined$preference$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (String) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, String str2) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(String.class, Boolean.class) ? true : cr3.a(String.class, Boolean.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) str2).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(String.class, Integer.class) ? true : cr3.a(String.class, Integer.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) str2).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(String.class, String.class) ? true : cr3.a(String.class, String.class)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, str2);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(String.class, Float.class) ? true : cr3.a(String.class, Float.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) str2).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, ((Long) str2).longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        m26 m26Var = m26.a;
        SharedPreferences sharedPreferences2 = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences2, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.c = new o26(sharedPreferences2, "default_waterfall_config", "", new lv2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$special$$inlined$property$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (String) obj3);
            }

            public final String invoke(@NotNull SharedPreferences sharedPreferences3, @NotNull String str, String str2) {
                cr3.f(sharedPreferences3, "sp");
                cr3.f(str, "key");
                if (cr3.a(String.class, Boolean.class) ? true : cr3.a(String.class, Boolean.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Boolean");
                    return (String) Boolean.valueOf(sharedPreferences3.getBoolean(str, ((Boolean) str2).booleanValue()));
                }
                if (cr3.a(String.class, Integer.class) ? true : cr3.a(String.class, Integer.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Int");
                    return (String) Integer.valueOf(sharedPreferences3.getInt(str, ((Integer) str2).intValue()));
                }
                if (cr3.a(String.class, String.class) ? true : cr3.a(String.class, String.class)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences3.getString(str, str2);
                    if (string != null) {
                        return string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                if (cr3.a(String.class, Float.class) ? true : cr3.a(String.class, Float.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Float");
                    return (String) Float.valueOf(sharedPreferences3.getFloat(str, ((Float) str2).floatValue()));
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    return (String) Long.valueOf(sharedPreferences3.getLong(str, ((Long) str2).longValue()));
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    return (String) Long.valueOf(sharedPreferences3.getLong(str, ((Long) str2).longValue()));
                }
                return str2;
            }
        }, new lv2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$special$$inlined$property$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (String) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str, String str2) {
                cr3.f(editor, "editor");
                cr3.f(str, "key");
                if (cr3.a(String.class, Boolean.class) ? true : cr3.a(String.class, Boolean.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str, ((Boolean) str2).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(String.class, Integer.class) ? true : cr3.a(String.class, Integer.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str, ((Integer) str2).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(String.class, String.class) ? true : cr3.a(String.class, String.class)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str, str2);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(String.class, Float.class) ? true : cr3.a(String.class, Float.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str, ((Float) str2).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(String.class, Long.class) ? true : cr3.a(String.class, Long.TYPE)) {
                    cr3.d(str2, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str, ((Long) str2).longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        this.d = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$config$2
            {
                super(0);
            }

            @Override // o.tu2
            public final PubnativeConfigModel invoke() {
                String X0;
                b03 b03Var = new b03();
                X0 = WaterfallEditActivity.this.X0();
                return (PubnativeConfigModel) b03Var.k(X0, PubnativeConfigModel.class);
            }
        });
        this.e = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$adPos$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final String invoke() {
                String stringExtra = WaterfallEditActivity.this.getIntent().getStringExtra(SnaptubeNetworkAdapter.AD_POS);
                return stringExtra == null ? "" : stringExtra;
            }
        });
        this.f = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$originalData$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final List<PubnativePriorityRuleModel> invoke() {
                PubnativeConfigModel W0;
                String T0;
                List<PubnativePriorityRuleModel> list;
                W0 = WaterfallEditActivity.this.W0();
                T0 = WaterfallEditActivity.this.T0();
                PubnativePlacementModel placement = W0.getPlacement(T0);
                if (placement != null && (list = placement.priority_rules) != null) {
                    ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                    for (PubnativePriorityRuleModel pubnativePriorityRuleModel : list) {
                        arrayList.add(pubnativePriorityRuleModel.clone());
                    }
                    return arrayList;
                }
                return vu0.j();
            }
        });
        cj1 cj1Var = cj1.a;
        this.i = new d(vu0.j(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List Z0() {
        return (List) this.i.a(this, j[2]);
    }

    private final void c1() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        if (recyclerView != null) {
            this.h = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(new CommonRecyclerAdapter(new vu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000e\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\n¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroid/view/View;", "Lo/zw0;", "holder", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "Lnet/pubnative/mediation/config/model/PubnativePriorityRuleModel;", "item", "", "", "<anonymous parameter 4>", "Lo/dd8;", "invoke", "(Landroid/view/View;Lo/zw0;IILnet/pubnative/mediation/config/model/PubnativePriorityRuleModel;Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @SourceDebugExtension({"SMAP\nWaterfallEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaterfallEditActivity.kt\ncom/snaptube/ad/test/suit/WaterfallEditActivity$initRecyclerView$1$1$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n766#2:162\n857#2,2:163\n1#3:165\n*S KotlinDebug\n*F\n+ 1 WaterfallEditActivity.kt\ncom/snaptube/ad/test/suit/WaterfallEditActivity$initRecyclerView$1$1$4\n*L\n127#1:162\n127#1:163,2\n*E\n"})
                /* renamed from: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1$4  reason: invalid class name */
                /* loaded from: classes3.dex */
                public static final class AnonymousClass4 extends Lambda implements pv2 {
                    final /* synthetic */ WaterfallEditActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(WaterfallEditActivity waterfallEditActivity) {
                        super(6);
                        this.this$0 = waterfallEditActivity;
                    }

                    public static final void b(WaterfallEditActivity waterfallEditActivity, PubnativePriorityRuleModel pubnativePriorityRuleModel, View view) {
                        cr3.f(waterfallEditActivity, "this$0");
                        cr3.f(pubnativePriorityRuleModel, "$item");
                        List Z0 = waterfallEditActivity.Z0();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : Z0) {
                            if (!cr3.a((PubnativePriorityRuleModel) obj, pubnativePriorityRuleModel)) {
                                arrayList.add(obj);
                            }
                        }
                        List M0 = CollectionsKt___CollectionsKt.M0(arrayList);
                        int indexOf = waterfallEditActivity.Z0().indexOf(pubnativePriorityRuleModel);
                        PubnativePriorityRuleModel clone = pubnativePriorityRuleModel.clone();
                        clone.is_active = !clone.is_active;
                        dd8 dd8Var = dd8.a;
                        cr3.e(clone, "item.clone().apply { is_active = !is_active }");
                        M0.add(indexOf, clone);
                        waterfallEditActivity.i1(M0);
                    }

                    @Override // o.pv2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        invoke((View) obj, (zw0) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue(), (PubnativePriorityRuleModel) obj5, (List) obj6);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull View view, @NotNull zw0 zw0Var, int i, int i2, @NotNull final PubnativePriorityRuleModel pubnativePriorityRuleModel, @Nullable List<? extends Object> list) {
                        PubnativeConfigModel W0;
                        cr3.f(view, "$this$onBind");
                        cr3.f(zw0Var, "holder");
                        cr3.f(pubnativePriorityRuleModel, "item");
                        View view2 = zw0Var.itemView;
                        final WaterfallEditActivity waterfallEditActivity = this.this$0;
                        TextView textView = (TextView) view2.findViewById(R$id.ad_source_name);
                        if (textView != null) {
                            cr3.e(textView, "findViewById<TextView>(R.id.ad_source_name)");
                            waterfallEditActivity.l1(textView, !pubnativePriorityRuleModel.is_active);
                            textView.setText(pubnativePriorityRuleModel.network_code);
                        }
                        TextView textView2 = (TextView) view2.findViewById(R$id.adapter);
                        if (textView2 != null) {
                            cr3.e(textView2, "findViewById<TextView>(R.id.adapter)");
                            waterfallEditActivity.l1(textView2, !pubnativePriorityRuleModel.is_active);
                            W0 = waterfallEditActivity.W0();
                            PubnativeNetworkModel network = W0.getNetwork(pubnativePriorityRuleModel.network_code);
                            textView2.setText(network != null ? network.adapter : null);
                        }
                        CheckBox checkBox = (CheckBox) view2.findViewById(R$id.checkbox);
                        checkBox.setChecked(pubnativePriorityRuleModel.is_active);
                        checkBox.setClickable(false);
                        view2.setOnClickListener(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006d: INVOKE  
                              (r1v3 'view2' android.view.View)
                              (wrap: android.view.View$OnClickListener : 0x006a: CONSTRUCTOR  (r3v11 android.view.View$OnClickListener A[REMOVE]) = 
                              (r2v1 'waterfallEditActivity' com.snaptube.ad.test.suit.WaterfallEditActivity A[DONT_INLINE])
                              (r5v0 'pubnativePriorityRuleModel' net.pubnative.mediation.config.model.PubnativePriorityRuleModel A[DONT_INLINE])
                             call: com.snaptube.ad.test.suit.b.<init>(com.snaptube.ad.test.suit.WaterfallEditActivity, net.pubnative.mediation.config.model.PubnativePriorityRuleModel):void type: CONSTRUCTOR)
                             type: VIRTUAL call: android.view.View.setOnClickListener(android.view.View$OnClickListener):void in method: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1.4.invoke(android.view.View, o.zw0, int, int, net.pubnative.mediation.config.model.PubnativePriorityRuleModel, java.util.List<? extends java.lang.Object>):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:309)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:272)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:91)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:296)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:275)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:377)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:272)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.snaptube.ad.test.suit.b, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:302)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:769)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:718)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:417)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:144)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:107)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1097)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:872)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:421)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:302)
                            	... 15 more
                            */
                        /*
                            this = this;
                            java.lang.String r3 = "$this$onBind"
                            o.cr3.f(r1, r3)
                            java.lang.String r1 = "holder"
                            o.cr3.f(r2, r1)
                            java.lang.String r1 = "item"
                            o.cr3.f(r5, r1)
                            android.view.View r1 = r2.itemView
                            com.snaptube.ad.test.suit.WaterfallEditActivity r2 = r0.this$0
                            int r3 = com.snaptube.ad.test.suit.R$id.ad_source_name
                            android.view.View r3 = r1.findViewById(r3)
                            android.widget.TextView r3 = (android.widget.TextView) r3
                            if (r3 == 0) goto L2e
                            java.lang.String r4 = "findViewById<TextView>(R.id.ad_source_name)"
                            o.cr3.e(r3, r4)
                            boolean r4 = r5.is_active
                            r4 = r4 ^ 1
                            com.snaptube.ad.test.suit.WaterfallEditActivity.P0(r2, r3, r4)
                            java.lang.String r4 = r5.network_code
                            r3.setText(r4)
                        L2e:
                            int r3 = com.snaptube.ad.test.suit.R$id.adapter
                            android.view.View r3 = r1.findViewById(r3)
                            android.widget.TextView r3 = (android.widget.TextView) r3
                            if (r3 == 0) goto L57
                            java.lang.String r4 = "findViewById<TextView>(R.id.adapter)"
                            o.cr3.e(r3, r4)
                            boolean r4 = r5.is_active
                            r4 = r4 ^ 1
                            com.snaptube.ad.test.suit.WaterfallEditActivity.P0(r2, r3, r4)
                            net.pubnative.mediation.config.model.PubnativeConfigModel r4 = com.snaptube.ad.test.suit.WaterfallEditActivity.C0(r2)
                            java.lang.String r6 = r5.network_code
                            net.pubnative.mediation.config.model.PubnativeNetworkModel r4 = r4.getNetwork(r6)
                            if (r4 == 0) goto L53
                            java.lang.String r4 = r4.adapter
                            goto L54
                        L53:
                            r4 = 0
                        L54:
                            r3.setText(r4)
                        L57:
                            int r3 = com.snaptube.ad.test.suit.R$id.checkbox
                            android.view.View r3 = r1.findViewById(r3)
                            android.widget.CheckBox r3 = (android.widget.CheckBox) r3
                            boolean r4 = r5.is_active
                            r3.setChecked(r4)
                            r4 = 0
                            r3.setClickable(r4)
                            com.snaptube.ad.test.suit.b r3 = new com.snaptube.ad.test.suit.b
                            r3.<init>(r2, r5)
                            r1.setOnClickListener(r3)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1.AnonymousClass4.invoke(android.view.View, o.zw0, int, int, net.pubnative.mediation.config.model.PubnativePriorityRuleModel, java.util.List):void");
                    }
                }

                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CommonRecyclerAdapter) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull CommonRecyclerAdapter commonRecyclerAdapter) {
                    cr3.f(commonRecyclerAdapter, "$this$$receiver");
                    final WaterfallEditActivity waterfallEditActivity = WaterfallEditActivity.this;
                    commonRecyclerAdapter.l(new tu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1.1
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        @NotNull
                        public final Integer invoke() {
                            return Integer.valueOf(WaterfallEditActivity.this.Z0().size());
                        }
                    });
                    final WaterfallEditActivity waterfallEditActivity2 = WaterfallEditActivity.this;
                    commonRecyclerAdapter.n(new vu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1.2
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).intValue());
                        }

                        @NotNull
                        public final PubnativePriorityRuleModel invoke(int i) {
                            return (PubnativePriorityRuleModel) WaterfallEditActivity.this.Z0().get(i);
                        }
                    });
                    commonRecyclerAdapter.o(new vu2() { // from class: com.snaptube.ad.test.suit.WaterfallEditActivity$initRecyclerView$1$1.3
                        @NotNull
                        public final Integer invoke(int i) {
                            return Integer.valueOf(R$layout.item_ad_source);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).intValue());
                        }
                    });
                    commonRecyclerAdapter.i(new AnonymousClass4(WaterfallEditActivity.this));
                }
            }));
            new k(new c()).g(recyclerView);
        }
    }

    private final void d1() {
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.sx8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaterfallEditActivity.f1(WaterfallEditActivity.this, view);
                }
            });
            toolbar.setTitle(T0());
        }
        View findViewById = findViewById(R$id.save);
        TextView textView = (TextView) findViewById;
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.tx8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WaterfallEditActivity.g1(WaterfallEditActivity.this, view);
            }
        });
        cr3.e(findViewById, "findViewById<TextView?>(…   finish()\n      }\n    }");
        this.g = textView;
    }

    public static final void f1(WaterfallEditActivity waterfallEditActivity, View view) {
        cr3.f(waterfallEditActivity, "this$0");
        waterfallEditActivity.finish();
    }

    public static final void g1(WaterfallEditActivity waterfallEditActivity, View view) {
        cr3.f(waterfallEditActivity, "this$0");
        zd0.d(k24.a(waterfallEditActivity), nn1.b(), null, new WaterfallEditActivity$initToolbar$2$1$1(waterfallEditActivity, null), 2, null);
        waterfallEditActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i1(List list) {
        this.i.b(this, j[2], list);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q0(java.util.List r7) {
        /*
            r6 = this;
            android.widget.TextView r0 = r6.g
            if (r0 != 0) goto La
            java.lang.String r0 = "saveBtn"
            o.cr3.w(r0)
            r0 = 0
        La:
            java.util.List r1 = r6.b1()
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.Q0(r7, r1)
            boolean r1 = r7 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L1e
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L1e
            goto L4b
        L1e:
            java.util.Iterator r7 = r7.iterator()
        L22:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r7.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.component1()
            net.pubnative.mediation.config.model.PubnativePriorityRuleModel r3 = (net.pubnative.mediation.config.model.PubnativePriorityRuleModel) r3
            java.lang.Object r1 = r1.component2()
            net.pubnative.mediation.config.model.PubnativePriorityRuleModel r1 = (net.pubnative.mediation.config.model.PubnativePriorityRuleModel) r1
            java.lang.String r4 = r3.network_code
            java.lang.String r5 = r1.network_code
            boolean r4 = o.cr3.a(r4, r5)
            if (r4 == 0) goto L4a
            boolean r3 = r3.is_active
            boolean r1 = r1.is_active
            if (r3 == r1) goto L22
        L4a:
            r2 = 1
        L4b:
            android.content.Context r7 = r0.getContext()
            if (r2 == 0) goto L54
            int r1 = com.snaptube.premium.base.ui.R$color.button_accent_color
            goto L56
        L54:
            int r1 = com.snaptube.premium.base.ui.R$color.button_disable_divider
        L56:
            int r7 = androidx.core.content.ContextCompat.getColor(r7, r1)
            r0.setTextColor(r7)
            r0.setClickable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.test.suit.WaterfallEditActivity.Q0(java.util.List):void");
    }

    public final String T0() {
        return (String) this.e.getValue();
    }

    public final PubnativeConfigModel W0() {
        Object value = this.d.getValue();
        cr3.e(value, "<get-config>(...)");
        return (PubnativeConfigModel) value;
    }

    public final String X0() {
        return (String) this.b.a(this, j[0]);
    }

    public final String a1() {
        return (String) this.c.a(this, j[1]);
    }

    public final List b1() {
        return (List) this.f.getValue();
    }

    public final void h1(String str) {
        this.b.b(this, j[0], str);
    }

    public final void j1(String str) {
        this.c.b(this, j[1], str);
    }

    public final void l1(TextView textView, boolean z) {
        int flags;
        TextPaint paint = textView.getPaint();
        if (z) {
            flags = textView.getPaint().getFlags() | 16;
        } else {
            flags = textView.getPaint().getFlags() & (-17);
        }
        paint.setFlags(flags);
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_edit_waterfall);
        d1();
        c1();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        k24.a(this).f(new WaterfallEditActivity$onStart$1(this, null));
    }
}
