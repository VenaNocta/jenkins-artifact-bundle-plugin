/*
 * Copyright © 2026 VenaNocta (venanocta@gmail.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jenkinsci.plugins.artifact.bundle.steps;

import net.runeduniverse.lib.utils.logging.log.api.CompoundTreeStyle;

public enum TreeStyle implements CompoundTreeStyle {
	DEFAULT, //
	SLIM {
		@Override
		public CharSequence getInitialOffset() {
			return "";
		}

		@Override
		public CharSequence getNoElementOffset() {
			return "  ";
		}

		@Override
		public CharSequence getEmptyElementOffset() {
			return "| ";
		}

		@Override
		public CharSequence getElementOffset() {
			return "├ ";
		}

		@Override
		public CharSequence getLastElementOffset() {
			return "└ ";
		}

		@Override
		public boolean getTagsToUpper() {
			return false;
		}
	};
}
