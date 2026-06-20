package com.gardentwelve.controller;

public interface TrackingTarget {
    void updateProgress(double progress);
    void updateTelemetry(int speed, String traffic);
    void updateState(int state);
    void showError();
    void hideError();
}
