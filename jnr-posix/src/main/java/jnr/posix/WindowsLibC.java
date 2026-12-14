package jnr.posix;

import jnr.ffi.annotations.In;
import jnr.ffi.annotations.Out;
import jnr.ffi.annotations.StdCall;
import jnr.ffi.annotations.Transient;
import jnr.posix.windows.SystemTime;
import jnr.win32.LibMSVCRT;
import jnr.win32.LibWindowsAPI;

public interface WindowsLibC extends LibC, LibMSVCRT, LibWindowsAPI {

    int _stat64(CharSequence path, @Out @Transient FileStat stat);
    public int _wstat64(@In WString path, @Out @Transient FileStat stat);
    public int _wstat64(@In byte[] path, @Out @Transient FileStat stat);
    

    public int FileTimeToSystemTime(@In FileTime fileTime, @Out @Transient SystemTime systemTime);
    @StdCall
    boolean SetFileTime(
            HANDLE  hFile,
            FileTime lpCreationTime,
            FileTime lpLastAccessTime,
            FileTime lpLastWriteTime
    );
}
