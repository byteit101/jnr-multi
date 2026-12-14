/*
 * This file is part of the JNR project.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package jnr.enxio.channels;

import java.nio.ByteBuffer;

import jnr.enxio.channels.Native.LibC;
import jnr.enxio.channels.Native.Timespec;
import jnr.ffi.Pointer;
import jnr.ffi.Runtime;
import jnr.ffi.provider.LoadedLibrary;
import jnr.win32.LibMSVCRT;

/**
 * MSVCRT.DLL only supports some LibC functions, but the symbols are different.
 * This adapter maps the MSVCRT.DLL names to standard LibC names
 */
public final class WinLibCAdapter implements LibC, LoadedLibrary {


    private LibMSVCRT win;
    public WinLibCAdapter(LibMSVCRT winlibc) { this.win = winlibc; }

    @Override public int close(int fd) { return win._close(fd); }
    @Override public int read(int fd, ByteBuffer data, long size) { return win._read(fd, data, size); }
    @Override public int read(int fd, byte[] data, long size) { return win._read(fd, data, size); }
    @Override public int write(int fd, ByteBuffer data, long size) { return win._write(fd, data, size); }
    @Override public int write(int fd, byte[] data, long size) { return win._write(fd, data, size); }
    @Override public int pipe(int[] fds) { return win._pipe(fds); }
    @Override public String strerror(int error) { return win.strerror(error); }

    @Override
    public Runtime getRuntime() {
        return Runtime.getRuntime(win);
    }

    // Unsupported Operations. Some may be implementable, others like fcntl may not be.

    @Override
    public int fcntl(int fd, int cmd, int data) {
        throw new UnsupportedOperationException("fcntl isn't supported on Windows");
    }

    @Override
    public int poll(ByteBuffer pfds, int nfds, int timeout) {
        throw new UnsupportedOperationException("poll isn't supported on Windows");
    }

    @Override
    public int poll(Pointer pfds, int nfds, int timeout) {
        throw new UnsupportedOperationException("poll isn't supported on Windows");
    }

    @Override
    public int kqueue() {
        throw new UnsupportedOperationException("kqueue isn't supported on Windows");
    }

    @Override
    public int kevent(int kq, ByteBuffer changebuf, int nchanges, ByteBuffer eventbuf, int nevents, Timespec timeout) {
        throw new UnsupportedOperationException("kevent isn't supported on Windows");
    }

    @Override
    public int kevent(int kq, Pointer changebuf, int nchanges, Pointer eventbuf, int nevents, Timespec timeout) {
        throw new UnsupportedOperationException("kevent isn't supported on Windows");
    }

    @Override
    public int shutdown(int s, int how) {
        throw new UnsupportedOperationException("shutdown isn't supported on Windows");
    }
}