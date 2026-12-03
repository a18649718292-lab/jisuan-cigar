package com.wsjsq_rn_app;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.auth.constant.AuthEnum;
import com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler;

/* JADX INFO: loaded from: classes2.dex */
public class AuthRequestHandler implements IAuthRequestHandler {
    @Override // com.finogeeks.lib.applet.sdk.api.IAuthRequestHandler
    public void onAuthRequest(Context context, FinAppInfo finAppInfo, AuthEnum authEnum, final IAuthRequestHandler.IAuthRequestCallback iAuthRequestCallback) {
        String str;
        String strName = authEnum.name();
        strName.hashCode();
        switch (strName) {
            case "AUTH_USER_LOCATION":
                str = "微商计算器App使用蓝牙扫码枪进行扫描或者蓝牙打印机进行打印需要获取设备的【蓝牙】和【位置信息】权限";
                break;
            case "AUTH_BLUETOOTH":
                str = "微商计算器App使用蓝牙扫码枪进行扫描或者蓝牙打印机进行打印需要获取设备最基本的【蓝牙】和【位置信息】权限";
                break;
            case "AUTH_USERINFO":
                str = "需要获取用户信息提供例如登陆账号等基本功能";
                break;
            case "AUTH_CAMERA":
                str = "微商计算器App使用扫码或者扫条码功能进行库存管理需要获取【相机】和【相册】权限才能正常使用";
                break;
            case "AUTH_RECORD":
                str = "语音输入和录音功能需要获取设备的【麦克风】权限";
                break;
            case "AUTH_CONTACT":
                str = "微商计算器App查找本地客户需要获取设备的【通讯录】权限";
                break;
            case "AUTH_WRITE_EXTERNAL_STORAGE":
                str = "保存海报到本地，微商计算器App需要获取设备最基本的【存储】权限";
                break;
            default:
                str = "微商计算器App使用该功能需要设备最基本的权限，不然会导致无法正常使用";
                break;
        }
        if (str.isEmpty()) {
            iAuthRequestCallback.allowAuthRequest(true);
        } else {
            new AlertDialog.Builder(context).setTitle("告知权限申请的使用目的").setMessage(str).setPositiveButton("点击获取权限", new DialogInterface.OnClickListener() { // from class: com.wsjsq_rn_app.AuthRequestHandler$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    iAuthRequestCallback.allowAuthRequest(true);
                }
            }).show();
        }
    }
}
