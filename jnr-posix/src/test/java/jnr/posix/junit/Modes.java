package jnr.posix.junit;

import jnr.constants.CommonFileStat;
import jnr.posix.FileStat;

public interface Modes {
    int RO = CommonFileStat.S_IRUSR; // 0400
    int RA = CommonFileStat.ALL_READ; // 0444
    int RW = CommonFileStat.S_IRUSR | CommonFileStat.S_IWUSR; // 0600
    int RWGO = CommonFileStat.S_IRGRP | CommonFileStat.S_IWGRP | CommonFileStat.S_IROTH | CommonFileStat.S_IWOTH; // 066
    int RWA = CommonFileStat.ALL_READ | CommonFileStat.ALL_WRITE; // 0666
    int RWXA = CommonFileStat.ALL_READ | CommonFileStat.ALL_WRITE | CommonFileStat.S_IXUGO; // 0777
}
