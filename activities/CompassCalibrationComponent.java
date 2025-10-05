package com.google.android.ExoTrace.activities;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.inject.PerActivity;

import dagger.Component;

/**
 * Created by johntaylor on 4/24/16.
 */
@PerActivity
@Component(modules = CompassCalibrationModule.class, dependencies = ApplicationComponent.class)
public interface CompassCalibrationComponent {
  void inject(CompassCalibrationActivity activity);
}

