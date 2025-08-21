package com.wandoujia.zendesk.imagechoice;

import com.wandoujia.base.R$string;
import com.zhihu.matisse.internal.ui.AlbumPreviewActivity;
import com.zhihu.matisse.internal.utils.StringPromptType;
import kotlin.Metadata;
import o.a27;
import o.cr3;
import o.de9;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wandoujia/zendesk/imagechoice/ZendeskImagePreviewActivity;", "Lcom/zhihu/matisse/internal/ui/AlbumPreviewActivity;", "<init>", "()V", "Lo/a27;", "y0", "()Lo/a27;", "Lcom/zhihu/matisse/internal/utils/StringPromptType;", "type", "", "z0", "(Lcom/zhihu/matisse/internal/utils/StringPromptType;)Ljava/lang/String;", "feedback_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ZendeskImagePreviewActivity extends AlbumPreviewActivity {

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StringPromptType.values().length];
            try {
                iArr[StringPromptType.MEDIA_SELECT_AMOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @Override // com.zhihu.matisse.internal.ui.BasePreviewActivity
    public a27 y0() {
        return new de9(this);
    }

    @Override // com.zhihu.matisse.internal.ui.BasePreviewActivity
    public String z0(StringPromptType stringPromptType) {
        int i;
        if (stringPromptType == null) {
            i = -1;
        } else {
            i = a.a[stringPromptType.ordinal()];
        }
        if (i == 1) {
            String string = getApplicationContext().getString(R$string.selected_tips, String.valueOf(this.a.f()));
            cr3.e(string, "{\n        applicationCon…nt().toString());\n      }");
            return string;
        }
        String z0 = super.z0(stringPromptType);
        cr3.e(z0, "{\n        super.getStringByType(type)\n      }");
        return z0;
    }
}
