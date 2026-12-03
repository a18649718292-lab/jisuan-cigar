package com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g;

import android.hardware.Camera;
import android.media.AudioRecord;

/* JADX INFO: compiled from: CheckPermission.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int a() {
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        AudioRecord audioRecord = new AudioRecord(0, 44100, 16, 2, minBufferSize * 100);
        short[] sArr = new short[minBufferSize];
        try {
            audioRecord.startRecording();
            if (audioRecord.getRecordingState() != 3) {
                audioRecord.stop();
                audioRecord.release();
                return -1;
            }
            if (audioRecord.read(sArr, 0, minBufferSize) <= 0) {
                audioRecord.stop();
                audioRecord.release();
                return -2;
            }
            audioRecord.stop();
            audioRecord.release();
            return 1;
        } catch (Exception unused) {
            audioRecord.release();
            return -2;
        }
    }

    public static synchronized boolean a(int i) {
        boolean z;
        Camera cameraOpen = null;
        try {
            try {
                cameraOpen = Camera.open(i);
                cameraOpen.setParameters(cameraOpen.getParameters());
                if (cameraOpen != null) {
                    cameraOpen.release();
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cameraOpen != null) {
                    cameraOpen.release();
                }
            }
        } catch (Throwable th) {
            if (cameraOpen != null) {
                cameraOpen.release();
            }
            throw th;
        }
        return z;
    }
}
