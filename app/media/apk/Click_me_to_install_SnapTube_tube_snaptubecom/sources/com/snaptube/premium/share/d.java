package com.snaptube.premium.share;

import android.app.Activity;
import android.content.Context;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.share.SharePopupFragment;
import o.u3;
/* loaded from: classes4.dex */
public class d implements u3 {
    public Context a;
    public SharePopupFragment.ShareType b;
    public IMediaFile c;
    public boolean d;
    public boolean e;

    public d(Activity activity, IMediaFile iMediaFile) {
        this.a = activity;
        this.c = iMediaFile;
        this.b = a(iMediaFile);
    }

    public final SharePopupFragment.ShareType a(IMediaFile iMediaFile) {
        if (iMediaFile == null) {
            return SharePopupFragment.ShareType.TYPE_UNKNOWN;
        }
        if (iMediaFile.getMediaType() == 2) {
            return SharePopupFragment.ShareType.TYPE_AUDIO;
        }
        if (iMediaFile.getMediaType() == 3) {
            return SharePopupFragment.ShareType.TYPE_VIDEO;
        }
        return SharePopupFragment.ShareType.TYPE_UNKNOWN;
    }

    @Override // o.u3
    public void execute() {
        IMediaFile iMediaFile;
        String str;
        SharePopupFragment.ShareType shareType = this.b;
        SharePopupFragment.ShareType shareType2 = SharePopupFragment.ShareType.TYPE_VIDEO;
        if ((shareType == shareType2 || shareType == SharePopupFragment.ShareType.TYPE_AUDIO) && (iMediaFile = this.c) != null) {
            if (shareType == shareType2) {
                str = "myfiles_video";
            } else {
                str = "myfiles_music";
            }
            SharePopupFragment.o3(this.a, shareType, iMediaFile, str, this.d, this.e);
        }
    }
}
