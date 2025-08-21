package com.wandoujia.base.utils;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "", "it", "Lo/dd8;", "invoke", "(Ljava/util/Map;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class ResultFragmentKt$requestMultiplePermissions$1 extends Lambda implements vu2 {
    final /* synthetic */ boolean $isRemoveAfterResult;
    final /* synthetic */ vu2 $onPermissionsResult;
    final /* synthetic */ FragmentActivity $this_requestMultiplePermissions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultFragmentKt$requestMultiplePermissions$1(boolean z, FragmentActivity fragmentActivity, vu2 vu2Var) {
        super(1);
        this.$isRemoveAfterResult = z;
        this.$this_requestMultiplePermissions = fragmentActivity;
        this.$onPermissionsResult = vu2Var;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Map) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull Map<String, Boolean> map) {
        Fragment findFragmentByTag;
        cr3.f(map, "it");
        if (this.$isRemoveAfterResult && (findFragmentByTag = this.$this_requestMultiplePermissions.getSupportFragmentManager().findFragmentByTag("ResultFragment")) != null) {
            this.$this_requestMultiplePermissions.getSupportFragmentManager().beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
        }
        this.$onPermissionsResult.invoke(map);
    }
}
