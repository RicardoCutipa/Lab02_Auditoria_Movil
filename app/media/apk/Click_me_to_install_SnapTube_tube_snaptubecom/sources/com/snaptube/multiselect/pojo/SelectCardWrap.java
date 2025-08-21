package com.snaptube.multiselect.pojo;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.wandoujia.em.common.protomodel.Card;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/snaptube/multiselect/pojo/SelectCardWrap;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "card", "Lcom/wandoujia/em/common/protomodel/Card;", "itemType", "", "(Lcom/wandoujia/em/common/protomodel/Card;I)V", "getCard", "()Lcom/wandoujia/em/common/protomodel/Card;", "getItemType", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SelectCardWrap implements MultiItemEntity {
    @NotNull
    private final Card card;
    private final int itemType;

    public SelectCardWrap(@NotNull Card card, int i) {
        cr3.f(card, "card");
        this.card = card;
        this.itemType = i;
    }

    public static /* synthetic */ SelectCardWrap copy$default(SelectCardWrap selectCardWrap, Card card, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            card = selectCardWrap.card;
        }
        if ((i2 & 2) != 0) {
            i = selectCardWrap.itemType;
        }
        return selectCardWrap.copy(card, i);
    }

    @NotNull
    public final Card component1() {
        return this.card;
    }

    public final int component2() {
        return this.itemType;
    }

    @NotNull
    public final SelectCardWrap copy(@NotNull Card card, int i) {
        cr3.f(card, "card");
        return new SelectCardWrap(card, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectCardWrap) {
            SelectCardWrap selectCardWrap = (SelectCardWrap) obj;
            return cr3.a(this.card, selectCardWrap.card) && this.itemType == selectCardWrap.itemType;
        }
        return false;
    }

    @NotNull
    public final Card getCard() {
        return this.card;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        return (this.card.hashCode() * 31) + this.itemType;
    }

    @NotNull
    public String toString() {
        Card card = this.card;
        int i = this.itemType;
        return "SelectCardWrap(card=" + card + ", itemType=" + i + ")";
    }
}
