package com.snaptube.plugin.extension.chooseformat.subtitles.pojo;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001)B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006*"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/subtitles/pojo/SubtitleChoiceEntity;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "", "itemType", "", "title", "", "selected", "Lcom/snaptube/extractor/pluginlib/youtube/subtitle/Subtitle;", "data", "<init>", "(ILjava/lang/String;ZLcom/snaptube/extractor/pluginlib/youtube/subtitle/Subtitle;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()Lcom/snaptube/extractor/pluginlib/youtube/subtitle/Subtitle;", "copy", "(ILjava/lang/String;ZLcom/snaptube/extractor/pluginlib/youtube/subtitle/Subtitle;)Lcom/snaptube/plugin/extension/chooseformat/subtitles/pojo/SubtitleChoiceEntity;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getItemType", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Z", "getSelected", "setSelected", "(Z)V", "Lcom/snaptube/extractor/pluginlib/youtube/subtitle/Subtitle;", "getData", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SubtitleChoiceEntity implements MultiItemEntity {
    @NotNull
    public static final a Companion = new a(null);
    public static final int TYPE_SUBTITLES = 2;
    public static final int TYPE_TITLE = 1;
    @Nullable
    private final Subtitle data;
    private final int itemType;
    private boolean selected;
    @Nullable
    private String title;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final SubtitleChoiceEntity a(String str) {
            return new SubtitleChoiceEntity(1, str, false, null, 12, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SubtitleChoiceEntity(int i, @Nullable String str, boolean z, @Nullable Subtitle subtitle) {
        this.itemType = i;
        this.title = str;
        this.selected = z;
        this.data = subtitle;
    }

    public static /* synthetic */ SubtitleChoiceEntity copy$default(SubtitleChoiceEntity subtitleChoiceEntity, int i, String str, boolean z, Subtitle subtitle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = subtitleChoiceEntity.itemType;
        }
        if ((i2 & 2) != 0) {
            str = subtitleChoiceEntity.title;
        }
        if ((i2 & 4) != 0) {
            z = subtitleChoiceEntity.selected;
        }
        if ((i2 & 8) != 0) {
            subtitle = subtitleChoiceEntity.data;
        }
        return subtitleChoiceEntity.copy(i, str, z, subtitle);
    }

    public final int component1() {
        return this.itemType;
    }

    @Nullable
    public final String component2() {
        return this.title;
    }

    public final boolean component3() {
        return this.selected;
    }

    @Nullable
    public final Subtitle component4() {
        return this.data;
    }

    @NotNull
    public final SubtitleChoiceEntity copy(int i, @Nullable String str, boolean z, @Nullable Subtitle subtitle) {
        return new SubtitleChoiceEntity(i, str, z, subtitle);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubtitleChoiceEntity) {
            SubtitleChoiceEntity subtitleChoiceEntity = (SubtitleChoiceEntity) obj;
            return this.itemType == subtitleChoiceEntity.itemType && cr3.a(this.title, subtitleChoiceEntity.title) && this.selected == subtitleChoiceEntity.selected && cr3.a(this.data, subtitleChoiceEntity.data);
        }
        return false;
    }

    @Nullable
    public final Subtitle getData() {
        return this.data;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.itemType * 31;
        String str = this.title;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.selected;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (hashCode + i2) * 31;
        Subtitle subtitle = this.data;
        return i3 + (subtitle != null ? subtitle.hashCode() : 0);
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        int i = this.itemType;
        String str = this.title;
        boolean z = this.selected;
        Subtitle subtitle = this.data;
        return "SubtitleChoiceEntity(itemType=" + i + ", title=" + str + ", selected=" + z + ", data=" + subtitle + ")";
    }

    public /* synthetic */ SubtitleChoiceEntity(int i, String str, boolean z, Subtitle subtitle, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : subtitle);
    }
}
