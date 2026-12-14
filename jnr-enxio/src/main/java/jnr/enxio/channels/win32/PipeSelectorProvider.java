/*
 * Copyright (C) 2008 Wayne Meissner
 *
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

package jnr.enxio.channels.win32;

import java.io.IOException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.Pipe;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.util.concurrent.atomic.AtomicLong;

import jnr.constants.platform.Errno;
import jnr.posix.POSIX;
import jnr.posix.POSIXFactory;
import jnr.posix.WindowsPOSIX;
import jnr.win32.LibMSVCRT;
import jnr.win32.LibWindowsAPI;
import jnr.win32.Win32Helpers;

public final class PipeSelectorProvider extends SelectorProvider
{
	private POSIX posix;

	private PipeSelectorProvider(POSIX posix)
	{
		this.posix = posix;
	}

	public static final PipeSelectorProvider getInstance(POSIX posix)
	{
		return new PipeSelectorProvider(posix);
	}

	private PipeCreationMode mode = PipeCreationMode.NAMED_MSVCRT_FD_POLLING;
	private static AtomicLong pipeNum = new AtomicLong();

	int getErrno()
	{
		return posix.errno();
	}
	Errno getMappedErrno()
	{
		return WindowsPOSIX.mapErrorToErrno(posix.errno());
	}

	LibWindowsAPI getWinAPI()
	{
		return POSIXFactory.getWindowsAPI();
	}
	
	LibMSVCRT getWinLibC()
	{
		return POSIXFactory.getMSVCRT();
	}

	public void setMode(PipeCreationMode mode)
	{
		this.mode = mode;
	}

	public PipeCreationMode getMode()
	{
		return mode;
	}

	@Override
	public DatagramChannel openDatagramChannel() throws IOException
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	public DatagramChannel openDatagramChannel(java.net.ProtocolFamily family) throws IOException
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}
	
	@Override
	public Pipe openPipe() throws IOException
	{
		return openPipe(String.format("\\\\.\\pipe\\jnr-%x-%x",posix.getpid(), pipeNum.incrementAndGet()));
	}

	public Pipe openPipe(String name) throws IOException
	{
		int[] pipes = Win32Helpers.makeNamedPipe(name, getWinAPI(), getWinLibC());
		if (pipes == null)
		{
			throw new RuntimeException("PipeErro"); // TODO: error handling
		}
		return new NativePipe(this, pipes);
	}

	@Override
	public AbstractSelector openSelector() throws IOException
	{
		return new PipePollSelector(this);
	}

	@Override
	public ServerSocketChannel openServerSocketChannel() throws IOException
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public SocketChannel openSocketChannel() throws IOException
	{
		throw new UnsupportedOperationException("Not supported yet.");
	}

	public static enum PipeCreationMode
	{
		/**
		 * Pipe uses MSVCRT read() + write() and polling for read selection.
		 * IO.select([],[write],[]) is always available
		 */
		NAMED_MSVCRT_FD_POLLING,
		/**
		 * Pipe uses Win32 ReadFile() + WriteFile() and WaitForObjects for read+write
		 * selection. Not yet implemented
		 */
		NAMED_HANDLE_IO,
	}

}
