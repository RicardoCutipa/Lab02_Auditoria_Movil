package com.snaptube.premium.whatsapp.home;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "kotlin.jvm.PlatformType", DbParams.KEY_CHANNEL_RESULT, "", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class WhatsappStatusHomeViewModel$getListObserver$2 extends Lambda implements vu2 {
    public static final WhatsappStatusHomeViewModel$getListObserver$2 INSTANCE = new WhatsappStatusHomeViewModel$getListObserver$2();

    public WhatsappStatusHomeViewModel$getListObserver$2() {
        super(1);
    }

    @Override // o.vu2
    public final ListPageResponse invoke(@NotNull List<? extends File> list) {
        cr3.f(list, DbParams.KEY_CHANNEL_RESULT);
        if (list.isEmpty()) {
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
        return new ListPageResponse.Builder().card(WhatsAppStatusHelper.d(list, true)).nextOffset(null).clear(Boolean.FALSE).build();
    }
}
