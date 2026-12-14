package jnr.posix;

public interface FileStat {

    public long atime();
    public long blocks();
    public long blockSize();
    public long ctime();
    public long dev();
    public String ftype();
    public int gid();
    public boolean groupMember(int gid);
    public long ino();
    public boolean isBlockDev();
    public boolean isCharDev();
    public boolean isDirectory();
    public boolean isEmpty();
    public boolean isExecutable();
    public boolean isExecutableReal();
    public boolean isFifo();
    public boolean isFile();
    public boolean isGroupOwned();
    public boolean isIdentical(FileStat other);
    public boolean isNamedPipe();
    public boolean isOwned();
    public boolean isROwned();
    public boolean isReadable();
    public boolean isReadableReal();
    public boolean isWritable();
    public boolean isWritableReal();
    public boolean isSetgid();
    public boolean isSetuid();
    public boolean isSocket();
    public boolean isSticky();
    public boolean isSymlink();
    public int major(long dev);
    public int minor(long dev);
    public int mode();
    public long mtime();
    public int nlink();
    public long rdev();
    /**
     * Note: Name 'st_size' since Structure has a 'size' method already
     *
     * @return size of the stat structure
     */
    public long st_size();
    public int uid();
}
