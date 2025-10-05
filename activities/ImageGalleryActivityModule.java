package com.google.android.ExoTrace.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.Window;

import com.google.android.ExoTrace.activities.util.ActivityLightLevelChanger;
import com.google.android.ExoTrace.inject.PerActivity;

import javax.annotation.Nullable;

import dagger.Module;
import dagger.Provides;

@Module
public class ImageGalleryActivityModule {
  private final ImageGalleryActivity activity;

  public ImageGalleryActivityModule(ImageGalleryActivity activity) {
    this.activity = activity;
  }

  @Provides
  @PerActivity
  Activity provideActivity() {
    return activity;
  }

  @Provides
  @PerActivity
  Context provideActivityContext() {
    return activity;
  }

  @Provides
  @PerActivity
  Handler provideHandler() {
    return new Handler();
  }

  @Provides
  @PerActivity
  Window provideWindow() {
    return activity.getWindow();
  }

  @Provides
  @PerActivity
  @Nullable
  ActivityLightLevelChanger.NightModeable provideNightModeable() {
    return null;
  }
}

