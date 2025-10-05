package com.google.android.ExoTrace.activities;

import com.google.android.ExoTrace.ApplicationComponent;
import com.google.android.ExoTrace.inject.PerActivity;

import dagger.Component;

/**
 * Created by johntaylor on 4/15/16.
 */
@PerActivity
@Component(modules = DiagnosticActivityModule.class, dependencies = ApplicationComponent.class)
public interface DiagnosticActivityComponent {
  void inject(DiagnosticActivity activity);
}
