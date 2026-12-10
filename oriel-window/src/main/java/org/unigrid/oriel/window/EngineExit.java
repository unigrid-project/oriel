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

/** The code the process ends with when the browser engine reaches a state it cannot go on from. */
final class EngineExit {
	private static final int CLEAN = 0;
	private static final int FAILED = 1;

	private EngineExit() {
	}

	/* An engine that failed to start never opens a window, which would leave a process nobody can see or close. */
	static OptionalInt of(final CefAppState state) {
		return switch (state) {
			case TERMINATED -> OptionalInt.of(CLEAN);
			case INITIALIZATION_FAILED -> OptionalInt.of(FAILED);
			default -> OptionalInt.empty();
		};
	}
}
