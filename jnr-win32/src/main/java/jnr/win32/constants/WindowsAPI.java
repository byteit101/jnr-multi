package jnr.win32.constants;

@SuppressWarnings("unused")
public class WindowsAPI
{

    public static final int INFINITE = -1;
    
    
    // win32
    
	public static final int STD_INPUT_HANDLE = -10;
    public static final int STD_OUTPUT_HANDLE = -11;
    public static final int STD_ERROR_HANDLE = -12;

    public static final int NORMAL_PRIORITY_CLASS = 0x00000020;
    public static final int CREATE_UNICODE_ENVIRONMENT = 0x00000400;
    
    public static final int PROCESS_QUERY_INFORMATION = 0x0400;

    public static final int FILE_TYPE_DISK = 0x0001;
    public static final int FILE_TYPE_CHAR = 0x0002;
    public static final int FILE_TYPE_PIPE = 0x0003;
    public static final int FILE_TYPE_REMOTE = 0x8000;
    public static final int FILE_TYPE_UNKNOWN = 0x0000;
    
    

    // FIXME: Should this and other fields be part of constantine/jnr-constants?
    public static final int FILE_ATTRIBUTE_READONLY = 1;
    public static final int INVALID_FILE_ATTRIBUTES = -1;
    

    public static final int STARTF_USESTDHANDLES = 0x00000100;
    
    

    public static final int GENERIC_ALL = 0x10000000;
    public static final int GENERIC_READ = 0x80000000;
	public static final int GENERIC_WRITE = 0x40000000;
    public static final int GENERIC_EXECUTE = 0x2000000;

    public static final int FILE_SHARE_DELETE = 0x00000004;
    public static final int FILE_SHARE_READ =  0x00000001;
    public static final int FILE_SHARE_WRITE =  0x00000002;

    public static final int CREATE_ALWAYS = 2;
    public static final int CREATE_NEW = 1;
    public static final int OPEN_ALWAYS = 4;
    public static final int OPEN_EXISTING = 3;
    public static final int TRUNCATE_EXISTING = 5;

    public static final int FILE_FLAG_BACKUP_SEMANTICS = 0x02000000;
    
    // pipe dwOpenMode
    public static final int PIPE_ACCESS_DUPLEX = 0x0003;
    public static final int PIPE_ACCESS_INBOUND = 0x0001;
    public static final int PIPE_ACCESS_OUTBOUND = 0x0002;
    public static final int FILE_FLAG_FIRST_PIPE_INSTANCE = 0x00080000;
    public static final int FILE_FLAG_WRITE_THROUGH = 0x80000000;
    public static final int FILE_FLAG_OVERLAPPED = 0x40000000;
    public static final int WRITE_DAC = 0x00040000;
    public static final int WRITE_OWNER = 0x00080000;
    public static final int ACCESS_SYSTEM_SECURITY = 0x01000000;

    // pipe dwPipeMode
    public static final int PIPE_TYPE_BYTE = 0x00000000;
    public static final int PIPE_TYPE_MESSAGE = 0x00000004;
    public static final int PIPE_READMODE_BYTE = 0x00000000;
    public static final int PIPE_READMODE_MESSAGE = 0x00000002;
    public static final int PIPE_WAIT = 0x00000000;
    public static final int PIPE_NOWAIT = 0x00000001;
    public static final int PIPE_ACCEPT_REMOTE_CLIENTS = 0x00000000;
    public static final int PIPE_REJECT_REMOTE_CLIENTS = 0x00000008;

    public static final int PIPE_UNLIMITED_INSTANCES = 255;

}
