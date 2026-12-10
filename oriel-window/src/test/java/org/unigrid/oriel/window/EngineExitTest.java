/*
    Oriel
    Copyright © 2026 Stiftelsen The Unigrid Foundation

    This library is free software: you can redistribute it and/or modify it under the terms of the
    GNU Lesser General Public License as published by the Free Software Foundation, version 3 of the
    License (see COPYING.LESSER and COPYING).

    This library is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
    even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License with this library.
    If not, see <http://www.gnu.org/licenses/> and <https://github.com/unigrid-project/oriel>.
 */

package org.unigrid.oriel.window;

import java.util.OptionalInt;
import org.cef.CefApp.CefAppState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EngineExitTest {
	@Test
	public void shouldEndCleanlyOnceTheEngineHasShutDown() {
		assertEquals(OptionalInt.of(0), EngineExit.of(CefAppState.TERMINATED));
	}

	@Test
	public void shouldEndWithAnErrorWhenTheEngineCannotStart() {
		assertEquals(OptionalInt.of(1), EngineExit.of(CefAppState.INITIALIZATION_FAILED));
	}

	@Test
	public void shouldKeepRunningWhileTheEngineStartsAndRuns() {
		assertEquals(OptionalInt.empty(), EngineExit.of(CefAppState.INITIALIZING));
		assertEquals(OptionalInt.empty(), EngineExit.of(CefAppState.INITIALIZED));
	}
}
