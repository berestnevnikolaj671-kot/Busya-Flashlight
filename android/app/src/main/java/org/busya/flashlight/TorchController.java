package org.busya.flashlight;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;

/**
 * Shared Camera2 torch controller used by both MainActivity and FlashlightWidgetProvider.
 */
public final class TorchController {
    private static final String PREFS = "busya_flashlight";
    private static final String KEY_STATE = "torch_on";

    private TorchController() {}

    public static String findTorchCameraId(Context ctx) {
        try {
            CameraManager cm = (CameraManager) ctx.getSystemService(Context.CAMERA_SERVICE);
            if (cm == null) return null;
            for (String id : cm.getCameraIdList()) {
                CameraCharacteristics cc = cm.getCameraCharacteristics(id);
                Boolean hasFlash = cc.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Integer facing = cc.get(CameraCharacteristics.LENS_FACING);
                if (Boolean.TRUE.equals(hasFlash)
                        && facing != null
                        && facing == CameraCharacteristics.LENS_FACING_BACK) {
                    return id;
                }
            }
            for (String id : cm.getCameraIdList()) {
                CameraCharacteristics cc = cm.getCameraCharacteristics(id);
                Boolean hasFlash = cc.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                if (Boolean.TRUE.equals(hasFlash)) {
                    return id;
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    public static boolean isOn(Context ctx) {
        SharedPreferences sp = ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_STATE, false);
    }

    public static void saveState(Context ctx, boolean on) {
        SharedPreferences sp = ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_STATE, on).apply();
    }

    /**
     * Turns the LED torch on or off. Returns true on success.
     */
    public static boolean setTorch(Context ctx, boolean enable) {
        String camId = findTorchCameraId(ctx);
        if (camId == null) {
            saveState(ctx, false);
            return false;
        }
        try {
            CameraManager cm = (CameraManager) ctx.getSystemService(Context.CAMERA_SERVICE);
            if (cm == null) return false;
            cm.setTorchMode(camId, enable);
            saveState(ctx, enable);
            FlashlightWidgetProvider.updateAll(ctx, enable);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean toggle(Context ctx) {
        return setTorch(ctx, !isOn(ctx));
    }
}
