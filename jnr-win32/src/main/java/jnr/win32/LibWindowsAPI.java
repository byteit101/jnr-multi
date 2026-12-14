package jnr.win32;

import java.nio.ByteBuffer;

import jnr.ffi.Pointer;
import jnr.ffi.annotations.In;
import jnr.ffi.annotations.Out;
import jnr.ffi.annotations.StdCall;
import jnr.ffi.annotations.Transient;
import jnr.ffi.byref.IntByReference;
import jnr.posix.HANDLE;
import jnr.posix.WString;
import jnr.posix.WindowsProcessInformation;
import jnr.posix.WindowsSecurityAttributes;
import jnr.posix.WindowsStartupInfo;
import jnr.posix.windows.WindowsByHandleFileInformation;
import jnr.posix.windows.WindowsFileInformation;
import jnr.posix.windows.WindowsFindData;

/**
 * Windows Win32 API (kernel32, user32, etc) bindings
 */
public interface LibWindowsAPI {

    public boolean RemoveDirectoryW(@In WString path);
    
    @StdCall
    public boolean CreateProcessW(byte[] applicationName, 
                                 @In @Out ByteBuffer buffer, 
                                 WindowsSecurityAttributes processAttributes,
                                 WindowsSecurityAttributes threadAttributes,
                                 int inheritHandles,
                                 int creationFlags,
                                 @In Pointer envp,
                                 @In byte[] currentDirectory,
                                 WindowsStartupInfo startupInfo,
                                 WindowsProcessInformation processInformation);

    public HANDLE OpenProcess(@In int desiredAccess, @In int inheritHandle, @In int processId);

    public int GetFileAttributesW(@In WString path);
    public int GetFileAttributesExW(@In WString path, @In int infoLevel, @Out @Transient WindowsFileInformation fileInformation);
    public int GetFileAttributesExW(@In byte[] path, @In int infoLevel, @Out @Transient WindowsFileInformation fileInformation);
    public int SetFileAttributesW(@In WString path, int flags);
    public int GetFileInformationByHandle(@In HANDLE handle, @Out @Transient WindowsByHandleFileInformation fileInformation);

    public int FindClose(HANDLE handle);
    public HANDLE FindFirstFileW(@In WString wpath, @Out WindowsFindData findData);
    public HANDLE FindFirstFileW(@In byte[] wpath, @Out WindowsFindData findData);

    @StdCall
    public boolean GetExitCodeProcess(HANDLE handle, @Out Pointer exitCode);

    @StdCall
    public boolean GetExitCodeProcess(HANDLE handle, @Out IntByReference exitCode);

    @StdCall
    public int GetFileType(HANDLE handle);

    @StdCall
    public int GetFileSize(HANDLE handle, @Out IntByReference outSizeHigh);
    
    @StdCall
    public HANDLE GetStdHandle(int stdHandle);

    @StdCall
    public boolean CreateHardLinkW(@In WString oldname, @In WString newName, @In WString reserved);

    @StdCall
    HANDLE CreateFileW(
            byte[] lpFileName,
            int dwDesiredAccess,
            int dwShareMode,
            Pointer lpSecurityAttributes,
            int dwCreationDisposition,
            int dwFlagsAndAttributes,
            int hTemplateFile
    );
    
    @StdCall
    boolean SetEnvironmentVariableW(
            @In WString envName,
            @In WString envValue);

    @StdCall
    boolean GetComputerNameW(
            @Out ByteBuffer lpBuffer,
            IntByReference nSize);
    
    
    @StdCall
    public HANDLE CreateNamedPipeA(
            @In String oldname,
            @In int dwOpenMode,
            @In int dwPipeMode,
            @In int dwOpenMaxInstances,
            @In int nOutBufferSize,
            @In int nInBufferSize,
            @In int nDefaultTimeOut,
            @In WindowsSecurityAttributes lpSecurityAttributes);

    @StdCall
    boolean PeekNamedPipe(
    		@In HANDLE handle,
    		@Out @Transient byte[] lpBuffer,
    		@In int nBufferSize,
    		@Out IntByReference lpBytesRead,
    		@Out IntByReference lpTotalBytesAvail,
    		@Out IntByReference lpBytesLeftThisMessage);
    

    @StdCall
    boolean SetNamedPipeHandleState(
    		@In HANDLE hNamedPipe,
    		@In IntByReference lpMode,
    		@In IntByReference lpMaxCollectionCount,
    		@In IntByReference lpCollectDataTimeout);
    
    @StdCall
    boolean CancelIoEx(@In HANDLE hFile, @In Pointer lpOverlapped);
    
    @StdCall
    boolean CloseHandle(HANDLE handle);
    
    @StdCall
    int WaitForSingleObject(HANDLE handle, int milliseconds);

    // Overlapped I/O. lpBuffer and lpOverlapped must point to native memory that outlives the
    // operation (never a byte[] or heap buffer: the kernel uses them after the call returns).
    @StdCall
    boolean ReadFile(
    		@In HANDLE hFile,
    		Pointer lpBuffer,
    		int nNumberOfBytesToRead,
    		Pointer lpNumberOfBytesRead,
    		Pointer lpOverlapped);

    @StdCall
    boolean WriteFile(
    		@In HANDLE hFile,
    		Pointer lpBuffer,
    		int nNumberOfBytesToWrite,
    		Pointer lpNumberOfBytesWritten,
    		Pointer lpOverlapped);

    @StdCall
    boolean GetOverlappedResult(
    		@In HANDLE hFile,
    		Pointer lpOverlapped,
    		@Out IntByReference lpNumberOfBytesTransferred,
    		boolean bWait);

    @StdCall
    HANDLE CreateEventW(Pointer lpEventAttributes, boolean bManualReset, boolean bInitialState, Pointer lpName);

    // ntdll; returns an NTSTATUS (0 = success) and does not set the last error
    @StdCall
    int NtQueryInformationFile(
    		@In HANDLE FileHandle,
    		Pointer IoStatusBlock,
    		Pointer FileInformation,
    		int Length,
    		int FileInformationClass);

}
