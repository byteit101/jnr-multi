package jnr.win32;

import java.nio.ByteBuffer;

import jnr.ffi.Variable;
import jnr.ffi.annotations.IgnoreError;
import jnr.ffi.annotations.In;
import jnr.ffi.annotations.Out;
import jnr.ffi.types.size_t;
import jnr.ffi.types.ssize_t;
import jnr.posix.HANDLE;
import jnr.posix.WString;

/**
 * Windows-specific C-Runtime bindings
 */
public interface LibMSVCRT
{	 
	public int _open_osfhandle(HANDLE handle, int flags);
	public HANDLE _get_osfhandle(int fd);
	
	public int _close(int fd);
	public int _getpid();
	int _umask(int mask);
	public int _wmkdir(@In WString path);
	public int _wchmod(@In WString path, int pmode);
	public int _wchdir(@In WString path);
	public int _pipe(int[] fds, int psize, int textmode);
	public @ssize_t int _read(int fd, @Out ByteBuffer data, @size_t long size);
	public @ssize_t int _read(int fd, @Out byte[] data, @size_t long size);
	public @ssize_t int _write(int fd, @In ByteBuffer data, @size_t long size);
	public @ssize_t int _write(int fd, @In byte[] data, @size_t long size);

	public int _pipe(@Out int[] fds);

	@IgnoreError
	String strerror(int error);

	// These functions don't exist:

	// public int shutdown(int s, int how);
	// public int fcntl(int fd, int cmd, int data);
	// public int poll(@In @Out ByteBuffer pfds, int nfds, int timeout);
	// public int poll(@In @Out Pointer pfds, int nfds, int timeout);
	// public int kqueue();
	// public int kevent(int kq, @In ByteBuffer changebuf, int nchanges,
	// @Out ByteBuffer eventbuf, int nevents,
	// @In @Transient Timespec timeout);
	// public int kevent(int kq,
	// @In Pointer changebuf, int nchanges,
	// @Out Pointer eventbuf, int nevents,
	// @In @Transient Timespec timeout);

	Variable<Long> _environ();

}
