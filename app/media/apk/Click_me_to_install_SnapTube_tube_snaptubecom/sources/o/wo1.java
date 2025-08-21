package o;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
/* loaded from: classes.dex */
public abstract class wo1 {
    public final wo1 a;

    public wo1(wo1 wo1Var) {
        this.a = wo1Var;
    }

    public static wo1 b(Context context, Uri uri) {
        return new j98(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public abstract boolean a();

    public abstract Uri c();
}
