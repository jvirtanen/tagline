/*
 * Copyright 2024 Jussi Virtanen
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
package org.jvirtanen.tagline.codec;

import static org.jvirtanen.tagline.codec.FixConstants.*;

class FixIntDecoder {

    private static final int MAX_DIGITS = 19;

    static long decode(final byte[] bytes, int index, final int length) {
        int endIndex = index + length;

        boolean isNegative = length > 0 && bytes[index] == '-';
        if (isNegative)
            index++;

        if (index == endIndex)
            notInt();

        if (endIndex - index > MAX_DIGITS)
            unrepresentableInt();

        long value = 0;

        while (index < endIndex) {
            byte b = bytes[index++];
            if (b < '0' || b > '9')
                notInt();

            value = 10 * value + b - '0';
        }

        if (isNegative) {
            value = -value;
            if (value > 0)
                unrepresentableInt();
        } else if (value < 0) {
            unrepresentableInt();
        }

        return value;
    }

    private static void notInt() {
        throw new FixDecoderException("Not an Int");
    }

    private static void unrepresentableInt() {
        throw new FixDecoderException("Unrepresentable Int");
    }

}
