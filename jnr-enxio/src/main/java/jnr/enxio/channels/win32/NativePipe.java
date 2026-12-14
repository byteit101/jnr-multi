package jnr.enxio.channels.win32;

import java.io.IOException;
import java.nio.channels.Pipe;

import jnr.posix.POSIX;
import jnr.posix.POSIXFactory;
import jnr.win32.Win32Helpers;

/**
 * Native, Win32 C Runtime fd-based pipes
 */
public class NativePipe extends Pipe
{
	// read and write channels
	private final SourceChannel source;
	private final SinkChannel sink;

	@Override
	public SourceChannel source()
	{
		return source;
	}

	@Override
	public SinkChannel sink()
	{
		return sink;
	}


	NativePipe(PipeSelectorProvider provider, int pipes[])
	{
		// TODO: close the handles!
		if (provider.getMode() == PipeSelectorProvider.PipeCreationMode.NAMED_MSVCRT_FD_POLLING)
		{
			source = new C_PipeSourcePolledChannel(provider, provider.getWinLibC()._get_osfhandle(pipes[0]), pipes[0]);
			sink = new C_PipeSinkTrueChannel(provider, provider.getWinLibC()._get_osfhandle(pipes[1]), pipes[1]);
		}
		else
		{
			throw new RuntimeException("Configuration Mode not supported: " + provider.getMode());
		}
	}
	
	public static Pipe open() throws IOException
	{
		return PipeSelectorProvider.getInstance(POSIXFactory.getNativePOSIX()).openPipe();
	}

	public static Pipe openNamed(String name) throws IOException
	{
		return PipeSelectorProvider.getInstance(POSIXFactory.getNativePOSIX()).openPipe(name);
	}
}
