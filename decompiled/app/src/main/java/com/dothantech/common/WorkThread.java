package com.dothantech.common;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkThread implements Runnable {
    public static final w Log = w.a("DzWorkThread");
    protected Handler mThisHandler = null;
    protected final m LOCK$50ec9bf9 = new m();

    protected boolean handleMessage(Message message) {
        return false;
    }

    public boolean start() {
        return start(5);
    }

    public boolean start(int i) {
        Thread thread = new Thread(this);
        thread.setPriority(i);
        thread.start();
        waitInit();
        return isValid();
    }

    public void waitInit() {
        this.LOCK$50ec9bf9.a();
    }

    public boolean isValid() {
        boolean z;
        synchronized (this.LOCK$50ec9bf9) {
            z = this.mThisHandler != null;
        }
        return z;
    }

    public Message obtainMessage() {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return null;
            }
            return handler.obtainMessage();
        }
    }

    public Message obtainMessage(int i) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return null;
            }
            return handler.obtainMessage(i);
        }
    }

    public Message obtainMessage(int i, int i2) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return null;
            }
            return handler.obtainMessage(i, i2, 0);
        }
    }

    public Message obtainMessage(int i, Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return null;
            }
            return handler.obtainMessage(i, obj);
        }
    }

    public Message obtainMessage(int i, int i2, Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return null;
            }
            return handler.obtainMessage(i, i2, 0, obj);
        }
    }

    public boolean sendMessage(Message message) {
        if (message == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return handler.sendMessage(message);
        }
    }

    public boolean sendMessageAtFrontOfQueue(Message message) {
        if (message == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return handler.sendMessageAtFrontOfQueue(message);
        }
    }

    public boolean sendMessage(int i) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessage(handler.obtainMessage(i));
        }
    }

    public boolean sendMessage(int i, int i2) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessage(handler.obtainMessage(i, i2, 0));
        }
    }

    public boolean sendMessage(int i, Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessage(handler.obtainMessage(i, obj));
        }
    }

    public boolean sendMessage(int i, int i2, Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessage(handler.obtainMessage(i, i2, 0, obj));
        }
    }

    public boolean sendMessageDelayed(Message message, long j) {
        if (message == null) {
            return false;
        }
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return handler.sendMessageDelayed(message, j);
        }
    }

    public boolean sendMessageDelayed(int i, long j) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessageDelayed(handler.obtainMessage(i), j);
        }
    }

    public boolean sendMessageDelayed(int i, int i2, long j) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessageDelayed(handler.obtainMessage(i, i2, 0), j);
        }
    }

    public boolean sendMessageDelayed(int i, Object obj, long j) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessageDelayed(handler.obtainMessage(i, obj), j);
        }
    }

    public boolean sendMessageDelayed(int i, int i2, Object obj, long j) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return sendMessageDelayed(handler.obtainMessage(i, i2, 0, obj), j);
        }
    }

    public boolean postRunnable(Runnable runnable) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return handler.post(runnable);
        }
    }

    public boolean postRunnableDelayed(Runnable runnable, long j) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return false;
            }
            return handler.postDelayed(runnable, j);
        }
    }

    public Handler getThisHandler() {
        Handler handler;
        synchronized (this.LOCK$50ec9bf9) {
            handler = this.mThisHandler;
        }
        return handler;
    }

    public void removeMessages(int i) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return;
            }
            handler.removeMessages(i);
        }
    }

    public void removeMessages(Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacksAndMessages(obj);
        }
    }

    public void removeMessages(int i, Object obj) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return;
            }
            handler.removeMessages(i, obj);
        }
    }

    public void removeAllMessages() {
        removeMessages((Object) null);
    }

    public void removeCallbacks(Runnable runnable) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(runnable);
        }
    }

    public void quit() {
        quit(true);
    }

    public void quit(boolean z) {
        synchronized (this.LOCK$50ec9bf9) {
            Handler handler = this.mThisHandler;
            if (handler != null) {
                if (z) {
                    this.mThisHandler.post(new aw(this, handler.getLooper()));
                } else {
                    handler.getLooper().quit();
                }
                this.mThisHandler = null;
            }
        }
    }

    protected boolean init() {
        Log.b("WorkThread.init()");
        this.mThisHandler = new Handler(new ax(this));
        return true;
    }

    protected void init2() {
        Log.b("WorkThread.init2()");
    }

    protected void fini() {
        synchronized (this.LOCK$50ec9bf9) {
            this.mThisHandler = null;
        }
        Log.b("WorkThread.fini()");
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();
        if (!init()) {
            quit(false);
            synchronized (this.LOCK$50ec9bf9) {
                this.mThisHandler = null;
            }
            this.LOCK$50ec9bf9.b();
            return;
        }
        this.LOCK$50ec9bf9.b();
        init2();
        loop();
        fini();
    }

    public void loop() {
        Looper.loop();
    }
}
