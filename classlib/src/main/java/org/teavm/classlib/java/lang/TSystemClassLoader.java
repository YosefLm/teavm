/*
 *  Copyright 2014 Alexey Andreev.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package org.teavm.classlib.java.lang;

import java.io.InputStream;
import org.teavm.classlib.PlatformDetector;

class TSystemClassLoader extends TClassLoader {
    @Override
    public InputStream getResourceAsStream(String name) {
        // C and Wasm replace the base method with their own resource readers.
        if (!PlatformDetector.isJavaScript()) {
            return super.getResourceAsStream(name);
        }
        // Embedded resources are synchronous. Going through URL.openStream also pulls in async HTTP.
        return embeddedResourceAsStream(name);
    }
}
