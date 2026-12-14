/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package jnr.win32;

import static jnr.win32.constants.WindowsAPI.*;

import java.io.UnsupportedEncodingException;

import jnr.ffi.LastError;
import jnr.posix.HANDLE;
import jnr.posix.WindowsSecurityAttributes;

/**
 * Helper functions for core Win32 API
 */
public class Win32Helpers {
    
    public static byte[] toWPath(String path) {
        return toWString(path);
    }

    public static byte[] toWString(String string) {
        if (string == null) return null;
        
        string += (char) 0;

        try {
            return string.getBytes("UTF-16LE");
        } catch (UnsupportedEncodingException e) {
            return null; // JVM mandates this encoding. Not reached
        }
    }


    public static boolean isDriveLetterPath(String path) {
        return path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':';
    }
    

	 public static int[] makeNamedPipe(String pipename, LibWindowsAPI api, LibMSVCRT libc) {
		 jnr.ffi.Runtime runtime = jnr.ffi.Runtime.getRuntime(api);
	        WindowsSecurityAttributes secAttributes = new WindowsSecurityAttributes(runtime);
	        // Note: CRuby has inheritHandle = false, the oppsite of the default secAttributes

	        // Open the "server" side (read)
	        HANDLE handle_read = api.CreateNamedPipeA(
	            pipename,
	            PIPE_ACCESS_DUPLEX | FILE_FLAG_OVERLAPPED, 
	            PIPE_WAIT, 2,
	            65536, 65536, 0, 
	            secAttributes);
	        if (!handle_read.isValid())
	        {
	            int error = LastError.getLastError(runtime);
	        System.out.println("ERRNO Named read " + error);
//	            handler.error(mapErrorToErrno(error), "pipe", pipename);
	            return null;
	        }
	        
	        // Open the "client" side (write)
	        HANDLE handle_write = api.CreateFileW(
	            Win32Helpers.toWPath(pipename),
	            GENERIC_READ | GENERIC_WRITE, 0, 
	            WindowsSecurityAttributes.getMemory(secAttributes),
	            OPEN_EXISTING, FILE_FLAG_OVERLAPPED, 0);
	        if (!handle_write.isValid())
	        {
	            int error = LastError.getLastError(runtime);
	            System.out.println("ERRNO Second named read " + error);
//	            handler.error(mapErrorToErrno(error), "pipe", pipename);
	            api.CloseHandle(handle_read);
	            return null;
	        }
	        int rd = libc._open_osfhandle(handle_read, 0);//wlibc().RD //wlibc().FOPEN | wlibc().FNOINTERIT | wlibc().FPIPE);
	        int wr = libc._open_osfhandle(handle_write, 0);//wlibc().FOPEN | wlibc().FNOINTERIT | wlibc().FPIPE);
	        
	        return new int[] { rd, wr};
	    }

}
