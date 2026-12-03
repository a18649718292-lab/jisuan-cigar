package com.finogeeks.lib.applet.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: IFinAppCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface i extends IInterface {
    void a(FinAppProcess finAppProcess);

    void a(FinAppProcess finAppProcess, f fVar);

    void a(FinAppProcess finAppProcess, String str, f fVar);

    void a(FinAppProcess finAppProcess, String str, String str2);

    void a(FinAppProcess finAppProcess, String str, String str2, int i, f fVar);

    void a(FinAppProcess finAppProcess, String str, String str2, f fVar);

    void a(FinAppProcess finAppProcess, boolean z, g gVar);

    void a(String str, String str2, String str3, String str4);

    void b();

    void b(FinAppProcess finAppProcess, f fVar);

    void b(FinAppProcess finAppProcess, String str, String str2);

    void b(FinAppProcess finAppProcess, String str, String str2, int i, f fVar);

    void b(FinAppProcess finAppProcess, String str, String str2, f fVar);

    String c();

    void c(FinAppProcess finAppProcess, f fVar);

    void e(FinAppProcess finAppProcess);

    void f();

    String h();

    int i();

    boolean i(String str);

    /* JADX INFO: compiled from: IFinAppCallback.java */
    public static abstract class a extends Binder implements i {
        public a() {
            attachInterface(this, "com.finogeeks.lib.applet.ipc.IFinAppCallback");
        }

        public static i a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) ? new C0099a(iBinder) : (i) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    f();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    int i3 = i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 3:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    String strH = h();
                    parcel2.writeNoException();
                    parcel2.writeString(strH);
                    return true;
                case 4:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readInt() != 0, g.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readInt(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    b(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readInt(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    b(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    c(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    e(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    b(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    b(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    boolean zI = i(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zI ? 1 : 0);
                    return true;
                case 16:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    String strC = c();
                    parcel2.writeNoException();
                    parcel2.writeString(strC);
                    return true;
                case 17:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    b();
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    a(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        public static i a() {
            return C0099a.b;
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IFinAppCallback.java */
        private static class C0099a implements i {
            public static i b;
            private IBinder a;

            C0099a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, boolean z, g gVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
                    if (this.a.transact(4, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().a(finAppProcess, z, gVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String str, String str2, int i, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (this.a.transact(7, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().b(finAppProcess, str, str2, i, fVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void c(FinAppProcess finAppProcess, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (this.a.transact(10, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().c(finAppProcess, fVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void e(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.a.transact(12, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().e(finAppProcess);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void f() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (this.a.transact(1, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().f();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public String h() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (!this.a.transact(3, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        return a.a().h();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public int i() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (!this.a.transact(2, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        return a.a().i();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public boolean i(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(15, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        return a.a().i(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public String c() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (!this.a.transact(16, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        return a.a().c();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String str, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(5, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess, str, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(8, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().b(finAppProcess, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String str, String str2, int i, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(6, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess, str, str2, i, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.a.transact(13, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().b(finAppProcess, str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b(FinAppProcess finAppProcess, String str, String str2, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(14, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().b(finAppProcess, str, str2, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(9, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(11, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (!this.a.transact(17, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().b();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(String str, String str2, String str3, String str4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    if (!this.a.transact(18, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(str, str2, str3, str4);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.a.transact(19, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess, str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.i
            public void a(FinAppProcess finAppProcess, String str, String str2, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppCallback");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(20, parcelObtain, parcelObtain2, 0) && a.a() != null) {
                        a.a().a(finAppProcess, str, str2, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
