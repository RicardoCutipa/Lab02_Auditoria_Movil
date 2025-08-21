package com.intercom.input.gallery;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.intercom.input.gallery.GalleryImage;
import com.intercom.input.gallery.GalleryInputDataSource;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class LocalImagesDataSource implements GalleryInputDataSource {
    private static final int ITEM_COUNT_LIMIT = 50;
    private static final int READ_EXTERNAL_STORAGE_REQUEST = 1;
    private Context context;
    private GalleryInputScreen galleryInputScreen;
    private GalleryInputDataSource.Listener listener;
    private boolean loading;
    private PermissionHelper permissionHelper;

    public LocalImagesDataSource(Context context, PermissionHelper permissionHelper, GalleryInputScreen galleryInputScreen) {
        this.context = context;
        this.galleryInputScreen = galleryInputScreen;
        this.permissionHelper = permissionHelper;
    }

    public static GalleryInputDataSource create(GalleryInputFragment galleryInputFragment) {
        FragmentActivity activity = galleryInputFragment.getActivity();
        return new LocalImagesDataSource(activity, PermissionHelper.create(activity), galleryInputFragment);
    }

    private Cursor createImagesCursor(int i) {
        Cursor query;
        String[] strArr = {"_id", "date_added", "media_type", "mime_type", "title", "height", "width", "_size", IntentUtil.DURATION};
        if (Build.VERSION.SDK_INT >= 26) {
            Bundle bundle = new Bundle();
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            bundle.putInt("android:query-arg-limit", 50);
            bundle.putInt("android:query-arg-offset", i);
            bundle.putString("android:query-arg-sql-selection", "media_type=1");
            query = this.context.getContentResolver().query(getContentUri(), strArr, bundle, null);
            return query;
        }
        ContentResolver contentResolver = this.context.getContentResolver();
        Uri contentUri = getContentUri();
        return contentResolver.query(contentUri, strArr, "media_type=1", null, "date_added DESC LIMIT 50 OFFSET " + i);
    }

    private Uri getContentUri() {
        return MediaStore.Files.getContentUri("external");
    }

    private Point getImageHeightAndWidth(Cursor cursor) {
        return new Point(cursor.getInt(cursor.getColumnIndexOrThrow("width")), cursor.getInt(cursor.getColumnIndexOrThrow("height")));
    }

    @NonNull
    @VisibleForTesting
    public String createFileNameWithExtension(@NonNull String str, @NonNull String str2, MimeTypeMap mimeTypeMap) {
        String extensionFromMimeType;
        if (MimeTypeMap.getFileExtensionFromUrl(str).isEmpty() && (extensionFromMimeType = mimeTypeMap.getExtensionFromMimeType(str2)) != null && !extensionFromMimeType.isEmpty()) {
            return String.format("%s.%s", str, extensionFromMimeType);
        }
        return str;
    }

    @VisibleForTesting
    public List<GalleryImage> galleryImagesFromCursor(Cursor cursor) {
        ArrayList arrayList = new ArrayList(cursor.getCount());
        if (cursor.moveToFirst()) {
            do {
                long j = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
                String string = cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
                String string2 = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                int i = cursor.getInt(cursor.getColumnIndexOrThrow("_size"));
                if (string2 != null && string != null) {
                    String createFileNameWithExtension = createFileNameWithExtension(string2, string, MimeTypeMap.getSingleton());
                    Uri withAppendedId = ContentUris.withAppendedId(getContentUri(), j);
                    Point imageHeightAndWidth = getImageHeightAndWidth(cursor);
                    arrayList.add(new GalleryImage.Builder().withFileName(createFileNameWithExtension).withUri(withAppendedId).isGif(false).withMimeType(string).withImageWidth(imageHeightAndWidth.x).withImageHeight(imageHeightAndWidth.y).withFileSize(i).build());
                }
            } while (cursor.moveToNext());
            cursor.close();
            return arrayList;
        }
        cursor.close();
        return arrayList;
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public int getCount() {
        Cursor query;
        if (getPermissionStatus() != 0 || (query = this.context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, null, null, null)) == null) {
            return 0;
        }
        int count = query.getCount();
        query.close();
        return count;
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public void getImages(int i, @Nullable String str) {
        this.loading = true;
        Cursor createImagesCursor = createImagesCursor(i);
        this.loading = false;
        if (createImagesCursor == null) {
            this.listener.onError();
        } else {
            this.listener.onSuccess(galleryImagesFromCursor(createImagesCursor));
        }
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public int getPermissionStatus() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            return this.permissionHelper.getPermissionStatus("android.permission.READ_MEDIA_IMAGES");
        }
        if (i >= 23) {
            return this.permissionHelper.getPermissionStatus("android.permission.READ_EXTERNAL_STORAGE");
        }
        return 0;
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public boolean isLoading() {
        return this.loading;
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public void requestPermission() {
        this.permissionHelper.setAskedForPermissionPref(true);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.galleryInputScreen.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO"}, 1);
        } else if (i >= 23) {
            this.galleryInputScreen.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 1);
        }
    }

    @Override // com.intercom.input.gallery.GalleryInputDataSource
    public void setListener(GalleryInputDataSource.Listener listener) {
        this.listener = listener;
    }
}
